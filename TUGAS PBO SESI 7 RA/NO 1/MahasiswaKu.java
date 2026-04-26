// public class MahasiswaKu {

//     public static void main (String[] args) {
//         Mahasiswa <String,String,Integer> m = new Mahasiswa<>();
//         m.setNim("1102020");
//         m.setName("Ferdi");
//         m.setClas(21);

//         System.out.println(m.getNim());
//         System.out.println(m.getName());
//         System.out.println(m.getClas());
//     }
// }

public class MahasiswaKu{
    
    static class Mahasiswa <T, U, V> {
        private T Nim;
        private U Name;
        private V Clas;
        
        public Mahasiswa() {}

        public void setNim(T Nim){
            this.Nim = Nim;
        }
        public void setName(U Name){
            this.Name = Name;
        }
        public void setClas(V Clas){
            this.Clas = Clas;
        }

        public T getNim() {
            return Nim;
        }
        public U getName() {
            return Name;
        }
        public V getClas() {
            return Clas;
        }
    }

    public static void main (String[] args) {
        Mahasiswa <String,String,Integer> m = new Mahasiswa<>();
        
        m.setNim("1102020");
        m.setName("Ferdi");
        m.setClas(21);

        System.out.println("Nim: " + m.getNim() + " | Nama: " + m.getName() + " | Clas: " + m.getClas());
    }
}
