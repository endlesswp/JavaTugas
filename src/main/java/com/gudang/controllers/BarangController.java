
package com.gudang.controllers;

import com.gudang.models.Barang;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class BarangController {

    @FXML private TextField txtNama;
    @FXML private TextField txtJumlah;
    @FXML private TableView<Barang> tblBarang;
    @FXML private TableColumn<Barang, String> colNama;
    @FXML private TableColumn<Barang, Number> colJumlah;
    @FXML private Label lblInfo;

    private final ObservableList<Barang> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNama.setCellValueFactory(c -> c.getValue().namaProperty());
        colJumlah.setCellValueFactory(c -> c.getValue().jumlahProperty());
        tblBarang.setItems(data);
    }

    @FXML
    public void onTambah() {
        String nama = txtNama.getText() == null ? "" : txtNama.getText().trim();
        String jumlahStr = txtJumlah.getText() == null ? "" : txtJumlah.getText().trim();

        if (nama.isEmpty() || jumlahStr.isEmpty()) {
            lblInfo.setText("Nama & Jumlah wajib diisi.");
            return;
        }
        try {
            int jumlah = Integer.parseInt(jumlahStr);
            // mode update jika ada selection & tombol tambah ditekan lagi
            Barang selected = tblBarang.getSelectionModel().getSelectedItem();
            if (selected != null && !txtNama.getProperties().containsKey("editing")) {
                // not in edit mode; add new
                data.add(new Barang(nama, jumlah));
            } else if (selected != null && txtNama.getProperties().containsKey("editing")) {
                selected.setNama(nama);
                selected.setJumlah(jumlah);
                tblBarang.refresh();
                txtNama.getProperties().remove("editing");
            } else {
                data.add(new Barang(nama, jumlah));
            }
            clearForm();
            lblInfo.setText("Data tersimpan.");
        } catch (NumberFormatException ex) {
            lblInfo.setText("Jumlah harus angka.");
        }
    }

    @FXML
    public void onEdit() {
        Barang selected = tblBarang.getSelectionModel().getSelectedItem();
        if (selected == null) {
            lblInfo.setText("Pilih baris terlebih dahulu.");
            return;
        }
        txtNama.setText(selected.getNama());
        txtJumlah.setText(String.valueOf(selected.getJumlah()));
        // tandai edit mode
        txtNama.getProperties().put("editing", true);
        lblInfo.setText("Mode edit aktif. Klik Tambah untuk menyimpan perubahan.");
    }

    @FXML
    public void onHapus() {
        Barang selected = tblBarang.getSelectionModel().getSelectedItem();
        if (selected == null) {
            lblInfo.setText("Pilih baris terlebih dahulu.");
            return;
        }
        data.remove(selected);
        lblInfo.setText("Data terhapus.");
    }

    private void clearForm() {
        txtNama.clear();
        txtJumlah.clear();
    }
}
