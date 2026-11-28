package p466x0;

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
import p020ai.r;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: x0.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", l = {708}, m = "invokeSuspend")
public final class C6744m extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f82633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Object> f82634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f82635d;

    /* JADX INFO: renamed from: x0.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F<InterfaceC1721r0> f82636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ G f82637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i f82638c;

        /* JADX INFO: renamed from: x0.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", l = {715}, m = "invokeSuspend")
        public static final class C0880a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f82639a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f82640b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f82641c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ G f82642d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0880a(p<Object, ? super Continuation<? super Unit>, ? extends Object> pVar, Object obj, G g10, Continuation<? super C0880a> continuation) {
                super(2, continuation);
                this.f82640b = (i) pVar;
                this.f82641c = obj;
                this.f82642d = g10;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [gi.i, oi.p] */
            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0880a(this.f82640b, this.f82641c, this.f82642d, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0880a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.p] */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f82639a;
                if (i10 == 0) {
                    r.b(obj);
                    this.f82639a = 1;
                    if (this.f82640b.invoke(this.f82641c, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                H.d(this.f82642d, new C6736h());
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: x0.m$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", l = {711}, m = "emit")
        public static final class b extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f82643a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public InterfaceC1721r0 f82644b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f82645c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ a<T> f82646d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f82647e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(a<? super T> aVar, Continuation<? super b> continuation) {
                super(continuation);
                this.f82646d = aVar;
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f82645c = obj;
                this.f82647e |= Integer.MIN_VALUE;
                return this.f82646d.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(F<InterfaceC1721r0> f10, G g10, p<Object, ? super Continuation<? super Unit>, ? extends Object> pVar) {
            this.f82636a = f10;
            this.f82637b = g10;
            this.f82638c = (i) pVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation<? super Unit> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f82647e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f82647e = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, continuation);
                }
            } else {
                bVar = new b(this, continuation);
            }
            Object obj2 = bVar.f82645c;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = bVar.f82647e;
            F<InterfaceC1721r0> f10 = this.f82636a;
            if (i11 == 0) {
                r.b(obj2);
                InterfaceC1721r0 interfaceC1721r0 = f10.f62969a;
                if (interfaceC1721r0 != null) {
                    interfaceC1721r0.a(new C6736h());
                    bVar.f82643a = obj;
                    bVar.f82644b = interfaceC1721r0;
                    bVar.f82647e = 1;
                    if (interfaceC1721r0.L(bVar) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = bVar.f82643a;
                r.b(obj2);
            }
            I i12 = I.UNDISPATCHED;
            ?? r10 = this.f82638c;
            G g10 = this.f82637b;
            f10.f62969a = (T) C1699g.c(g10, null, i12, new C0880a(r10, obj, g10, null), 1);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6744m(p308oi.a<Object> aVar, p<Object, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super C6744m> continuation) {
        super(2, continuation);
        this.f82634c = aVar;
        this.f82635d = (i) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6744m c6744m = new C6744m(this.f82634c, this.f82635d, continuation);
        c6744m.f82633b = obj;
        return c6744m;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C6744m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f82632a;
        if (i10 == 0) {
            r.b(obj);
            G g10 = (G) this.f82633b;
            F f10 = new F();
            m0 m0VarL = f.l(this.f82634c);
            a aVar2 = new a(f10, g10, this.f82635d);
            this.f82632a = 1;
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
