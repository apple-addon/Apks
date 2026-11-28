package I1;

import F3.m;
import O1.c;
import O1.p;
import O1.r;
import android.os.LocaleList;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final float a(long j10, float f10, c cVar) {
        if (p.a(j10, p.f14409c)) {
            return f10;
        }
        long jB = p.b(j10);
        if (r.a(jB, 4294967296L)) {
            return cVar.H0(j10);
        }
        if (r.a(jB, 8589934592L)) {
            return p.c(j10) * f10;
        }
        return Float.NaN;
    }

    public static final float b(long j10, float f10, c cVar) {
        float fC;
        long jB = p.b(j10);
        if (r.a(jB, 4294967296L)) {
            if (cVar.y1() <= 1.05d) {
                return cVar.H0(j10);
            }
            fC = p.c(j10) / p.c(cVar.U(f10));
        } else {
            if (!r.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = p.c(j10);
        }
        return fC * f10;
    }

    public static final void c(Spannable spannable, long j10, int i10, int i11) {
        if (j10 != 16) {
            spannable.setSpan(new ForegroundColorSpan(m.L(j10)), i10, i11, 33);
        }
    }

    public static final void d(Spannable spannable, long j10, c cVar, int i10, int i11) {
        long jB = p.b(j10);
        if (r.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(p347qi.a.b(cVar.H0(j10)), false), i10, i11, 33);
        } else if (r.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(p.c(j10)), i10, i11, 33);
        }
    }

    public static final void e(Spannable spannable, G1.c cVar, int i10, int i11) {
        if (cVar != null) {
            ArrayList arrayList = new ArrayList(p042bi.p.A(cVar, 10));
            Iterator<G1.b> it = cVar.f4538a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().f4536a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            spannable.setSpan(new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i10, i11, 33);
        }
    }

    public static final void f(Spannable spannable, Object obj, int i10, int i11) {
        spannable.setSpan(obj, i10, i11, 33);
    }
}
