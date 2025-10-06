package com.gudang.models;

import javafx.beans.property.*;

public class Barang {
    private final StringProperty nama = new SimpleStringProperty();
    private final IntegerProperty jumlah = new SimpleIntegerProperty();

    public Barang() {}

    public Barang(String nama, int jumlah) {
        this.nama.set(nama);
        this.jumlah.set(jumlah);
    }

    public String getNama() { return nama.get(); }
    public void setNama(String value) { nama.set(value); }
    public StringProperty namaProperty() { return nama; }

    public int getJumlah() { return jumlah.get(); }
    public void setJumlah(int value) { jumlah.set(value); }
    public IntegerProperty jumlahProperty() { return jumlah; }
}

