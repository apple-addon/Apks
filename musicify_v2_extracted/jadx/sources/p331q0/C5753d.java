package p331q0;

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

/* JADX INFO: renamed from: q0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", l = {718}, m = "invokeSuspend", v = 1)
public final class C5753d extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f69110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Object> f69111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f69112d;

    /* JADX INFO: renamed from: q0.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F<InterfaceC1721r0> f69113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ G f69114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i f69115c;

        /* JADX INFO: renamed from: q0.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", l = {725}, m = "invokeSuspend", v = 1)
        public static final class C0808a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f69116a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f69117b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f69118c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ G f69119d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0808a(p<Object, ? super Continuation<? super Unit>, ? extends Object> pVar, Object obj, G g10, Continuation<? super C0808a> continuation) {
                super(2, continuation);
                this.f69117b = (i) pVar;
                this.f69118c = obj;
                this.f69119d = g10;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [gi.i, oi.p] */
            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0808a(this.f69117b, this.f69118c, this.f69119d, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0808a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.p] */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f69116a;
                if (i10 == 0) {
                    r.b(obj);
                    this.f69116a = 1;
                    if (this.f69117b.invoke(this.f69118c, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                H.d(this.f69119d, new C5747a());
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: q0.d$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", l = {721}, m = "emit", v = 1)
        public static final class b extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f69120a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public InterfaceC1721r0 f69121b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f69122c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ a<T> f69123d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f69124e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(a<? super T> aVar, Continuation<? super b> continuation) {
                super(continuation);
                this.f69123d = aVar;
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f69122c = obj;
                this.f69124e |= Integer.MIN_VALUE;
                return this.f69123d.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(F<InterfaceC1721r0> f10, G g10, p<Object, ? super Continuation<? super Unit>, ? extends Object> pVar) {
            this.f69113a = f10;
            this.f69114b = g10;
            this.f69115c = (i) pVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation<? super Unit> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f69124e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f69124e = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, continuation);
                }
            } else {
                bVar = new b(this, continuation);
            }
            Object obj2 = bVar.f69122c;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = bVar.f69124e;
            F<InterfaceC1721r0> f10 = this.f69113a;
            if (i11 == 0) {
                r.b(obj2);
                InterfaceC1721r0 interfaceC1721r0 = f10.f62969a;
                if (interfaceC1721r0 != null) {
                    interfaceC1721r0.a(new C5747a());
                    bVar.f69120a = obj;
                    bVar.f69121b = interfaceC1721r0;
                    bVar.f69124e = 1;
                    if (interfaceC1721r0.L(bVar) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = bVar.f69120a;
                r.b(obj2);
            }
            I i12 = I.UNDISPATCHED;
            ?? r10 = this.f69115c;
            G g10 = this.f69114b;
            f10.f62969a = (T) C1699g.c(g10, null, i12, new C0808a(r10, obj, g10, null), 1);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5753d(p308oi.a<Object> aVar, p<Object, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super C5753d> continuation) {
        super(2, continuation);
        this.f69111c = aVar;
        this.f69112d = (i) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5753d c5753d = new C5753d(this.f69111c, this.f69112d, continuation);
        c5753d.f69110b = obj;
        return c5753d;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C5753d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f69109a;
        if (i10 == 0) {
            r.b(obj);
            G g10 = (G) this.f69110b;
            F f10 = new F();
            m0 m0VarL = f.l(this.f69111c);
            a aVar2 = new a(f10, g10, this.f69112d);
            this.f69109a = 1;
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
