package p024b0;

import Ck.V;
import Nj.C1699g;
import Nj.G;
import Nj.I;
import Nj.InterfaceC1721r0;
import O.C1755i0;
import O.S;
import Sb.J4;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p173i1.E;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", l = {}, m = "invokeSuspend", v = 1)
public final class Z0 extends i implements p<G, Continuation<? super InterfaceC1721r0>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f34442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f34443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3024m1 f34444c;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$1", f = "LongPressTextDragObserver.kt", l = {67}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E f34446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC3024m1 f34447c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(E e10, InterfaceC3024m1 interfaceC3024m1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f34446b = e10;
            this.f34447c = interfaceC3024m1;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f34446b, this.f34447c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f34445a;
            if (i10 == 0) {
                r.b(obj);
                this.f34445a = 1;
                Object objB = C1755i0.b(this.f34446b, new C2988a1(this.f34447c, null), this);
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
    @e(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$2", f = "LongPressTextDragObserver.kt", l = {68}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E f34449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC3024m1 f34450c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(E e10, InterfaceC3024m1 interfaceC3024m1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f34449b = e10;
            this.f34450c = interfaceC3024m1;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f34449b, this.f34450c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f34448a;
            if (i10 == 0) {
                r.b(obj);
                this.f34448a = 1;
                InterfaceC3024m1 interfaceC3024m1 = this.f34450c;
                Object objE = S.e(this.f34449b, new J4(interfaceC3024m1, 2), new V(interfaceC3024m1, 2), new Sa.r(interfaceC3024m1, 2), new Y0(interfaceC3024m1), this);
                if (objE != obj2) {
                    objE = Unit.f62964a;
                }
                if (objE == obj2) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z0(E e10, InterfaceC3024m1 interfaceC3024m1, Continuation<? super Z0> continuation) {
        super(2, continuation);
        this.f34443b = e10;
        this.f34444c = interfaceC3024m1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Z0 z10 = new Z0(this.f34443b, this.f34444c, continuation);
        z10.f34442a = obj;
        return z10;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super InterfaceC1721r0> continuation) {
        return ((Z0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        G g10 = (G) this.f34442a;
        I i10 = I.UNDISPATCHED;
        E e10 = this.f34443b;
        InterfaceC3024m1 interfaceC3024m1 = this.f34444c;
        C1699g.c(g10, null, i10, new a(e10, interfaceC3024m1, null), 1);
        return C1699g.c(g10, null, i10, new b(e10, interfaceC3024m1, null), 1);
    }
}
