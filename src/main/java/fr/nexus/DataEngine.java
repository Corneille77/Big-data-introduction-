package fr.nexus.erp;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SaveMode;
import org.apache.spark.sql.SparkSession;

import static org.apache.spark.sql.functions.col;

public class DataEngine {

    public static void runPipeline() {

        // (évite certains soucis Windows Spark)
        System.setProperty("hadoop.home.dir", System.getenv().getOrDefault("HADOOP_HOME", "C:\\hadoop"));

        SparkSession spark = SparkSession.builder()
                .appName("Nexus-ERP-ETL")
                .master("local[*]")
                .getOrCreate();

        String url = "jdbc:mysql://localhost:3306/nexus_erp?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
        String table = "server_logs";
        String user = "etl_user";
        String password = "Etl@2026!";

        Dataset<Row> df = spark.read()
                .format("jdbc")
                .option("url", url)
                .option("dbtable", table)
                .option("user", user)
                .option("password", password)
                .option("driver", "com.mysql.cj.jdbc.Driver")
                .load();

        Dataset<Row> cleaned = df
                .select(col("server_name"), col("region"), col("status"))
                .filter(col("region").isNotNull())
                .orderBy(col("region").asc(), col("server_name").asc());

        cleaned.show(false);

        cleaned.write()
                .mode(SaveMode.Overwrite)
                .partitionBy("region")
                .json("archives_logs_serveurs");

        System.out.println("Export OK : archives_logs_serveurs");
        spark.stop();
    }
}