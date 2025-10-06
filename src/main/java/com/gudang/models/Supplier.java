
package com.gudang.models;

import javafx.beans.property.*;

public class Supplier {
    private final StringProperty kode = new SimpleStringProperty();
    private final StringProperty nama = new SimpleStringProperty();
    private final StringProperty alamat = new SimpleStringProperty();
    private final StringProperty telepon = new SimpleStringProperty();

    public Supplier() {}

    public Supplier(String kode, String nama, String alamat, String telepon) {
        this.kode.set(kode);
        this.nama.set(nama);
        this.alamat.set(alamat);
        this.telepon.set(telepon);
    }

    public String getKode() { return kode.get(); }
    public void setKode(String value) { kode.set(value); }
    public StringProperty kodeProperty() { return kode; }

    public String getNama() { return nama.get(); }
    public void setNama(String value) { nama.set(value); }
    public StringProperty namaProperty() { return nama; }

    public String getAlamat() { return alamat.get(); }
    public void setAlamat(String value) { alamat.set(value); }
    public StringProperty alamatProperty() { return alamat; }

    public String getTelepon() { return telepon.get(); }
    public void setTelepon(String value) { telepon.set(value); }
    public StringProperty teleponProperty() { return telepon; }
}
