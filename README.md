# Task Manager

Serviço de tarefas do [agendador de tarefas](https://github.com/Neyzim/bff-scheduler). Guarda as tarefas no MongoDB e atualiza o status delas conforme os eventos que chegam pelo Kafka.

## Atualização de status

O [notification](https://github.com/Neyzim/notification) publica o resultado de cada e-mail no tópico `status-notification`. Este serviço lê o evento e atualiza a tarefa.

Se o processamento falhar, são até 3 tentativas com intervalo crescente. Depois disso, a mensagem é salva no MongoDB com o motivo da falha, para não se perder.

## Endpoints

Todos exigem o token JWT gerado pelo serviço [user](https://github.com/Neyzim/user).

| Método | Rota | Descrição |
|---|---|---|
| POST | `/task` | Cria uma tarefa |
| GET | `/task/my-tasks` | Lista as tarefas do usuário logado |
| GET | `/task/scheduled` | Lista as tarefas pendentes em um período |
| PUT | `/task?id=` | Atualiza uma tarefa |
| PATCH | `/task?id=&Status=` | Altera o status |
| DELETE | `/task?id=` | Remove uma tarefa |

Status possíveis: `PENDING`, `WAITING`, `NOTIFIED` e `CANCELED`.

## Tecnologias

Java 17, Spring Boot 4, Spring Security, JWT, MongoDB, Kafka, OpenFeign, MapStruct e Docker.

## Como rodar

O serviço precisa do MongoDB, do Kafka e do `user` rodando. O passo a passo está no [bff-scheduler](https://github.com/Neyzim/bff-scheduler). Com eles no ar, informe em `JWT_SECRET` a mesma chave usada no `user`:

```bash
export JWT_SECRET=sua-chave
./gradlew bootRun
```

A API sobe em http://localhost:8081.
