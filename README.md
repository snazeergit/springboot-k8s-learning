### Getting Started

In this application we demonstrated the kubernetes deployment and service objects, maven deploy lifecycle method.

`mvn deploy`: uploads the target jar file to the specified remote repository provided the repository `ID` and `URL` has provided in pom.xml

#### pom.xml:

```bash
<distributionManagement>
        <repository>
            <id>snazeer-artifactory</id>
            <url>https://snazeer.jfrog.io/artifactory/projectkey-mvnrepokey</url>
        </repository>
        <snapshotRepository>
            <id>snazeer-artifactory</id>
            <url>https://snazeer.jfrog.io/artifactory/projectkey-mvnrepokey</url>
        </snapshotRepository>
    </distributionManagement>
```

#### settings.xml

```bash
<settings xmlns="http://maven.apache.org/SETTINGS/1.2.0">
  <servers>
    <server>
      <id>snazeer-artifactory</id>
      <username>syed.nazeer@wipro.com</username>
      <password>${env.JFROG_TOKEN}</password>
    </server>
  </servers>
</settings>
```

#### IntelliJ
We have to generate an Identity Token in JFrog from Profile settings which we set as environment variable in our maven settings for deploy lifecycle.
![img_5.png](images/img_5.png)

![img_3.png](images/img_3.png)

#### JFrog
In JFrog portal create a project and repository. Project has an identifier `projectKey` and repository identifier would be referred with `repositoryKey`.
We fill these details while we are creating project and repository.

https://snazeer.jfrog.io/ui/admin/projects/overview?projectKey=projectkey

![img.png](images/img.png)

![img_1.png](images/img_1.png)

https://snazeer.jfrog.io/artifactory/projectkey-mvnrepokey/
![img_2.png](images/img_2.png)

Run the mvn deploy from IntelliJ that would push your project target jar to JFrog maven repository.
![img_4.png](images/img_4.png)




