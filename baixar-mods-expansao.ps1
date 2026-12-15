#Requires -Version 7.0
[CmdletBinding()]
param(
    [string]$Destino = (Join-Path $PSScriptRoot 'mods')
)

$ErrorActionPreference = 'Stop'
$ProgressPreference = 'SilentlyContinue'
$manifesto = Join-Path $PSScriptRoot 'documentacao/mods-expansao.json'
$mods = Get-Content -LiteralPath $manifesto -Raw | ConvertFrom-Json
$destinoAbsoluto = $ExecutionContext.SessionState.Path.GetUnresolvedProviderPathFromPSPath($Destino)
$null = [IO.Directory]::CreateDirectory($destinoAbsoluto)

foreach ($mod in $mods) {
    $arquivo = Join-Path $destinoAbsoluto $mod.arquivo
    if (Test-Path -LiteralPath $arquivo) {
        if ((Get-FileHash -LiteralPath $arquivo -Algorithm SHA512).Hash -ine $mod.sha512) {
            throw "O arquivo existente não corresponde à versão esperada. Confira $arquivo antes de rodar novamente."
        }
        Write-Output "$($mod.nome) $($mod.versao) já conferido."
        continue
    }

    $temporario = Join-Path $destinoAbsoluto ('.jornada-download-' + [guid]::NewGuid().ToString('N') + '.tmp')
    try {
        Invoke-WebRequest -Uri $mod.url -OutFile $temporario -TimeoutSec 90
        if ((Get-FileHash -LiteralPath $temporario -Algorithm SHA512).Hash -ine $mod.sha512) {
            throw "SHA-512 divergente para $($mod.arquivo)."
        }
        [IO.File]::Move($temporario, $arquivo)
        Write-Output "$($mod.nome) $($mod.versao) baixado e conferido."
    } finally {
        [IO.File]::Delete($temporario)
    }
}
