package p195j3;

import F9.g;
import Gj.C1149a;
import Hj.c;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.S;
import androidx.glance.session.SessionWorker;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.session.TimerScopeKt$withTimer$2", f = "TimerScope.kt", l = {82}, m = "invokeSuspend", v = 1)
public final class H extends i implements p<G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f60015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SessionWorker.d f60016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f60017d;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.glance.session.TimerScopeKt$withTimer$2$1", f = "TimerScope.kt", l = {135}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f60019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ SessionWorker.d f60020c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ g f60021d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ G f60022e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ AtomicReference<InterfaceC1721r0> f60023f;

        /* JADX INFO: renamed from: j3.H$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0714a implements G, G {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ G f60024a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final AtomicReference<Long> f60025b = new AtomicReference<>(null);

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ g f60026c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ G f60027d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ SessionWorker.d f60028e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ AtomicReference<InterfaceC1721r0> f60029f;

            /* JADX INFO: renamed from: j3.H$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @e(c = "androidx.glance.session.TimerScopeKt$withTimer$2$1$blockScope$1$startTimer$1", f = "TimerScope.kt", l = {122}, m = "invokeSuspend", v = 1)
            public static final class C0715a extends i implements p<G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f60030a;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ g f60032c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ G f60033d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ SessionWorker.d f60034e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0715a(g gVar, G g10, SessionWorker.d dVar, Continuation continuation) {
                    super(2, continuation);
                    this.f60032c = gVar;
                    this.f60033d = g10;
                    this.f60034e = dVar;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return C0714a.this.new C0715a(this.f60032c, this.f60033d, this.f60034e, continuation);
                }

                @Override // p308oi.p
                public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                    return ((C0715a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    long jC0;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i10 = this.f60030a;
                    if (i10 != 0 && i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                    do {
                        C0714a c0714a = C0714a.this;
                        Long l = c0714a.f60025b.get();
                        l.d(l);
                        long jLongValue = l.longValue();
                        this.f60032c.getClass();
                        if (jLongValue <= System.currentTimeMillis()) {
                            Nj.H.d(this.f60033d, new E("Timed out of executing block.", this.f60034e.hashCode()));
                            return Unit.f62964a;
                        }
                        jC0 = c0714a.c0();
                        this.f60030a = 1;
                    } while (S.c(jC0, this) != aVar);
                    return aVar;
                }
            }

            public C0714a(G g10, g gVar, G g11, SessionWorker.d dVar, AtomicReference atomicReference) {
                this.f60026c = gVar;
                this.f60027d = g11;
                this.f60028e = dVar;
                this.f60029f = atomicReference;
                this.f60024a = g10;
            }

            @Override // p195j3.G
            public final long c0() {
                Long l = this.f60025b.get();
                if (l == null) {
                    return Hj.a.f6549b;
                }
                long jLongValue = l.longValue();
                this.f60026c.getClass();
                long jCurrentTimeMillis = jLongValue - System.currentTimeMillis();
                int i10 = Hj.a.f6551d;
                return C1149a.v(jCurrentTimeMillis, c.MILLISECONDS);
            }

            @Override // Nj.G
            public final p108ei.e getCoroutineContext() {
                return this.f60024a.getCoroutineContext();
            }

            @Override // p195j3.G
            public final void h(long j10) {
                AtomicReference<Long> atomicReference = this.f60025b;
                while (true) {
                    Long l = atomicReference.get();
                    Long l10 = l;
                    if (l10 == null) {
                        throw new IllegalStateException("Start the timer with startTimer before calling addTime");
                    }
                    int i10 = Hj.a.f6551d;
                    if (j10 <= 0) {
                        throw new IllegalArgumentException("Cannot call addTime with a negative duration");
                    }
                    Long lValueOf = Long.valueOf(Hj.a.n(j10) + l10.longValue());
                    while (!atomicReference.compareAndSet(l, lValueOf)) {
                        if (atomicReference.get() != l) {
                        }
                    }
                    return;
                }
            }

            @Override // p195j3.G
            public final void n(long j10) {
                if (Hj.a.n(j10) <= 0) {
                    Nj.H.d(this.f60027d, new E("Timed out immediately", this.f60028e.hashCode()));
                    return;
                }
                if (Hj.a.g(c0(), j10) < 0) {
                    return;
                }
                AtomicReference<Long> atomicReference = this.f60025b;
                this.f60026c.getClass();
                atomicReference.set(Long.valueOf(Hj.a.n(j10) + System.currentTimeMillis()));
                g gVar = this.f60026c;
                G g10 = this.f60027d;
                InterfaceC1721r0 andSet = this.f60029f.getAndSet(C1699g.c(g10, null, null, new C0715a(gVar, g10, this.f60028e, null), 3));
                if (andSet != null) {
                    andSet.a(null);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SessionWorker.d dVar, g gVar, G g10, AtomicReference atomicReference, Continuation continuation) {
            super(2, continuation);
            this.f60020c = dVar;
            this.f60021d = gVar;
            this.f60022e = g10;
            this.f60023f = atomicReference;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f60020c, this.f60021d, this.f60022e, this.f60023f, continuation);
            aVar.f60019b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<Object> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60018a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            C0714a c0714a = new C0714a((G) this.f60019b, this.f60021d, this.f60022e, this.f60020c, this.f60023f);
            this.f60018a = 1;
            Object objInvoke = this.f60020c.invoke(c0714a, this);
            return objInvoke == aVar ? aVar : objInvoke;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(SessionWorker.d dVar, g gVar, Continuation continuation) {
        super(2, continuation);
        this.f60016c = dVar;
        this.f60017d = gVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        H h3 = new H(this.f60016c, this.f60017d, continuation);
        h3.f60015b = obj;
        return h3;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<Object> continuation) {
        return ((H) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        AtomicReference atomicReference;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f60014a;
        if (i10 == 0) {
            r.b(obj);
            G g10 = (G) this.f60015b;
            AtomicReference atomicReference2 = new AtomicReference(null);
            a aVar2 = new a(this.f60016c, this.f60017d, g10, atomicReference2, null);
            this.f60015b = atomicReference2;
            this.f60014a = 1;
            obj = Nj.H.e(aVar2, this);
            if (obj == aVar) {
                return aVar;
            }
            atomicReference = atomicReference2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            atomicReference = (AtomicReference) this.f60015b;
            r.b(obj);
        }
        InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) atomicReference.get();
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        return obj;
    }
}
