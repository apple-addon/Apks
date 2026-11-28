package p334Pj;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4084W0;
import p436Uj.AbstractC6895v;
import p436Uj.C6898y;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Pj.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4687m<E> extends AbstractC6895v<C4687m<E>> {

    /* JADX INFO: renamed from: e */
    public final C4677c<E> f15741e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AtomicReferenceArray f15742f;

    public C4687m(long j10, C4687m<E> c4687m, C4677c<E> c4677c, int i10) {
        super(j10, c4687m, i10);
        this.f15741e = c4677c;
        this.f15742f = new AtomicReferenceArray(C4681g.f15716b * 2);
    }

    @Override // p436Uj.AbstractC6895v
    /* JADX INFO: renamed from: g */
    public final int mo6974g() {
        return C4681g.f15716b;
    }

    @Override // p436Uj.AbstractC6895v
    /* JADX INFO: renamed from: h */
    public final void mo6975h(int i10, InterfaceC18310e interfaceC18310e) {
        C4677c<E> c4677c;
        int i11 = C4681g.f15716b;
        boolean z10 = i10 >= i11;
        if (z10) {
            i10 -= i11;
        }
        this.f15742f.get(i10 * 2);
        while (true) {
            Object objM6977l = m6977l(i10);
            boolean z11 = objM6977l instanceof InterfaceC4084W0;
            c4677c = this.f15741e;
            if (z11 || (objM6977l instanceof C4698x)) {
                if (m6976k(objM6977l, i10, z10 ? C4681g.f15724j : C4681g.f15725k)) {
                    m6979n(i10, null);
                    m6978m(i10, !z10);
                    if (z10) {
                        C19981l.m26522d(c4677c);
                        return;
                    }
                    return;
                }
            } else {
                if (objM6977l == C4681g.f15724j || objM6977l == C4681g.f15725k) {
                    break;
                }
                if (objM6977l != C4681g.f15721g && objM6977l != C4681g.f15720f) {
                    if (objM6977l == C4681g.f15723i || objM6977l == C4681g.f15718d || objM6977l == C4681g.f15726l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objM6977l).toString());
                }
            }
        }
        m6979n(i10, null);
        if (z10) {
            C19981l.m26522d(c4677c);
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m6976k(Object obj, int i10, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f15742f;
        int i11 = (i10 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i11, obj, obj2)) {
            if (atomicReferenceArray.get(i11) != obj) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final Object m6977l(int i10) {
        return this.f15742f.get((i10 * 2) + 1);
    }

    /* JADX INFO: renamed from: m */
    public final void m6978m(int i10, boolean z10) {
        if (z10) {
            C4677c<E> c4677c = this.f15741e;
            C19981l.m26522d(c4677c);
            c4677c.m6948O((this.f23254c * ((long) C4681g.f15716b)) + ((long) i10));
        }
        m9272i();
    }

    /* JADX INFO: renamed from: n */
    public final void m6979n(int i10, Object obj) {
        this.f15742f.set(i10 * 2, obj);
    }

    /* JADX INFO: renamed from: o */
    public final void m6980o(int i10, C6898y c6898y) {
        this.f15742f.set((i10 * 2) + 1, c6898y);
    }
}
