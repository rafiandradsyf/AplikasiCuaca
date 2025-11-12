package appcuaca;

public class WeatherInfo {
    private String kota;
    private double suhu;
    private String deskripsi;

    public WeatherInfo(String kota, double suhu, String deskripsi) {
        this.kota = kota;
        this.suhu = suhu;
        this.deskripsi = deskripsi;
    }

    public String getKota() {
        return kota;
    }

    public double getSuhu() {
        return suhu;
    }

    public String getDeskripsi() {
        return deskripsi;
    }
}
