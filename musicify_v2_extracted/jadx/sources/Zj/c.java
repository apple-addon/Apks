package Zj;

import K.C1522a;
import Nj.C1709l;
import Nj.InterfaceC1705j;
import Nj.K;
import Nj.W0;
import Uj.v;
import Uj.y;
import com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1;
import com.apple.android.music.library3.W;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p308oi.l;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends g implements Zj.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f28607h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC1705j<Unit>, W0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1709l<Unit> f28608a;

        public a(C1709l c1709l) {
            this.f28608a = c1709l;
        }

        @Override // Nj.InterfaceC1705j
        public final void E(Object obj, q qVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f28607h;
            c cVar = c.this;
            atomicReferenceFieldUpdater.set(cVar, null);
            C1522a c1522a = new C1522a(cVar, 2, this);
            this.f28608a.d(c1522a, (Unit) obj);
        }

        @Override // Nj.InterfaceC1705j
        public final void N(Object obj) {
            this.f28608a.N(obj);
        }

        @Override // Nj.W0
        public final void c(v<?> vVar, int i10) {
            this.f28608a.c(vVar, i10);
        }

        @Override // Nj.InterfaceC1705j
        public final void d(l lVar, Object obj) {
            this.f28608a.d(AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1.a.f42200a, (Unit) obj);
        }

        @Override // Nj.InterfaceC1705j
        public final y f(Object obj, q qVar) {
            final c cVar = c.this;
            q qVar2 = new q() { // from class: Zj.b
                @Override // p308oi.q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f28607h;
                    this.getClass();
                    c cVar2 = cVar;
                    atomicReferenceFieldUpdater.set(cVar2, null);
                    cVar2.b(null);
                    return Unit.f62964a;
                }
            };
            y yVarF = this.f28608a.F((Unit) obj, qVar2);
            if (yVarF != null) {
                c.f28607h.set(cVar, null);
            }
            return yVarF;
        }

        @Override // Nj.InterfaceC1705j
        public final y g(Object obj) {
            return this.f28608a.F((Unit) obj, null);
        }

        @Override // kotlin.coroutines.Continuation
        public final p108ei.e getContext() {
            return this.f28608a.f13641e;
        }

        @Override // Nj.InterfaceC1705j
        public final boolean isActive() {
            return this.f28608a.isActive();
        }

        @Override // Nj.InterfaceC1705j
        public final boolean q(Throwable th2) {
            return this.f28608a.q(th2);
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            this.f28608a.resumeWith(obj);
        }
    }

    public c(boolean z10) {
        super(1, z10 ? 1 : 0);
        this.owner$volatile = z10 ? null : d.f28610a;
    }

    @Override // Zj.a
    public final Object a(Continuation continuation) throws Throwable {
        if (f()) {
            return Unit.f62964a;
        }
        C1709l c1709lG = Bi.e.g(W.c(continuation));
        try {
            a aVar = new a(c1709lG);
            while (true) {
                int andDecrement = g.f28616g.getAndDecrement(this);
                if (andDecrement <= this.f28617a) {
                    if (andDecrement > 0) {
                        aVar.E(Unit.f62964a, this.f28618b);
                        break;
                    }
                    if (d(aVar)) {
                        break;
                    }
                }
            }
            Object objR = c1709lG.r();
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            if (objR != aVar2) {
                objR = Unit.f62964a;
            }
            return objR == aVar2 ? objR : Unit.f62964a;
        } catch (Throwable th2) {
            c1709lG.A();
            throw th2;
        }
    }

    @Override // Zj.a
    public final void b(Object obj) {
        while (e()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f28607h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            y yVar = d.f28610a;
            if (obj2 != yVar) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, yVar)) {
                        release();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final boolean e() {
        return Math.max(g.f28616g.get(this), 0) == 0;
    }

    public final boolean f() {
        int i10;
        char c10;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g.f28616g;
            int i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = this.f28617a;
            if (i11 > i12) {
                do {
                    i10 = atomicIntegerFieldUpdater.get(this);
                    if (i10 <= i12) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i12));
            } else {
                if (i11 <= 0) {
                    c10 = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i11, i11 - 1)) {
                    f28607h.set(this, null);
                    c10 = 0;
                    break;
                }
            }
        }
        if (c10 == 0) {
            return true;
        }
        if (c10 == 1) {
            return false;
        }
        if (c10 != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException("This mutex is already locked by the specified owner: null".toString());
    }

    public final String toString() {
        return "Mutex@" + K.e(this) + "[isLocked=" + e() + ",owner=" + f28607h.get(this) + ']';
    }
}
