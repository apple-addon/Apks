package p507z1;

import D1.f;
import F.C1114w;
import O1.a;
import O1.b;
import O1.c;
import O1.n;
import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.l;
import p038be.C;
import p042bi.x;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f.a f86323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f86324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f86325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f86326d;

    public T(f.a aVar, c cVar, n nVar, int i10) {
        this.f86323a = aVar;
        this.f86324b = cVar;
        this.f86325c = nVar;
        this.f86326d = i10 > 0 ? new C(i10) : null;
    }

    public static Q a(T t9, String str, X x10, int i10, long j10, int i11) {
        int i12 = (i11 & 4) != 0 ? 1 : 2;
        boolean z10 = (i11 & 8) != 0;
        int i13 = (i11 & 16) != 0 ? Integer.MAX_VALUE : i10;
        long jB = (i11 & 32) != 0 ? b.b(0, 0, 15) : j10;
        n nVar = t9.f86325c;
        c cVar = t9.f86324b;
        f.a aVar = t9.f86323a;
        t9.getClass();
        return b(t9, new C7015c(str), x10, i12, z10, i13, jB, nVar, cVar, aVar, 32);
    }

    public static Q b(T t9, C7015c c7015c, X x10, int i10, boolean z10, int i11, long j10, n nVar, c cVar, f.a aVar, int i12) {
        Q q2;
        int i13 = 1;
        int i14 = (i12 & 4) != 0 ? 1 : i10;
        x xVar = x.f36258a;
        t9.getClass();
        P p8 = new P(c7015c, x10, xVar, i11, z10, i14, cVar, nVar, aVar, j10);
        Q q10 = null;
        C c10 = t9.f86326d;
        if (c10 != null) {
            C7023k c7023k = new C7023k(p8);
            C1114w c1114w = (C1114w) c10.f35900a;
            if (c1114w != null) {
                q2 = (Q) c1114w.c(c7023k);
            } else if (l.c((C7023k) c10.f35901b, c7023k)) {
                q2 = (Q) c10.f35902c;
            }
            if (q2 != null && !q2.f86314b.f86397a.a()) {
                q10 = q2;
            }
        }
        if (q10 != null) {
            C7030s c7030s = q10.f86314b;
            return new Q(p8, c7030s, b.d(j10, (((long) ((int) Math.ceil(c7030s.f86401e))) & 4294967295L) | (((long) ((int) Math.ceil(c7030s.f86400d))) << 32)));
        }
        C7031t c7031t = new C7031t(c7015c, Y.a(x10, nVar), xVar, cVar, aVar);
        int iJ = a.j(j10);
        int iH = ((z10 || i14 == 2 || i14 == 4 || i14 == 5) && a.d(j10)) ? a.h(j10) : Log.LOG_LEVEL_OFF;
        if (z10 || (i14 != 2 && i14 != 4 && i14 != 5)) {
            i13 = i11;
        }
        if (iJ != iH) {
            iH = j.h((int) Math.ceil(c7031t.b()), iJ, iH);
        }
        C7030s c7030s2 = new C7030s(c7031t, a.C0145a.b(0, iH, 0, a.g(j10)), i13, i14);
        Q q11 = new Q(p8, c7030s2, b.d(j10, (((long) ((int) Math.ceil(c7030s2.f86401e))) & 4294967295L) | (((long) ((int) Math.ceil(c7030s2.f86400d))) << 32)));
        if (c10 != null) {
            C1114w c1114w2 = (C1114w) c10.f35900a;
            if (c1114w2 != null) {
                c1114w2.d(new C7023k(p8), q11);
                return q11;
            }
            c10.f35901b = new C7023k(p8);
            c10.f35902c = q11;
        }
        return q11;
    }
}
