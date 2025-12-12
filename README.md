## Multi module project

- create a parent project

```shell
mvn archetype:generate -DarchetypeArtifactId=maven-archetype-quickstart -DgroupId=com.app -DartifactId=HibernateExamples -Dpackage=com.app -DinteractiveMode=false -Dversion=1.0-SNAPSHOT
```


- changing packaging type to pom for parent project

```shell
cd $PARENT_PROJECT
cd HibernateExamples 
```

- create submodule 
```shell
mvn archetype:generate -DarchetypeArtifactId=maven-archetype-quickstart -DgroupId=com.app -DartifactId=02-Hibernate -DinteractiveMode=false -Dversion=1.0-SNAPSHOT 
```

```shell
mvn archetype:generate -DarchetypeArtifactId=maven-archetype-quickstart -DgroupId=com.app -DartifactId=03-Hibernate -DinteractiveMode=false -Dversion=1.0-SNAPSHOT 
```