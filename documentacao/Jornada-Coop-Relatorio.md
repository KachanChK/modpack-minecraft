# Jornada Medieval · expansão cooperativa

A atualização foi preparada para Minecraft Java **1.20.1**, Forge **47.4.28** e Java **17**. A base abastece as expedições, as expedições rendem recursos para a equipe e os chefes pedem revezamento. A progressão existente continua sendo o caminho de entrada.

## Livro de missões

- **729 missões em 39 capítulos.** São 114 missões novas. As 615 anteriores mantiveram seus objetivos, dependências, IDs e recompensas. Todos os capítulos receberam conteúdo, incluindo as trilhas de AE2, cultivo, forja, cartografia, cozinha, acessórios, cavernas e dragões.
- **60 missões de classe.** Cada um dos 20 ramos ganhou preparação, patrulha e expedição. As tarefas verificam os nós do personagem e usam alvos, insumos e armas adequados à função. Os três pontos extras por personagem continuam reservados aos marcos anteriores.
- **Nether com sete missões novas.** A rota inclui a criação de um ponto de retorno com âncora, a fortaleza, domo, navio, bastião, castelo, santuário e uma vigília após o Wither. Os fragmentos de netherita são compartilhados em marcos com várias etapas.
- **End com sete missões novas.** As ilhas ganharam santuário, pirâmide, navio, castelo e um atlas que pede as rotas aéreas e terrestres. Membranas e foguetes sustentam a exploração. O desafio final inclui enfrentar o Dragão novamente.
- **Quests bloqueadas à vista.** Ajustei as opções dos 39 capítulos para exibir tarefas, itens e prêmios antes do desbloqueio e retirei o bloqueio de abertura das páginas de classe. O resgate ainda depende dos pré-requisitos e, nas classes, dos nós do ramo. Saint’s Dragons continua no grupo Expedições com uma rota paralela.
- **Prêmios compartilhados nos marcos caros.** A segunda formação dos Colossos entrega um lingote de netherita e uma maçã dourada encantada por equipe. A conclusão que pede Colossos, vigília, atlas e um novo Dragão entrega uma Twisted Blade para a equipe. O CSV mostra os totais para cinco e sete integrantes elegíveis.

## Baús e exploração

| Origem do recipiente | Suprimento extra | Raro extra | Prêmio superior extra |
|---|---:|---:|---:|
| Baús de estrutura comuns | 42% | 5,5% | — |
| Tesouros, cofres e salas principais reconhecidos | 58% | 14% | 2,8% |
| Baús fixos ou vazios de estruturas novas geradas por template | 42% | 5,5% | — |

Os sorteios são independentes dos espólios originais. O servidor registrou a integração de **469 tabelas**, inclusive tabelas próprias de Structory, Structory Towers, Towns and Towers e Medieval Buildings. Os conjuntos misturam itens de **46 namespaces**. Mods puramente técnicos ou de estrutura podem ter baús contemplados sem acrescentar itens próprios. Chaves de etapas e troféus de chefes ficam nas fontes adequadas. A sala principal das novas fortalezas recebe o sorteio original, de **30%**, do Olho do Nether de End Remastered.

Estruturas novas preservam itens fixos e acrescentam sorteios nos espaços disponíveis. Recipientes vazios gerados pelo mesmo sistema podem receber uma tabela de reserva. Baús colocados pelo jogador e conteúdo fixo de chunks antigos ficam fora dessa regra. O Lootr continua encarregado do saque individual onde já atua.

## Escala dos chefes

| Jogadores em sobrevivência ou aventura perto do chefe | Vida em relação à base | Dano contra jogadores | Vida testada do Wither | Vida testada da Monstruosidade |
|---:|---:|---:|---:|---:|
| 1 | 1,22× | 1,05× | 366 | 732 |
| 5 | 2,30× | 1,15× | 690 | 1.380 |
| 7 | 2,84× | 1,20× | 852 | 1.704 |

A escala usa jogadores a até 56 blocos e guarda o maior grupo detectado por chefe. Com três ou mais participantes, aos 70% e 35% da vida, o grupo recebe um aviso e tem quatro segundos para sair de um anel de nove blocos. Quem fica recebe lentidão e fraqueza. O dano sobe menos que a vida para manter espaço de reação, cura e revezamento. Os ataques originais continuam ativos. O ajuste inclui o Dragão, o Wither e chefes selecionados de Cataclysm, Twilight Forest, Mowzie’s Mobs, Dungeon Now Loading, Bosses of Mass Destruction e Alex’s Caves.

## Armas, dois livros e interface

A Jornada passou de 1.2.0 para 1.2.1. A arma mantém seus poderes próprios, e somente o livro selecionado fornece as magias do ramo. O clique esquerdo chama o poder próprio que a arma expõe ao Spell Engine, quando disponível. Mineração e golpes comuns continuam disponíveis. Os números acionam as magias equipadas, com o primeiro número liberado para conjuração.

**N** continua como padrão. A indicação é uma tecla cinza ao lado da barra quando os dois livros estão equipados. Ela mostra o atalho configurado. Adaptei quatro atribuições antigas de manoplas ao formato usado pelo Spell Engine. Duas receitas opcionais de Aeternium do Bardo passaram a depender do BetterEnd, pois o registro atual não tinha os itens de saída.

## Mods adicionados e compatibilidade

| Região | Mod | Versão Forge | Integração |
|---|---|---|---|
| Superfície | [Medieval Buildings](https://modrinth.com/mod/medieval-buildings) | 1.1.3 | Fortes, torres, casas e navios ligados ao livro por descobertas. |
| Subterrâneo | [YUNG’s Better Dungeons](https://modrinth.com/mod/yungs-better-dungeons) | 4.0.4 | Masmorras de esqueleto, aranha e zumbi convivem com Dungeon Now Loading. |
| Nether | [YUNG’s Better Nether Fortresses](https://modrinth.com/mod/yungs-better-nether-fortresses) | 2.0.6 | Fortalezas ampliadas com sorteio do Olho do Nether de End Remastered. |
| Nether | [Medieval Buildings Nether Edition](https://modrinth.com/mod/medieval-buildings-nether-edition) | 1.0.2 | Domos, navios, castelos, casas e santuários. Localizei estruturas com BetterNether carregado. |
| End | [Medieval Buildings End Edition](https://modrinth.com/mod/medieval-buildings-end-edition) | 1.0.1 | Cinco estruturas nas ilhas. Depende de Medieval Buildings. |
| Dependência | [YUNG’s API](https://modrinth.com/mod/yungs-api) | 4.0.6 | A API e Dungeon Now Loading alteram o mesmo limite de distribuição de estruturas para 5.000. O Forge avisou sobre o ajuste redundante. |

Avaliei YUNG’s Better End Island e mantive a ilha central existente para preservar a invocação e a reativação do Dragão. As novidades do End ficaram nas ilhas externas. Os seis arquivos selecionados foram conferidos pelo SHA-512 publicado no Modrinth. O repositório oferece o [script de download](../baixar-mods-expansao.ps1) e o [manifesto com as versões oficiais](mods-expansao.json).

Quatro salas do Dungeon Now Loading falharam no comando de colocação de estruturas. Os arquivos nas versões oficiais consultadas tinham os mesmos hashes. Retirei somente essas quatro entradas dos sete conjuntos de salas afetados, preservando os pesos das demais entradas. O servidor carregou os sete conjuntos corrigidos e localizou o Labirinto e o Templo da Dualidade. As quatro salas originais continuam fora da geração enquanto seus arquivos não forem corrigidos na origem. [Dungeon Now Loading 2.2 para Forge](https://modrinth.com/mod/dungeon-now-loading/version/ejP7ljqP)

## Texturas para escolher

As opções abaixo são downloads opcionais nas páginas dos autores. Você pode combinar uma das bases com os complementos dos mods.

| Opção | Estilo e cobertura |
|---|---|
| [Excalibur](https://modrinth.com/resourcepack/excal/version/1.20) | Base 16× medieval clássica com pedras marcadas, detalhes em madeira e interface temática. |
| [Excalibur para Farmer’s Delight](https://modrinth.com/resourcepack/excalibur-farmers-delight-support), [Supplementaries](https://modrinth.com/resourcepack/excalibur-supplementaries-support) e [Amendments](https://modrinth.com/resourcepack/amendments-excal-support) | Complementos para mods instalados. Carregue os complementos acima da base. Supplementaries e Amendments têm alguns arquivos em comum e a ordem define a aparência final. |
| [Pixel Perfection Fidelity](https://modrinth.com/resourcepack/pixel-perfection-fidelity/version/BP-1.0-15-1b) | Base 16× medieval mais suave, com tons frios e visual de vila. |
| [Pixel Perfection para Twilight Forest](https://modrinth.com/resourcepack/s1FsGCG9) | Complemento beta para a floresta. O ZIP contém texturas no namespace do mod. |
| [Cataclysm Reimagined 2D](https://modrinth.com/mod/USZdZfSH) | Complemento para quem prefere ícones de inventário planos em Cataclysm. |

As duas bases, o complemento de Supplementaries, o de Twilight Forest e o de Cataclysm declaram o formato 15 do Minecraft 1.20.1. Os ZIPs de Farmer’s Delight e Amendments constam como compatíveis no catálogo dos autores, mas declaram os formatos 32 e 34 e podem aparecer com aviso no jogo. Mantive esses dois como opções experimentais e preservei os arquivos publicados pelos autores.

## Testes e instalação

- Subi um servidor dedicado isolado e abri uma cópia do mundo no cliente Forge. Ambos carregaram os 39 capítulos e as 729 missões. O cliente entrou no mundo e recebeu os dados do servidor. Conferi a versão instalada por hash e o grafo de pré-requisitos, incluindo os IDs das 615 missões anteriores.
- Na preparação da publicação, detectei que o FTB Quests sorteia novos IDs quando um identificador hexadecimal excede o limite aceito pelo leitor dessa versão. Fixei no pacote os IDs que o FTB Quests já atribuiu no perfil Teste e restaurei 43 ligações de pré-requisito que tinham sido descartadas na leitura. O servidor Forge carregou e regravou as 729 missões com os mesmos 3.303 IDs e 954 ligações de pré-requisito. As planilhas usam os IDs publicados.
- Localizei no servidor um forte medieval na superfície, uma masmorra de esqueletos, castelo e fortaleza no Nether, e castelo e pirâmide no End. A localização confirma a geração com os mods do pack carregados. As estruturas novas aparecem na geração de chunks novos.
- Rodei sorteios reais dos conjuntos comum, raro e superior e conferi as tabelas de seis baús representativos. A lista inclui baús vanilla, estruturas de mod com nomes fora do padrão e a ponte do Olho do Nether.
- Simulei grupos de um, cinco e sete para dois chefes dentro do servidor. Com um personagem de teste e dois livros equipados, conferi os dois estados de seleção. A arma manteve Fireball no canal do clique esquerdo. A lista dos números mudou de Arcane Missile para Flash Heal ao alternar o livro.
- A posição visual do ícone N, o percurso manual pelos menus e uma campanha completa com cinco a sete pessoas ficaram pendentes. A escala de vida e a separação entre poderes foram exercitadas no jogo por testes automatizados.
- Alguns avisos de modelos, animações e integrações gráficas dos mods anteriores permanecem. Eles apareceram durante a inicialização do cliente que entrou no mundo. As duas receitas órfãs do Bardo e as quatro atribuições inválidas de manoplas deixaram de gerar os erros observados inicialmente.
- A atualização foi aplicada ao perfil de teste, que ficou com 118 JARs. Consulte o [README](../README.md) para instalar ou atualizar outro perfil.
