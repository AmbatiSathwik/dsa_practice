import java.io.*;
import java.util.*;

public class codeforces_1093_B {
    static FastReader in;
    static FastWriter out;
    static final String LOCAL_INPUT_PATH = "c:/Users/ambat/OneDrive/Desktop/Imp/practice/input.txt";
    static final String LOCAL_OUTPUT_PATH = "c:/Users/ambat/OneDrive/Desktop/Imp/practice/output.txt";
    public static void main(String hi[]) throws Exception {
        
        try {
            if (System.getenv("CODEMODE").equals("LOCAL")) {
                in = new FastReader(LOCAL_INPUT_PATH);
                out = new FastWriter(LOCAL_OUTPUT_PATH);
            } else {
                in = new FastReader();
                out = new FastWriter();
            }
        } catch (RuntimeException e) {
            in=new FastReader();
            out=new FastWriter();
        }
        int testCases=in.nextInt();
          while(testCases-- > 0){
              // write code here
              Solve();
          }
          out.close();
    }  

//-------------------------------SOLUTION START---------------------------------------------------------------------------------------------------------------------------//
    public static void Solve() throws Exception{
        int n = in.nextInt();
        int m = in.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        int count = 1;
        for (int i = 1; i < n; i++) {
            if (arr[i] == arr[i-1]) {
                count += 1;
            } else {
                if (count >= m) {
                    out.println("NO");
                    return;
                }
                count = 1;
            }
        }

        if (count >= m) {
            out.println("NO");
            return;
        }

        out.println("YES");
    }

    public static void sumArray(int[] arr, int n) throws Exception{
        int su = 0;
        for (int i = 0; i < n; i++) {
            su += arr[i];
        }
        out.println(su);
    }
//--------------------------------SOLUTION END--------------------------------------------------------------------------------------------------------------------------//

    public class Pair {
        int first;
        int second;

        public Pair(int _first, int _second) {
            this.first = _first;
            this.second = _second;
        }
    }

    public class Triple {
        int a;
        int b;
        int c;

        public Triple(int _a, int _b, int _c) {
            this.a = _a;
            this.b = _b;
            this.c = _c;
        }
    }

    public static class FastReader{
        BufferedReader br;
        StringTokenizer st;
        public FastReader(){
            br=new BufferedReader(new InputStreamReader(System.in));
        }
        public FastReader(String filePath) throws FileNotFoundException {
          br = new BufferedReader(new FileReader(new File(filePath)));
        }
        String next(){
            while(st==null || !st.hasMoreTokens()){
                try {
                    st=new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }
        int nextInt(){
            return Integer.parseInt(next());
        }
        long nextLong(){
            return Long.parseLong(next());
        }
        double nextDouble(){
            return Double.parseDouble(next());
        }
        String nextLine(){
            String str="";
            try {
                str=br.readLine().trim();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return str;
        }
      }
    public static class FastWriter {
      private final BufferedWriter bw;
      
      public FastWriter() {
        this.bw = new BufferedWriter(new OutputStreamWriter(System.out));
      }
      public FastWriter(String filepath) throws IOException {
        this.bw = new BufferedWriter(new FileWriter(new File(filepath)));
      }
      
      public void print(Object object) throws IOException {
        bw.append("" + object);
      }
      
      public void println(Object object) throws IOException {
        print(object);
        bw.append("\n");
      }
      
      public void close() throws IOException {
        bw.close();
      }
      }
}
