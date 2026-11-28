package p482xh;

import C4.f;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.I;
import Nj.InterfaceC1721r0;
import Qj.InterfaceC1833h;
import Qj.m0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.n;
import p020ai.r;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: xh.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", l = {718}, m = "invokeSuspend")
public final class C6863h extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f84020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f84021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f84022d;

    /* JADX INFO: renamed from: xh.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F<InterfaceC1721r0> f84023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ G f84024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i f84025c;

        /* JADX INFO: renamed from: xh.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", l = {724}, m = "invokeSuspend")
        public static final class C0890a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f84026a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f84027b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f84028c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ G f84029d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0890a(p<Object, ? super Continuation<? super Unit>, ? extends Object> pVar, Object obj, G g10, Continuation<? super C0890a> continuation) {
                super(2, continuation);
                this.f84027b = (i) pVar;
                this.f84028c = obj;
                this.f84029d = g10;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [gi.i, oi.p] */
            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0890a(this.f84027b, this.f84028c, this.f84029d, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0890a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.p] */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f84026a;
                if (i10 == 0) {
                    r.b(obj);
                    this.f84026a = 1;
                    if (this.f84027b.invoke(this.f84028c, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                H.d(this.f84029d, new C6856a());
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: xh.h$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", l = {721}, m = "emit")
        public static final class b extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public a f84030a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Object f84031b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public InterfaceC1721r0 f84032c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public /* synthetic */ Object f84033d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ a<T> f84034e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f84035f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(a<? super T> aVar, Continuation<? super b> continuation) {
                super(continuation);
                this.f84034e = aVar;
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f84033d = obj;
                this.f84035f |= Integer.MIN_VALUE;
                return this.f84034e.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(F<InterfaceC1721r0> f10, G g10, p<Object, ? super Continuation<? super Unit>, ? extends Object> pVar) {
            this.f84023a = f10;
            this.f84024b = g10;
            this.f84025c = (i) pVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r2v2, types: [gi.i, oi.p] */
        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation<? super Unit> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f84035f;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f84035f = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, continuation);
                }
            } else {
                bVar = new b(this, continuation);
            }
            Object obj2 = bVar.f84033d;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = bVar.f84035f;
            if (i11 == 0) {
                r.b(obj2);
                InterfaceC1721r0 interfaceC1721r0 = this.f84023a.f62969a;
                if (interfaceC1721r0 != null) {
                    interfaceC1721r0.a(new C6856a());
                    bVar.f84030a = this;
                    bVar.f84031b = obj;
                    bVar.f84032c = interfaceC1721r0;
                    bVar.f84035f = 1;
                    if (interfaceC1721r0.L(bVar) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = bVar.f84031b;
                this = bVar.f84030a;
                r.b(obj2);
            }
            F<InterfaceC1721r0> f10 = this.f84023a;
            I i12 = I.UNDISPATCHED;
            ?? r10 = this.f84025c;
            G g10 = this.f84024b;
            f10.f62969a = (T) C1699g.c(g10, null, i12, new C0890a(r10, obj, g10, null), 1);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6863h(p308oi.a<Object> aVar, p<Object, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super C6863h> continuation) {
        super(2, continuation);
        this.f84021c = (n) aVar;
        this.f84022d = (i) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.internal.n, oi.a] */
    /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6863h c6863h = new C6863h(this.f84021c, this.f84022d, continuation);
        c6863h.f84020b = obj;
        return c6863h;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C6863h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.internal.n, oi.a] */
    /* JADX WARN: Type inference failed for: r5v0, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f84019a;
        if (i10 == 0) {
            r.b(obj);
            G g10 = (G) this.f84020b;
            F f10 = new F();
            m0 m0VarL = f.l(this.f84021c);
            a aVar2 = new a(f10, g10, this.f84022d);
            this.f84019a = 1;
            if (m0VarL.collect(aVar2, this) == aVar) {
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
