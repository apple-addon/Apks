package p537Zj;

import com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p040Bi.C0414e;
import p212K.C2992a;
import p292Nj.C4060K;
import p292Nj.C4111l;
import p292Nj.InterfaceC4084W0;
import p292Nj.InterfaceC4107j;
import p436Uj.AbstractC6895v;
import p436Uj.C6898y;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Zj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8348c extends C8352g implements InterfaceC8346a {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f29015h = AtomicReferenceFieldUpdater.newUpdater(C8348c.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: renamed from: Zj.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC4107j<Unit>, InterfaceC4084W0 {

        /* JADX INFO: renamed from: a */
        public final C4111l<Unit> f29016a;

        public a(C4111l c4111l) {
            this.f29016a = c4111l;
        }

        @Override // p292Nj.InterfaceC4107j
        /* JADX INFO: renamed from: E */
        public final void mo6226E(Object obj, InterfaceC21238q interfaceC21238q) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C8348c.f29015h;
            C8348c c8348c = C8348c.this;
            atomicReferenceFieldUpdater.set(c8348c, null);
            C2992a c2992a = new C2992a(c8348c, 2, this);
            this.f29016a.mo6228d(c2992a, (Unit) obj);
        }

        @Override // p292Nj.InterfaceC4107j
        /* JADX INFO: renamed from: N */
        public final void mo6227N(Object obj) {
            this.f29016a.mo6227N(obj);
        }

        @Override // p292Nj.InterfaceC4084W0
        /* JADX INFO: renamed from: c */
        public final void mo6199c(AbstractC6895v<?> abstractC6895v, int i10) {
            this.f29016a.mo6199c(abstractC6895v, i10);
        }

        @Override // p292Nj.InterfaceC4107j
        /* JADX INFO: renamed from: d */
        public final void mo6228d(InterfaceC21233l interfaceC21233l, Object obj) {
            this.f29016a.mo6228d(AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1.C12042a.f43397a, (Unit) obj);
        }

        @Override // p292Nj.InterfaceC4107j
        /* JADX INFO: renamed from: f */
        public final C6898y mo6229f(Object obj, InterfaceC21238q interfaceC21238q) {
            final C8348c c8348c = C8348c.this;
            InterfaceC21238q interfaceC21238q2 = new InterfaceC21238q() { // from class: Zj.b
                @Override // p803oi.InterfaceC21238q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C8348c.f29015h;
                    this.getClass();
                    C8348c c8348c2 = c8348c;
                    atomicReferenceFieldUpdater.set(c8348c2, null);
                    c8348c2.mo10874b(null);
                    return Unit.f64582a;
                }
            };
            C6898y c6898yM6237F = this.f29016a.m6237F((Unit) obj, interfaceC21238q2);
            if (c6898yM6237F != null) {
                C8348c.f29015h.set(c8348c, null);
            }
            return c6898yM6237F;
        }

        @Override // p292Nj.InterfaceC4107j
        /* JADX INFO: renamed from: g */
        public final C6898y mo6230g(Object obj) {
            return this.f29016a.m6237F((Unit) obj, null);
        }

        @Override // kotlin.coroutines.Continuation
        public final InterfaceC18310e getContext() {
            return this.f29016a.f13815e;
        }

        @Override // p292Nj.InterfaceC4107j
        public final boolean isActive() {
            return this.f29016a.isActive();
        }

        @Override // p292Nj.InterfaceC4107j
        /* JADX INFO: renamed from: q */
        public final boolean mo6231q(Throwable th2) {
            return this.f29016a.mo6231q(th2);
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            this.f29016a.resumeWith(obj);
        }
    }

    public C8348c(boolean z10) {
        super(1, z10 ? 1 : 0);
        this.owner$volatile = z10 ? null : C8349d.f29018a;
    }

    @Override // p537Zj.InterfaceC8346a
    /* JADX INFO: renamed from: a */
    public final Object mo10873a(Continuation continuation) throws Throwable {
        if (m10876f()) {
            return Unit.f64582a;
        }
        C4111l c4111lM738g = C0414e.m738g(C12957W.m16698c(continuation));
        try {
            a aVar = new a(c4111lM738g);
            while (true) {
                int andDecrement = C8352g.f29024g.getAndDecrement(this);
                if (andDecrement <= this.f29025a) {
                    if (andDecrement > 0) {
                        aVar.mo6226E(Unit.f64582a, this.f29026b);
                        break;
                    }
                    if (m10879d(aVar)) {
                        break;
                    }
                }
            }
            Object objM6244r = c4111lM738g.m6244r();
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (objM6244r != enumC18475a) {
                objM6244r = Unit.f64582a;
            }
            return objM6244r == enumC18475a ? objM6244r : Unit.f64582a;
        } catch (Throwable th2) {
            c4111lM738g.m6234A();
            throw th2;
        }
    }

    @Override // p537Zj.InterfaceC8346a
    /* JADX INFO: renamed from: b */
    public final void mo10874b(Object obj) {
        while (m10875e()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f29015h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C6898y c6898y = C8349d.f29018a;
            if (obj2 != c6898y) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c6898y)) {
                        release();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    /* JADX INFO: renamed from: e */
    public final boolean m10875e() {
        return Math.max(C8352g.f29024g.get(this), 0) == 0;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m10876f() {
        int i10;
        char c10;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C8352g.f29024g;
            int i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = this.f29025a;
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
                    f29015h.set(this, null);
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
        return "Mutex@" + C4060K.m6153e(this) + "[isLocked=" + m10875e() + ",owner=" + f29015h.get(this) + ']';
    }
}
