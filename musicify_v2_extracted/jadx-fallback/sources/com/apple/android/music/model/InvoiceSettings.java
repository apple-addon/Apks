package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class InvoiceSettings implements java.io.Serializable {
    private boolean invoiceReductionMasterSwitch;
    private boolean invoiceReductionSeenModal;

    public InvoiceSettings(boolean r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.invoiceReductionMasterSwitch = r1
            r0.invoiceReductionSeenModal = r2
            return
    }

    public boolean getCurrentInvoiceSetting() {
            r0 = this;
            boolean r0 = r0.invoiceReductionMasterSwitch
            return r0
    }

    public boolean isInvoiceDialogSeenByUser() {
            r0 = this;
            boolean r0 = r0.invoiceReductionSeenModal
            return r0
    }

    public void setCurrentInvoiceSetting(boolean r1) {
            r0 = this;
            r0.invoiceReductionMasterSwitch = r1
            return
    }

    public void setInvoiceDialogSeenByUser(boolean r1) {
            r0 = this;
            r0.invoiceReductionSeenModal = r1
            return
    }
}
