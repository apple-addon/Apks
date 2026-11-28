package com.apple.android.music.model;

import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class InvoiceSettings implements Serializable {
    private boolean invoiceReductionMasterSwitch;
    private boolean invoiceReductionSeenModal;

    public InvoiceSettings(boolean z10, boolean z11) {
        this.invoiceReductionMasterSwitch = z10;
        this.invoiceReductionSeenModal = z11;
    }

    public boolean getCurrentInvoiceSetting() {
        return this.invoiceReductionMasterSwitch;
    }

    public boolean isInvoiceDialogSeenByUser() {
        return this.invoiceReductionSeenModal;
    }

    public void setCurrentInvoiceSetting(boolean z10) {
        this.invoiceReductionMasterSwitch = z10;
    }

    public void setInvoiceDialogSeenByUser(boolean z10) {
        this.invoiceReductionSeenModal = z10;
    }
}
