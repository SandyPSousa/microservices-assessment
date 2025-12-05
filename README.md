# Relatório Técnico – Microservices Assessment

## 1. Objetivo
Desenvolver uma arquitetura de microsserviços composta por três componentes principais:
* **Service-A (Provider):** Responsável pela persistência e gestão dos dados.
* **Service-B (Consumer):** Responsável por consumir os dados do provider e agregar informações.
* **Banco de Dados:** Persistência relacional isolada (PostgreSQL).

O projeto demonstra a comunicação síncrona entre serviços, orquestração de containers via Kubernetes e práticas de desenvolvimento em Java com Spring Boot.

## 2. Tecnologias Utilizadas
* **Linguagem:** Java 17
* **Frameworks:** Spring Boot 3, Spring Data JPA (Provider), Spring WebFlux (Consumer Client)
* **Banco de Dados:** PostgreSQL
* **Containerização:** Docker
* **Orquestração:** Kubernetes (Minikube)
* **Testes:** JUnit 5 (com cobertura JaCoCo)

## 3. Organização do Repositório
A estrutura do projeto foi dividida para garantir o isolamento de responsabilidades e facilitar o deploy:

* `/service-a` - Código-fonte do microsserviço Provider (API REST + JPA + Driver Banco).
* `/service-b` - Código-fonte do microsserviço Consumer (WebClient Reativo).
* `/k8s` - Manifestos de infraestrutura (Deployments, Services, ConfigMaps, Secrets e PersistentVolumeClaims).
* `relatorio.json` - Arquivo de payload utilizado para testes de carga de dados.

## 4. Passo a Passo de Execução

### Pré-requisitos
* Docker e Minikube instalados e ativos.
* Java 17 e Maven configurados no ambiente.

### Deploy
1.  **Build das Aplicações:** Compilação e geração dos artefatos `.jar`:
    ```bash
    mvn clean package
    ```
2.  **Build das Imagens Docker:** Criação das imagens no registro local do Minikube:
    ```bash
    eval $(minikube docker-env)
    docker build -t service-a:latest ./service-a
    docker build -t service-b:latest ./service-b
    ```
3.  **Aplicação no Kubernetes:**
    ```bash
    kubectl apply -f k8s/
    ```

## 5. Validação Funcional (Evidências de Execução)

Para viabilizar os testes funcionais a partir da máquina local (Windows), conectando-se aos serviços isolados dentro do cluster Kubernetes, foi utilizada a estratégia de tunelamento via `kubectl port-forward`.

### 5.1. Preparação do Ambiente (Port-Forwarding)
Antes de iniciar as requisições, foram estabelecidos túneis simultâneos em terminais distintos para expor os serviços:

* **Service-A:** Mapeado para a porta local `8080`.
* **Service-B:** Mapeado para a porta local `8081` (Para evitar conflito de portas no host).


### 5.2. Criação de Dados (POST /api/items)
Teste realizado enviando uma requisição diretamente ao **Service-A**. O retorno do ID confirma que o dado foi recebido e persistido corretamente no banco PostgreSQL.

**Comando utilizado:**
```bash
curl -X POST -H "Content-Type: application/json" -d @relatorio.json http://localhost:8080/api/items