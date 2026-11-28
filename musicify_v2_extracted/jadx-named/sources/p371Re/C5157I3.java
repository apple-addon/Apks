package p371Re;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: Re.I3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5157I3 {

    /* JADX INFO: renamed from: a */
    public final HashMap f17662a;

    public C5157I3(Map<String, String> map) {
        HashMap map2 = new HashMap();
        this.f17662a = map2;
        map2.putAll(map);
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m7480a() {
        C5202S<Boolean> c5202s = C5153I.f17601k1;
        boolean zBooleanValue = c5202s.m7600a(null).booleanValue();
        HashMap map = this.f17662a;
        if (!zBooleanValue ? "1".equals(map.get("GoogleConsent")) && "1".equals(map.get("gdprApplies")) && "1".equals(map.get("EnableAdvertiserConsentMode")) : "1".equals(map.get("gdprApplies")) && "1".equals(map.get("EnableAdvertiserConsentMode"))) {
            return Bundle.EMPTY;
        }
        if (!c5202s.m7600a(null).booleanValue()) {
            return m7484e();
        }
        if (map.get("Version") == null) {
            return m7484e();
        }
        if (m7483d() < 0) {
            return Bundle.EMPTY;
        }
        Bundle bundle = new Bundle();
        String str = "denied";
        bundle.putString(C5387y1.a.AD_STORAGE.zze, Objects.equals(map.get("AuthorizePurpose1"), "1") ? "granted" : "denied");
        bundle.putString(C5387y1.a.AD_PERSONALIZATION.zze, (Objects.equals(map.get("AuthorizePurpose3"), "1") && Objects.equals(map.get("AuthorizePurpose4"), "1")) ? "granted" : "denied");
        if (m7483d() >= 4) {
            String str2 = C5387y1.a.AD_USER_DATA.zze;
            if (Objects.equals(map.get("AuthorizePurpose1"), "1") && Objects.equals(map.get("AuthorizePurpose7"), "1")) {
                str = "granted";
            }
            bundle.putString(str2, str);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public final String m7481b() {
        int i10;
        HashMap map = this.f17662a;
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
        int iM7483d = m7483d();
        if (iM7483d < 0 || iM7483d > 63) {
            sb2.append("0");
        } else {
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iM7483d));
        }
        int i11 = "1".equals(map.get("gdprApplies")) ? 2 : 0;
        int i12 = i11 | 4;
        if ("1".equals(map.get("EnableAdvertiserConsentMode"))) {
            i12 = i11 | 12;
        }
        sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i12));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public final String m7482c() {
        StringBuilder sb2 = new StringBuilder();
        C6809l0 c6809l0 = C5167K3.f17677o;
        int i10 = c6809l0.f23114d;
        int i11 = 0;
        while (i11 < i10) {
            Object obj = c6809l0.get(i11);
            i11++;
            String str = (String) obj;
            HashMap map = this.f17662a;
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

    /* JADX INFO: renamed from: d */
    public final int m7483d() {
        try {
            String str = (String) this.f17662a.get("PolicyVersion");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Bundle m7484e() {
        HashMap map = this.f17662a;
        if (!"1".equals(map.get("GoogleConsent"))) {
            return Bundle.EMPTY;
        }
        int iM7483d = m7483d();
        if (iM7483d < 0) {
            return Bundle.EMPTY;
        }
        String str = (String) map.get("PurposeConsents");
        if (TextUtils.isEmpty(str)) {
            return Bundle.EMPTY;
        }
        Bundle bundle = new Bundle();
        String str2 = "denied";
        if (str.length() > 0) {
            bundle.putString(C5387y1.a.AD_STORAGE.zze, str.charAt(0) == '1' ? "granted" : "denied");
        }
        if (str.length() > 3) {
            bundle.putString(C5387y1.a.AD_PERSONALIZATION.zze, (str.charAt(2) == '1' && str.charAt(3) == '1') ? "granted" : "denied");
        }
        if (str.length() > 6 && iM7483d >= 4) {
            String str3 = C5387y1.a.AD_USER_DATA.zze;
            if (str.charAt(0) == '1' && str.charAt(6) == '1') {
                str2 = "granted";
            }
            bundle.putString(str3, str2);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5157I3) {
            return m7482c().equalsIgnoreCase(((C5157I3) obj).m7482c());
        }
        return false;
    }

    public final int hashCode() {
        return m7482c().hashCode();
    }

    public final String toString() {
        return m7482c();
    }
}
