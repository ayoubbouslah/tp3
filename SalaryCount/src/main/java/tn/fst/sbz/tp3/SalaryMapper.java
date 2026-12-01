package tn.fst.sbz.tp3;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

import java.io.IOException;

public class SalaryMapper extends Mapper<Object, Text, Text, IntWritable> {

    private static final IntWritable ONE = new IntWritable(1);
    private final Text categorie = new Text();

    @Override
    public void map(Object key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString().trim();

        // Ignorer l'en-tête du fichier CSV
        if (line.isEmpty() || line.toLowerCase().startsWith("id,")) {
            return;
        }

        String[] fields = line.split(",", -1);

        // Le salaire se trouve dans la 5e colonne (index 4)
        if (fields.length < 5) {
            return;
        }

        int salary;
        try {
            salary = Integer.parseInt(fields[4].trim());
        } catch (NumberFormatException e) {
            return;
        }

        // Catégories : [0,30000[, [30000,50000[, [50000,70000], ]70000,+inf[
        if (salary < 30000) {
            categorie.set("Categorie 1");
        } else if (salary < 50000) {
            categorie.set("Categorie 2");
        } else if (salary <= 70000) {
            categorie.set("Categorie 3");
        } else {
            categorie.set("Categorie 4");
        }

        context.write(categorie, ONE);
    }
}
