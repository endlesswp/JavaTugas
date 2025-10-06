package com.gudang.controllers;

import com.gudang.models.Supplier;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class SupplierController {

    @FXML private TextField txtKode;
    @FXML private TextField txtNama;
    @FXML private TextField txtAlamat;
    @FXML private TextField txtTelepon;

    @FXML private TableView<Supplier> tblSupplier;
    @FXML private TableColumn<Supplier, String> colKode;
    @FXML private TableColumn<Supplier, String> colNama;
    @FXML private TableColumn<Supplier, String> colAlamat;
    @FXML private TableColumn<Supplier, String> colTelepon;

    @FXML private Label lblInfo;

    private final ObservableList<Supplier> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colKode.setCellValueFactory(c -> c.getValue().kodeProperty());
        colNama.setCellValueFactory(c -> c.getValue().namaProperty());
        colAlamat.setCellValueFactory(c -> c.getValue().alamatProperty());
        colTelepon.setCellValueFactory(c -> c.getValue().teleponProperty());
        tblSupplier.setItems(data);
    }

    private boolean kodeExists(String kode) {
        return data.stream().anyMatch(s -> s.getKode().equalsIgnoreCase(kode));
    }

    @FXML
    public void onTambah() {
        String kode = txtKode.getText() == null ? "" : txtKode.getText().trim();
        String nama = txtNama.getText() == null ? "" : txtNama.getText().trim();
        String alamat = txtAlamat.getText() == null ? "" : txtAlamat.getText().trim();
        String telepon = txtTelepon.getText() == null ? "" : txtTelepon.getText().trim();

        if (kode.isEmpty() || nama.isEmpty() || telepon.isEmpty()) {
            lblInfo.setText("Mandatory field harus diisi");
            return;
        }
        if (kodeExists(kode)) {
            lblInfo.setText("Kode supplier sudah ada");
            return;
        }
        data.add(new Supplier(kode, nama, alamat, telepon));
        clearForm();
        lblInfo.setText("Data ditambahkan.");
    }

    @FXML
    public void onEdit() {
        Supplier sel = tblSupplier.getSelectionModel().getSelectedItem();
        if (sel == null) {
            lblInfo.setText("Pilih baris terlebih dahulu.");
            return;
        }
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Edit Supplier");
        dialog.setHeaderText(null);

        TextField eNama = new TextField(sel.getNama());
        TextField eAlamat = new TextField(sel.getAlamat());
        TextField eTelepon = new TextField(sel.getTelepon());

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Kode (tidak bisa diubah): " + sel.getKode()), 0, 0);
        grid.add(new Label("Nama"), 0, 1);
        grid.add(eNama, 1, 1);
        grid.add(new Label("Alamat"), 0, 2);
        grid.add(eAlamat, 1, 2);
        grid.add(new Label("Telepon"), 0, 3);
        grid.add(eTelepon, 1, 3);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.showAndWait().ifPresent(bt -> {
            if (bt == ButtonType.OK) {
                sel.setNama(eNama.getText());
                sel.setAlamat(eAlamat.getText());
                sel.setTelepon(eTelepon.getText());
                tblSupplier.refresh();
                lblInfo.setText("Update berhasil.");
            }
        });
    }

    @FXML
    public void onHapus() {
        Supplier sel = tblSupplier.getSelectionModel().getSelectedItem();
        if (sel == null) {
            lblInfo.setText("Pilih baris terlebih dahulu.");
            return;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Hapus data supplier terpilih?", ButtonType.YES, ButtonType.NO);
        alert.setHeaderText(null);
        alert.setTitle("Konfirmasi");
        alert.showAndWait().ifPresent(bt -> {
            if (bt == ButtonType.YES) {
                data.remove(sel);
                lblInfo.setText("Data terhapus.");
            }
        });
    }

    private void clearForm() {
        txtKode.clear();
        txtNama.clear();
        txtAlamat.clear();
        txtTelepon.clear();
    }
}
