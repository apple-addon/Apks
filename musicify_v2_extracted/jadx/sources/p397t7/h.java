package p397t7;

import C4.f;
import K.O0;
import Nj.G;
import Nj.S0;
import Qj.C1822a0;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import T4.B;
import U.L;
import U.M;
import com.apple.android.music.library3.Q0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.AbstractC3139c;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p506z0.D1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.collection2.composables.effects.RowRevealEffectKt$RowRevealEffect$1$1", f = "RowRevealEffect.kt", l = {61}, m = "invokeSuspend")
public final class h extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f76132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U4.e<D7.p> f76133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f76134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D1<Integer> f76135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f76136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ L f76137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f76138h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f76139j;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.collection2.composables.effects.RowRevealEffectKt$RowRevealEffect$1$1$1", f = "RowRevealEffect.kt", l = {69}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U4.e<D7.p> f76141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i f76142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f76143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ D1<Integer> f76144e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f76145f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ L f76146g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f76147h;

        /* JADX INFO: renamed from: t7.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0829a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f76148a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ L f76149b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ InterfaceC7000t0 f76150c;

            /* JADX INFO: renamed from: t7.h$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @e(c = "com.apple.android.music.collection2.composables.effects.RowRevealEffectKt$RowRevealEffect$1$1$1$2", f = "RowRevealEffect.kt", l = {71}, m = "emit")
            public static final class C0830a extends c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public C0829a f76151a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ Object f76152b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C0829a<T> f76153c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public int f76154d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0830a(C0829a<? super T> c0829a, Continuation<? super C0830a> continuation) {
                    super(continuation);
                    this.f76153c = c0829a;
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f76152b = obj;
                    this.f76154d |= Integer.MIN_VALUE;
                    return this.f76153c.c(0, this);
                }
            }

            public C0829a(int i10, L l, InterfaceC7000t0 interfaceC7000t0) {
                this.f76148a = i10;
                this.f76149b = l;
                this.f76150c = interfaceC7000t0;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object c(int i10, Continuation<? super Unit> continuation) {
                C0830a c0830a;
                if (continuation instanceof C0830a) {
                    c0830a = (C0830a) continuation;
                    int i11 = c0830a.f76154d;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c0830a.f76154d = i11 - Integer.MIN_VALUE;
                    } else {
                        c0830a = new C0830a(this, continuation);
                    }
                } else {
                    c0830a = new C0830a(this, continuation);
                }
                Object obj = c0830a.f76152b;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i12 = c0830a.f76154d;
                if (i12 == 0) {
                    r.b(obj);
                    c0830a.f76151a = this;
                    c0830a.f76154d = 1;
                    L l = this.f76149b;
                    Object objA = l.a(O0.Default, new M(l, i10, this.f76148a, null), c0830a);
                    if (objA != aVar) {
                        objA = Unit.f62964a;
                    }
                    if (objA == aVar) {
                        return aVar;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = c0830a.f76151a;
                    r.b(obj);
                }
                ((p308oi.a) this.f76150c.getValue()).invoke();
                return Unit.f62964a;
            }

            @Override // Qj.InterfaceC1833h
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(U4.e eVar, i iVar, int i10, D1 d10, int i11, L l, InterfaceC7000t0 interfaceC7000t0, Continuation continuation) {
            super(2, continuation);
            this.f76141b = eVar;
            this.f76142c = iVar;
            this.f76143d = i10;
            this.f76144e = d10;
            this.f76145f = i11;
            this.f76146g = l;
            this.f76147h = interfaceC7000t0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            L l = this.f76146g;
            InterfaceC7000t0 interfaceC7000t0 = this.f76147h;
            return new a(this.f76141b, this.f76142c, this.f76143d, this.f76144e, this.f76145f, l, interfaceC7000t0, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f76140a;
            if (i10 == 0) {
                r.b(obj);
                final i iVar = this.f76142c;
                final int i11 = this.f76143d;
                final D1<Integer> d10 = this.f76144e;
                final U4.e<D7.p> eVar = this.f76141b;
                InterfaceC1832g interfaceC1832gO = Q0.o(new C1822a0(f.l(new p308oi.a() { // from class: t7.g
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.a
                    public final Object invoke() {
                        B items = (B) eVar.f22067d.getValue();
                        i iVar2 = iVar;
                        l.g(items, "items");
                        String rowKey = iVar2.f76155a;
                        l.g(rowKey, "rowKey");
                        AbstractC3139c.b bVar = new AbstractC3139c.b();
                        int i12 = 0;
                        while (true) {
                            if (!bVar.hasNext()) {
                                i12 = -1;
                                break;
                            }
                            D7.p pVar = (D7.p) bVar.next();
                            if (pVar != null && l.c(pVar.a(), rowKey)) {
                                break;
                            }
                            i12++;
                        }
                        Integer numValueOf = i12 < 0 ? null : Integer.valueOf(i12 + i11);
                        if (numValueOf == null || numValueOf.intValue() >= ((Number) d10.getValue()).intValue()) {
                            return null;
                        }
                        return numValueOf;
                    }
                })));
                C0829a c0829a = new C0829a(this.f76145f, this.f76146g, this.f76147h);
                this.f76140a = 1;
                if (interfaceC1832gO.collect(c0829a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, U4.e eVar, int i10, D1 d10, int i11, L l, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, Continuation continuation) {
        super(2, continuation);
        this.f76132b = iVar;
        this.f76133c = eVar;
        this.f76134d = i10;
        this.f76135e = d10;
        this.f76136f = i11;
        this.f76137g = l;
        this.f76138h = interfaceC7000t0;
        this.f76139j = interfaceC7000t1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InterfaceC7000t0 interfaceC7000t0 = this.f76138h;
        InterfaceC7000t0 interfaceC7000t1 = this.f76139j;
        return new h(this.f76132b, this.f76133c, this.f76134d, this.f76135e, this.f76136f, this.f76137g, interfaceC7000t0, interfaceC7000t1, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11 */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f76131a;
        try {
            if (i10 == 0) {
                r.b(obj);
                i iVar = this.f76132b;
                if (!iVar.f76157c) {
                    return Unit.f62964a;
                }
                a aVar2 = new a(this.f76133c, iVar, this.f76134d, this.f76135e, this.f76136f, this.f76137g, this.f76138h, null);
                this.f76131a = 1;
                Object objB = S0.b(5000L, aVar2, this);
                this = objB;
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                this = this;
            }
        } catch (Nj.Q0 unused) {
            ((p308oi.a) this.f76139j.getValue()).invoke();
        }
        return Unit.f62964a;
    }
}
