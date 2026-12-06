$ErrorActionPreference = 'Stop'

$projectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$indexPath = Join-Path $projectRoot 'src\main\resources\templates\index.html'
$cssPath = Join-Path $projectRoot 'src\main\resources\static\style.css'
$sourceImages = Join-Path $projectRoot 'imagens'
$targetImages = Join-Path $projectRoot 'src\main\resources\static\images'

if (-not (Test-Path $indexPath)) {
    throw 'Nao encontrei src\main\resources\templates\index.html. Extraia este pacote diretamente na pasta raiz cupcake-gourmet.'
}
if (-not (Test-Path $cssPath)) {
    throw 'Nao encontrei src\main\resources\static\style.css. Extraia este pacote diretamente na pasta raiz cupcake-gourmet.'
}

$requiredImages = @(
    'cupcake-chocolate.png',
    'cupcake-red-velvet.png',
    'cupcake-baunilha.png',
    'cupcake-morango.png'
)
foreach ($name in $requiredImages) {
    if (-not (Test-Path (Join-Path $sourceImages $name))) {
        throw "Imagem ausente no pacote: $name"
    }
}

# Faz backup dos dois arquivos antes de qualquer alteracao.
$backupDir = Join-Path $projectRoot ('backup-imagens-' + (Get-Date -Format 'yyyyMMdd-HHmmss'))
New-Item -ItemType Directory -Path $backupDir -Force | Out-Null
Copy-Item $indexPath (Join-Path $backupDir 'index.html')
Copy-Item $cssPath (Join-Path $backupDir 'style.css')

# Instala as imagens em uma pasta publica do Spring Boot.
New-Item -ItemType Directory -Path $targetImages -Force | Out-Null
foreach ($name in $requiredImages) {
    Copy-Item (Join-Path $sourceImages $name) (Join-Path $targetImages $name) -Force
}

# Troca o emoji decorativo por uma imagem cuja origem depende do sabor do produto.
$html = [System.IO.File]::ReadAllText($indexPath, [System.Text.Encoding]::UTF8)
$pattern = '<div\s+class="cake-icon">.*?</div>'
$regex = [System.Text.RegularExpressions.Regex]::new($pattern, [System.Text.RegularExpressions.RegexOptions]::Singleline)
$replacement = '<img class="cake-image" th:src="@{''/images/cupcake-'' + ${#strings.toLowerCase(#strings.replace(p.sabor, '' '', ''-''))} + ''.png''}" th:alt="''Cupcake de '' + ${p.sabor}" loading="lazy">'

if ($regex.IsMatch($html)) {
    $evaluator = [System.Text.RegularExpressions.MatchEvaluator]{ param($match) $replacement }
    $html = $regex.Replace($html, $evaluator, 1)
} elseif ($html -notmatch 'class="cake-image"') {
    throw 'Nao encontrei o elemento .cake-icon no index.html. Nenhuma alteracao no HTML foi aplicada.'
}

$utf8NoBom = New-Object System.Text.UTF8Encoding($false)
[System.IO.File]::WriteAllText($indexPath, $html, $utf8NoBom)

# Mantem a altura original do bloco decorativo e ajusta o recorte da foto.
$css = [System.IO.File]::ReadAllText($cssPath, [System.Text.Encoding]::UTF8)
if ($css -notmatch '\.cake-image\s*\{') {
    $css += "`r`n/* Fotos dos cupcakes */`r`n.cake-image{width:100%;height:135px;object-fit:cover;border-radius:9px;display:block}`r`n"
    [System.IO.File]::WriteAllText($cssPath, $css, $utf8NoBom)
}

Write-Host ''
Write-Host 'Imagens instaladas com sucesso!' -ForegroundColor Green
Write-Host 'Chocolate, Red Velvet, Baunilha e Morango agora usam arquivos proprios.'
Write-Host "Backup criado em: $backupDir"
Write-Host 'Reinicie a aplicacao Java para carregar as alteracoes.'
