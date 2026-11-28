package p466x0;

import Ck.G;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", l = {566}, m = "invokeSuspend")
public final class r extends i implements l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6752v<Object> f82689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f82690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f82691d;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", l = {568}, m = "invokeSuspend")
    public static final class a extends i implements p<Pair<? extends V<Object>, Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f82692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f82693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i f82694c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C6752v<Object> f82695d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p308oi.r<? super InterfaceC6738i, ? super V<Object>, Object, ? super Continuation<? super Unit>, ? extends Object> rVar, C6752v<Object> c6752v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f82694c = (i) rVar;
            this.f82695d = c6752v;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.r] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f82694c, this.f82695d, continuation);
            aVar.f82693b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Pair<? extends V<Object>, Object> pair, Continuation<? super Unit> continuation) {
            return ((a) create(pair, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.r] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f82692a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Pair pair = (Pair) this.f82693b;
                V v9 = (V) pair.component1();
                Object objComponent2 = pair.component2();
                C6749s c6749s = this.f82695d.f82721n;
                this.f82692a = 1;
                if (this.f82694c.invoke(c6749s, v9, objComponent2, this) == aVar) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public r(C6752v<Object> c6752v, Object obj, p308oi.r<? super InterfaceC6738i, ? super V<Object>, Object, ? super Continuation<? super Unit>, ? extends Object> rVar, Continuation<? super r> continuation) {
        super(1, continuation);
        this.f82689b = c6752v;
        this.f82690c = obj;
        this.f82691d = (i) rVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.r] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new r(this.f82689b, this.f82690c, this.f82691d, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((r) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [gi.i, oi.r] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f82688a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Object obj2 = this.f82690c;
            C6752v<Object> c6752v = this.f82689b;
            c6752v.i(obj2);
            G g10 = new G(c6752v, 11);
            a aVar2 = new a(this.f82691d, c6752v, null);
            this.f82688a = 1;
            if (C6745n.a(g10, aVar2, this) == aVar) {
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
