package p466x0;

import Ck.F;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: renamed from: x0.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", l = {518}, m = "invokeSuspend")
public final class C6747p extends i implements l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6752v<Object> f82658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C6750t f82659c;

    /* JADX INFO: renamed from: x0.p$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", l = {519}, m = "invokeSuspend")
    public static final class a extends i implements p<V<Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f82660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f82661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C6750t f82662c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C6752v<Object> f82663d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Continuation continuation, C6750t c6750t, C6752v c6752v) {
            super(2, continuation);
            this.f82662c = c6750t;
            this.f82663d = c6752v;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(continuation, this.f82662c, this.f82663d);
            aVar.f82661b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(V<Object> v9, Continuation<? super Unit> continuation) {
            return ((a) create(v9, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f82660a;
            if (i10 == 0) {
                r.b(obj);
                V<Object> v9 = (V) this.f82661b;
                C6749s c6749s = this.f82663d.f82721n;
                this.f82660a = 1;
                if (this.f82662c.invoke(c6749s, v9, this) == aVar) {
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
    public C6747p(Continuation continuation, C6750t c6750t, C6752v c6752v) {
        super(1, continuation);
        this.f82658b = c6752v;
        this.f82659c = c6750t;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6747p(continuation, this.f82659c, this.f82658b);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C6747p) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f82657a;
        if (i10 == 0) {
            r.b(obj);
            C6752v<Object> c6752v = this.f82658b;
            F f10 = new F(c6752v, 9);
            a aVar2 = new a(null, this.f82659c, c6752v);
            this.f82657a = 1;
            if (C6745n.a(f10, aVar2, this) == aVar) {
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
