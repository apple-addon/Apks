package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007B+\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u0019R\u001c\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u0012\u0004\b\u001d\u0010\u0007R\u001c\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u0012\u0004\b\u001e\u0010\u0007¨\u0006!"}, d2 = {"Lcom/apple/android/music/model/InvoiceSettingsResponse;", "Lcom/apple/android/music/model/BaseResponse;", "", "currentInvoiceSetting", "invoiceDialogSeenByUser", "<init>", "(ZZ)V", "()V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IZZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/InvoiceSettingsResponse;Lek/b;Ldk/e;)V", "write$Self", "getCurrentInvoiceSetting", "()Z", "setCurrentInvoiceSetting", "(Z)V", "isInvoiceDialogSeenByUser", "setInvoiceDialogSeenByUser", "Z", "getCurrentInvoiceSetting$annotations", "getInvoiceDialogSeenByUser$annotations", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class InvoiceSettingsResponse extends com.apple.android.music.model.BaseResponse {
    public static final com.apple.android.music.model.InvoiceSettingsResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("invoiceReductionMasterSwitch")
    private boolean currentInvoiceSetting;

    @com.google.gson.annotations.SerializedName("invoiceReductionSeenModal")
    private boolean invoiceDialogSeenByUser;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/InvoiceSettingsResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/InvoiceSettingsResponse;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.model.InvoiceSettingsResponse> serializer() {
                r0 = this;
                com.apple.android.music.model.InvoiceSettingsResponse$$serializer r0 = com.apple.android.music.model.InvoiceSettingsResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.InvoiceSettingsResponse$Companion r0 = new com.apple.android.music.model.InvoiceSettingsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.InvoiceSettingsResponse.Companion = r0
            return
    }

    public InvoiceSettingsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ InvoiceSettingsResponse(int r2, boolean r3, boolean r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.currentInvoiceSetting = r0
            goto Ld
        Lb:
            r1.currentInvoiceSetting = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.invoiceDialogSeenByUser = r0
            return
        L14:
            r1.invoiceDialogSeenByUser = r4
            return
    }

    public InvoiceSettingsResponse(boolean r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.currentInvoiceSetting = r1
            r0.invoiceDialogSeenByUser = r2
            return
    }

    private static /* synthetic */ void getCurrentInvoiceSetting$annotations() {
            return
    }

    private static /* synthetic */ void getInvoiceDialogSeenByUser$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.InvoiceSettingsResponse r2, ek.b r3, p088dk.e r4) {
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            boolean r0 = r2.currentInvoiceSetting
            if (r0 == 0) goto L11
        Lb:
            boolean r0 = r2.currentInvoiceSetting
            r1 = 0
            r3.y(r4, r1, r0)
        L11:
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L18
            goto L1c
        L18:
            boolean r0 = r2.invoiceDialogSeenByUser
            if (r0 == 0) goto L22
        L1c:
            boolean r2 = r2.invoiceDialogSeenByUser
            r0 = 1
            r3.y(r4, r0, r2)
        L22:
            return
    }

    public final boolean getCurrentInvoiceSetting() {
            r0 = this;
            boolean r0 = r0.currentInvoiceSetting
            return r0
    }

    public final boolean isInvoiceDialogSeenByUser() {
            r0 = this;
            boolean r0 = r0.invoiceDialogSeenByUser
            return r0
    }

    public final void setCurrentInvoiceSetting(boolean r1) {
            r0 = this;
            r0.currentInvoiceSetting = r1
            return
    }

    public final void setInvoiceDialogSeenByUser(boolean r1) {
            r0 = this;
            r0.invoiceDialogSeenByUser = r1
            return
    }
}
