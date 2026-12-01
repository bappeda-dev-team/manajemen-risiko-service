package cc.kertaskerja.manrisk.entity;

import cc.kertaskerja.manrisk.common.BaseAuditable;
import jakarta.persistence.*;
import lombok.*;

import org.hibernate.annotations.DynamicUpdate;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@DynamicUpdate
@Table(name = "risiko_pemda")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RisikoPemda extends BaseAuditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "kode_risiko", unique = true)
    private String kodeRisiko;

    @Column(name = "tahun", nullable = false)
    private Integer tahun;

    @Column(name = "kode_sasaran_pemda", nullable = false, length = 128)
    private String kodeSasaranPemda;

    @Column(name = "permasalahan")
    private String permasalahan;

    @Column(name = "sebab_permasalahan")
    private String sebabPermasalahan;

    @Column(name = "pernyataan_risiko", nullable = false, columnDefinition = "TEXT")
    private String pernyataanRisiko;

    @Column(name = "skala_kemungkinan", nullable = false)
    private Integer skalaKemungkinan;

    @Column(name = "skala_dampak", nullable = false)
    private Integer skalaDampak;

    @Column(name = "pihak_terkena_risiko")
    private String pihakTerkenaRisiko;

    @Column(name = "rencana_tindak_pengendalian", nullable = false, columnDefinition = "TEXT")
    private String rencanaTindakPengendalian;

    @Column(name = "bentuk_pengkomunikasian", columnDefinition = "TEXT")
    private String bentukPengkomunikasian;

    @Column(name = "metode_pemantauan")
    private String metodePemantauan;

    @Column(name = "penanggungjawab_pemantauan")
    private String penanggungjawabPemantauan;

    @Column(name = "keterangan")
    private String keterangan;

    @Column(name = "realisasi_tindak_pengendalian")
    private String realisasiTindakPengendalian;

    @Column(name = "dapat_terkendali")
    private String dapatTerkendali;

    @Column(name = "dampak")
    private String dampak;

    @Column(name = "catatan")
    private String catatan;

    @Column(name = "perangkat_yang_menangani")
    private String perangkatYangMenangani;

    @Column(name = "kode_perangkat_yang_menangani", nullable = false, columnDefinition = "TEXT")
    private String kodePerangkatYangMenangani;

    @Column(name = "pengendalian_yang_sudah_ada", columnDefinition = "TEXT")
    private String pengendalianYangSudahAda;

    @Column(name = "risiko_terjadi")
    private Boolean risikoTerjadi;

    @Column(name = "waktu_terjadi")
    private LocalDate waktuTerjadi;

    @Column(name = "kode_opd")
    private String kodeOpd;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_name")
    private String createdName;

    @Column(name = "created_jabatan")
    private String createdJabatan;

    @Column(name = "deleted_at")
    private OffsetDateTime deletedAt;

    @Column(name = "revisi_dari")
    private String revisiDari;
}
