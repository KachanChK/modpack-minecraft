# Jornada Medieval

Modpack de RPG medieval para **Minecraft Java 1.20.1**, **Forge 47.4.28** e **Java 17**. A campanha em português combina progressão de classe, combate e magia com exploração de vilas, ruínas, dungeons e dimensões. Também inclui rotas de cultivo, construção, forja, armazenamento e tecnologia.

## Como instalar

1. Prepare um perfil com Minecraft 1.20.1 e Forge 47.4.28 em Java 17.
2. Baixe os seis mods externos da expansão. Na raiz do repositório, execute o comando abaixo com PowerShell 7. Também é possível baixar as versões manualmente pelas páginas no [manifesto](documentacao/mods-expansao.json). O script usa as fontes oficiais do Modrinth e confere o SHA-512 de cada JAR.

   ```powershell
   pwsh -NoProfile -File ./baixar-mods-expansao.ps1
   ```

3. Com o jogo fechado, copie `mods/` e `config/` para o perfil. Se estiver atualizando, faça backup da campanha, substitua `config/ftbquests/quests/` pela pasta do projeto e retire `mods/jornada-teste-1.2.0.jar` antes de iniciar. O perfil completo de cliente tem 118 JARs.
4. Abra um mundo de teste e procure **Bem-vindo, aventureiro**. Os capítulos de classe já mostram as tarefas e recompensas. Invista o primeiro ponto no ramo desejado para receber o livro e começar as missões da classe.

No servidor dedicado, use a mesma versão dos mods de conteúdo dos jogadores. Deixe Embeddium, Inventory Profiles Next, libIPN e Simply Tooltips no cliente. JEI é opcional no servidor. Coloque `server-icon.png` na raiz do servidor, junto de `server.properties`.

## Mods e progressão

| Componente | Papel no modpack |
| --- | --- |
| FTB Quests, FTB Library e FTB Teams | Livro de missões em português e progresso de campanha compartilhado em equipe. A escolha de ramos de classe é individual. |
| Jornada `1.2.1`, Pufferfish's Skills e RPG Series Skill Tree | Árvore com 20 ramos de classe, livros iniciais e tarefas e recompensas ligadas à progressão. O primeiro ponto no ramo entrega o livro da classe. A campanha permite escolher até dois ramos e ganhar até três pontos extras por personagem. |
| Origins, seletor adaptado `0.14.2` e Druids corrigido | O seletor do Origins oferece 19 opções iniciais. O Druida fica disponível como ramo da árvore da Jornada. A aba **Armas druídicas** só é liberada para o jogador após desbloquear o primeiro nó desse ramo. |
| Spell Engine, RPG Series, Better Combat e Simply Swords | Feitiços, equipamentos de classe e combate. Curios oferece slots para os livros e acessórios. |
| Dungeons and Taverns, Towns and Towers, Structory e Lootr | Estruturas de exploração e inventários de baú por jogador. Cataclysm, Twilight Forest, Alex’s Caves e Dungeon Now Loading ampliam as rotas de exploração e combate. |
| Farmer’s Delight, Tinkers’ Construct e Applied Energistics 2 | Cultivo e culinária, forja e armazenamento, com rotas próprias no livro de missões. |

## Quests personalizadas

A campanha reúne 729 missões em 39 capítulos, incluindo os 20 ramos de classe, as trilhas opcionais e as expedições ampliadas no Nether e no End. O livro mostra os objetivos e prêmios de missões bloqueadas. O progresso e o resgate de classe dependem dos nós desbloqueados pelo personagem. [Arquivos das quests](config/ftbquests/quests/) · [Lista das 114 missões novas](documentacao/Novas-missoes-Jornada-Coop.csv)

Com dois livros equipados, **N** troca o ramo ativo. O clique esquerdo usa o poder próprio exposto pela arma ao Spell Engine. Os números acionam as magias do livro selecionado. Em perfis com configuração própria, mantenha `spellHotbarUseKey` em `false` em `config/spell_engine/client.json5` para jogar sem a tecla modificadora.

## Estruturas e loot

O mod `jornada-estruturas-e-loot-1.0.0.jar` carrega automaticamente as tabelas e os modificadores de loot quando instalado no Forge. Seu fonte fica em [`datapacks/jornada_estruturas_e_loot/`](datapacks/jornada_estruturas_e_loot/). Se um mundo de teste já usa uma cópia manual do datapack, desabilite essa cópia ao migrar para o JAR.

- O Towns and Towers usa espaçamento e separação de 48/24 para vilas, 56/28 para postos e 36/18 para o grupo de naufrágios e da estrutura desértica. Os ajustes de geração entram em vigor nos chunks novos.
- As recompensas variam por tipo de baú. Sepulturas e despensas favorecem suprimentos, as armarias oferecem equipamento de combate e os baús principais de Labyrinth e Frosted Prison garantem equipamento ou acessório adicional. O Simply Swords controla as chances de arma única nos baús elegíveis.
- As configs do RPG Series, Simply Swords, Lootr e Towns and Towers complementam o JAR. O Lootr mantém inventários separados por jogador e a renovação automática fica desativada.
- `jornada-coop-1.0.0.jar` acrescenta sorteios de saque às estruturas, registra descobertas para o livro e ajusta chefes para grupos de até sete. As seis dependências de exploração acrescentam estruturas na superfície, no subterrâneo, no Nether e no End.

Após editar o fonte do mod, recrie o JAR na raiz do projeto com o JDK 17.

```powershell
jar --create --file mods/jornada-estruturas-e-loot-1.0.0.jar -C datapacks/jornada_estruturas_e_loot .
```

O código e os recursos novos dos dois JARs da expansão ficam em [`fontes/`](fontes/). Consulte o relatório para ver as opções de textura, o que foi exercitado no Forge e o que ainda precisa de uma sessão com cinco a sete jogadores. [Relatório da expansão cooperativa](documentacao/Jornada-Coop-Relatorio.md)

Os antigos inventários de mods e mapas da campanha em `documentacao/` são referências históricas. O [relatório da revisão de prêmios](documentacao/Revisao-da-Jornada-Teste.md) e a [planilha de prêmios revisados](documentacao/Missoes-e-recompensas-Teste.csv) descrevem a etapa imediatamente anterior à expansão.
