#  DimDim App - Checkpoint 3 (DevOps Tools & Cloud Computing)

###  Equipe: Patinhas em Dia

* **ENZO FRANCHIN DE SOUZA** - RM 565677 
* **LUCAS DA SILVA LIMA** - RM 562118 
* **RIQUELME NASCIMENTO** - RM 565468 
* **YASMIN NATHALIN MIRANDA DOS SANTOS** - RM 561565

---

##  Arquitetura da Solução em Nuvem
A solução foi totalmente implantada dentro de uma **Máquina Virtual Linux na Microsoft Azure** (`vmdocker565468`).

A API Java foi isolada para rodar sob uma diretiva **Non-Root** (através do usuário seguro `dimdimuser`) e possui mapeamento de volumes anônimos e nomeados persistentes.

---

## ️ Guia de Implantação (How-To)

Caso queira reconstruir o ecossistema do zero dentro da VM Linux, execute os comandos abaixo na ordem listada:

### 1. Provisionar a Infraestrutura de Rede e Armazenamento
```bash
 # Criar a rede isolada do ecossistema
docker network create dimdim-net-565468

 # Criar o volume nomeado persistente para o banco de dados
docker volume create dimdim_mysql_data_565468 
````
### 2. Inicializar o Banco de Dados (MySQL 8.0)
```bash
  docker run -d --name db-dimdim-565468 \
  --network dimdim-net-565468 \
  -v dimdim_mysql_data_565468:/var/lib/mysql \
  -p 3307:3306 \
  -e MYSQL_ROOT_PASSWORD=rootpass \
  -e MYSQL_DATABASE=dimdim_db \
  -e MYSQL_USER=dimdim_user \
  -e MYSQL_PASSWORD=rootpass \
  mysql:8.0
````
### 3. Buildar a Imagem Otimizada e Segura da API Java
```Bash
 # Compilar o código e gerar a imagem a partir do Dockerfile (Non-Root)
docker build -t dimdim-app-565468:latest .
````
### 4. Inicializar o Container da Aplicação Java
````Bash
   docker run -d --name app-dimdim-565468 \
   --network dimdim-net-565468 \
   -p 8081:8080 \
   -e DB_HOST=db-dimdim-565468 \
   -e DB_PORT=3306 \
   -e DB_NAME=dimdim_db \
   -e DB_USER=dimdim_user \
   -e DB_PASS=rootpass \
   dimdim-app-565468:latest
````
