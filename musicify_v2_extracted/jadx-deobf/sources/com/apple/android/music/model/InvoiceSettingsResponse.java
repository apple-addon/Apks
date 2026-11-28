package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;
import dk.InterfaceC18177e;
import fk.C18558k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007B+\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u0019R\u001c\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u0012\u0004\b\u001d\u0010\u0007R\u001c\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u0012\u0004\b\u001e\u0010\u0007¨\u0006!"}, m26487d2 = {"Lcom/apple/android/music/model/InvoiceSettingsResponse;", "Lcom/apple/android/music/model/BaseResponse;", "", "currentInvoiceSetting", "invoiceDialogSeenByUser", "<init>", "(ZZ)V", "()V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IZZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/InvoiceSettingsResponse;Lek/b;Ldk/e;)V", "write$Self", "getCurrentInvoiceSetting", "()Z", "setCurrentInvoiceSetting", "(Z)V", "isInvoiceDialogSeenByUser", "setInvoiceDialogSeenByUser", "Z", "getCurrentInvoiceSetting$annotations", "getInvoiceDialogSeenByUser$annotations", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class InvoiceSettingsResponse extends BaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("invoiceReductionMasterSwitch")
    private boolean currentInvoiceSetting;

    @SerializedName("invoiceReductionSeenModal")
    private boolean invoiceDialogSeenByUser;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/InvoiceSettingsResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/InvoiceSettingsResponse;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<InvoiceSettingsResponse> serializer() {
            return InvoiceSettingsResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ InvoiceSettingsResponse(int i10, boolean z10, boolean z11, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.currentInvoiceSetting = false;
        } else {
            this.currentInvoiceSetting = z10;
        }
        if ((i10 & 2) == 0) {
            this.invoiceDialogSeenByUser = false;
        } else {
            this.invoiceDialogSeenByUser = z11;
        }
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(InvoiceSettingsResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.currentInvoiceSetting) {
            output.mo3462y(serialDesc, 0, self.currentInvoiceSetting);
        }
        if (output.mo24452u0(serialDesc) || self.invoiceDialogSeenByUser) {
            output.mo3462y(serialDesc, 1, self.invoiceDialogSeenByUser);
        }
    }

    public final boolean getCurrentInvoiceSetting() {
        return this.currentInvoiceSetting;
    }

    /* JADX INFO: renamed from: isInvoiceDialogSeenByUser, reason: from getter */
    public final boolean getInvoiceDialogSeenByUser() {
        return this.invoiceDialogSeenByUser;
    }

    public final void setCurrentInvoiceSetting(boolean currentInvoiceSetting) {
        this.currentInvoiceSetting = currentInvoiceSetting;
    }

    public final void setInvoiceDialogSeenByUser(boolean invoiceDialogSeenByUser) {
        this.invoiceDialogSeenByUser = invoiceDialogSeenByUser;
    }

    public InvoiceSettingsResponse(boolean z10, boolean z11) {
        this.currentInvoiceSetting = z10;
        this.invoiceDialogSeenByUser = z11;
    }

    public InvoiceSettingsResponse() {
    }

    private static /* synthetic */ void getCurrentInvoiceSetting$annotations() {
    }

    private static /* synthetic */ void getInvoiceDialogSeenByUser$annotations() {
    }
}
