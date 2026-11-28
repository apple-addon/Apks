package Pj;

import Nj.W0;
import Uj.y;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m<E> extends Uj.v<m<E>> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c<E> f15548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f15549f;

    public m(long j10, m<E> mVar, c<E> cVar, int i10) {
        super(j10, mVar, i10);
        this.f15548e = cVar;
        this.f15549f = new AtomicReferenceArray(g.f15524b * 2);
    }

    @Override // Uj.v
    public final int g() {
        return g.f15524b;
    }

    @Override // Uj.v
    public final void h(int i10, p108ei.e eVar) {
        c<E> cVar;
        int i11 = g.f15524b;
        boolean z10 = i10 >= i11;
        if (z10) {
            i10 -= i11;
        }
        this.f15549f.get(i10 * 2);
        while (true) {
            Object objL = l(i10);
            boolean z11 = objL instanceof W0;
            cVar = this.f15548e;
            if (z11 || (objL instanceof x)) {
                if (k(objL, i10, z10 ? g.f15532j : g.f15533k)) {
                    n(i10, null);
                    m(i10, !z10);
                    if (z10) {
                        kotlin.jvm.internal.l.d(cVar);
                        return;
                    }
                    return;
                }
            } else {
                if (objL == g.f15532j || objL == g.f15533k) {
                    break;
                }
                if (objL != g.f15529g && objL != g.f15528f) {
                    if (objL == g.f15531i || objL == g.f15526d || objL == g.l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objL).toString());
                }
            }
        }
        n(i10, null);
        if (z10) {
            kotlin.jvm.internal.l.d(cVar);
        }
    }

    public final boolean k(Object obj, int i10, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f15549f;
        int i11 = (i10 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i11, obj, obj2)) {
            if (atomicReferenceArray.get(i11) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object l(int i10) {
        return this.f15549f.get((i10 * 2) + 1);
    }

    public final void m(int i10, boolean z10) {
        if (z10) {
            c<E> cVar = this.f15548e;
            kotlin.jvm.internal.l.d(cVar);
            cVar.O((this.f22962c * ((long) g.f15524b)) + ((long) i10));
        }
        i();
    }

    public final void n(int i10, Object obj) {
        this.f15549f.set(i10 * 2, obj);
    }

    public final void o(int i10, y yVar) {
        this.f15549f.set((i10 * 2) + 1, yVar);
    }
}
