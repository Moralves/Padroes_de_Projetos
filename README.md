# Padrões de Projeto (GoF) em Java 21

Repositório de estudo e demonstração prática de **6 padrões de projeto clássicos** em **Java 21**, cada um em sua própria pasta independente, com código enxuto, interface gráfica simples em **Java Swing** (sem dependências externas) e guia de estudo em PDF.

## Padrões incluídos

### Criacionais
| Padrão | Exemplo implementado | Pasta | Guia PDF |
| :--- | :--- | :--- | :--- |
| **Singleton** | Fila de impressão única compartilhada entre dois computadores | [singleton](./singleton) | [PDF](./singleton/Guia_Estudo_Singleton.pdf) |
| **Factory Method** | Logística terrestre (`Caminhao`) e marítima (`Navio`) | [factory-method](./factory-method) | [PDF](./factory-method/Guia_Estudo_Factory_Method.pdf) |

### Estruturais
| Padrão | Exemplo implementado | Pasta | Guia PDF |
| :--- | :--- | :--- | :--- |
| **Adapter** | Adaptação de um gateway legado em centavos para `Pagamento` em reais | [adapter](./adapter) | [PDF](./adapter/Guia_Estudo_Adapter.pdf) |
| **Decorator** | Cafeteria (`CafeSimples` embrulhado dinamicamente com adicionais) | [decorator](./decorator) | [PDF](./decorator/Guia_Estudo_Decorator.pdf) |

### Comportamentais
| Padrão | Exemplo implementado | Pasta | Guia PDF |
| :--- | :--- | :--- | :--- |
| **Template Method** | Preparo de `Cafe` e `Cha` com algoritmo fixo (`final`) e *Hook* | [template-method](./template-method) | [PDF](./template-method/Guia_Estudo_Template_Method.pdf) |
| **Iterator** | Percorrendo `ArrayList` e vetor `String[]` com a mesma interface `Iterador` | [iterator](./iterator) | [PDF](./iterator/Guia_Estudo_Iterator.pdf) |

## Estrutura do repositório

Cada pasta funciona de maneira independente:

```text
padroes-de-projeto/
├── singleton/          # src/singleton/*.java, README.md, Guia_Estudo_Singleton.pdf
├── factory-method/     # src/factorymethod/*.java, README.md, Guia_Estudo_Factory_Method.pdf
├── adapter/            # src/adapter/*.java, README.md, Guia_Estudo_Adapter.pdf
├── decorator/          # src/decorator/*.java, README.md, Guia_Estudo_Decorator.pdf
├── template-method/    # src/templatemethod/*.java, README.md, Guia_Estudo_Template_Method.pdf
└── iterator/           # src/iterator/*.java, README.md, Guia_Estudo_Iterator.pdf
```

## Requisitos e como executar

- **Java 21 ou superior** (apenas biblioteca padrão do JDK — Java SE / Swing).

Entre na pasta do padrão desejado e rode pelo terminal (ou abra a classe `Main.java` na sua IDE e clique em **Run**):

```bash
# Exemplo com Singleton
cd singleton
javac --release 21 -d out src/singleton/*.java
java -cp out singleton.Main
```

Cada subpasta possui seu próprio `README.md` com os comandos exatos daquele padrão.

## Referências bibliográficas

- **GAMMA, Erich; HELM, Richard; JOHNSON, Ralph; VLISSIDES, John.** *Padrões de Projetos: Soluções Reutilizáveis de Software Orientado a Objetos (GoF).* Bookman.
- **FREEMAN, Eric; ROBSON, Elisabeth.** *Use a Cabeça! Padrões de Projetos (Head First Design Patterns).* Alta Books.
