package Pj;

import J3.C1358q;
import Nj.W0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q<E> extends c<E> {
    public final a l;

    public q(int i10, a aVar) {
        super(i10);
        this.l = aVar;
        if (aVar != a.SUSPEND) {
            if (i10 < 1) {
                throw new IllegalArgumentException(C1358q.d(i10, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + G.f62970a.b(c.class).i() + " instead").toString());
        }
    }

    @Override // Pj.c, Pj.w
    public final Object I(E e10, Continuation<? super Unit> continuation) throws Throwable {
        Object objP = P(e10, true);
        if (!(objP instanceof l.a)) {
            return Unit.f62964a;
        }
        l.a(objP);
        throw p();
    }

    public final Object P(E e10, boolean z10) {
        m mVar;
        if (this.l == a.DROP_LATEST) {
            Object objE = super.e(e10);
            return (!(objE instanceof l.b) || (objE instanceof l.a)) ? objE : Unit.f62964a;
        }
        Object obj = g.f15526d;
        m mVar2 = (m) c.f15503f.get(this);
        while (true) {
            long andIncrement = c.f15499b.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zT = this.t(andIncrement, false);
            int i10 = g.f15524b;
            long j11 = i10;
            long j12 = j10 / j11;
            int i11 = (int) (j10 % j11);
            if (mVar2.f22962c != j12) {
                m mVarB = c.b(this, j12, mVar2);
                if (mVarB != null) {
                    mVar = mVarB;
                } else if (zT) {
                    return new l.a(this.p());
                }
            } else {
                mVar = mVar2;
            }
            int iF = c.f(this, mVar, i11, e10, j10, obj, zT);
            mVar2 = mVar;
            if (iF == 0) {
                mVar2.b();
                return Unit.f62964a;
            }
            if (iF == 1) {
                return Unit.f62964a;
            }
            if (iF == 2) {
                if (zT) {
                    mVar2.i();
                    return new l.a(this.p());
                }
                W0 w10 = obj instanceof W0 ? (W0) obj : null;
                if (w10 != null) {
                    w10.c(mVar2, i11 + i10);
                }
                this.k((mVar2.f22962c * j11) + ((long) i11));
                return Unit.f62964a;
            }
            if (iF == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iF == 4) {
                if (j10 < c.f15500c.get(this)) {
                    mVar2.b();
                }
                return new l.a(this.p());
            }
            if (iF == 5) {
                mVar2.b();
            }
            this = this;
            e10 = e10;
        }
    }

    @Override // Pj.c, Pj.w
    public final Object e(E e10) {
        return P(e10, false);
    }

    @Override // Pj.c
    public final boolean v() {
        return this.l == a.DROP_OLDEST;
    }
}
