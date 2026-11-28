package com.google.android.gms.internal.cast;

import android.os.Bundle;
import android.text.TextUtils;
import java.math.BigInteger;
import java.util.Map;
import p146ge.C4993b;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4993b f52909d = new C4993b("ApplicationAnalyticsUtils", null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f52910e = "22.2.0";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f52912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f52913c;

    public G2(String str, Bundle bundle) {
        this.f52911a = str;
        this.f52912b = H.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.f52913c = H.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0052  */
    /* JADX WARN: Code duplicated, block: B:8:0x0029  */
    public final C4436k3 a(C4506t2 c4506t2, int i10) {
        int iIntValue;
        int iIntValue2;
        C4428j3 c4428j3B = b(c4506t2);
        C4364b3 c4364b3Q = C4372c3.q(c4428j3B.h());
        Map map = this.f52913c;
        if (map != null) {
            Integer numValueOf = Integer.valueOf(i10);
            if (map.containsKey(numValueOf)) {
                Integer num = (Integer) map.get(numValueOf);
                C5538m.h(num);
                iIntValue = num.intValue();
            } else {
                iIntValue = i10 + 10000;
            }
        } else {
            iIntValue = i10 + 10000;
        }
        c4364b3Q.e();
        ((C4372c3) c4364b3Q.f52922b).v(iIntValue);
        Map map2 = this.f52912b;
        if (map2 != null) {
            Integer numValueOf2 = Integer.valueOf(i10);
            if (map2.containsKey(numValueOf2)) {
                Integer num2 = (Integer) map2.get(numValueOf2);
                C5538m.h(num2);
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = i10 + 10000;
            }
        } else {
            iIntValue2 = i10 + 10000;
        }
        c4364b3Q.e();
        ((C4372c3) c4364b3Q.f52922b).w(iIntValue2);
        c4428j3B.i((C4372c3) c4364b3Q.g());
        return (C4436k3) c4428j3B.g();
    }

    public final C4428j3 b(C4506t2 c4506t2) {
        int i10;
        long jLongValue;
        C4428j3 c4428j3Q = C4436k3.q();
        long j10 = c4506t2.f53297d;
        c4428j3Q.e();
        ((C4436k3) c4428j3Q.f52922b).s(j10);
        int i11 = c4506t2.f53298e;
        c4506t2.f53298e = i11 + 1;
        c4428j3Q.e();
        ((C4436k3) c4428j3Q.f52922b).y(i11);
        String str = c4506t2.f53296c;
        if (str != null) {
            c4428j3Q.e();
            ((C4436k3) c4428j3Q.f52922b).x(str);
        }
        C4390e5 c4390e5P = C4398f5.p();
        if (!TextUtils.isEmpty(c4506t2.f53301h)) {
            String str2 = c4506t2.f53301h;
            c4428j3Q.e();
            ((C4436k3) c4428j3Q.f52922b).t(str2);
            String str3 = c4506t2.f53301h;
            c4390e5P.e();
            ((C4398f5) c4390e5P.f52922b).q(str3);
        }
        if (!TextUtils.isEmpty(c4506t2.f53302i)) {
            String str4 = c4506t2.f53302i;
            c4390e5P.e();
            ((C4398f5) c4390e5P.f52922b).r(str4);
        }
        if (!TextUtils.isEmpty(c4506t2.f53303j)) {
            String str5 = c4506t2.f53303j;
            c4390e5P.e();
            ((C4398f5) c4390e5P.f52922b).s(str5);
        }
        if (!TextUtils.isEmpty(c4506t2.f53304k)) {
            String str6 = c4506t2.f53304k;
            c4390e5P.e();
            ((C4398f5) c4390e5P.f52922b).t(str6);
        }
        if (!TextUtils.isEmpty(c4506t2.l)) {
            String str7 = c4506t2.l;
            c4390e5P.e();
            ((C4398f5) c4390e5P.f52922b).u(str7);
        }
        if (!TextUtils.isEmpty(c4506t2.f53305m)) {
            String str8 = c4506t2.f53305m;
            c4390e5P.e();
            ((C4398f5) c4390e5P.f52922b).v(str8);
        }
        int i12 = c4506t2.f53306n;
        if (i12 != 1) {
            i10 = 3;
            if (i12 != 2) {
                if (i12 != 3) {
                    i10 = 5;
                    if (i12 != 4) {
                        i10 = i12 != 5 ? 1 : 6;
                    }
                } else {
                    i10 = 4;
                }
            }
        } else {
            i10 = 2;
        }
        c4390e5P.e();
        ((C4398f5) c4390e5P.f52922b).w(i10);
        C4398f5 c4398f5 = (C4398f5) c4390e5P.g();
        c4428j3Q.e();
        ((C4436k3) c4428j3Q.f52922b).D(c4398f5);
        Y2 y2P = Z2.p();
        y2P.e();
        ((Z2) y2P.f52922b).r(f52910e);
        y2P.e();
        ((Z2) y2P.f52922b).q(this.f52911a);
        Z2 z10 = (Z2) y2P.g();
        c4428j3Q.e();
        ((C4436k3) c4428j3Q.f52922b).B(z10);
        C4364b3 c4364b3P = C4372c3.p();
        if (c4506t2.f53295b != null) {
            G3 g3P = H3.p();
            String str9 = c4506t2.f53295b;
            g3P.e();
            ((H3) g3P.f52922b).q(str9);
            H3 h3 = (H3) g3P.g();
            c4364b3P.e();
            ((C4372c3) c4364b3P.f52922b).s(h3);
        }
        c4364b3P.e();
        ((C4372c3) c4364b3P.f52922b).t(false);
        String str10 = c4506t2.f53299f;
        if (str10 != null) {
            try {
                String strReplace = str10.replace("-", "");
                jLongValue = new BigInteger(strReplace.substring(0, Math.min(16, strReplace.length())), 16).longValue();
            } catch (NumberFormatException unused) {
                f52909d.c("receiverSessionId %s is not valid for hash", str10);
                jLongValue = 0;
            }
            c4364b3P.e();
            ((C4372c3) c4364b3P.f52922b).u(jLongValue);
        }
        int i13 = c4506t2.f53300g;
        c4364b3P.e();
        ((C4372c3) c4364b3P.f52922b).x(i13);
        boolean z11 = c4506t2.f53294a.f52899g == 2;
        c4364b3P.e();
        ((C4372c3) c4364b3P.f52922b).y(z11);
        boolean z12 = c4506t2.f53307o;
        c4364b3P.e();
        ((C4372c3) c4364b3P.f52922b).B(z12);
        c4428j3Q.e();
        ((C4436k3) c4428j3Q.f52922b).z((C4372c3) c4364b3P.g());
        return c4428j3Q;
    }
}
