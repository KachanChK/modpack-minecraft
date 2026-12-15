# Instruções do projeto

- Leia [README.md](README.md) para entender a campanha, a instalação e os papéis de cada pasta. O alvo é Minecraft Java 1.20.1, Forge 47.4.28 e Java 17.
- Preserve os IDs das quests e capítulos em `config/ftbquests/quests/`. Eles vinculam o progresso salvo. Ao editar SNBT, preserve também as dependências e as referências a itens, avanços e tipos de tarefa.
- Mantenha somente o seletor de classes adaptado `0.14.2` em `mods/`. O Druida é definido pela árvore da Jornada. Mantenha `jornada-teste-1.2.0.jar` e a versão corrigida de Druids para preservar a progressão de classe e a aba de armas druídicas.
- Edite os dados de estruturas e loot em `datapacks/jornada_estruturas_e_loot/` ou nos arquivos correspondentes de `config/`. Se mudar o fonte do mod, gere novamente o JAR com o JDK 17 e confira se contém os mesmos arquivos do fonte. O comando está no README.
- Valide alterações de mods, loot e quests em um perfil separado do jogo ou em uma cópia do servidor. Use uma cópia do mundo para testar efeitos sobre progresso existente.
