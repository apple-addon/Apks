package com.google.android.gms.internal.cast;

import android.os.Bundle;
import android.text.TextUtils;
import ge.C18732b;
import java.math.BigInteger;
import java.util.Map;
import ne.C20856m;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.G2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16542G2 {

    /* JADX INFO: renamed from: d */
    public static final C18732b f54345d = new C18732b("ApplicationAnalyticsUtils", null);

    /* JADX INFO: renamed from: e */
    public static final String f54346e = "22.2.0";

    /* JADX INFO: renamed from: a */
    public final String f54347a;

    /* JADX INFO: renamed from: b */
    public final Map f54348b;

    /* JADX INFO: renamed from: c */
    public final Map f54349c;

    public C16542G2(String str, Bundle bundle) {
        this.f54347a = str;
        this.f54348b = C16547H.m20393a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.f54349c = C16547H.m20393a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0052  */
    /* JADX WARN: Code duplicated, block: B:8:0x0029  */
    /* JADX INFO: renamed from: a */
    public final C16792k3 m20388a(C16872t2 c16872t2, int i10) {
        int iIntValue;
        int iIntValue2;
        C16783j3 c16783j3M20389b = m20389b(c16872t2);
        C16711b3 c16711b3M20503q = C16720c3.m20503q(c16783j3M20389b.m20572h());
        Map map = this.f54349c;
        if (map != null) {
            Integer numValueOf = Integer.valueOf(i10);
            if (map.containsKey(numValueOf)) {
                Integer num = (Integer) map.get(numValueOf);
                C20856m.m27427h(num);
                iIntValue = num.intValue();
            } else {
                iIntValue = i10 + 10000;
            }
        } else {
            iIntValue = i10 + 10000;
        }
        c16711b3M20503q.m20396e();
        ((C16720c3) c16711b3M20503q.f54358b).m20510v(iIntValue);
        Map map2 = this.f54348b;
        if (map2 != null) {
            Integer numValueOf2 = Integer.valueOf(i10);
            if (map2.containsKey(numValueOf2)) {
                Integer num2 = (Integer) map2.get(numValueOf2);
                C20856m.m27427h(num2);
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = i10 + 10000;
            }
        } else {
            iIntValue2 = i10 + 10000;
        }
        c16711b3M20503q.m20396e();
        ((C16720c3) c16711b3M20503q.f54358b).m20511w(iIntValue2);
        c16783j3M20389b.m20573i((C16720c3) c16711b3M20503q.m20398g());
        return (C16792k3) c16783j3M20389b.m20398g();
    }

    /* JADX INFO: renamed from: b */
    public final C16783j3 m20389b(C16872t2 c16872t2) {
        int i10;
        long jLongValue;
        C16783j3 c16783j3M20577q = C16792k3.m20577q();
        long j10 = c16872t2.f54737d;
        c16783j3M20577q.m20396e();
        ((C16792k3) c16783j3M20577q.f54358b).m20584s(j10);
        int i11 = c16872t2.f54738e;
        c16872t2.f54738e = i11 + 1;
        c16783j3M20577q.m20396e();
        ((C16792k3) c16783j3M20577q.f54358b).m20590y(i11);
        String str = c16872t2.f54736c;
        if (str != null) {
            c16783j3M20577q.m20396e();
            ((C16792k3) c16783j3M20577q.f54358b).m20589x(str);
        }
        C16740e5 c16740e5M20543p = C16749f5.m20543p();
        if (!TextUtils.isEmpty(c16872t2.f54741h)) {
            String str2 = c16872t2.f54741h;
            c16783j3M20577q.m20396e();
            ((C16792k3) c16783j3M20577q.f54358b).m20585t(str2);
            String str3 = c16872t2.f54741h;
            c16740e5M20543p.m20396e();
            ((C16749f5) c16740e5M20543p.f54358b).m20544q(str3);
        }
        if (!TextUtils.isEmpty(c16872t2.f54742i)) {
            String str4 = c16872t2.f54742i;
            c16740e5M20543p.m20396e();
            ((C16749f5) c16740e5M20543p.f54358b).m20545r(str4);
        }
        if (!TextUtils.isEmpty(c16872t2.f54743j)) {
            String str5 = c16872t2.f54743j;
            c16740e5M20543p.m20396e();
            ((C16749f5) c16740e5M20543p.f54358b).m20546s(str5);
        }
        if (!TextUtils.isEmpty(c16872t2.f54744k)) {
            String str6 = c16872t2.f54744k;
            c16740e5M20543p.m20396e();
            ((C16749f5) c16740e5M20543p.f54358b).m20547t(str6);
        }
        if (!TextUtils.isEmpty(c16872t2.f54745l)) {
            String str7 = c16872t2.f54745l;
            c16740e5M20543p.m20396e();
            ((C16749f5) c16740e5M20543p.f54358b).m20548u(str7);
        }
        if (!TextUtils.isEmpty(c16872t2.f54746m)) {
            String str8 = c16872t2.f54746m;
            c16740e5M20543p.m20396e();
            ((C16749f5) c16740e5M20543p.f54358b).m20549v(str8);
        }
        int i12 = c16872t2.f54747n;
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
        c16740e5M20543p.m20396e();
        ((C16749f5) c16740e5M20543p.f54358b).m20550w(i10);
        C16749f5 c16749f5 = (C16749f5) c16740e5M20543p.m20398g();
        c16783j3M20577q.m20396e();
        ((C16792k3) c16783j3M20577q.f54358b).m20582D(c16749f5);
        C16685Y2 c16685y2M20478p = C16693Z2.m20478p();
        c16685y2M20478p.m20396e();
        ((C16693Z2) c16685y2M20478p.f54358b).m20480r(f54346e);
        c16685y2M20478p.m20396e();
        ((C16693Z2) c16685y2M20478p.f54358b).m20479q(this.f54347a);
        C16693Z2 c16693z2 = (C16693Z2) c16685y2M20478p.m20398g();
        c16783j3M20577q.m20396e();
        ((C16792k3) c16783j3M20577q.f54358b).m20580B(c16693z2);
        C16711b3 c16711b3M20502p = C16720c3.m20502p();
        if (c16872t2.f54735b != null) {
            C16543G3 c16543g3M20394p = C16551H3.m20394p();
            String str9 = c16872t2.f54735b;
            c16543g3M20394p.m20396e();
            ((C16551H3) c16543g3M20394p.f54358b).m20395q(str9);
            C16551H3 c16551h3 = (C16551H3) c16543g3M20394p.m20398g();
            c16711b3M20502p.m20396e();
            ((C16720c3) c16711b3M20502p.f54358b).m20507s(c16551h3);
        }
        c16711b3M20502p.m20396e();
        ((C16720c3) c16711b3M20502p.f54358b).m20508t(false);
        String str10 = c16872t2.f54739f;
        if (str10 != null) {
            try {
                String strReplace = str10.replace("-", "");
                jLongValue = new BigInteger(strReplace.substring(0, Math.min(16, strReplace.length())), 16).longValue();
            } catch (NumberFormatException unused) {
                f54345d.m24858c("receiverSessionId %s is not valid for hash", str10);
                jLongValue = 0;
            }
            c16711b3M20502p.m20396e();
            ((C16720c3) c16711b3M20502p.f54358b).m20509u(jLongValue);
        }
        int i13 = c16872t2.f54740g;
        c16711b3M20502p.m20396e();
        ((C16720c3) c16711b3M20502p.f54358b).m20512x(i13);
        boolean z10 = c16872t2.f54734a.f54335g == 2;
        c16711b3M20502p.m20396e();
        ((C16720c3) c16711b3M20502p.f54358b).m20513y(z10);
        boolean z11 = c16872t2.f54748o;
        c16711b3M20502p.m20396e();
        ((C16720c3) c16711b3M20502p.f54358b).m20506B(z11);
        c16783j3M20577q.m20396e();
        ((C16792k3) c16783j3M20577q.f54358b).m20591z((C16720c3) c16711b3M20502p.m20398g());
        return c16783j3M20577q;
    }
}
