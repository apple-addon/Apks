package O;

import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: O.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", l = {1549}, m = "invokeSuspend", v = 1)
public final class C1754i extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ck.e0 f14018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1764n.a f14019d;

    /* JADX INFO: renamed from: O.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<InterfaceC1721r0> f14020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Nj.G f14021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1764n.a f14022c;

        /* JADX INFO: renamed from: O.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", l = {1556}, m = "invokeSuspend", v = 1)
        public static final class C0137a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f14023a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1764n.a f14024b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f14025c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Nj.G f14026d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0137a(C1764n.a aVar, Object obj, Nj.G g10, Continuation continuation) {
                super(2, continuation);
                this.f14024b = aVar;
                this.f14025c = obj;
                this.f14026d = g10;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0137a(this.f14024b, this.f14025c, this.f14026d, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((C0137a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f14023a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    this.f14023a = 1;
                    if (this.f14024b.invoke(this.f14025c, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                Nj.H.d(this.f14026d, new C1736a());
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: O.i$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", l = {1552}, m = "emit", v = 1)
        public static final class b extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f14027a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public InterfaceC1721r0 f14028b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f14029c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ a<T> f14030d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f14031e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(a<? super T> aVar, Continuation<? super b> continuation) {
                super(continuation);
                this.f14030d = aVar;
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f14029c = obj;
                this.f14031e |= Integer.MIN_VALUE;
                return this.f14030d.emit(null, this);
            }
        }

        public a(kotlin.jvm.internal.F f10, Nj.G g10, C1764n.a aVar) {
            this.f14020a = f10;
            this.f14021b = g10;
            this.f14022c = aVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation<? super Unit> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f14031e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f14031e = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, continuation);
                }
            } else {
                bVar = new b(this, continuation);
            }
            Object obj2 = bVar.f14029c;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = bVar.f14031e;
            kotlin.jvm.internal.F<InterfaceC1721r0> f10 = this.f14020a;
            if (i11 == 0) {
                p020ai.r.b(obj2);
                InterfaceC1721r0 interfaceC1721r0 = f10.f62969a;
                if (interfaceC1721r0 != null) {
                    interfaceC1721r0.a(new C1736a());
                    bVar.f14027a = obj;
                    bVar.f14028b = interfaceC1721r0;
                    bVar.f14031e = 1;
                    if (interfaceC1721r0.L(bVar) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = bVar.f14027a;
                p020ai.r.b(obj2);
            }
            Nj.I i12 = Nj.I.UNDISPATCHED;
            C1764n.a aVar2 = this.f14022c;
            Nj.G g10 = this.f14021b;
            f10.f62969a = (T) C1699g.c(g10, null, i12, new C0137a(aVar2, obj, g10, null), 1);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1754i(Ck.e0 e0Var, C1764n.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f14018c = e0Var;
        this.f14019d = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1754i c1754i = new C1754i(this.f14018c, this.f14019d, continuation);
        c1754i.f14017b = obj;
        return c1754i;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C1754i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f14016a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.G g10 = (Nj.G) this.f14017b;
            kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
            Qj.m0 m0VarL = C4.f.l(this.f14018c);
            a aVar2 = new a(f10, g10, this.f14019d);
            this.f14016a = 1;
            if (m0VarL.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
