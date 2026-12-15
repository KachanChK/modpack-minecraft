# O Reino de Krauden

Modpack de RPG medieval para **Minecraft Java 1.20.1**, **Forge 47.4.28** e **Java 17**. A campanha em português combina progressão de classe, combate e magia com exploração de vilas, ruínas, dungeons e dimensões. Também inclui rotas de cultivo, construção, forja, armazenamento e tecnologia.

- [Mods](#mods)
- [Mods Cliente](#mods-cliente)
- [Mods Servidor](#mods-servidor)
- [Instalação na EnxadaHost](#instalação-na-enxadahost)
- [Simple Voice Chat na EnxadaHost](documentacao/Simple-Voice-Chat-EnxadaHost.md)

## Como instalar

1. Prepare um perfil com Minecraft 1.20.1 e Forge 47.4.28 em Java 17.
2. Na raiz do repositório, baixe os mods externos com PowerShell 7. O script confere o SHA-512 de cada JAR e usa a pasta indicada no [manifesto](documentacao/mods-expansao.json), com `mods/` como padrão. Para baixar manualmente, use as versões e pastas do manifesto.

   ```powershell
   pwsh -NoProfile -File ./baixar-mods-expansao.ps1
   ```

3. Para jogar no servidor, junte os JARs de [`mods/`](mods/) e [`mods-client/`](mods-client/) na pasta `mods/` do perfil. Com os downloads, são 129 JARs. Copie também `config/` e `defaultconfigs/`. Para abrir um mundo local com a mesma seleção de geração, saque e regras do servidor, acrescente os JARs de `mods-server/` ao perfil local.
4. Em um perfil existente, faça backup, retire versões antigas dos mods substituídos e troque `config/ftbquests/quests/` pela pasta do projeto. Em um mundo de teste, abra **Bem-vindo, aventureiro** e invista o primeiro ponto no ramo desejado para conferir a entrega do livro.

### Instalação na EnxadaHost

1. Confira **Minecraft Java 1.20.1, Forge 47.4.28 e Java 17**. Faça backup se já houver dados no host e pare o servidor. No painel, acesse **Configurações → Geral → Abrir SFTP** para conectar com o WinSCP. [Guia de SFTP da EnxadaHost](https://ajuda.enxadahost.com/hc/pt-br/articles/51730813027219-Como-gerenciar-os-arquivos-do-seu-servidor-via-SFTP)
2. Na raiz do servidor, junto de `server.properties`, coloque os arquivos abaixo. Em um servidor já usado, mantenha uma cópia dos JARs e configs antigos antes de substituí-los. Se o pack já estava instalado, confira se a pasta `mods/` do host ficou com uma única versão de cada JAR e sem os JARs da pasta `mods-client/`.

   | Destino no host | Arquivos do projeto |
   | --- | --- |
   | `mods/` | Junte o conteúdo de [`mods/`](mods/) e [`mods-server/`](mods-server/) nessa única pasta do host. São 139 JARs com os downloads do manifesto. |
   | `config/ftbquests/quests/` | Envie a pasta [`quests/`](config/ftbquests/quests/) inteira, com as pastas e os arquivos internos. Em atualização, substitua a pasta de quests após o backup para evitar capítulos obsoletos. |
   | `config/` | Envie as pastas `rpg_series/`, `simplyswords/` e `towns_and_towers/` e o arquivo `lootr-common.toml`. |
   | `defaultconfigs/` | Envie [`block_factorys_bosses-server.toml`](defaultconfigs/block_factorys_bosses-server.toml) e [`isekai-server.toml`](defaultconfigs/isekai-server.toml) como padrões para mundos novos. |
   | Raiz | Envie [`server-icon.png`](server-icon.png) se quiser usar o ícone do pack. |

3. Deixe `config/defaultoptions/`, `config/inventoryprofilesnext/`, `config/spell_engine/client.json5` e `config/block_factorys_bosses-client.toml` no perfil dos jogadores. Os JARs `jornada-estruturas-e-loot` e `jornada-coop` já carregam seus dados no Forge. Os diretórios `datapacks/`, `fontes/`, `documentacao/`, `homologacao/` e `logs/` do projeto ficam fora do envio.
4. Para gerar um mundo novo, use um nome de pasta ainda livre em `level-name` no `server.properties`. Para importar um mundo, envie uma cópia da pasta que contém `level.dat` e use o nome dela em `level-name`. Em um mundo existente, aplique a regra de esquiva do Bosses’Rise em `<mundo>/serverconfig/block_factorys_bosses-server.toml` se quiser os mesmos padrões dos mundos novos. Se o mundo importado usava uma cópia manual do datapack Jornada Estruturas e Loot, desative-a ao usar o JAR. O Isekai gera `isekai-server.toml` em `<mundo>/serverconfig/` com a introdução ativada por padrão.
5. Ligue o servidor, procure `Done` e confira o carregamento de **39 capítulos e 729 quests** no console. Teste a entrada com o perfil multiplayer e abra o livro de missões. Para um grupo fechado, ative a whitelist e adicione os nicks antes de compartilhar o endereço de jogo. [Guia de whitelist da EnxadaHost](https://ajuda.enxadahost.com/hc/pt-br/articles/51730845618835-Como-usar-a-whitelist)
6. Reserve uma porta UDP extra para o chat de voz e faça a configuração do microfone em cada perfil. [Tutorial do Simple Voice Chat](documentacao/Simple-Voice-Chat-EnxadaHost.md)

### Atualizar a Roleta do Serafim

O Isekai 2.7.0 carrega a tabela de prêmios da configuração do mundo. Aplique esta atualização pelo SFTP com o servidor parado.

1. Na raiz do servidor, abra `server.properties` e veja o nome do mundo em `level-name`.
2. Faça backup de `<mundo>/serverconfig/isekai-server.toml`. Abra esse arquivo e troque apenas as chaves `itens` e `secreto` da seção `[roleta]` pelas do [modelo do pack](defaultconfigs/isekai-server.toml). Mantenha o título e os demais ajustes do seu mundo. Se o arquivo do mundo ainda não existir, envie o modelo inteiro para `defaultconfigs/isekai-server.toml` na raiz do servidor. O Forge usa esse modelo quando cria a configuração do mundo.
3. Ligue o servidor, espere `Done` e teste a introdução com um jogador que ainda não a completou. A nova tabela vale para os próximos sorteios.

Cada sorteio entrega um item. As chances totais são 60% comum, 28% raro, 9% épico, 2,9% lendário e 0,1% secreto. Dentro de cada faixa, os itens têm a mesma chance. Os nomes temáticos estão nos comentários do modelo. No jogo, os itens aparecem com os nomes localizados dos respectivos mods.

### Atalhos padrão

Instalações novas recebem os atalhos da Jornada pelo arquivo [`config/defaultoptions/keybindings.txt`](config/defaultoptions/keybindings.txt). Ao distribuir o pacote de cliente, inclua o Default Options e esse arquivo. O Default Options preserva os atalhos já gravados no `options.txt` do jogador.

O [arquivo do Inventory Profiles Next](config/inventoryprofilesnext/inventoryprofiles.json) deixa a ordenação por tecla desativada. Em atualizações de um perfil existente, preserve a cópia do jogador se ele já personalizou esse mod.

Para atualizar os padrões da Jornada, ajuste os controles em um perfil de teste e use `/defaultoptions saveKeys` em um mundo local. Copie o arquivo gerado para `config/defaultoptions/` no projeto. [Documentação do comando](https://mods.twelveiterations.com/minecraft/default-options/commands#defaultoptions-savekeys)

## Mods

Instale os JARs de `mods/` no cliente e no servidor, sempre com as mesmas versões.

| Componente | Papel no modpack |
| --- | --- |
| FTB Quests, FTB Library e FTB Teams | Livro de missões em português e progresso de campanha compartilhado em equipe. A escolha de ramos de classe é individual. |
| Jornada `1.2.1`, Pufferfish's Skills e RPG Series Skill Tree | Árvore com 20 ramos de classe, livros iniciais e tarefas e recompensas ligadas à progressão. O primeiro ponto no ramo entrega o livro da classe. A campanha permite escolher até dois ramos e ganhar até três pontos extras por personagem. |
| Origins, seletor adaptado `0.14.2` e Druids corrigido | O seletor do Origins oferece 19 opções iniciais. O Druida fica disponível como ramo da árvore da Jornada. A aba **Armas druídicas** só é liberada para o jogador após desbloquear o primeiro nó desse ramo. |
| Spell Engine, RPG Series, Better Combat e Simply Swords | Feitiços, equipamentos de classe e combate. Curios oferece slots para os livros e acessórios. |
| Dungeons and Taverns, Towns and Towers, Structory e Lootr | Estruturas de exploração e inventários de baú por jogador. Cataclysm, Twilight Forest, Alex’s Caves e Dungeon Now Loading ampliam as rotas de exploração e combate. |
| Farmer’s Delight, Tinkers’ Construct e Applied Energistics 2 | Cultivo e culinária, forja e armazenamento, com rotas próprias no livro de missões. |

| Mod | Versão Forge 1.20.1 | Papel no modpack |
| --- | --- | --- |
| Iron Chests | 14.4.4 | Baús com capacidades maiores e melhorias aplicáveis aos baús existentes. |
| Iron Furnaces | 4.1.8 | Fornalhas de metal com diferentes níveis de velocidade para a oficina. |
| Immersive Melodies | 0.8.6 | Instrumentos tocáveis para apresentações na taverna e encontros do grupo. |
| Better End | 20.0.19 | Novos biomas, terreno, plantas e criaturas no End. Usa o BCLib 20.0.22, já incluído no pack. |
| Ping Wheel | 1.12.1 (beta) | Marca locais e alvos durante expedições. |
| Exposure | 1.9.24 | Fotografia em filme, álbuns e molduras. |
| Exposure: Polaroid | 1.1.4 | Câmera instantânea. Requer Exposure 1.9.14 ou posterior. |
| Hardcore Revival | 20.1.19 | Permite socorrer um aliado caído. Requer Balm 7.3.32 ou posterior. O pack já inclui Balm 7.3.44. |
| Joy of Painting | 2.0.0 | Telas pintadas pelos jogadores para decorar a base. |
| Sound Physics Remastered | 1.5.1 (alpha) | Eco e abafamento no cliente e ajuste de atenuação pela distância no servidor. O pack inclui Cloth Config. |
| Simple Voice Chat | 2.6.22 | Voz por proximidade e grupos. Instale o mesmo JAR no cliente e no servidor. [Configuração na EnxadaHost](documentacao/Simple-Voice-Chat-EnxadaHost.md) |
| Bosses'Rise | 2.1.2 | Chefes de estilo Souls em arenas próprias. Usa GeckoLib, já incluído no pack. |
| Artifacts | 9.5.20 | Acessórios encontrados durante a exploração. Usa Architectury API, Curios API e Cloth Config, já incluídos no pack. |
| Reliquified Artifacts | 0.5 | Integra acessórios do Artifacts ao sistema de progressão do Relics, já incluído no pack. |
| Dawn of Time | 1.5.54 | Blocos de arquitetura e decoração. Fusion oferece texturas conectadas no cliente. |
| Emotecraft | 2.2.7 beta, build 50 | Gestos sincronizados em multiplayer. Usa o playerAnimator já incluído. |
| Xaero’s Minimap | 26.6.0 | Minimapa e waypoints. No servidor, identifica mundos e permite aplicar regras ao minimapa. |
| Xaero’s World Map | 1.47.0 | Mapa em tela cheia com seleção por identificador de mundo enviado pelo servidor. |
| CreativeCore | 2.12.42 | Biblioteca de configuração e rede usada pelo AmbientSounds no cliente. |
| JEI | 15.56.0.205 | Consulta de itens, receitas e usos. |
| Jade | 11.13.3 | Informações sobre blocos e entidades, com dados adicionais enviados pelo servidor. |
| FerriteCore | 6.0.1 | Reduz o uso de memória. |
| ModernFix | 5.28.9 | Otimiza o carregamento e o uso de memória. |

As duas versões do Xaero já incluem XaeroLib 1.7.3.

O estado caído do Hardcore Revival pode contar como jogador vivo para o escalonamento das raids do Jornada. Veja os testes de jogabilidade pendentes e as outras propostas no [relatório de pesquisa](documentacao/Pesquisa-de-mods-Jornada.md).

Na homologação, o servidor Forge abriu e salvou uma cópia do mundo e carregou os 39 capítulos e as 729 quests. O cliente separado com 128 JARs inicializou texturas e áudio, incluindo os efeitos do Sound Physics Remastered. Fotos compartilhadas, pings e resgates durante raids ainda precisam de uma sessão com jogadores.

## Mods Cliente

Instale os 12 JARs de `mods-client/` no perfil dos jogadores.

| Mod | Versão Forge 1.20.1 | Papel no modpack |
| --- | --- | --- |
| Embeddium | 0.3.31 | Otimiza a renderização. |
| Entity Culling | 1.12.3 | Reduz a renderização de entidades ocultas. [Build Forge](https://modrinth.com/mod/entityculling/version/cpYS7AdN) |
| ImmediatelyFast | 1.5.6 | Otimiza a renderização da interface, do texto, das partículas e das entidades. [Build Forge](https://modrinth.com/mod/immediatelyfast/version/6XSg01MA) |
| Chloride | 2.0.3 | Acrescenta zoom, contador de FPS e opções gráficas ao Embeddium. [Build Forge](https://www.curseforge.com/minecraft/mc-mods/chloride/files/10289803) |
| Dynamic FPS | 3.11.4 | Reduz o uso de recursos com o jogo em segundo plano ou ocioso. [Build Forge](https://modrinth.com/mod/dynamic-fps/version/EjdIWWqG) |
| Inventory Profiles Next | 1.10.20 | Organiza o inventário. Requer libIPN. |
| libIPN | 4.0.2 | Biblioteca do Inventory Profiles Next. |
| Default Options | 18.0.5 | Aplica os atalhos padrão da Jornada no cliente. Requer Balm. [Build Forge](https://modrinth.com/mod/default-options/version/AVz3mvZZ) |
| Simply Tooltips | 0.1.5 | Personaliza as dicas de itens. |
| AmbientSounds | 6.3.12 | Sons ambientes. Requer CreativeCore. |
| Falling Leaves | 2.1.2 | Partículas de folhas caindo das árvores. |
| Fusion | 1.3.17 | Texturas conectadas para os blocos do Dawn of Time. |

## Mods Servidor

Os 22 JARs de `mods-server/` incluem o seletor de classes adaptado `0.14.2`, datapacks empacotados de estruturas e loot, Tree Harvester com Collective, Chunky e Clumps. O servidor carrega todos eles junto dos mods gerais.

- **Chunky 1.3.146** pré-gera terreno. Com o servidor ligado e antes de liberar a entrada, selecione a dimensão e a área, execute `chunky start` e acompanhe com `chunky progress`. Comece pela região inicial do Overworld com os mods e datapacks da campanha carregados. [Build Forge](https://www.curseforge.com/minecraft/mc-mods/chunky-pregenerator-forge/files/5320028) · [Comandos](https://github.com/pop4959/Chunky/wiki/Commands)
- **Clumps 12.0.0.4** agrupa orbes de experiência automaticamente no servidor. [Build Forge](https://modrinth.com/mod/clumps/version/nAHGB5ls)

## Quests personalizadas

A campanha reúne 729 missões em 39 capítulos, incluindo os 20 ramos de classe, as trilhas opcionais e as expedições ampliadas no Nether e no End. O livro mostra os objetivos e prêmios de missões bloqueadas. O progresso e o resgate de classe dependem dos nós desbloqueados pelo personagem. [Arquivos das quests](config/ftbquests/quests/) · [Lista das 114 missões novas](documentacao/Novas-missoes-Jornada-Coop.csv)

Com dois livros equipados, **N** troca o ramo ativo. O clique esquerdo usa o poder próprio exposto pela arma ao Spell Engine. Os números acionam as magias do livro selecionado. Em perfis com configuração própria, mantenha `spellHotbarUseKey` em `false` em `config/spell_engine/client.json5` para jogar sem a tecla modificadora.

A tecla **R** aciona a esquiva do Combat Roll. A esquiva e o contador do Bosses'Rise vêm desativados nos mundos novos. Para aplicar a mesma regra a um mundo existente, ajuste `"Can players use the Roll ability" = false` em `serverconfig/block_factorys_bosses-server.toml` dentro da pasta desse mundo.

## Estruturas e loot

O mod `jornada-estruturas-e-loot-1.0.0.jar` carrega automaticamente as tabelas e os modificadores de loot quando instalado no Forge. Seu fonte fica em [`datapacks/jornada_estruturas_e_loot/`](datapacks/jornada_estruturas_e_loot/). Se um mundo de teste já usa uma cópia manual do datapack, desabilite essa cópia ao migrar para o JAR.

- O Towns and Towers usa espaçamento e separação de 48/24 para vilas, 56/28 para postos e 36/18 para o grupo de naufrágios e da estrutura desértica. Os ajustes de geração entram em vigor nos chunks novos.
- As recompensas variam por tipo de baú. Sepulturas e despensas favorecem suprimentos, as armarias oferecem equipamento de combate e os baús principais de Labyrinth e Frosted Prison garantem equipamento ou acessório adicional. O Simply Swords controla as chances de arma única nos baús elegíveis.
- As configs do RPG Series, Simply Swords, Lootr e Towns and Towers complementam o JAR. O Lootr mantém inventários separados por jogador e a renovação automática fica desativada.
- `jornada-coop-1.0.0.jar` acrescenta sorteios de saque às estruturas, registra descobertas para o livro e ajusta chefes para grupos de até sete. As seis dependências de exploração acrescentam estruturas na superfície, no subterrâneo, no Nether e no End.

O reequilíbrio acrescenta três sorteios independentes aos baús elegíveis, além do saque original, dos suprimentos e dos demais modificadores.

| Tipo de baú | Equipamento RPG | Prêmio forte | Lendário |
| --- | ---: | ---: | ---: |
| Exploração geral e recipientes fixos de estruturas novas | 50% | 6% | 1% |
| Vila | 62% | 8% | 1% |
| Ofício de vila | 78% | 12% | 1,5% |
| Posto ou acampamento | 72% | 13% | 2,5% |
| Labirinto, despensas e outros baús auxiliares | 55% | 8,5% | 1,5% |
| Labirinto, flechas e arcos | 73% | 13% | 2,5% |
| Labirinto, tabela de recompensa | 85% | 22% | 6% |
| Masmorra | 70% | 11% | 2,5% |
| Tesouro e cofres de estruturas avançadas | 80% | 14% | 4% |

Vilas favorecem equipamentos iniciais. Postos e masmorras oferecem armas, armaduras, joias e relíquias intermediárias dos vários mods de classe. O sorteio forte inclui livros com combinações de encantamentos e armas avançadas. O lendário traz armas únicas, acessórios raros e melhorias de classe. Em mundos existentes, os inventários já gerados pelo Lootr guardam o próprio conteúdo. Recipientes que ainda vão sortear o saque usam as tabelas atuais.

Após editar o fonte do mod, recrie o JAR na raiz do projeto com o JDK 17.

```powershell
jar --create --file mods/jornada-estruturas-e-loot-1.0.0.jar -C datapacks/jornada_estruturas_e_loot .
```

O código e os recursos novos dos dois JARs da expansão ficam em [`fontes/`](fontes/). Consulte o relatório para ver as opções de textura, o que foi exercitado no Forge e o que ainda precisa de uma sessão com cinco a sete jogadores. [Relatório da expansão cooperativa](documentacao/Jornada-Coop-Relatorio.md)

Os antigos inventários de mods e mapas da campanha em `documentacao/` são referências históricas. O [relatório da revisão de prêmios](documentacao/Revisao-da-Jornada-Teste.md) e a [planilha de prêmios revisados](documentacao/Missoes-e-recompensas-Teste.csv) descrevem a etapa imediatamente anterior à expansão.
