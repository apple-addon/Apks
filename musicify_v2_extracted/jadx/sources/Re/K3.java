package Re;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K3 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Uf.l0 f17453o = Uf.E.H("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uf.m0 f17454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uf.m0 f17455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uf.w0 f17456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final char[] f17457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f17461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f17462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f17463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f17464k;
    public final String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f17465m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f17466n;

    /* JADX WARN: Multi-variable type inference failed */
    public K3(SharedPreferences sharedPreferences) {
        com.google.android.gms.internal.measurement.O2 o10;
        com.google.android.gms.internal.measurement.P2 p8 = com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        M3 m10 = M3.zza;
        AbstractMap.SimpleImmutableEntry simpleImmutableEntryM = Ei.k0.m(p8, m10);
        com.google.android.gms.internal.measurement.P2 p10 = com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
        M3 m11 = M3.zzb;
        List listAsList = Arrays.asList(simpleImmutableEntryM, Ei.k0.m(p10, m11), Ei.k0.m(com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE, m10), Ei.k0.m(com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS, m10), Ei.k0.m(com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE, m11), Ei.k0.m(com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS, m11), Ei.k0.m(com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS, m11));
        Uf.G.a aVar = new Uf.G.a(listAsList instanceof Collection ? listAsList.size() : 4);
        aVar.e(listAsList);
        Uf.m0 m0VarA = aVar.a(true);
        int i10 = Uf.L.f22705c;
        Uf.w0 w0Var = new Uf.w0("CH");
        this.f17457d = new char[5];
        this.f17454a = m0VarA;
        this.f17456c = w0Var;
        this.f17458e = a(sharedPreferences, "IABTCF_CmpSdkID");
        this.f17461h = a(sharedPreferences, "IABTCF_PolicyVersion");
        this.f17460g = a(sharedPreferences, "IABTCF_gdprApplies");
        this.f17462i = a(sharedPreferences, "IABTCF_PurposeOneTreatment");
        this.f17459f = a(sharedPreferences, "IABTCF_EnableAdvertiserConsentMode");
        this.f17463j = d(sharedPreferences, "IABTCF_PublisherCC");
        Uf.G.a aVarA = Uf.G.a();
        Uf.z0 it = m0VarA.keySet().iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.P2 p11 = (com.google.android.gms.internal.measurement.P2) it.next();
            String strD = d(sharedPreferences, "IABTCF_PublisherRestrictions" + p11.a());
            if (TextUtils.isEmpty(strD) || strD.length() < 755) {
                o10 = com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_UNDEFINED;
            } else {
                int iDigit = Character.digit(strD.charAt(754), 10);
                o10 = (iDigit < 0 || iDigit > com.google.android.gms.internal.measurement.O2.values().length) ? com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_NOT_ALLOWED : iDigit != 0 ? iDigit != 1 ? iDigit != 2 ? com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_UNDEFINED : com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST : com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_REQUIRE_CONSENT : com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_NOT_ALLOWED;
            }
            aVarA.d(p11, o10);
        }
        this.f17455b = aVarA.a(true);
        this.f17464k = d(sharedPreferences, "IABTCF_PurposeConsents");
        String strD2 = d(sharedPreferences, "IABTCF_VendorConsents");
        if (TextUtils.isEmpty(strD2) || strD2.length() < 755) {
            this.f17465m = false;
        } else {
            this.f17465m = strD2.charAt(754) == '1';
        }
        this.l = d(sharedPreferences, "IABTCF_PurposeLegitimateInterests");
        String strD3 = d(sharedPreferences, "IABTCF_VendorLegitimateInterests");
        if (TextUtils.isEmpty(strD3) || strD3.length() < 755) {
            this.f17466n = false;
        } else {
            this.f17466n = strD3.charAt(754) == '1';
        }
        this.f17457d[0] = '2';
        int i11 = 1;
        while (true) {
            char[] cArr = this.f17457d;
            if (i11 <= cArr.length) {
                return;
            }
            cArr[i11] = '0';
            i11++;
        }
    }

    public static int a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    public static int b(com.google.android.gms.internal.measurement.P2 p8) {
        if (p8 == com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (p8 == com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (p8 == com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return p8 == com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    public static String d(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public final com.google.android.gms.internal.measurement.O2 c(com.google.android.gms.internal.measurement.P2 p8) {
        Object obj = com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_UNDEFINED;
        Object obj2 = this.f17455b.get(p8);
        if (obj2 != null) {
            obj = obj2;
        }
        return (com.google.android.gms.internal.measurement.O2) obj;
    }

    public final String e(com.google.android.gms.internal.measurement.P2 p8) {
        String str = this.f17464k;
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str) || str.length() < p8.a()) ? "0" : String.valueOf(str.charAt(p8.a() - 1));
        String str2 = this.l;
        if (!TextUtils.isEmpty(str2) && str2.length() >= p8.a()) {
            strValueOf = String.valueOf(str2.charAt(p8.a() - 1));
        }
        return A.c.d(strValueOf2, strValueOf);
    }

    public final boolean f(com.google.android.gms.internal.measurement.P2 p8) {
        int iB = b(p8);
        boolean z10 = this.f17465m;
        char[] cArr = this.f17457d;
        if (!z10) {
            if (iB > 0 && cArr[iB] != '2') {
                cArr[iB] = '4';
            }
            return false;
        }
        String str = this.f17464k;
        if (str.length() < p8.a()) {
            if (iB > 0 && cArr[iB] != '2') {
                cArr[iB] = '0';
            }
            return false;
        }
        boolean z11 = str.charAt(p8.a() - 1) == '1';
        if (iB > 0 && cArr[iB] != '2') {
            cArr[iB] = z11 ? '1' : '6';
        }
        return z11;
    }

    public final boolean g(com.google.android.gms.internal.measurement.P2 p8) {
        int iB = b(p8);
        boolean z10 = this.f17466n;
        char[] cArr = this.f17457d;
        if (!z10) {
            if (iB > 0 && cArr[iB] != '2') {
                cArr[iB] = '5';
            }
            return false;
        }
        String str = this.l;
        if (str.length() < p8.a()) {
            if (iB > 0 && cArr[iB] != '2') {
                cArr[iB] = '0';
            }
            return false;
        }
        boolean z11 = str.charAt(p8.a() - 1) == '1';
        if (iB > 0 && cArr[iB] != '2') {
            cArr[iB] = z11 ? '1' : '7';
        }
        return z11;
    }

    public final boolean h(com.google.android.gms.internal.measurement.P2 p8) {
        int iB = b(p8);
        char[] cArr = this.f17457d;
        if (iB > 0 && (this.f17460g != 1 || this.f17459f != 1)) {
            cArr[iB] = '2';
        }
        if (c(p8) == com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            if (iB > 0 && cArr[iB] != '2') {
                cArr[iB] = '3';
                return false;
            }
        } else {
            if (p8 == com.google.android.gms.internal.measurement.P2.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE && this.f17462i == 1 && this.f17456c.f22900d.equals(this.f17463j)) {
                if (iB > 0 && cArr[iB] != '2') {
                    cArr[iB] = '1';
                }
                return true;
            }
            Uf.m0 m0Var = this.f17454a;
            if (m0Var.containsKey(p8)) {
                M3 m10 = (M3) m0Var.get(p8);
                if (m10 != null) {
                    int iOrdinal = m10.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1) {
                            if (iOrdinal == 2) {
                                return c(p8) == com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST ? g(p8) : f(p8);
                            }
                            if (iOrdinal == 3) {
                                return c(p8) == com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_REQUIRE_CONSENT ? f(p8) : g(p8);
                            }
                            if (iB > 0 && cArr[iB] != '2') {
                                cArr[iB] = '0';
                                return false;
                            }
                        } else {
                            if (c(p8) != com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                                return g(p8);
                            }
                            if (iB > 0 && cArr[iB] != '2') {
                                cArr[iB] = '8';
                                return false;
                            }
                        }
                    } else {
                        if (c(p8) != com.google.android.gms.internal.measurement.O2.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                            return f(p8);
                        }
                        if (iB > 0 && cArr[iB] != '2') {
                            cArr[iB] = '8';
                        }
                    }
                } else if (iB > 0 && cArr[iB] != '2') {
                    cArr[iB] = '0';
                    return false;
                }
            } else if (iB > 0 && cArr[iB] != '2') {
                cArr[iB] = '0';
                return false;
            }
        }
        return false;
    }
}
