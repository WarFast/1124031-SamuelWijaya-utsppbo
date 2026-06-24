package Model;


class Handphone extends gadget implements Powerable,updateable,Callable,(){


       public Handphone(String nomorPolisi, String model, int kapasitas) {
        super(kapasitas);
        this.nomorPolisi = nomorPolisi;
        this.model = model;

          @Override
    public String getPrintDetail() {
        return "Mobil " + model + " dengan nomor polisi " + nomorPolisi + " punya " + roda + " roda dan kapasitas " + getKapasitas() + " orang menggunakan bahan bakar " + bahanBakar.toString().toLowerCase();
    }
}
}