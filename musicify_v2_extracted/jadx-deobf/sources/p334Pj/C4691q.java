package p334Pj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import p195J3.C2519q;
import p292Nj.InterfaceC4084W0;

/* JADX INFO: renamed from: Pj.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4691q<E> extends C4677c<E> {

    /* JADX INFO: renamed from: l */
    public final EnumC4675a f15747l;

    public C4691q(int i10, EnumC4675a enumC4675a) {
        super(i10);
        this.f15747l = enumC4675a;
        if (enumC4675a != EnumC4675a.SUSPEND) {
            if (i10 < 1) {
                throw new IllegalArgumentException(C2519q.m4021d(i10, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + C19965G.f64588a.mo26494b(C4677c.class).mo26515i() + " instead").toString());
        }
    }

    @Override // p334Pj.C4677c, p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: I */
    public final Object mo6942I(E e10, Continuation<? super Unit> continuation) throws Throwable {
        Object objM6981P = m6981P(e10, true);
        if (!(objM6981P instanceof C4686l.a)) {
            return Unit.f64582a;
        }
        C4686l.m6972a(objM6981P);
        throw m6959p();
    }

    /* JADX INFO: renamed from: P */
    public final Object m6981P(E e10, boolean z10) {
        C4687m c4687m;
        if (this.f15747l == EnumC4675a.DROP_LATEST) {
            Object objMo6950e = super.mo6950e(e10);
            return (!(objMo6950e instanceof C4686l.b) || (objMo6950e instanceof C4686l.a)) ? objMo6950e : Unit.f64582a;
        }
        Object obj = C4681g.f15718d;
        C4687m c4687m2 = (C4687m) C4677c.f15695f.get(this);
        while (true) {
            long andIncrement = C4677c.f15691b.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zM6962t = this.m6962t(andIncrement, false);
            int i10 = C4681g.f15716b;
            long j11 = i10;
            long j12 = j10 / j11;
            int i11 = (int) (j10 % j11);
            if (c4687m2.f23254c != j12) {
                C4687m c4687mM6930b = C4677c.m6930b(this, j12, c4687m2);
                if (c4687mM6930b != null) {
                    c4687m = c4687mM6930b;
                } else if (zM6962t) {
                    return new C4686l.a(this.m6959p());
                }
            } else {
                c4687m = c4687m2;
            }
            int iM6933f = C4677c.m6933f(this, c4687m, i11, e10, j10, obj, zM6962t);
            c4687m2 = c4687m;
            if (iM6933f == 0) {
                c4687m2.m9245b();
                return Unit.f64582a;
            }
            if (iM6933f == 1) {
                return Unit.f64582a;
            }
            if (iM6933f == 2) {
                if (zM6962t) {
                    c4687m2.m9272i();
                    return new C4686l.a(this.m6959p());
                }
                InterfaceC4084W0 interfaceC4084W0 = obj instanceof InterfaceC4084W0 ? (InterfaceC4084W0) obj : null;
                if (interfaceC4084W0 != null) {
                    interfaceC4084W0.mo6199c(c4687m2, i11 + i10);
                }
                this.m6954k((c4687m2.f23254c * j11) + ((long) i11));
                return Unit.f64582a;
            }
            if (iM6933f == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM6933f == 4) {
                if (j10 < C4677c.f15692c.get(this)) {
                    c4687m2.m9245b();
                }
                return new C4686l.a(this.m6959p());
            }
            if (iM6933f == 5) {
                c4687m2.m9245b();
            }
            this = this;
            e10 = e10;
        }
    }

    @Override // p334Pj.C4677c, p334Pj.InterfaceC4697w
    /* JADX INFO: renamed from: e */
    public final Object mo6950e(E e10) {
        return m6981P(e10, false);
    }

    @Override // p334Pj.C4677c
    /* JADX INFO: renamed from: v */
    public final boolean mo6964v() {
        return this.f15747l == EnumC4675a.DROP_OLDEST;
    }
}
