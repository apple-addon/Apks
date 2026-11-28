package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AppSettingsViewModel extends com.apple.android.music.viewmodel.BasePropertiesChangeViewModel {
    private static final java.lang.String TAG = "AppSettingsViewModel";
    private com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.model.InvoiceSettingsResponse> invoiceSettingsObservable;
    private boolean isInvoiceSeenByUser;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<com.apple.android.music.model.InvoiceSettingsResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.AppSettingsViewModel f40327a;

        public a(com.apple.android.music.common.AppSettingsViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f40327a = r1
                return
        }

        @Override // Dh.e
        public final void accept(com.apple.android.music.model.InvoiceSettingsResponse r2) throws java.lang.Throwable {
                r1 = this;
                com.apple.android.music.model.InvoiceSettingsResponse r2 = (com.apple.android.music.model.InvoiceSettingsResponse) r2
                r2.getCurrentInvoiceSetting()
                boolean r0 = r2.isInvoiceDialogSeenByUser()
                com.apple.android.music.common.AppSettingsViewModel r1 = r1.f40327a
                com.apple.android.music.common.AppSettingsViewModel.b(r1, r0)
                com.apple.android.music.viewmodel.SingleLiveEventObservable r1 = com.apple.android.music.common.AppSettingsViewModel.a(r1)
                r1.postValue(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Dh.e<com.apple.android.music.model.InvoiceSettingsResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.AppSettingsViewModel f40328a;

        public b(com.apple.android.music.common.AppSettingsViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f40328a = r1
                return
        }

        @Override // Dh.e
        public final void accept(com.apple.android.music.model.InvoiceSettingsResponse r1) throws java.lang.Throwable {
                r0 = this;
                com.apple.android.music.model.InvoiceSettingsResponse r1 = (com.apple.android.music.model.InvoiceSettingsResponse) r1
                r1.getCurrentInvoiceSetting()
                com.apple.android.music.common.AppSettingsViewModel r0 = r0.f40328a
                boolean r1 = r1.isInvoiceDialogSeenByUser()
                com.apple.android.music.common.AppSettingsViewModel.b(r0, r1)
                return
        }
    }

    public AppSettingsViewModel() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            r1.invoiceSettingsObservable = r0
            return
    }

    public static /* bridge */ /* synthetic */ com.apple.android.music.viewmodel.SingleLiveEventObservable a(com.apple.android.music.common.AppSettingsViewModel r0) {
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.model.InvoiceSettingsResponse> r0 = r0.invoiceSettingsObservable
            return r0
    }

    public static /* bridge */ /* synthetic */ void b(com.apple.android.music.common.AppSettingsViewModel r0, boolean r1) {
            r0.isInvoiceSeenByUser = r1
            return
    }

    public void getInvoiceSettings() {
            r2 = this;
            com.google.gson.Gson r0 = p224kb.t.f62773a
            kb.r r0 = new kb.r
            r0.<init>()
            Mh.a r1 = new Mh.a
            r1.<init>(r0)
            zh.l r0 = p502yh.a.a()
            Mh.m r0 = r1.i(r0)
            com.apple.android.music.common.AppSettingsViewModel$a r1 = new com.apple.android.music.common.AppSettingsViewModel$a
            r1.<init>(r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            r0.j(r1, r2)
            return
    }

    public com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.model.InvoiceSettingsResponse> getInvoiceSettingsObservable() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.model.InvoiceSettingsResponse> r0 = r0.invoiceSettingsObservable
            return r0
    }

    public boolean isInvoiceSeenByUser() {
            r0 = this;
            boolean r0 = r0.isInvoiceSeenByUser
            return r0
    }

    public void updateInvoiceSettings(java.lang.Boolean r2, java.lang.Boolean r3) {
            r1 = this;
            boolean r2 = r2.booleanValue()
            boolean r3 = r3.booleanValue()
            gk.r r0 = com.apple.android.music.utils.B0.f51059a
            com.apple.android.music.model.InvoiceSettingsResponse r0 = new com.apple.android.music.model.InvoiceSettingsResponse
            r0.<init>(r2, r3)
            gk.r r2 = com.apple.android.music.utils.B0.f51059a
            r2.getClass()
            com.apple.android.music.model.InvoiceSettingsResponse$Companion r3 = com.apple.android.music.model.InvoiceSettingsResponse.Companion
            bk.c r3 = r3.serializer()
            java.lang.String r2 = r2.d(r3, r0)
            com.google.gson.Gson r3 = p224kb.t.f62773a
            kb.s r3 = new kb.s
            r3.<init>(r2)
            Mh.a r2 = new Mh.a
            r2.<init>(r3)
            zh.l r3 = p502yh.a.a()
            Mh.m r2 = r2.i(r3)
            com.apple.android.music.common.AppSettingsViewModel$b r3 = new com.apple.android.music.common.AppSettingsViewModel$b
            r3.<init>(r1)
            com.apple.android.music.common.D0 r1 = new com.apple.android.music.common.D0
            r1.<init>()
            com.apple.android.music.common.D0$a r1 = r1.a()
            r2.j(r3, r1)
            return
    }
}
