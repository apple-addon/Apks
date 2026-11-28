package com.apple.android.music.commerce.jsinterface.helper;

import ai.C8540q;
import ai.C8541r;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.webkit.JavascriptInterface;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus;
import p712ja.C19418a1;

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
        C19418a1.f62237a.getClass();
        return (String) C19418a1.m25769j().m25679d(C19418a1.f62238b, "");
    }

    @JavascriptInterface
    public String getCarrierNameForDisplay() {
        C19418a1.f62237a.getClass();
        String str = (String) C19418a1.m25769j().m25679d(C19418a1.f62239c, "");
        return !str.isEmpty() ? str : "";
    }

    @JavascriptInterface
    public String getCarrierPartnerStatus() {
        Object objM11033a;
        C19418a1.f62237a.getClass();
        try {
            objM11033a = CarrierStatus.valueOf((String) C19418a1.m25769j().m25679d(C19418a1.f62241e, C19418a1.f62242f));
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        Object obj = CarrierStatus.UNDEFINED;
        if (objM11033a instanceof C8540q.a) {
            objM11033a = obj;
        }
        return ((CarrierStatus) objM11033a).name();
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
        C19418a1.f62237a.getClass();
        String str2 = (String) C19418a1.m25769j().m25679d(C19418a1.f62243g, "");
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
        C19418a1.f62237a.getClass();
        C19418a1.m25769j().m25683h(C19418a1.f62243g, str);
    }
}
