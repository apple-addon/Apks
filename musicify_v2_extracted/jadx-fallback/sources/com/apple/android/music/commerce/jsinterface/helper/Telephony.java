package com.apple.android.music.commerce.jsinterface.helper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Telephony {
    private static com.apple.android.music.commerce.jsinterface.helper.Telephony instance;
    private android.content.Context context;
    private java.lang.String phoneNumber;

    private Telephony(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.context = r1
            return
    }

    private java.lang.String getNetworkOperator() {
            r1 = this;
            android.telephony.TelephonyManager r0 = r1.getTelephonyService()
            if (r0 == 0) goto L27
            android.telephony.TelephonyManager r0 = r1.getTelephonyService()
            java.lang.String r0 = r0.getSimOperator()
            if (r0 == 0) goto L27
            android.telephony.TelephonyManager r0 = r1.getTelephonyService()
            java.lang.String r0 = r0.getSimOperator()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L27
            android.telephony.TelephonyManager r1 = r1.getTelephonyService()
            java.lang.String r1 = r1.getSimOperator()
            return r1
        L27:
            r1 = 0
            return r1
    }

    private android.telephony.TelephonyManager getTelephonyService() {
            r1 = this;
            android.content.Context r1 = r1.context
            java.lang.String r0 = "phone"
            java.lang.Object r1 = r1.getSystemService(r0)
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1
            return r1
    }

    private boolean isSIMReady() {
            r2 = this;
            android.telephony.TelephonyManager r0 = r2.getTelephonyService()
            r1 = 0
            if (r0 == 0) goto L14
            android.telephony.TelephonyManager r2 = r2.getTelephonyService()
            int r2 = r2.getSimState()
            r0 = 5
            if (r2 != r0) goto L14
            r2 = 1
            return r2
        L14:
            return r1
    }

    public static com.apple.android.music.commerce.jsinterface.helper.Telephony newInstance(android.content.Context r1) {
            com.apple.android.music.commerce.jsinterface.helper.Telephony r0 = com.apple.android.music.commerce.jsinterface.helper.Telephony.instance
            if (r0 != 0) goto Lb
            com.apple.android.music.commerce.jsinterface.helper.Telephony r0 = new com.apple.android.music.commerce.jsinterface.helper.Telephony
            r0.<init>(r1)
            com.apple.android.music.commerce.jsinterface.helper.Telephony.instance = r0
        Lb:
            com.apple.android.music.commerce.jsinterface.helper.Telephony r1 = com.apple.android.music.commerce.jsinterface.helper.Telephony.instance
            return r1
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getCarrierCodeName() {
            r2 = this;
            ja.a1 r2 = p202ja.a1.f60659a
            r2.getClass()
            ja.E0 r2 = p202ja.a1.j()
            O2.e$a<java.lang.String> r0 = p202ja.a1.f60660b
            java.lang.String r1 = ""
            java.lang.Object r2 = r2.d(r0, r1)
            java.lang.String r2 = (java.lang.String) r2
            return r2
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getCarrierNameForDisplay() {
            r2 = this;
            ja.a1 r2 = p202ja.a1.f60659a
            r2.getClass()
            ja.E0 r2 = p202ja.a1.j()
            O2.e$a<java.lang.String> r0 = p202ja.a1.f60661c
            java.lang.String r1 = ""
            java.lang.Object r2 = r2.d(r0, r1)
            java.lang.String r2 = (java.lang.String) r2
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L1a
            return r2
        L1a:
            return r1
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getCarrierPartnerStatus() {
            r2 = this;
            ja.a1 r2 = p202ja.a1.f60659a
            r2.getClass()
            ja.E0 r2 = p202ja.a1.j()
            O2.e$a<java.lang.String> r0 = p202ja.a1.f60663e
            java.lang.String r1 = p202ja.a1.f60664f
            java.lang.Object r2 = r2.d(r0, r1)
            java.lang.String r2 = (java.lang.String) r2
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r2 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.valueOf(r2)     // Catch: java.lang.Throwable -> L18
            goto L1d
        L18:
            r2 = move-exception
            ai.q$a r2 = p020ai.r.a(r2)
        L1d:
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r0 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.UNDEFINED
            boolean r1 = r2 instanceof ai.q.a
            if (r1 == 0) goto L24
            r2 = r0
        L24:
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r2 = (com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus) r2
            java.lang.String r2 = r2.name()
            return r2
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getMobileCountryCode() {
            r2 = this;
            java.lang.String r0 = r2.getNetworkOperator()
            if (r0 == 0) goto L11
            java.lang.String r2 = r2.getNetworkOperator()
            r0 = 0
            r1 = 3
            java.lang.String r2 = r2.substring(r0, r1)
            return r2
        L11:
            r2 = 0
            return r2
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getMobileNetworkCode() {
            r1 = this;
            java.lang.String r0 = r1.getNetworkOperator()
            if (r0 == 0) goto L10
            java.lang.String r1 = r1.getNetworkOperator()
            r0 = 3
            java.lang.String r1 = r1.substring(r0)
            return r1
        L10:
            r1 = 0
            return r1
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getPhoneNumber() {
            r2 = this;
            java.lang.String r0 = r2.phoneNumber
            if (r0 == 0) goto Ld
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld
            java.lang.String r2 = r2.phoneNumber
            return r2
        Ld:
            android.content.Context r2 = r2.context
            if (r2 == 0) goto L2c
            ja.a1 r2 = p202ja.a1.f60659a
            r2.getClass()
            ja.E0 r2 = p202ja.a1.j()
            O2.e$a<java.lang.String> r0 = p202ja.a1.f60665g
            java.lang.String r1 = ""
            java.lang.Object r2 = r2.d(r0, r1)
            java.lang.String r2 = (java.lang.String) r2
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L2b
            goto L2c
        L2b:
            return r2
        L2c:
            r2 = 0
            return r2
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getProviderName() {
            r1 = this;
            boolean r0 = r1.isSIMReady()
            if (r0 == 0) goto Lf
            android.telephony.TelephonyManager r1 = r1.getTelephonyService()
            java.lang.String r1 = r1.getSimOperatorName()
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public void setPhoneNumber(java.lang.String r2) {
            r1 = this;
            r1.phoneNumber = r2
            if (r2 == 0) goto L1c
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L1c
            android.content.Context r1 = r1.context
            if (r1 == 0) goto L1c
            ja.a1 r1 = p202ja.a1.f60659a
            r1.getClass()
            ja.E0 r1 = p202ja.a1.j()
            O2.e$a<java.lang.String> r0 = p202ja.a1.f60665g
            r1.h(r0, r2)
        L1c:
            return
    }
}
