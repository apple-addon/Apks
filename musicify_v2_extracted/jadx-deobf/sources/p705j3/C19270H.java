package p705j3;

import ai.C8541r;
import androidx.glance.session.SessionWorker;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p292Nj.C4054H;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: j3.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.TimerScopeKt$withTimer$2", m24904f = "TimerScope.kt", m24905l = {82}, m24906m = "invokeSuspend", m24907v = 1)
public final class C19270H extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61584a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f61585b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SessionWorker.C9127d f61586c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1361g f61587d;

    /* JADX INFO: renamed from: j3.H$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.session.TimerScopeKt$withTimer$2$1", m24904f = "TimerScope.kt", m24905l = {135}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

        /* JADX INFO: renamed from: a */
        public int f61588a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f61589b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ SessionWorker.C9127d f61590c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C1361g f61591d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC4052G f61592e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AtomicReference<InterfaceC4124r0> f61593f;

        /* JADX INFO: renamed from: j3.H$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26226a implements InterfaceC19269G, InterfaceC4052G {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4052G f61594a;

            /* JADX INFO: renamed from: b */
            public final AtomicReference<Long> f61595b = new AtomicReference<>(null);

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C1361g f61596c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC4052G f61597d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SessionWorker.C9127d f61598e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ AtomicReference<InterfaceC4124r0> f61599f;

            /* JADX INFO: renamed from: j3.H$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "androidx.glance.session.TimerScopeKt$withTimer$2$1$blockScope$1$startTimer$1", m24904f = "TimerScope.kt", m24905l = {122}, m24906m = "invokeSuspend", m24907v = 1)
            public static final class C26227a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public int f61600a;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C1361g f61602c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC4052G f61603d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SessionWorker.C9127d f61604e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C26227a(C1361g c1361g, InterfaceC4052G interfaceC4052G, SessionWorker.C9127d c9127d, Continuation continuation) {
                    super(2, continuation);
                    this.f61602c = c1361g;
                    this.f61603d = interfaceC4052G;
                    this.f61604e = c9127d;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return C26226a.this.new C26227a(this.f61602c, this.f61603d, this.f61604e, continuation);
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((C26227a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    long jMo25619c0;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i10 = this.f61600a;
                    if (i10 != 0 && i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    do {
                        C26226a c26226a = C26226a.this;
                        Long l = c26226a.f61595b.get();
                        C19981l.m26522d(l);
                        long jLongValue = l.longValue();
                        this.f61602c.getClass();
                        if (jLongValue <= System.currentTimeMillis()) {
                            C4054H.m6145d(this.f61603d, new C19267E("Timed out of executing block.", this.f61604e.hashCode()));
                            return Unit.f64582a;
                        }
                        jMo25619c0 = c26226a.mo25619c0();
                        this.f61600a = 1;
                    } while (C4075S.m6179c(jMo25619c0, this) != enumC18475a);
                    return enumC18475a;
                }
            }

            public C26226a(InterfaceC4052G interfaceC4052G, C1361g c1361g, InterfaceC4052G interfaceC4052G2, SessionWorker.C9127d c9127d, AtomicReference atomicReference) {
                this.f61596c = c1361g;
                this.f61597d = interfaceC4052G2;
                this.f61598e = c9127d;
                this.f61599f = atomicReference;
                this.f61594a = interfaceC4052G;
            }

            @Override // p705j3.InterfaceC19269G
            /* JADX INFO: renamed from: c0 */
            public final long mo25619c0() {
                Long l = this.f61595b.get();
                if (l == null) {
                    return C2035a.f6613b;
                }
                long jLongValue = l.longValue();
                this.f61596c.getClass();
                long jCurrentTimeMillis = jLongValue - System.currentTimeMillis();
                int i10 = C2035a.f6615d;
                return C1710a.m2908v(jCurrentTimeMillis, EnumC2037c.MILLISECONDS);
            }

            @Override // p292Nj.InterfaceC4052G
            public final InterfaceC18310e getCoroutineContext() {
                return this.f61594a.getCoroutineContext();
            }

            @Override // p705j3.InterfaceC19269G
            /* JADX INFO: renamed from: h */
            public final void mo25620h(long j10) {
                AtomicReference<Long> atomicReference = this.f61595b;
                while (true) {
                    Long l = atomicReference.get();
                    Long l10 = l;
                    if (l10 == null) {
                        throw new IllegalStateException("Start the timer with startTimer before calling addTime");
                    }
                    int i10 = C2035a.f6615d;
                    if (j10 <= 0) {
                        throw new IllegalArgumentException("Cannot call addTime with a negative duration");
                    }
                    Long lValueOf = Long.valueOf(C2035a.m3373n(j10) + l10.longValue());
                    while (!atomicReference.compareAndSet(l, lValueOf)) {
                        if (atomicReference.get() != l) {
                        }
                    }
                    return;
                }
            }

            @Override // p705j3.InterfaceC19269G
            /* JADX INFO: renamed from: n */
            public final void mo25621n(long j10) {
                if (C2035a.m3373n(j10) <= 0) {
                    C4054H.m6145d(this.f61597d, new C19267E("Timed out immediately", this.f61598e.hashCode()));
                    return;
                }
                if (C2035a.m3372g(mo25619c0(), j10) < 0) {
                    return;
                }
                AtomicReference<Long> atomicReference = this.f61595b;
                this.f61596c.getClass();
                atomicReference.set(Long.valueOf(C2035a.m3373n(j10) + System.currentTimeMillis()));
                C1361g c1361g = this.f61596c;
                InterfaceC4052G interfaceC4052G = this.f61597d;
                InterfaceC4124r0 andSet = this.f61599f.getAndSet(C4101g.m6221c(interfaceC4052G, null, null, new C26227a(c1361g, interfaceC4052G, this.f61598e, null), 3));
                if (andSet != null) {
                    andSet.mo6132a(null);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SessionWorker.C9127d c9127d, C1361g c1361g, InterfaceC4052G interfaceC4052G, AtomicReference atomicReference, Continuation continuation) {
            super(2, continuation);
            this.f61590c = c9127d;
            this.f61591d = c1361g;
            this.f61592e = interfaceC4052G;
            this.f61593f = atomicReference;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f61590c, this.f61591d, this.f61592e, this.f61593f, continuation);
            aVar.f61589b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f61588a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C26226a c26226a = new C26226a((InterfaceC4052G) this.f61589b, this.f61591d, this.f61592e, this.f61590c, this.f61593f);
            this.f61588a = 1;
            Object objInvoke = this.f61590c.invoke(c26226a, this);
            return objInvoke == enumC18475a ? enumC18475a : objInvoke;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19270H(SessionWorker.C9127d c9127d, C1361g c1361g, Continuation continuation) {
        super(2, continuation);
        this.f61586c = c9127d;
        this.f61587d = c1361g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19270H c19270h = new C19270H(this.f61586c, this.f61587d, continuation);
        c19270h.f61585b = obj;
        return c19270h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
        return ((C19270H) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        AtomicReference atomicReference;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61584a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f61585b;
            AtomicReference atomicReference2 = new AtomicReference(null);
            a aVar = new a(this.f61586c, this.f61587d, interfaceC4052G, atomicReference2, null);
            this.f61585b = atomicReference2;
            this.f61584a = 1;
            obj = C4054H.m6146e(aVar, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
            atomicReference = atomicReference2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            atomicReference = (AtomicReference) this.f61585b;
            C8541r.m11034b(obj);
        }
        InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) atomicReference.get();
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        return obj;
    }
}
