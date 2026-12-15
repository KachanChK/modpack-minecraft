# Jornada Medieval

Modpack de RPG medieval para **Minecraft Java 1.20.1**, **Forge 47.4.28** e **Java 17**. A campanha em português combina progressão de classe, combate e magia com exploração de vilas, ruínas, dungeons e dimensões. Também inclui rotas de cultivo, construção, forja, armazenamento e tecnologia.

## Como instalar

1. Prepare um perfil com Minecraft 1.20.1 e Forge 47.4.28 em Java 17.
2. Copie `mods/` e `config/` para o perfil. Se a instância já tiver uma campanha FTB Quests, faça backup e substitua a pasta `config/ftbquests/quests/` pela versão do projeto. Mesclar campanhas pode deixar capítulos antigos e dependências duplicadas.
3. Abra um mundo de teste e procure **Bem-vindo, aventureiro** no livro de missões. Na árvore de habilidades, invista o primeiro ponto no ramo desejado e confira se o capítulo da classe abriu.

No servidor dedicado, use a mesma versão dos mods de conteúdo dos jogadores. Deixe Embeddium, Inventory Profiles Next, libIPN e Simply Tooltips no cliente. JEI é opcional no servidor. Coloque `server-icon.png` na raiz do servidor, junto de `server.properties`.

## Mods e progressão

| Componente | Papel no modpack |
| --- | --- |
| FTB Quests, FTB Library e FTB Teams | Livro de missões em português e progresso de campanha compartilhado em equipe. A escolha de ramos de classe é individual. |
| Jornada `1.2.0`, Pufferfish's Skills e RPG Series Skill Tree | Árvore com 20 ramos de classe, livros iniciais, desbloqueio dos capítulos de classe e tarefas e recompensas ligadas à progressão. O primeiro ponto no ramo entrega o livro da classe. A campanha permite escolher até dois ramos. |
| Origins, seletor adaptado `0.14.2` e Druids corrigido | O seletor do Origins oferece 19 opções iniciais. O Druida fica disponível como ramo da árvore da Jornada. A aba **Armas druídicas** só é liberada para o jogador após desbloquear o primeiro nó desse ramo. |
| Spell Engine, RPG Series, Better Combat e Simply Swords | Feitiços, equipamentos de classe e combate. Curios oferece slots para os livros e acessórios. |
| Dungeons and Taverns, Towns and Towers, Structory e Lootr | Estruturas de exploração e inventários de baú por jogador. Cataclysm, Twilight Forest, Alex’s Caves e Dungeon Now Loading ampliam as rotas de exploração e combate. |
| Farmer’s Delight, Tinkers’ Construct e Applied Energistics 2 | Cultivo e culinária, forja e armazenamento, com rotas próprias no livro de missões. |

## Quests personalizadas

A campanha fica em [`config/ftbquests/quests/`](config/ftbquests/quests/) e tem 39 capítulos, 20 dedicados aos ramos de classe. Os capítulos de classe acompanham o primeiro investimento na árvore e conduzem o jogador por armas, armaduras, acessórios e prática. O mod `jornada-teste-1.2.0.jar` fornece os tipos `jornada:classe` e `jornada:ponto_de_classe`, além dos avanços da Jornada referenciados por algumas missões. O AutoQuest foi retirado do pacote. O FTB Quests carrega os capítulos personalizados incluídos no projeto.

## Estruturas e loot

O mod `jornada-estruturas-e-loot-1.0.0.jar` carrega automaticamente as tabelas e os modificadores de loot quando instalado no Forge. Seu fonte fica em [`datapacks/jornada_estruturas_e_loot/`](datapacks/jornada_estruturas_e_loot/). Se um mundo de teste já usa uma cópia manual do datapack, desabilite essa cópia ao migrar para o JAR.

- O Towns and Towers usa espaçamento e separação de 48/24 para vilas, 56/28 para postos e 36/18 para o grupo de naufrágios e da estrutura desértica. Os ajustes de geração entram em vigor nos chunks novos.
- As recompensas variam por tipo de baú. Sepulturas e despensas favorecem suprimentos, as armarias oferecem equipamento de combate e os baús principais de Labyrinth e Frosted Prison garantem equipamento ou acessório adicional. O Simply Swords controla as chances de arma única nos baús elegíveis.
- As configs do RPG Series, Simply Swords, Lootr e Towns and Towers complementam o JAR. O Lootr mantém inventários separados por jogador e a renovação automática fica desativada.

Após editar o fonte do mod, recrie o JAR na raiz do projeto com o JDK 17.

```powershell
jar --create --file mods/jornada-estruturas-e-loot-1.0.0.jar -C datapacks/jornada_estruturas_e_loot .
```

Os testes multiplayer de loot ainda estão pendentes. O [inventário de fontes](documentacao/MODS_E_FONTES.json), a lista em texto e os mapas da campanha em `documentacao/` descrevem versões anteriores do pacote e servem de referência histórica.
