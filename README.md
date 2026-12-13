# ABYSSAL: Hadal Edition — Fase 1+2 (NeoForge 1.21.1)

## Compilar (precisa de internet + JDK 21)
Opção A (local): instale Gradle 8.10+ e rode `gradle build`  → jar em `build/libs/`.
Opção B (sem instalar nada): suba esta pasta num repositório GitHub; o workflow
`.github/workflows/build.yml` compila e deixa o jar em Actions → Artifacts.
Se o plugin `net.neoforged.moddev 2.0.78` ou `neo_version` não existir, use as versões do MDK oficial 1.21.1.

## Testar
1. Mundo novo (as fendas só nascem em chunks novos de oceano profundo).
2. `/place feature abyssal_hadal:hadal_fissure` estando sobre oceano profundo cria uma fenda na hora.
3. Nade para o fundo da fenda: ao passar do Y configurado (-56) você entra em `abyssal_hadal:hadal_trench` sem loading.
4. Direto na dimensão: `/execute in abyssal_hadal:hadal_trench run tp @s ~ 1990 ~`
5. Subir até Y>2000 na Hadal devolve você à fenda do Overworld.

## Estrutura
worldgen · blocks · items · mechanics (depth, transition) · client · create_integration · config
