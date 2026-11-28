package com.apple.android.music.commerce.jsinterface.helper;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.webkit.JavascriptInterface;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus;
import p020ai.q;
import p020ai.r;
import p202ja.a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Telephony {
    private static Telephony instance;
    private Context context;
    private String phoneNumber;

    private Telephony(Context context) {
        this.context = context;
    }

    private String getNetworkOperator() {
        if (getTelephonyService() == null || getTelephonyService().getSimOperator() == null || getTelephonyService().getSimOperator().isEmpty()) {
            return null;
        }
        return getTelephonyService().getSimOperator();
    }

    private TelephonyManager getTelephonyService() {
        return (TelephonyManager) this.context.getSystemService("phone");
    }

    private boolean isSIMReady() {
        return getTelephonyService() != null && getTelephonyService().getSimState() == 5;
    }

    public static Telephony newInstance(Context context) {
        if (instance == null) {
            instance = new Telephony(context);
        }
        return instance;
    }

    @JavascriptInterface
    public String getCarrierCodeName() {
        a1.f60659a.getClass();
        return (String) a1.j().d(a1.f60660b, "");
    }

    @JavascriptInterface
    public String getCarrierNameForDisplay() {
        a1.f60659a.getClass();
        String str = (String) a1.j().d(a1.f60661c, "");
        return !str.isEmpty() ? str : "";
    }

    @JavascriptInterface
    public String getCarrierPartnerStatus() {
        Object objA;
        a1.f60659a.getClass();
        try {
            objA = CarrierStatus.valueOf((String) a1.j().d(a1.f60663e, a1.f60664f));
        } catch (Throwable th2) {
            objA = r.a(th2);
        }
        Object obj = CarrierStatus.UNDEFINED;
        if (objA instanceof q.a) {
            objA = obj;
        }
        return ((CarrierStatus) objA).name();
    }

    @JavascriptInterface
    public String getMobileCountryCode() {
        if (getNetworkOperator() != null) {
            return getNetworkOperator().substring(0, 3);
        }
        return null;
    }

    @JavascriptInterface
    public String getMobileNetworkCode() {
        if (getNetworkOperator() != null) {
            return getNetworkOperator().substring(3);
        }
        return null;
    }

    @JavascriptInterface
    public String getPhoneNumber() {
        String str = this.phoneNumber;
        if (str != null && !str.isEmpty()) {
            return this.phoneNumber;
        }
        if (this.context == null) {
            return null;
        }
        a1.f60659a.getClass();
        String str2 = (String) a1.j().d(a1.f60665g, "");
        if (str2.isEmpty()) {
            return null;
        }
        return str2;
    }

    @JavascriptInterface
    public String getProviderName() {
        if (isSIMReady()) {
            return getTelephonyService().getSimOperatorName();
        }
        return null;
    }

    public void setPhoneNumber(String str) {
        this.phoneNumber = str;
        if (str == null || str.isEmpty() || this.context == null) {
            return;
        }
        a1.f60659a.getClass();
        a1.j().h(a1.f60665g, str);
    }
}
