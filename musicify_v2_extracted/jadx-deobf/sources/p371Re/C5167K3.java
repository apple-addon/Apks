package p371Re;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.EnumC17031O2;
import com.google.android.gms.internal.measurement.EnumC17038P2;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import p000A.C0002c;
import p106Ei.C1151k0;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6767G;
import p434Uf.AbstractC6772L;
import p434Uf.AbstractC6837z0;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p434Uf.C6831w0;

/* JADX INFO: renamed from: Re.K3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5167K3 {

    /* JADX INFO: renamed from: o */
    public static final C6809l0 f17677o = AbstractC6765E.m9121H("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");

    /* JADX INFO: renamed from: a */
    public final C6811m0 f17678a;

    /* JADX INFO: renamed from: b */
    public final C6811m0 f17679b;

    /* JADX INFO: renamed from: c */
    public final C6831w0 f17680c;

    /* JADX INFO: renamed from: d */
    public final char[] f17681d;

    /* JADX INFO: renamed from: e */
    public final int f17682e;

    /* JADX INFO: renamed from: f */
    public final int f17683f;

    /* JADX INFO: renamed from: g */
    public final int f17684g;

    /* JADX INFO: renamed from: h */
    public final int f17685h;

    /* JADX INFO: renamed from: i */
    public final int f17686i;

    /* JADX INFO: renamed from: j */
    public final String f17687j;

    /* JADX INFO: renamed from: k */
    public final String f17688k;

    /* JADX INFO: renamed from: l */
    public final String f17689l;

    /* JADX INFO: renamed from: m */
    public final boolean f17690m;

    /* JADX INFO: renamed from: n */
    public final boolean f17691n;

    /* JADX WARN: Multi-variable type inference failed */
    public C5167K3(SharedPreferences sharedPreferences) {
        EnumC17031O2 enumC17031O2;
        EnumC17038P2 enumC17038P2 = EnumC17038P2.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        EnumC5177M3 enumC5177M3 = EnumC5177M3.zza;
        AbstractMap.SimpleImmutableEntry simpleImmutableEntryM1890m = C1151k0.m1890m(enumC17038P2, enumC5177M3);
        EnumC17038P2 enumC17038P3 = EnumC17038P2.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
        EnumC5177M3 enumC5177M4 = EnumC5177M3.zzb;
        List listAsList = Arrays.asList(simpleImmutableEntryM1890m, C1151k0.m1890m(enumC17038P3, enumC5177M4), C1151k0.m1890m(EnumC17038P2.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE, enumC5177M3), C1151k0.m1890m(EnumC17038P2.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS, enumC5177M3), C1151k0.m1890m(EnumC17038P2.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE, enumC5177M4), C1151k0.m1890m(EnumC17038P2.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS, enumC5177M4), C1151k0.m1890m(EnumC17038P2.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS, enumC5177M4));
        AbstractC6767G.a aVar = new AbstractC6767G.a(listAsList instanceof Collection ? listAsList.size() : 4);
        aVar.mo9099e(listAsList);
        C6811m0 c6811m0M9136a = aVar.m9136a(true);
        int i10 = AbstractC6772L.f22997c;
        C6831w0 c6831w0 = new C6831w0("CH");
        this.f17681d = new char[5];
        this.f17678a = c6811m0M9136a;
        this.f17680c = c6831w0;
        this.f17682e = m7501a(sharedPreferences, "IABTCF_CmpSdkID");
        this.f17685h = m7501a(sharedPreferences, "IABTCF_PolicyVersion");
        this.f17684g = m7501a(sharedPreferences, "IABTCF_gdprApplies");
        this.f17686i = m7501a(sharedPreferences, "IABTCF_PurposeOneTreatment");
        this.f17683f = m7501a(sharedPreferences, "IABTCF_EnableAdvertiserConsentMode");
        this.f17687j = m7503d(sharedPreferences, "IABTCF_PublisherCC");
        AbstractC6767G.a aVarM9131a = AbstractC6767G.m9131a();
        AbstractC6837z0 it = c6811m0M9136a.keySet().iterator();
        while (it.hasNext()) {
            EnumC17038P2 enumC17038P4 = (EnumC17038P2) it.next();
            String strM7503d = m7503d(sharedPreferences, "IABTCF_PublisherRestrictions" + enumC17038P4.m21223a());
            if (TextUtils.isEmpty(strM7503d) || strM7503d.length() < 755) {
                enumC17031O2 = EnumC17031O2.PURPOSE_RESTRICTION_UNDEFINED;
            } else {
                int iDigit = Character.digit(strM7503d.charAt(754), 10);
                enumC17031O2 = (iDigit < 0 || iDigit > EnumC17031O2.values().length) ? EnumC17031O2.PURPOSE_RESTRICTION_NOT_ALLOWED : iDigit != 0 ? iDigit != 1 ? iDigit != 2 ? EnumC17031O2.PURPOSE_RESTRICTION_UNDEFINED : EnumC17031O2.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST : EnumC17031O2.PURPOSE_RESTRICTION_REQUIRE_CONSENT : EnumC17031O2.PURPOSE_RESTRICTION_NOT_ALLOWED;
            }
            aVarM9131a.mo9098d(enumC17038P4, enumC17031O2);
        }
        this.f17679b = aVarM9131a.m9136a(true);
        this.f17688k = m7503d(sharedPreferences, "IABTCF_PurposeConsents");
        String strM7503d2 = m7503d(sharedPreferences, "IABTCF_VendorConsents");
        if (TextUtils.isEmpty(strM7503d2) || strM7503d2.length() < 755) {
            this.f17690m = false;
        } else {
            this.f17690m = strM7503d2.charAt(754) == '1';
        }
        this.f17689l = m7503d(sharedPreferences, "IABTCF_PurposeLegitimateInterests");
        String strM7503d3 = m7503d(sharedPreferences, "IABTCF_VendorLegitimateInterests");
        if (TextUtils.isEmpty(strM7503d3) || strM7503d3.length() < 755) {
            this.f17691n = false;
        } else {
            this.f17691n = strM7503d3.charAt(754) == '1';
        }
        this.f17681d[0] = '2';
        int i11 = 1;
        while (true) {
            char[] cArr = this.f17681d;
            if (i11 <= cArr.length) {
                return;
            }
            cArr[i11] = '0';
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m7501a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m7502b(EnumC17038P2 enumC17038P2) {
        if (enumC17038P2 == EnumC17038P2.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (enumC17038P2 == EnumC17038P2.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (enumC17038P2 == EnumC17038P2.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return enumC17038P2 == EnumC17038P2.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    /* JADX INFO: renamed from: d */
    public static String m7503d(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public final EnumC17031O2 m7504c(EnumC17038P2 enumC17038P2) {
        Object obj = EnumC17031O2.PURPOSE_RESTRICTION_UNDEFINED;
        Object obj2 = this.f17679b.get(enumC17038P2);
        if (obj2 != null) {
            obj = obj2;
        }
        return (EnumC17031O2) obj;
    }

    /* JADX INFO: renamed from: e */
    public final String m7505e(EnumC17038P2 enumC17038P2) {
        String str = this.f17688k;
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str) || str.length() < enumC17038P2.m21223a()) ? "0" : String.valueOf(str.charAt(enumC17038P2.m21223a() - 1));
        String str2 = this.f17689l;
        if (!TextUtils.isEmpty(str2) && str2.length() >= enumC17038P2.m21223a()) {
            strValueOf = String.valueOf(str2.charAt(enumC17038P2.m21223a() - 1));
        }
        return C0002c.m10d(strValueOf2, strValueOf);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m7506f(EnumC17038P2 enumC17038P2) {
        int iM7502b = m7502b(enumC17038P2);
        boolean z10 = this.f17690m;
        char[] cArr = this.f17681d;
        if (!z10) {
            if (iM7502b > 0 && cArr[iM7502b] != '2') {
                cArr[iM7502b] = '4';
            }
            return false;
        }
        String str = this.f17688k;
        if (str.length() < enumC17038P2.m21223a()) {
            if (iM7502b > 0 && cArr[iM7502b] != '2') {
                cArr[iM7502b] = '0';
            }
            return false;
        }
        boolean z11 = str.charAt(enumC17038P2.m21223a() - 1) == '1';
        if (iM7502b > 0 && cArr[iM7502b] != '2') {
            cArr[iM7502b] = z11 ? '1' : '6';
        }
        return z11;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m7507g(EnumC17038P2 enumC17038P2) {
        int iM7502b = m7502b(enumC17038P2);
        boolean z10 = this.f17691n;
        char[] cArr = this.f17681d;
        if (!z10) {
            if (iM7502b > 0 && cArr[iM7502b] != '2') {
                cArr[iM7502b] = '5';
            }
            return false;
        }
        String str = this.f17689l;
        if (str.length() < enumC17038P2.m21223a()) {
            if (iM7502b > 0 && cArr[iM7502b] != '2') {
                cArr[iM7502b] = '0';
            }
            return false;
        }
        boolean z11 = str.charAt(enumC17038P2.m21223a() - 1) == '1';
        if (iM7502b > 0 && cArr[iM7502b] != '2') {
            cArr[iM7502b] = z11 ? '1' : '7';
        }
        return z11;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7508h(EnumC17038P2 enumC17038P2) {
        int iM7502b = m7502b(enumC17038P2);
        char[] cArr = this.f17681d;
        if (iM7502b > 0 && (this.f17684g != 1 || this.f17683f != 1)) {
            cArr[iM7502b] = '2';
        }
        if (m7504c(enumC17038P2) == EnumC17031O2.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            if (iM7502b > 0 && cArr[iM7502b] != '2') {
                cArr[iM7502b] = '3';
                return false;
            }
        } else {
            if (enumC17038P2 == EnumC17038P2.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE && this.f17686i == 1 && this.f17680c.f23192d.equals(this.f17687j)) {
                if (iM7502b > 0 && cArr[iM7502b] != '2') {
                    cArr[iM7502b] = '1';
                }
                return true;
            }
            C6811m0 c6811m0 = this.f17678a;
            if (c6811m0.containsKey(enumC17038P2)) {
                EnumC5177M3 enumC5177M3 = (EnumC5177M3) c6811m0.get(enumC17038P2);
                if (enumC5177M3 != null) {
                    int iOrdinal = enumC5177M3.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1) {
                            if (iOrdinal == 2) {
                                return m7504c(enumC17038P2) == EnumC17031O2.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST ? m7507g(enumC17038P2) : m7506f(enumC17038P2);
                            }
                            if (iOrdinal == 3) {
                                return m7504c(enumC17038P2) == EnumC17031O2.PURPOSE_RESTRICTION_REQUIRE_CONSENT ? m7506f(enumC17038P2) : m7507g(enumC17038P2);
                            }
                            if (iM7502b > 0 && cArr[iM7502b] != '2') {
                                cArr[iM7502b] = '0';
                                return false;
                            }
                        } else {
                            if (m7504c(enumC17038P2) != EnumC17031O2.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                                return m7507g(enumC17038P2);
                            }
                            if (iM7502b > 0 && cArr[iM7502b] != '2') {
                                cArr[iM7502b] = '8';
                                return false;
                            }
                        }
                    } else {
                        if (m7504c(enumC17038P2) != EnumC17031O2.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                            return m7506f(enumC17038P2);
                        }
                        if (iM7502b > 0 && cArr[iM7502b] != '2') {
                            cArr[iM7502b] = '8';
                        }
                    }
                } else if (iM7502b > 0 && cArr[iM7502b] != '2') {
                    cArr[iM7502b] = '0';
                    return false;
                }
            } else if (iM7502b > 0 && cArr[iM7502b] != '2') {
                cArr[iM7502b] = '0';
                return false;
            }
        }
        return false;
    }
}
