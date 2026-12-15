# Instruções do projeto

- Leia [README.md](README.md) para entender a campanha, a instalação e os papéis de cada pasta. O alvo é Minecraft Java 1.20.1, Forge 47.4.28 e Java 17.
- Preserve os IDs das quests e capítulos em `config/ftbquests/quests/`. Eles vinculam o progresso salvo. Ao editar SNBT, preserve também as dependências e as referências a itens, avanços e tipos de tarefa.
- Mantenha somente o seletor de classes adaptado `0.14.2` em `mods-server/`. O Druida é definido pela árvore da Jornada. Mantenha um único JAR Jornada Teste, atualmente `jornada-teste-1.2.1.jar`, e a versão corrigida de Druids para preservar o progresso de classe e a aba de armas druídicas.
- Edite os dados de estruturas e loot em `datapacks/jornada_estruturas_e_loot/`, em `fontes/jornada-coop/resources/` ou nos arquivos correspondentes de `config/`, conforme o JAR responsável. Se mudar o fonte de um mod, gere novamente o JAR correspondente com o JDK 17 e confira o conteúdo do pacote.
- Valide alterações de mods, loot e quests em um perfil separado do jogo ou em uma cópia do servidor. Use uma cópia do mundo para testar efeitos sobre progresso existente.
