package com.apple.android.music.common;

import com.apple.android.music.model.InvoiceSettingsResponse;
import com.apple.android.music.utils.C15483B0;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModel;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.google.gson.Gson;
import p083Dh.InterfaceC0873e;
import p270Mh.C3747a;
import p660gk.C18823r;
import p734kb.C19904r;
import p734kb.C19905s;
import p734kb.C19906t;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AppSettingsViewModel extends BasePropertiesChangeViewModel {
    private static final String TAG = "AppSettingsViewModel";
    private SingleLiveEventObservable<InvoiceSettingsResponse> invoiceSettingsObservable = new SingleLiveEventObservable<>();
    private boolean isInvoiceSeenByUser;

    /* JADX INFO: renamed from: com.apple.android.music.common.AppSettingsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C11420a implements InterfaceC0873e<InvoiceSettingsResponse> {
        public C11420a() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(InvoiceSettingsResponse invoiceSettingsResponse) throws Throwable {
            InvoiceSettingsResponse invoiceSettingsResponse2 = invoiceSettingsResponse;
            invoiceSettingsResponse2.getCurrentInvoiceSetting();
            boolean invoiceDialogSeenByUser = invoiceSettingsResponse2.getInvoiceDialogSeenByUser();
            AppSettingsViewModel appSettingsViewModel = AppSettingsViewModel.this;
            appSettingsViewModel.isInvoiceSeenByUser = invoiceDialogSeenByUser;
            appSettingsViewModel.invoiceSettingsObservable.postValue(invoiceSettingsResponse2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.AppSettingsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C11421b implements InterfaceC0873e<InvoiceSettingsResponse> {
        public C11421b() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(InvoiceSettingsResponse invoiceSettingsResponse) throws Throwable {
            InvoiceSettingsResponse invoiceSettingsResponse2 = invoiceSettingsResponse;
            invoiceSettingsResponse2.getCurrentInvoiceSetting();
            AppSettingsViewModel.this.isInvoiceSeenByUser = invoiceSettingsResponse2.getInvoiceDialogSeenByUser();
        }
    }

    public void getInvoiceSettings() {
        Gson gson = C19906t.f64388a;
        new C3747a(new C19904r()).m32294i(C25431a.m31570a()).m32295j(new C11420a(), new C11497D0().m15767a());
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
        C18823r c18823r = C15483B0.f52437a;
        InvoiceSettingsResponse invoiceSettingsResponse = new InvoiceSettingsResponse(zBooleanValue, zBooleanValue2);
        C18823r c18823r2 = C15483B0.f52437a;
        c18823r2.getClass();
        String strM25053d = c18823r2.m25053d(InvoiceSettingsResponse.INSTANCE.serializer(), invoiceSettingsResponse);
        Gson gson = C19906t.f64388a;
        new C3747a(new C19905s(strM25053d)).m32294i(C25431a.m31570a()).m32295j(new C11421b(), new C11497D0().m15767a());
    }
}
