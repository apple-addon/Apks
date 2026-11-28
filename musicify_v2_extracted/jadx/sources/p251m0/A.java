package p251m0;

import F7.v;
import Nj.C1699g;
import Nj.G;
import Nj.I;
import Nj.InterfaceC1721r0;
import O.C1755i0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p173i1.E;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2", f = "TextFieldSelectionState.kt", l = {}, m = "invokeSuspend", v = 1)
public final class A extends i implements p<G, Continuation<? super InterfaceC1721r0>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f64618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f64619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E f64620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f64621d;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1", f = "TextFieldSelectionState.kt", l = {506}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f64623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ E f64624c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(E e10, Continuation continuation, q qVar) {
            super(2, continuation);
            this.f64623b = qVar;
            this.f64624c = e10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f64624c, continuation, this.f64623b);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f64622a;
            if (i10 == 0) {
                r.b(obj);
                this.f64622a = 1;
                if (this.f64623b.i(this.f64624c, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2", f = "TextFieldSelectionState.kt", l = {508}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E f64626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ q f64627c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f64628d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ q f64629a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ boolean f64630b;

            public a(q qVar, boolean z10) {
                this.f64629a = qVar;
                this.f64630b = z10;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(E e10, Continuation continuation, q qVar, boolean z10) {
            super(2, continuation);
            this.f64626b = e10;
            this.f64627c = qVar;
            this.f64628d = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f64626b, continuation, this.f64627c, this.f64628d);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f64625a;
            if (i10 == 0) {
                r.b(obj);
                q qVar = this.f64627c;
                a aVar = new a(qVar, this.f64628d);
                v vVar = new v(qVar, 5);
                this.f64625a = 1;
                Object objB = C1755i0.b(this.f64626b, new C5423c(aVar, vVar, null), this);
                if (objB != obj2) {
                    objB = Unit.f62964a;
                }
                if (objB == obj2) {
                    return obj2;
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

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$4", f = "TextFieldSelectionState.kt", l = {526}, m = "invokeSuspend", v = 1)
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f64632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ E f64633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f64634d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(E e10, Continuation continuation, q qVar, boolean z10) {
            super(2, continuation);
            this.f64632b = qVar;
            this.f64633c = e10;
            this.f64634d = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            boolean z10 = this.f64634d;
            return new c(this.f64633c, continuation, this.f64632b, z10);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f64631a;
            if (i10 == 0) {
                r.b(obj);
                this.f64631a = 1;
                if (q.b(this.f64632b, this.f64633c, this.f64634d, this) == aVar) {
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
    public A(E e10, Continuation continuation, q qVar, boolean z10) {
        super(2, continuation);
        this.f64619b = qVar;
        this.f64620c = e10;
        this.f64621d = z10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        boolean z10 = this.f64621d;
        A a10 = new A(this.f64620c, continuation, this.f64619b, z10);
        a10.f64618a = obj;
        return a10;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super InterfaceC1721r0> continuation) {
        return ((A) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        G g10 = (G) this.f64618a;
        I i10 = I.UNDISPATCHED;
        q qVar = this.f64619b;
        E e10 = this.f64620c;
        C1699g.c(g10, null, i10, new a(e10, null, qVar), 1);
        boolean z10 = this.f64621d;
        C1699g.c(g10, null, i10, new b(e10, null, qVar, z10), 1).G(new Aa.a(qVar, 15));
        return C1699g.c(g10, null, i10, new c(e10, null, qVar, z10), 1);
    }
}
