PROJET HADOOP MAPREDUCE - EXERCICE 4
Nombre d'employes par tranche salariale

Structure:
- pom.xml : dependances Maven Hadoop
- input/employees.csv : donnees d'entree
- SalaryMapper.java : classe les salaires et emet (categorie, 1)
- SalaryReducer.java : additionne les employes par categorie
- SalaryCount.java : configure et lance le Job MapReduce

Bornes utilisees pour eviter le chevauchement:
Categorie 1 : salaire < 30000
Categorie 2 : 30000 <= salaire < 50000
Categorie 3 : 50000 <= salaire <= 70000
Categorie 4 : salaire > 70000

Compilation:
    mvn clean package

Le JAR genere:
    target/SalaryCount-1.0.jar

Execution generale dans Hadoop:
    hadoop jar target/SalaryCount-1.0.jar tn.fst.sbz.tp3.SalaryCount /input/employees.csv /output_salary

Afficher le resultat:
    hdfs dfs -cat /output_salary/part-r-00000

Resultat attendu pour le CSV fourni:
Categorie 1    2
Categorie 2    2
Categorie 3    4
Categorie 4    2

Remarque:
Les commandes Docker dependent des noms des conteneurs et de la configuration Hadoop
fournis par votre enseignant. Le README ne suppose donc pas un nom de conteneur precis.
