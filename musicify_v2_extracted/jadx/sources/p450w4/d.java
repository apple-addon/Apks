package p450w4;

import B3.a;
import C3.C1005x;
import C3.d0;
import F3.m;
import F9.h;
import Uf.C2488n;
import Uf.E;
import Uf.h0;
import Uf.l0;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2488n f80214c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E<E<a>> f80215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f80216b;

    static {
        h0 h0Var = h0.f22792a;
        h hVar = new h(5);
        h0Var.getClass();
        f80214c = new C2488n(hVar, h0Var);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00f0  */
    public d(l0 l0Var) {
        int i10 = 0;
        boolean z10 = true;
        int i11 = l0Var.f22822d;
        if (i11 == 1) {
            E.b bVarListIterator = l0Var.listIterator(0);
            Object next = bVarListIterator.next();
            if (bVarListIterator.hasNext()) {
                StringBuilder sb2 = new StringBuilder("expected one element but was: <");
                sb2.append(next);
                while (i10 < 4 && bVarListIterator.hasNext()) {
                    sb2.append(", ");
                    sb2.append(bVarListIterator.next());
                    i10++;
                }
                if (bVarListIterator.hasNext()) {
                    sb2.append(", ...");
                }
                sb2.append('>');
                throw new IllegalArgumentException(sb2.toString());
            }
            c cVar = (c) next;
            long j10 = cVar.f80211b;
            long j11 = j10 == C.TIME_UNSET ? 0L : j10;
            long j12 = cVar.f80212c;
            E<a> e10 = cVar.f80210a;
            if (j12 == C.TIME_UNSET) {
                this.f80215a = E.E(e10);
                this.f80216b = new long[]{j11};
                return;
            } else {
                E.b bVar = E.f22670b;
                this.f80215a = E.F(e10, l0.f22820e);
                this.f80216b = new long[]{j11, j12 + j11};
                return;
            }
        }
        long[] jArr = new long[i11 * 2];
        this.f80216b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        l0 l0VarI = E.I(f80214c, l0Var);
        int i12 = 0;
        while (i10 < l0VarI.f22822d) {
            c cVar2 = (c) l0VarI.get(i10);
            long j13 = cVar2.f80211b;
            j13 = j13 == C.TIME_UNSET ? 0L : j13;
            long j14 = cVar2.f80212c;
            long j15 = j13 + j14;
            E<a> e11 = cVar2.f80210a;
            boolean z11 = z10;
            if (i12 != 0) {
                int i13 = i12 - 1;
                long j16 = this.f80216b[i13];
                if (j16 < j13) {
                    this.f80216b[i12] = j13;
                    arrayList.add(e11);
                    i12++;
                } else if (j16 == j13 && ((E) arrayList.get(i13)).isEmpty()) {
                    arrayList.set(i13, e11);
                } else {
                    C1005x.g("Truncating unsupported overlapping cues.");
                    this.f80216b[i13] = j13;
                    arrayList.set(i13, e11);
                }
            } else {
                this.f80216b[i12] = j13;
                arrayList.add(e11);
                i12++;
            }
            if (j14 != C.TIME_UNSET) {
                this.f80216b[i12] = j15;
                arrayList.add(l0.f22820e);
                i12++;
            }
            i10++;
            z10 = z11;
        }
        this.f80215a = E.y(arrayList);
    }

    @Override // p450w4.h
    public final List getCues(long j10) {
        int iF = d0.f(this.f80216b, j10, false);
        if (iF != -1) {
            return this.f80215a.get(iF);
        }
        E.b bVar = E.f22670b;
        return l0.f22820e;
    }

    @Override // p450w4.h
    public final long getEventTime(int i10) {
        m.n(i10 < this.f80215a.size());
        return this.f80216b[i10];
    }

    @Override // p450w4.h
    public final int getEventTimeCount() {
        return this.f80215a.size();
    }

    @Override // p450w4.h
    public final int getNextEventTimeIndex(long j10) {
        int iB = d0.b(this.f80216b, j10, false);
        if (iB < this.f80215a.size()) {
            return iB;
        }
        return -1;
    }
}
