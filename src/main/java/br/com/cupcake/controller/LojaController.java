package br.com.cupcake.controller;

import br.com.cupcake.model.*;
import br.com.cupcake.repository.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.*;

@Controller
public class LojaController {
    private final ProdutoRepository produtos;
    private final ClienteRepository clientes;
    private final PedidoRepository pedidos;
    public LojaController(ProdutoRepository p,ClienteRepository c,PedidoRepository pe){produtos=p;clientes=c;pedidos=pe;}

    @GetMapping("/") public String inicio(Model model,HttpSession session){
        model.addAttribute("produtos",produtos.findByAtivoTrue());
        model.addAttribute("carrinho",carrinho(session).size()); return "index";
    }
    @GetMapping("/cadastro") public String cadastro(Model model){model.addAttribute("cliente",new ClienteForm());return "cadastro";}
    @PostMapping("/cadastro") public String salvarCadastro(@Valid @ModelAttribute("cliente") ClienteForm form, BindingResult result, RedirectAttributes ra){
        if(clientes.existsByEmail(form.email)) result.rejectValue("email","duplicado","Este e-mail já está cadastrado.");
        if(result.hasErrors()) return "cadastro";
        clientes.save(new Cliente(form.nome,form.email,form.telefone,form.endereco));
        ra.addFlashAttribute("mensagem","Cadastro realizado! Agora você pode fazer seu pedido."); return "redirect:/";
    }
    @PostMapping("/carrinho/adicionar/{id}") public String adicionar(@PathVariable Long id,HttpSession session,RedirectAttributes ra){
        if(produtos.findById(id).isEmpty()){ra.addFlashAttribute("erro","Produto não encontrado.");return "redirect:/";}
        Map<Long,Integer> cart=carrinho(session); cart.merge(id,1,Integer::sum); session.setAttribute("carrinho",cart);
        ra.addFlashAttribute("mensagem","Cupcake adicionado ao carrinho!");return "redirect:/";
    }
    @GetMapping("/carrinho") public String verCarrinho(HttpSession session,Model model){
        Map<Long,Integer> cart=carrinho(session); List<CartLine> linhas=new ArrayList<>();
        cart.forEach((id,q)->produtos.findById(id).ifPresent(p->linhas.add(new CartLine(p,q))));
        model.addAttribute("linhas",linhas); model.addAttribute("quantidade",cart.values().stream().mapToInt(Integer::intValue).sum());
        model.addAttribute("total",linhas.stream().map(l->l.produto().getPreco().multiply(java.math.BigDecimal.valueOf(l.quantidade()))).reduce(java.math.BigDecimal.ZERO,java.math.BigDecimal::add));
        return "carrinho";
    }
    @PostMapping("/carrinho/remover/{id}") public String remover(@PathVariable Long id,HttpSession session){carrinho(session).remove(id);return "redirect:/carrinho";}
    @GetMapping("/finalizar") public String finalizar(HttpSession session,Model model){
        if(carrinho(session).isEmpty()) return "redirect:/carrinho";
        model.addAttribute("form",new CheckoutForm()); return "finalizar";
    }
    @PostMapping("/finalizar") public String concluir(@Valid @ModelAttribute("form") CheckoutForm form,BindingResult result,HttpSession session,Model model,RedirectAttributes ra){
        if(result.hasErrors()) return "finalizar";
        Map<Long,Integer> cart=carrinho(session);
        if(cart.isEmpty()) return "redirect:/carrinho";
        Cliente cliente=clientes.findAll().stream().filter(c->c.getEmail().equalsIgnoreCase(form.email)).findFirst().orElse(null);
        if(cliente==null){result.rejectValue("email","naoEncontrado","E-mail não cadastrado. Faça seu cadastro primeiro.");return "finalizar";}
        Pedido pedido=new Pedido(cliente,form.formaPagamento);
        for(var entry:cart.entrySet()){
            Produto p=produtos.findById(entry.getKey()).orElse(null);
            if(p!=null && p.isAtivo()) pedido.adicionarItem(p,entry.getValue());
        }
        if(pedido.getItens().isEmpty()) return "redirect:/carrinho";
        // Demonstração acadêmica: pagamento fica pendente; nenhuma cobrança real é realizada.
        pedidos.save(pedido); session.removeAttribute("carrinho");
        return "redirect:/pedido/"+pedido.getId();
    }
    @GetMapping("/pedido/{id}") public String acompanhar(@PathVariable Long id,Model model){
        Pedido p=pedidos.findById(id).orElseThrow();model.addAttribute("pedido",p);return "pedido";
    }
    @GetMapping("/admin/pedidos") public String admin(Model model){model.addAttribute("pedidos",pedidos.findAllByOrderByDataCriacaoDesc());return "admin";}
    @PostMapping("/admin/pedidos/{id}/status") public String atualizar(@PathVariable Long id,@RequestParam String status){
        Pedido p=pedidos.findById(id).orElseThrow();
        if(List.of("RECEBIDO","EM_PREPARO","SAIU_PARA_ENTREGA","ENTREGUE","CANCELADO").contains(status)){p.setStatus(status);pedidos.save(p);}
        return "redirect:/admin/pedidos";
    }
    private Map<Long,Integer> carrinho(HttpSession s){Object value=s.getAttribute("carrinho");if(value instanceof Map<?,?> m){@SuppressWarnings("unchecked") Map<Long,Integer> cast=(Map<Long,Integer>)m;return cast;}Map<Long,Integer> novo=new LinkedHashMap<>();s.setAttribute("carrinho",novo);return novo;}
    public record CartLine(Produto produto,int quantidade){}
    public static class ClienteForm { @jakarta.validation.constraints.NotBlank public String nome; @jakarta.validation.constraints.Email @jakarta.validation.constraints.NotBlank public String email; @jakarta.validation.constraints.NotBlank public String telefone; @jakarta.validation.constraints.NotBlank public String endereco; }
    public static class CheckoutForm { @jakarta.validation.constraints.Email @jakarta.validation.constraints.NotBlank public String email; @jakarta.validation.constraints.NotBlank public String formaPagamento; }
}
