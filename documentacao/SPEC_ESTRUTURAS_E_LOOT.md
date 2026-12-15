# Geração de estruturas e loot de exploração

**Alvo:** servidor do pack medieval em Minecraft 1.20.1, Forge 47.4.28 e Java 17.  
**Estado:** proposta para implementação e teste em uma cópia do servidor.

## Objetivo

Uma expedição curta deve render algo que vale levar de volta. Um baú comum pode render munição, materiais para uma melhoria ou equipamento que ajude naquele trecho da campanha. O baú principal de uma dungeon sempre entrega uma recompensa útil para a etapa. Armas únicas e relíquias de alto impacto continuam sendo achados raros, associados ao risco da expedição.

A primeira versão usa o tipo de estrutura e a função do baú para definir a recompensa. Distância do spawn e idade do mundo ficam fora deste lançamento. Os sistemas de biomas e as quests em desenvolvimento ficam fora do escopo de implementação.

## Geração com Towns and Towers 1.12

Editar `config/towns_and_towers/structure_rarity_new.json5` na instância de teste. Os valores foram escolhidos como ponto de partida para reduzir repetição sem alongar a viagem entre vilas.

| Chave | Atual: `spacing / separation` | Proposto: `spacing / separation` | Efeito esperado |
| --- | ---: | ---: | --- |
| `towns` | 48 / 24 | **48 / 24** | Preserva a distribuição das vilas como pontos de abastecimento. |
| `towers` | 48 / 24 | **56 / 28** | Espalha um pouco os postos de saqueadores. Manter `frequency = 0.2`. |
| `other` | 32 / 16 | **36 / 18** | Espalha levemente os naufrágios e a estrutura desértica desse grupo. |

Os valores são em chunks e ajustam a colocação dentro de cada conjunto. Bioma e condições de geração ainda influenciam a distribuição real. Preservar os valores de `salt` e manter as variantes ativas em `structure_enable_or_disable_new.json5`. Preservar o patch de Waystones do pack. Comparar mundos novos com as mesmas seeds antes de aplicar. Estruturas existentes permanecem onde foram geradas. Em um mundo em andamento, o novo espaçamento vale nos chunks novos e a transição pode produzir distâncias diferentes daquelas observadas num mundo novo. [Towns and Towers](https://www.curseforge.com/minecraft/mc-mods/towns-and-towers)

## Frequência das recompensas

Uma **recompensa útil** é um consumível relevante para a exploração, uma quantidade aproveitável de componentes, um pergaminho ou equipamento da faixa prevista. Pão, trigo, teia e lingotes comuns podem aparecer como suprimento, porém um baú que contém apenas itens desse tipo fica fora da meta de recompensa útil. Um **raro de alto impacto** é uma arma única, uma relíquia forte ou um item equivalente que muda a build.

| Baú | Recompensa útil por abertura | Raro de alto impacto | Exemplos |
| --- | ---: | ---: | --- |
| Suprimentos e sepulturas | **25–35%** | **0%** | Flechas especiais, consumíveis ou um componente temático. |
| Exploração comum | **70–80%** | **0%** | Dungeons vanilla, salas de ruínas e armarias de postos. Equipamento inicial, componentes Witcher de baixo nível, joias simples ou pergaminhos de nível baixo. |
| Tesouro principal de dungeon | **100%** | **1–2%** nas tabelas intermediárias elegíveis | Uma recompensa de equipamento, joia, pergaminho ou material de melhoria. O raro é um bônus e não ocupa a rolagem útil. |
| Tesouro principal de fim de jogo | **100%** | **3–5%** | Uma recompensa avançada e uma chance de arma única ou relíquia forte em baús selecionados. |

As porcentagens são metas **por inventário de jogador**, após combinar a tabela original, as injeções e os complementos. Em multiplayer, dois jogadores podem obter duas recompensas do mesmo baú Lootr. Limitar cada baú principal a uma rolagem útil garantida e, quando elegível, uma oportunidade adicional de raro sob controle do balanceamento. Para dias ruins de sorte, conservar o sistema de garantia do Simply Swords nas tabelas elegíveis e medir seu efeito à parte. Validar as chances da tabela com sorte do jogador em zero e verificar amostras à parte com efeitos de sorte.

Dar identidade aos locais pelo conteúdo. Armarias favorecem munição e armas. Criptas favorecem componentes, acessórios e consumíveis. Bibliotecas e salas mágicas favorecem pergaminhos e materiais de magia. Nas tabelas de RPG, preservar o peso por classe e usar grupos de itens que atendam tanto a classes marciais quanto a conjuradores. Manter olhos do End Remastered, mapas e tabletes do Alex’s Caves, chaves e recompensas exclusivas de chefes nos locais de origem.

## Configurações de loot

Usar como ponto de partida os arquivos gerados pela instância Forge. A pasta `config` entregue no projeto contém apenas os arquivos de quests. Aplicar os ajustes abaixo em IDs explícitos, com um único responsável pela recompensa útil garantida em cada tabela. Registrar o resultado de cada item no teste antes de promover a configuração.

| Tabela verificada nos JARs ou no save | Ação proposta |
| --- | --- |
| `minecraft:chests/simple_dungeon` | Prioridade 1. Em `config/rpg_series/loot_equipment_v2.json`, subir `rolls` de **0.5 para 0.7** como piloto, com `bonus_rolls = 0.0` para esse pool. Usar armas e acessórios de nível inicial. Em `loot_scrolls_v2.json`, começar com **0.15** rolagem bônus de pergaminho de nível 1–2, com `bonus_rolls = 0.0`. Calibrar pelo resultado combinado de 70–80% de baús úteis. |
| `nova_structures:chests/undead_crypts_grave` | Prioridade 2. Em `loot_equipment_v2.json`, começar com **0.25** rolagem de item útil e `bonus_rolls = 0.0`. Usar componentes ou acessórios iniciais. Manter armas únicas e relíquias fortes fora dessa tabela de sepultura. |
| `nova_structures:chests/ruin_loot_master` | Prioridade 3. Essa tabela chama tabelas filhas. Colocar a recompensa útil na tabela principal quando o mesmo ID representar o tesouro da estrutura. Verificar a posição física antes de promovê-lo a tesouro principal e evitar repetir a recompensa nas filhas `dungeon_1` a `dungeon_7`. |
| `kaisyn:outpost/common/armory` e `kaisyn:outpost/common/food` | Tratar a armaria como exploração comum. Tratar a despensa como suprimentos. Se a integração der loots parecidos aos dois, corrigir o mapeamento dessas tabelas. |
| `dungeonnowloading:chests/labyrinth/reward` e `cataclysm:chests/frosted_prison_treasure` | Conferir o valor das recompensas nativas. Usar o Labyrinth como tesouro principal de dungeon e o Frosted Prison como candidato a fim de jogo, após validar a etapa da campanha. Completar o pool temático até atingir a meta. |

Os valores fracionários acima são parâmetros iniciais de configuração. `bonus_rolls = 0.0` elimina o bônus de sorte apenas nos pools que ajustarmos. Os valores de pergaminho são rolagens separadas, e suas chances podem se sobrepor às de equipamento. Se os injetores não permitirem expressar a regra desejada, usar um datapack direcionado à tabela de origem. Para uma chance rara configurada no datapack, usar uma rolagem independente com o item e uma entrada vazia ponderada. Por exemplo, pesos **2 e 98** dão 2% nessa rolagem, antes de outras fontes. Em tabelas atendidas por Simply Swords, Relics ou Rings of Ascension, medir as chances já existentes e escolher a fonte para cada raro antes de adicionar um pool. Preservar as tabelas e condições que liberam itens de progressão. [Loot tables no Forge 1.20.x](https://docs.minecraftforge.net/en/1.20.x/resources/server/loottables/)

Manter a renovação automática desativada no Lootr. Testar em inventários que a conta ainda não abriu, inclusive num baú já gerado no mapa que ainda mantenha uma tabela. Comparar com um inventário que já foi salvo. Registrar o comportamento de cada caso, pois o momento em que o loot foi gerado determina se a mudança pode ser vista. [Lootr](https://www.curseforge.com/minecraft/mc-mods/lootr)

## Instalação das integrações

Fixar os arquivos selecionados no manifesto do servidor após a homologação. O suporte a Forge 1.20.1 das publicações foi verificado. O funcionamento com os 98 JARs do pack, o Lootr instalado e os IDs das versões locais precisa passar pelo teste.

| Ordem | Arquivo para homologar | Cobertura e condição de entrada |
| --- | --- | --- |
| 1 | [Cupboard para Forge 1.20.1](https://www.curseforge.com/minecraft/mc-mods/cupboard/files/all?page=1&pageSize=20&version=1.20.1) e [Loot Integrations 4.9 Forge](https://www.curseforge.com/minecraft/mc-mods/loot-integrations/files/9579491) | Base do servidor. Selecionar o JAR Forge do Cupboard e confirmar que a dependência resolve no log. Medir o efeito da base sozinha antes dos complementos. |
| 2 | [Loot Integrations: Dungeons and Taverns 2.7](https://www.curseforge.com/minecraft/mc-mods/loot-integrations-dungeons-and-taverns/files/8914350) | Homologar com Dungeons and Taverns 3.0.3.f. Conferir uma cripta e uma ruína reais do save, incluindo os IDs na tabela acima. O suporte à versão do Minecraft não garante cobertura de todo ID antigo do mod. |
| 3 | [Loot Integrations: Towns and Towers 1.2](https://www.curseforge.com/minecraft/mc-mods/loot-integrations-towns-and-towers/files/6510247) | Homologar com Towns and Towers 1.12. Validar armaria, despensa, vila e estrutura marítima conforme as tabelas cobertas. |
| 4 | [Loot Integrations: Structory & Towers 1.5](https://www.curseforge.com/minecraft/mc-mods/loot-integrations-structory-towers/files/8920544) | Homologar com Structory 1.3.5 e Structory: Towers 1.0.7. Conferir as tabelas `structory:mood/farmer` e `structory_towers:basic/ocean_pillar_basic`. |
| 5 | [Loot Integrations: L_Ender’s Cataclysm 1.1](https://www.curseforge.com/minecraft/mc-mods/loot-integrations-cataclysm/files/6168640) | Teste isolado com Cataclysm 3.31. Como o complemento alcança baús e chefes, promover após confirmar que os drops exclusivos permanecem e que os raros continuam dentro das metas. Se os drops de chefes fugirem da meta e as regras do complemento não puderem ser restringidas, usar ajustes manuais nos baús do Cataclysm. |

Dungeon Now Loading fica com ajuste por tabela nesta versão. Para os complementos, conferir o mapeamento entre tabela de origem e tabelas incorporadas. Se dois caminhos puxarem a mesma recompensa, restringir a integração à tabela desejada ou remover o extra sobreposto em um datapack de configuração. Assim o loot integrado amplia a variedade dentro do orçamento de cada baú. [Guia de configuração do Loot Integrations](https://gist.github.com/someaddons/871d58d3350296151c3b17395d002dbe)

## Aceite e publicação

1. **Estruturas.** Comparar três seeds em mundos de teste, com configuração atual e proposta. Gerar a mesma área, inicialmente até 2.048 blocos ao redor do spawn, e contar os inícios de estruturas por grupo. Usar áreas maiores se o grupo tiver poucos casos. Esperado: vilas com cobertura semelhante, menos postos e redução leve de estruturas do grupo `other` no agregado. Verificar a geração das estruturas usadas pela campanha e a presença das Waystones do patch.
2. **Loot.** Registrar pelo menos 50 rolagens por faixa comum e 200 por faixa elegível a raro como triagem. Contar separadamente recompensas úteis, itens raros, duplicatas e fontes. Para chances de 1–2%, usar os pesos efetivos e os caminhos de injeção para validar a raridade. A amostra sozinha é pequena para comprovar essa taxa. Repetir com as integrações ligadas uma por uma para localizar a origem de desvios.
3. **Experiência real.** Fazer uma rota com dois jogadores, passando por um posto, uma cripta ou ruína e uma dungeon com baú principal. Cada jogador deve terminar a proposta de rota com pelo menos duas recompensas úteis, contando a do baú principal. Verificar que os baús Lootr preservam inventários independentes e que reabrir um inventário salvo conserva seus itens.
4. **Publicação.** Usar uma cópia do save e do servidor dedicado para confirmar logs limpos de tabelas ausentes, integridade dos drops de progressão e passagem pelos critérios anteriores. Registrar versões e configurações aprovadas, fazer backup do mundo e publicar as mudanças. Se houver regressão, restaurar os JARs e as configs anteriores. Usar o backup do mundo se for necessário desfazer chunks já gerados ou inventários já gravados pela versão alterada.
