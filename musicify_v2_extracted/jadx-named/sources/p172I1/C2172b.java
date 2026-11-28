package p172I1;

import android.os.LocaleList;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import bi.C10077p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import p112F3.C1255m;
import p131G1.C1482b;
import p131G1.C1483c;
import p295O1.C4302p;
import p295O1.C4304r;
import p295O1.InterfaceC4289c;
import p837qi.C22829a;

/* JADX INFO: renamed from: I1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2172b {
    /* JADX INFO: renamed from: a */
    public static final float m3541a(long j10, float f10, InterfaceC4289c interfaceC4289c) {
        if (C4302p.m6498a(j10, C4302p.f14592c)) {
            return f10;
        }
        long jM6499b = C4302p.m6499b(j10);
        if (C4304r.m6523a(jM6499b, 4294967296L)) {
            return interfaceC4289c.mo6315H0(j10);
        }
        if (C4304r.m6523a(jM6499b, 8589934592L)) {
            return C4302p.m6500c(j10) * f10;
        }
        return Float.NaN;
    }

    /* JADX INFO: renamed from: b */
    public static final float m3542b(long j10, float f10, InterfaceC4289c interfaceC4289c) {
        float fM6500c;
        long jM6499b = C4302p.m6499b(j10);
        if (C4304r.m6523a(jM6499b, 4294967296L)) {
            if (interfaceC4289c.mo6325y1() <= 1.05d) {
                return interfaceC4289c.mo6315H0(j10);
            }
            fM6500c = C4302p.m6500c(j10) / C4302p.m6500c(interfaceC4289c.mo6317U(f10));
        } else {
            if (!C4304r.m6523a(jM6499b, 8589934592L)) {
                return Float.NaN;
            }
            fM6500c = C4302p.m6500c(j10);
        }
        return fM6500c * f10;
    }

    /* JADX INFO: renamed from: c */
    public static final void m3543c(Spannable spannable, long j10, int i10, int i11) {
        if (j10 != 16) {
            spannable.setSpan(new ForegroundColorSpan(C1255m.m2187L(j10)), i10, i11, 33);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m3544d(Spannable spannable, long j10, InterfaceC4289c interfaceC4289c, int i10, int i11) {
        long jM6499b = C4302p.m6499b(j10);
        if (C4304r.m6523a(jM6499b, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(C22829a.m29134b(interfaceC4289c.mo6315H0(j10)), false), i10, i11, 33);
        } else if (C4304r.m6523a(jM6499b, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(C4302p.m6500c(j10)), i10, i11, 33);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m3545e(Spannable spannable, C1483c c1483c, int i10, int i11) {
        if (c1483c != null) {
            ArrayList arrayList = new ArrayList(C10077p.m14397A(c1483c, 10));
            Iterator<C1482b> it = c1483c.f4558a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().f4556a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            spannable.setSpan(new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i10, i11, 33);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m3546f(Spannable spannable, Object obj, int i10, int i11) {
        spannable.setSpan(obj, i10, i11, 33);
    }
}
