package T3;

import F3.m;
import J3.C1348l;
import J3.C1350m;
import Uf.C2488n;
import Uf.C2496w;
import Uf.E;
import Uf.h0;
import Uf.l0;
import Uf.p0;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2496w f20814b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f20815a = new ArrayList();

    static {
        h0 h0Var = h0.f22792a;
        C1348l c1348l = new C1348l();
        h0Var.getClass();
        C2488n c2488n = new C2488n(c1348l, h0Var);
        p0 p0Var = p0.f22856a;
        C1350m c1350m = new C1350m(1);
        p0Var.getClass();
        f20814b = new C2496w(c2488n, new C2488n(c1350m, p0Var));
    }

    @Override // T3.a
    public final E<B3.a> a(long j10) {
        ArrayList arrayList = this.f20815a;
        if (!arrayList.isEmpty()) {
            if (j10 >= ((p450w4.c) arrayList.get(0)).f80211b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    p450w4.c cVar = (p450w4.c) arrayList.get(i10);
                    if (j10 >= cVar.f80211b && j10 < cVar.f80213d) {
                        arrayList2.add(cVar);
                    }
                    if (j10 < cVar.f80211b) {
                        break;
                    }
                }
                l0 l0VarI = E.I(f20814b, arrayList2);
                E.a aVar = new E.a();
                for (int i11 = 0; i11 < l0VarI.f22822d; i11++) {
                    aVar.e(((p450w4.c) l0VarI.get(i11)).f80210a);
                }
                return aVar.g();
            }
        }
        E.b bVar = E.f22670b;
        return l0.f22820e;
    }

    @Override // T3.a
    public final long b(long j10) {
        ArrayList arrayList = this.f20815a;
        if (arrayList.isEmpty()) {
            return C.TIME_UNSET;
        }
        if (j10 < ((p450w4.c) arrayList.get(0)).f80211b) {
            return C.TIME_UNSET;
        }
        long jMax = ((p450w4.c) arrayList.get(0)).f80211b;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j11 = ((p450w4.c) arrayList.get(i10)).f80211b;
            long j12 = ((p450w4.c) arrayList.get(i10)).f80213d;
            if (j12 > j10) {
                if (j11 > j10) {
                    break;
                }
                jMax = Math.max(jMax, j11);
            } else {
                jMax = Math.max(jMax, j12);
            }
        }
        return jMax;
    }

    @Override // T3.a
    public final boolean c(p450w4.c cVar, long j10) {
        long j11 = cVar.f80211b;
        m.n(j11 != C.TIME_UNSET);
        m.n(cVar.f80212c != C.TIME_UNSET);
        boolean z10 = j11 <= j10 && j10 < cVar.f80213d;
        ArrayList arrayList = this.f20815a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j11 >= ((p450w4.c) arrayList.get(size)).f80211b) {
                arrayList.add(size + 1, cVar);
                return z10;
            }
        }
        arrayList.add(0, cVar);
        return z10;
    }

    @Override // T3.a
    public final void clear() {
        this.f20815a.clear();
    }

    @Override // T3.a
    public final long d(long j10) {
        int i10 = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.f20815a;
            if (i10 >= arrayList.size()) {
                break;
            }
            long j11 = ((p450w4.c) arrayList.get(i10)).f80211b;
            long j12 = ((p450w4.c) arrayList.get(i10)).f80213d;
            if (j10 < j11) {
                if (jMin != C.TIME_UNSET) {
                    jMin = Math.min(jMin, j11);
                    break;
                }
                jMin = j11;
                break;
            }
            if (j10 < j12) {
                jMin = jMin == C.TIME_UNSET ? j12 : Math.min(jMin, j12);
            }
            i10++;
        }
        if (jMin != C.TIME_UNSET) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // T3.a
    public final void e(long j10) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f20815a;
            if (i10 >= arrayList.size()) {
                return;
            }
            long j11 = ((p450w4.c) arrayList.get(i10)).f80211b;
            if (j10 > j11 && j10 > ((p450w4.c) arrayList.get(i10)).f80213d) {
                arrayList.remove(i10);
                i10--;
            } else if (j10 < j11) {
                return;
            }
            i10++;
        }
    }
}
