package com.apple.android.music.common;

import com.apple.android.music.model.InvoiceSettingsResponse;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModel;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.google.gson.Gson;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AppSettingsViewModel extends BasePropertiesChangeViewModel {
    private static final String TAG = "AppSettingsViewModel";
    private SingleLiveEventObservable<InvoiceSettingsResponse> invoiceSettingsObservable = new SingleLiveEventObservable<>();
    private boolean isInvoiceSeenByUser;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<InvoiceSettingsResponse> {
        public a() {
        }

        @Override // Dh.e
        public final void accept(InvoiceSettingsResponse invoiceSettingsResponse) throws Throwable {
            InvoiceSettingsResponse invoiceSettingsResponse2 = invoiceSettingsResponse;
            invoiceSettingsResponse2.getCurrentInvoiceSetting();
            boolean invoiceDialogSeenByUser = invoiceSettingsResponse2.getInvoiceDialogSeenByUser();
            AppSettingsViewModel appSettingsViewModel = AppSettingsViewModel.this;
            appSettingsViewModel.isInvoiceSeenByUser = invoiceDialogSeenByUser;
            appSettingsViewModel.invoiceSettingsObservable.postValue(invoiceSettingsResponse2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Dh.e<InvoiceSettingsResponse> {
        public b() {
        }

        @Override // Dh.e
        public final void accept(InvoiceSettingsResponse invoiceSettingsResponse) throws Throwable {
            InvoiceSettingsResponse invoiceSettingsResponse2 = invoiceSettingsResponse;
            invoiceSettingsResponse2.getCurrentInvoiceSetting();
            AppSettingsViewModel.this.isInvoiceSeenByUser = invoiceSettingsResponse2.getInvoiceDialogSeenByUser();
        }
    }

    public void getInvoiceSettings() {
        Gson gson = p224kb.t.f62773a;
        new Mh.a(new p224kb.r()).i(p502yh.a.a()).j(new a(), new D0().a());
    }

    public SingleLiveEventObservable<InvoiceSettingsResponse> getInvoiceSettingsObservable() {
        return this.invoiceSettingsObservable;
    }

    public boolean isInvoiceSeenByUser() {
        return this.isInvoiceSeenByUser;
    }

    public void updateInvoiceSettings(Boolean bool, Boolean bool2) {
        boolean zBooleanValue = bool.booleanValue();
        boolean zBooleanValue2 = bool2.booleanValue();
        gk.r rVar = com.apple.android.music.utils.B0.f51059a;
        InvoiceSettingsResponse invoiceSettingsResponse = new InvoiceSettingsResponse(zBooleanValue, zBooleanValue2);
        gk.r rVar2 = com.apple.android.music.utils.B0.f51059a;
        rVar2.getClass();
        String strD = rVar2.d(InvoiceSettingsResponse.INSTANCE.serializer(), invoiceSettingsResponse);
        Gson gson = p224kb.t.f62773a;
        new Mh.a(new p224kb.s(strD)).i(p502yh.a.a()).j(new b(), new D0().a());
    }
}
