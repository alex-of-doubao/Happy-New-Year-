# 生成新年MOD 的模型 / 方块状态 / 语言文件 / 占位贴图
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Drawing

$R = 'D:\mc\制做jar\新年\project\src\main\resources'
$A = "$R\assets\newyear"

function Write-Json($path, $text) {
    $dir = Split-Path -Parent $path
    if (-not (Test-Path -LiteralPath $dir)) { New-Item -ItemType Directory -Force -Path $dir | Out-Null }
    [System.IO.File]::WriteAllText($path, $text, (New-Object System.Text.UTF8Encoding($false)))
}

# ---------- 方块模型（cube_all） ----------
$blockModels = @{
    'red_lantern'        = 'block/red_lantern'
    'spring_couplet_upper' = 'block/couplet_upper'
    'spring_couplet_lower' = 'block/couplet_lower'
    'fu_normal'          = 'block/fu_normal'
    'fu_upside'          = 'block/fu_upside'
    'gift_box'           = 'block/gift_box'
    'gift_box_open'      = 'block/gift_box_open'
}
foreach ($k in $blockModels.Keys) {
    $tex = $blockModels[$k]
    Write-Json "$A\models\block\$k.json" @"
{
  "parent": "block/cube_all",
  "textures": {
    "all": "newyear:$tex"
  }
}
"@
}

# ---------- 物品模型 ----------
$itemModels = @{
    'red_lantern'    = 'newyear:block/red_lantern'
    'spring_couplet' = 'newyear:block/spring_couplet_upper'
    'fu_sign'        = 'newyear:block/fu_normal'
    'gift_box'       = 'newyear:block/gift_box'
}
foreach ($k in $itemModels.Keys) {
    Write-Json "$A\models\item\$k.json" @"
{
  "parent": "$($itemModels[$k])"
}
"@
}
foreach ($k in @('firecracker', 'red_envelope', 'nian_gao')) {
    Write-Json "$A\models\item\$k.json" @"
{
  "parent": "item/generated",
  "textures": {
    "layer0": "newyear:item/$k"
  }
}
"@
}

# ---------- 方块状态 ----------
Write-Json "$A\blockstates\red_lantern.json" @'
{
  "variants": {
    "lit=false": { "model": "newyear:block/red_lantern" },
    "lit=true": { "model": "newyear:block/red_lantern" }
  }
}
'@
Write-Json "$A\blockstates\spring_couplet.json" @'
{
  "variants": {
    "second=false": { "model": "newyear:block/spring_couplet_upper" },
    "second=true": { "model": "newyear:block/spring_couplet_lower" }
  }
}
'@
Write-Json "$A\blockstates\fu_sign.json" @'
{
  "variants": {
    "upside_down=false": { "model": "newyear:block/fu_normal" },
    "upside_down=true": { "model": "newyear:block/fu_upside" }
  }
}
'@
Write-Json "$A\blockstates\gift_box.json" @'
{
  "variants": {
    "opened=false": { "model": "newyear:block/gift_box" },
    "opened=true": { "model": "newyear:block/gift_box_open" }
  }
}
'@

# ---------- pack.mcmeta ----------
Write-Json "$R\pack.mcmeta" @'
{
  "pack": {
    "description": "Happy New Year! resources",
    "pack_format": 15
  }
}
'@

# ---------- 语言文件 ----------
Write-Json "$A\lang\zh_cn.json" @'
{
  "itemGroup.newyear": "Happy New Year!",
  "item.newyear.firecracker": "新年版鞭炮",
  "item.newyear.firecracker.plain": "鞭炮（平时版）",
  "item.newyear.red_envelope": "新年版红包",
  "item.newyear.red_envelope.plain": "红包（平时版）",
  "item.newyear.nian_gao": "新年版年糕",
  "item.newyear.nian_gao.plain": "年糕（平时版）",
  "block.newyear.red_lantern": "新年版红灯笼",
  "block.newyear.red_lantern.plain": "红灯笼（平时版）",
  "block.newyear.spring_couplet": "新年版春联",
  "block.newyear.spring_couplet.plain": "春联（平时版）",
  "block.newyear.fu_sign": "新年版福字",
  "block.newyear.fu_sign.plain": "福字（平时版）",
  "block.newyear.gift_box": "新年版礼盒",
  "block.newyear.gift_box.plain": "礼盒（平时版）",
  "item.newyear.mode.newyear": "新年版：红金配色，全套玩法可用",
  "item.newyear.mode.plain": "平时版：素色收起，只当摆设",
  "message.newyear.plain_block": "平时版：这块只是普通装饰，不响不动。",
  "message.newyear.plain_use": "平时版：先按 F9 切到新年版再用。",
  "message.newyear.firecracker": "噼里啪啦——新年好！",
  "message.newyear.envelope": "拆开红包，得到 %s",
  "message.newyear.nian_gao": "年年高升，吃口年糕暖暖身子。",
  "message.newyear.gift_open": "礼盒打开，里面是 %s",
  "message.newyear.gift_empty": "这盒子已经开过了。",
  "message.newyear.couplet_upper": "已切换到上联。",
  "message.newyear.couplet_lower": "已切换到下联。",
  "message.newyear.fu_normal": "福字正贴。",
  "message.newyear.fu_upside": "福到了——倒贴。",
  "newyear.config.title": "Happy New Year! 设置",
  "newyear.config.category.general": "总开关",
  "newyear.config.category.items": "每件内容的版本",
  "newyear.config.enabled": "新年模式",
  "newyear.config.enabled.tip": "关掉后所有内容一律按平时版显示与运行。",
  "newyear.config.item.tip": "开 = 新年版，关 = 平时版。",
  "newyear.ui.title": "新年控制台",
  "newyear.ui.hint": "点一下切换，改完立刻存进 config/newyear-common.toml",
  "newyear.ui.row": "%s：%s",
  "newyear.ui.global": "总开关",
  "newyear.ui.state.newyear": "新年版 ✦",
  "newyear.ui.state.plain": "平时版",
  "newyear.ui.item.red_lantern": "红灯笼",
  "newyear.ui.item.spring_couplet": "春联",
  "newyear.ui.item.fu_sign": "福字",
  "newyear.ui.item.gift_box": "礼盒",
  "newyear.ui.item.firecracker": "鞭炮",
  "newyear.ui.item.red_envelope": "红包",
  "newyear.ui.item.nian_gao": "年糕",
  "newyear.ui.btn.cloth": "打开 Cloth 配置页",
  "newyear.ui.no_cloth": "没检测到 Cloth Config，只能用 F9 控制台。",
  "key.categories.newyear": "Happy New Year!",
  "key.newyear.console": "打开新年控制台"
}
'@

Write-Json "$A\lang\en_us.json" @'
{
  "itemGroup.newyear": "Happy New Year!",
  "item.newyear.firecracker": "New Year Firecracker",
  "item.newyear.firecracker.plain": "Firecracker (plain)",
  "item.newyear.red_envelope": "New Year Red Envelope",
  "item.newyear.red_envelope.plain": "Red Envelope (plain)",
  "item.newyear.nian_gao": "New Year Rice Cake",
  "item.newyear.nian_gao.plain": "Rice Cake (plain)",
  "block.newyear.red_lantern": "New Year Red Lantern",
  "block.newyear.red_lantern.plain": "Red Lantern (plain)",
  "block.newyear.spring_couplet": "New Year Couplet",
  "block.newyear.spring_couplet.plain": "Couplet (plain)",
  "block.newyear.fu_sign": "New Year Fu Sign",
  "block.newyear.fu_sign.plain": "Fu Sign (plain)",
  "block.newyear.gift_box": "New Year Gift Box",
  "block.newyear.gift_box.plain": "Gift Box (plain)",
  "item.newyear.mode.newyear": "New Year style: red and gold, fully interactive",
  "item.newyear.mode.plain": "Plain style: muted, decorative only",
  "message.newyear.plain_block": "Plain style: just a quiet decoration.",
  "message.newyear.plain_use": "Plain style: press F9 and switch to New Year style first.",
  "message.newyear.firecracker": "Bang! Happy New Year!",
  "message.newyear.envelope": "Opened the envelope and got %s",
  "message.newyear.nian_gao": "May you rise higher each year.",
  "message.newyear.gift_open": "The box opened: %s",
  "message.newyear.gift_empty": "This box has already been opened.",
  "message.newyear.couplet_upper": "Switched to the upper scroll.",
  "message.newyear.couplet_lower": "Switched to the lower scroll.",
  "message.newyear.fu_normal": "Fu pasted upright.",
  "message.newyear.fu_upside": "Fu is upside down - fortune has arrived.",
  "newyear.config.title": "Happy New Year! Settings",
  "newyear.config.category.general": "Master switch",
  "newyear.config.category.items": "Style per item",
  "newyear.config.enabled": "New Year mode",
  "newyear.config.enabled.tip": "When off, everything falls back to plain style.",
  "newyear.config.item.tip": "On = New Year style, Off = plain style.",
  "newyear.ui.title": "New Year Console",
  "newyear.ui.hint": "Click to toggle; saved to config/newyear-common.toml",
  "newyear.ui.row": "%s: %s",
  "newyear.ui.global": "Master switch",
  "newyear.ui.state.newyear": "New Year ✦",
  "newyear.ui.state.plain": "Plain",
  "newyear.ui.item.red_lantern": "Red Lantern",
  "newyear.ui.item.spring_couplet": "Couplet",
  "newyear.ui.item.fu_sign": "Fu Sign",
  "newyear.ui.item.gift_box": "Gift Box",
  "newyear.ui.item.firecracker": "Firecracker",
  "newyear.ui.item.red_envelope": "Red Envelope",
  "newyear.ui.item.nian_gao": "Rice Cake",
  "newyear.ui.btn.cloth": "Open Cloth config",
  "newyear.ui.no_cloth": "Cloth Config not found, use the F9 console instead.",
  "key.categories.newyear": "Happy New Year!",
  "key.newyear.console": "Open New Year console"
}
'@

# ---------- 贴图 ----------
function New-Art([string]$path, [int]$w, [int]$h, [scriptblock]$painter) {
    $dir = Split-Path -Parent $path
    if (-not (Test-Path -LiteralPath $dir)) { New-Item -ItemType Directory -Force -Path $dir | Out-Null }
    $bmp = New-Object System.Drawing.Bitmap($w, $h)
    for ($y = 0; $y -lt $h; $y++) {
        for ($x = 0; $x -lt $w; $x++) {
            $c = & $painter $x $y $w $h
            $alpha = if ($c.Count -ge 4) { [int]$c[3] } else { 255 }
            $bmp.SetPixel($x, $y, [System.Drawing.Color]::FromArgb($alpha, $c[0], $c[1], $c[2]))
        }
    }
    $bmp.Save($path, [System.Drawing.Imaging.ImageFormat]::Png)
    $bmp.Dispose()
}

$RED = @(196, 32, 40)
$RED2 = @(150, 22, 30)
$GOLD = @(240, 196, 86)
$GOLD2 = @(190, 146, 46)
$CREAM = @(246, 238, 214)
$DARK = @(96, 16, 22)
$BLACK = @(28, 28, 32)

New-Art "$A\textures\block\red_lantern.png" 16 16 {
    param($x, $y, $w, $h)
    if ($y -le 1 -or $y -ge 14) { if ($x -ge 5 -and $x -le 10) { return $GOLD } else { return $DARK } }
    if ($x -le 1 -or $x -ge 14) { return $DARK }
    if ($x -eq 7 -or $x -eq 8) { return $RED2 }
    return $RED
}

New-Art "$A\textures\block\couplet_upper.png" 16 16 {
    param($x, $y, $w, $h)
    if ($x -le 1 -or $x -ge 14 -or $y -le 1 -or $y -ge 14) { return $RED2 }
    if (($y -in 3, 5, 9, 11, 13) -and ($x -ge 4 -and $x -le 11)) { return $GOLD }
    if ($x -eq 7) { return $RED2 }
    return $RED
}

New-Art "$A\textures\block\couplet_lower.png" 16 16 {
    param($x, $y, $w, $h)
    if ($x -le 1 -or $x -ge 14 -or $y -le 1 -or $y -ge 14) { return $RED2 }
    if (($y -in 2, 4, 6, 8, 10, 12) -and ($x -ge 4 -and $x -le 11)) { return $GOLD }
    if ($x -eq 8) { return $RED2 }
    return $RED
}

New-Art "$A\textures\block\fu_normal.png" 16 16 {
    param($x, $y, $w, $h)
    $d = [math]::Abs($x - 7.5) + [math]::Abs($y - 7.5)
    if ($d -gt 7.2) { return $DARK }
    if ($d -gt 6.0) { return $GOLD }
    if ($d -lt 2.0) { return $GOLD }
    if (($x -ge 6 -and $x -le 9) -and ($y -ge 5 -and $y -le 6)) { return $GOLD }
    return $RED
}

New-Art "$A\textures\block\fu_upside.png" 16 16 {
    param($x, $y, $w, $h)
    $d = [math]::Abs($x - 7.5) + [math]::Abs($y - 7.5)
    if ($d -gt 7.2) { return $DARK }
    if ($d -gt 6.0) { return $GOLD }
    if ($d -lt 2.0) { return $GOLD }
    if (($x -ge 6 -and $x -le 9) -and ($y -ge 9 -and $y -le 10)) { return $GOLD }
    return $RED
}

New-Art "$A\textures\block\gift_box.png" 16 16 {
    param($x, $y, $w, $h)
    if ($x -le 0 -or $x -ge 15 -or $y -le 0 -or $y -ge 15) { return $DARK }
    if ($y -le 3) { return $GOLD2 }
    if ($x -ge 6 -and $x -le 9) { return $GOLD }
    if ($y -eq 6) { return $GOLD }
    return $RED
}

New-Art "$A\textures\block\gift_box_open.png" 16 16 {
    param($x, $y, $w, $h)
    if ($x -le 0 -or $x -ge 15 -or $y -le 0 -or $y -ge 15) { return $DARK }
    if ($y -le 2) { return $DARK }
    if ($y -le 4) { return $CREAM }
    if ($x -ge 6 -and $x -le 9) { return $GOLD2 }
    if ($y -eq 8) { return $GOLD2 }
    return $RED2
}

New-Art "$A\textures\item\firecracker.png" 16 16 {
    param($x, $y, $w, $h)
    if ($y -le 2) { if ($x -ge 7 -and $x -le 9) { return $BLACK } else { return @(0, 0, 0) } }
    if ($x -le 3 -or $x -ge 12) { return @(64, 10, 14) }
    if ($y -in 5, 9, 12) { return $GOLD }
    if ($x -le 5 -and $y -le 5) { return $RED2 }
    return $RED
}

New-Art "$A\textures\item\red_envelope.png" 16 16 {
    param($x, $y, $w, $h)
    if ($x -le 1 -or $x -ge 14 -or $y -le 1 -or $y -ge 14) { return $DARK }
    if ($y -le 5) { return $GOLD }
    if ($y -eq 6 -and ($x -ge 4 -and $x -le 11)) { return $GOLD2 }
    if ($x -ge 6 -and $x -le 9 -and $y -ge 8 -and $y -le 10) { return $GOLD }
    return $RED
}

New-Art "$A\textures\item\nian_gao.png" 16 16 {
    param($x, $y, $w, $h)
    if ($x -le 1 -or $x -ge 14 -or $y -le 4) { return @(0, 0, 0) }
    if ($y -le 5) { return @(214, 198, 168) }
    if ($y -ge 13) { return @(180, 162, 132) }
    if ($x -in 7, 8 -and $y -in 8, 9) { return $RED }
    return $CREAM
}

# 模组图标 64x64：红底金圈
New-Art "$R\newyear.png" 64 64 {
    param($x, $y, $w, $h)
    $d = [math]::Sqrt([math]::Pow($x - 31.5, 2) + [math]::Pow($y - 31.5, 2))
    if ($d -gt 31) { return @(0, 0, 0) }
    if ($d -gt 27) { return $GOLD }
    if ($d -gt 25.5) { return $RED2 }
    if ($d -lt 9) { return $GOLD }
    if ($d -lt 7.5) { return $RED }
    return $RED
}

Write-Output 'assets ok'
