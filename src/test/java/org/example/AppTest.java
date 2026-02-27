package org.example;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Unit test for simple App.
 */
public class AppTest {
//    public static void main(String[] args) throws Exception {
//        BufferedReader reader = new BufferedReader(new FileReader("/Users/g7/Yuan/selfProject/java/demo/src/test/data"));
//        BufferedWriter writer = new BufferedWriter(new FileWriter("/Users/g7/Yuan/selfProject/java/demo/src/test/copy_data"));
//        while (true) {
//            String line = reader.readLine();
//            if (line==null) {
//                break;
//            }
//            writer.write("'"+line+"',\n");
//        }
//        reader.close();
//        writer.close();
//    }
//
//    public static void main(String[] args) throws Exception{
//        List<String> a = new ArrayList<>();
//        List<String> b = new ArrayList<>();
//        BufferedReader bufferedReader = new BufferedReader(new FileReader("/Users/g7/Yuan/selfProject/java/demo/src/test/data"));
//        while (true) {
//            String now = bufferedReader.readLine();
//            if (now == null) {
//                break;
//            }
//            a.add(now);
//        }
//        bufferedReader.close();
//        bufferedReader = new BufferedReader(new FileReader("/Users/g7/Yuan/selfProject/java/demo/src/test/filter"));
//        while (true) {
//            String now = bufferedReader.readLine();
//            if (now == null) {
//                break;
//            }
//            b.add(now);
//        }
//        bufferedReader.close();
//        List<String> collect = a.stream().filter(s -> !b.contains(s)).collect(Collectors.toList());
//        BufferedWriter writer = new BufferedWriter(new FileWriter("/Users/g7/Yuan/selfProject/java/demo/src/test/res"));
//        for (String str: collect) {
//            writer.write("'" +str + "'," + "\n" );
//        }
//        writer.close();
//    }


        public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new FileReader("/Users/g7/Yuan/selfProject/java/demo/src/test/res"));
        BufferedWriter writer = new BufferedWriter(new FileWriter("/Users/g7/Yuan/selfProject/java/demo/src/test/res2"));
        writer.write("insert into uc_tenant_config(tenant_code, config_key, config_value) values\n");
        while (true) {
            String line = reader.readLine();
            if (line==null) {
                break;
            }
            writer.write("("+line+" 'sms-invite-mode', 1),\n");
        }
        reader.close();
        writer.close();
    }
}
