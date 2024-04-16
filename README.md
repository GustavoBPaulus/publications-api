# publications-api
## 1 - clonar repositório
* Navegar até o diretório aonde se deseja adicionar o projeto;
* clonar projeto
  * git clone https://github.com/GustavoBPaulus/publications-api
* importar o projeto na ide
## 2 - Testar funcionalidades do projeto, após rodar o projeto na ide, os seguintes endpoints estarão acessíveis no localhost:
### Enpoints:
 * (POST) localhost:8080/publications/send-csv
   * espera no body um form-data (postman) ou Multipart Form (insomnia) do tipo file com a key “arquivo” e o value um arquivo publications.csv (conforme especificação, o arquivo utilizado para validação encontra-se na pasta resources/csvvalidado);
     * exemplo via curl: curl -X POST -F "arquivo=@(caminho_do_projeto)/publications-api/src/main/resources/csvvalidado/publications.csv" http://localhost:8080/publications/send-csv   
 * (GET) localhost:8080/publications?doi=doi_da_consulta
   * exemplo: localhost:8080/publications?doi=10.1016/j.scitotenv.2024.171076
     * exemplo via curl: curl localhost:8080/publications?doi=10.1016/j.scitotenv.2024.171076
 * (GET) localhost:8080/publications/by-year/{ano_da_consulta}
   * exemplo: localhost:8080/publications/by-year/2022
     * exemplo vi curl: curl localhost:8080/publications/by-year/2022
 * (GET) localhost:8080/publications/export-xlsx
   * colocar a url diretamente no navegador, a fim de visualizar o arquivo
## Como testar as funcionalidades utilizando um cliente rest:
* Funcionalidade 1:
  * Em um cliente rest (exemplo: postman, insomnia) crie uma requisição do tipo POST para localhost:8080/publications/send-csv
  * Postman: na aba body selecione a “opção” form-data;
  * Insomnia: na aba body selecione a “opção” Multipart Form;
  * Adicionar a palavra “arquivo” no campo key, em value selecionar a opção file “new file from local machine” selecionar o arquivo publications.csv (arquivo validado na pasta resources/csvvalidado); Clicar em send.
* Funcionalidade 2:
  * Em um cliente rest (exemplo: postman, insomnia) crie uma requisição do tipo GET para localhost:8080/publications?doi={doi_da_consulta}
    * exemplo: localhost:8080/publications?doi=10.1016/j.scitotenv.2024.171076
* Funcionalidade 3:
  * Em um cliente rest (exemplo: postman, insomnia) crie uma requisição do tipo GET para localhost:8080/publications/by-year/{ano_da_consulta}
  * exemplo: localhost:8080/publications/by-year/2022
* Funcionalidade 4:
  * Opção 1:
    * Em um navegador pode ser feito a requisição para: localhost:8080/publications/export-xlsx (caso queira visualizar no software específico o arquivo gerado)
  * Opção 2:
    * fazer uma requisição get para localhost:8080/publications/export-xlsx em um cliente rest
  ### obs:
   * uma outra opção para testar os endpoints é via curl (conforme apresentado nos endpoints), no meu caso prefiro utilizar um cliente rest, por facilitar a visualização e organização;
 
