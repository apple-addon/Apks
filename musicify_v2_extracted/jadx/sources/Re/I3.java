package Re;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f17438a;

    public I3(Map<String, String> map) {
        HashMap map2 = new HashMap();
        this.f17438a = map2;
        map2.putAll(map);
    }

    public final Bundle a() {
        S<Boolean> s10 = I.f17380k1;
        boolean zBooleanValue = s10.a(null).booleanValue();
        HashMap map = this.f17438a;
        if (!zBooleanValue ? "1".equals(map.get("GoogleConsent")) && "1".equals(map.get("gdprApplies")) && "1".equals(map.get("EnableAdvertiserConsentMode")) : "1".equals(map.get("gdprApplies")) && "1".equals(map.get("EnableAdvertiserConsentMode"))) {
            return Bundle.EMPTY;
        }
        if (!s10.a(null).booleanValue()) {
            return e();
        }
        if (map.get("Version") == null) {
            return e();
        }
        if (d() < 0) {
            return Bundle.EMPTY;
        }
        Bundle bundle = new Bundle();
        String str = "denied";
        bundle.putString(C2007y1.a.AD_STORAGE.zze, Objects.equals(map.get("AuthorizePurpose1"), "1") ? "granted" : "denied");
        bundle.putString(C2007y1.a.AD_PERSONALIZATION.zze, (Objects.equals(map.get("AuthorizePurpose3"), "1") && Objects.equals(map.get("AuthorizePurpose4"), "1")) ? "granted" : "denied");
        if (d() >= 4) {
            String str2 = C2007y1.a.AD_USER_DATA.zze;
            if (Objects.equals(map.get("AuthorizePurpose1"), "1") && Objects.equals(map.get("AuthorizePurpose7"), "1")) {
                str = "granted";
            }
            bundle.putString(str2, str);
        }
        return bundle;
    }

    public final String b() {
        int i10;
        HashMap map = this.f17438a;
        StringBuilder sb2 = new StringBuilder("1");
        try {
            String str = (String) map.get("CmpSdkID");
            i10 = !TextUtils.isEmpty(str) ? Integer.parseInt(str) : -1;
        } catch (NumberFormatException unused) {
        }
        if (i10 < 0 || i10 > 4095) {
            sb2.append("00");
        } else {
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt((i10 >> 6) & 63));
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i10 & 63));
        }
        int iD = d();
        if (iD < 0 || iD > 63) {
            sb2.append("0");
        } else {
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iD));
        }
        int i11 = "1".equals(map.get("gdprApplies")) ? 2 : 0;
        int i12 = i11 | 4;
        if ("1".equals(map.get("EnableAdvertiserConsentMode"))) {
            i12 = i11 | 12;
        }
        sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i12));
        return sb2.toString();
    }

    public final String c() {
        StringBuilder sb2 = new StringBuilder();
        Uf.l0 l0Var = K3.f17453o;
        int i10 = l0Var.f22822d;
        int i11 = 0;
        while (i11 < i10) {
            Object obj = l0Var.get(i11);
            i11++;
            String str = (String) obj;
            HashMap map = this.f17438a;
            if (map.containsKey(str)) {
                if (sb2.length() > 0) {
                    sb2.append(";");
                }
                sb2.append(str);
                sb2.append("=");
                sb2.append((String) map.get(str));
            }
        }
        return sb2.toString();
    }

    public final int d() {
        try {
            String str = (String) this.f17438a.get("PolicyVersion");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public final Bundle e() {
        HashMap map = this.f17438a;
        if (!"1".equals(map.get("GoogleConsent"))) {
            return Bundle.EMPTY;
        }
        int iD = d();
        if (iD < 0) {
            return Bundle.EMPTY;
        }
        String str = (String) map.get("PurposeConsents");
        if (TextUtils.isEmpty(str)) {
            return Bundle.EMPTY;
        }
        Bundle bundle = new Bundle();
        String str2 = "denied";
        if (str.length() > 0) {
            bundle.putString(C2007y1.a.AD_STORAGE.zze, str.charAt(0) == '1' ? "granted" : "denied");
        }
        if (str.length() > 3) {
            bundle.putString(C2007y1.a.AD_PERSONALIZATION.zze, (str.charAt(2) == '1' && str.charAt(3) == '1') ? "granted" : "denied");
        }
        if (str.length() > 6 && iD >= 4) {
            String str3 = C2007y1.a.AD_USER_DATA.zze;
            if (str.charAt(0) == '1' && str.charAt(6) == '1') {
                str2 = "granted";
            }
            bundle.putString(str3, str2);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof I3) {
            return c().equalsIgnoreCase(((I3) obj).c());
        }
        return false;
    }

    public final int hashCode() {
        return c().hashCode();
    }

    public final String toString() {
        return c();
    }
}
