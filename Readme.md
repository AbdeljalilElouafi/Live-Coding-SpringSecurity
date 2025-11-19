### Database creation

docker run --name mysql-live `
>>   -e MYSQL_ROOT_PASSWORD=root `                                                                                                                  
>>   -e MYSQL_DATABASE=sec_db `                                                                                                                     
>>   -p 3307:3306 `                                                                                                                                 
>>   -d mysql:8


### Test Private endpoint

###
GET http://localhost:8080/private/hello
Authorization: Basic user1 1234