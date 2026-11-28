package O;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: O.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", l = {1175}, m = "invokeSuspend", v = 1)
public final class C1764n extends p150gi.i implements p308oi.l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1768p<Object> f14103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f14105d;

    /* JADX INFO: renamed from: O.n$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", l = {1177}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Pair<? extends Y<Object>, Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f14107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f14108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C1768p<Object> f14109d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p308oi.r<? super InterfaceC1739b, ? super Y<Object>, Object, ? super Continuation<? super Unit>, ? extends Object> rVar, C1768p<Object> c1768p, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f14108c = (p150gi.i) rVar;
            this.f14109d = c1768p;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.r] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f14108c, this.f14109d, continuation);
            aVar.f14107b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Pair<? extends Y<Object>, Object> pair, Continuation<? super Unit> continuation) {
            return ((a) create(pair, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.r] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f14106a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Pair pair = (Pair) this.f14107b;
                Y y10 = (Y) pair.component1();
                Object objComponent2 = pair.component2();
                C1766o c1766o = this.f14109d.f14172n;
                this.f14106a = 1;
                if (this.f14108c.invoke(c1766o, y10, objComponent2, this) == aVar) {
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
    public C1764n(C1768p<Object> c1768p, Object obj, p308oi.r<? super InterfaceC1739b, ? super Y<Object>, Object, ? super Continuation<? super Unit>, ? extends Object> rVar, Continuation<? super C1764n> continuation) {
        super(1, continuation);
        this.f14103b = c1768p;
        this.f14104c = obj;
        this.f14105d = (p150gi.i) rVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.r] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C1764n(this.f14103b, this.f14104c, this.f14105d, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C1764n) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [gi.i, oi.r] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f14102a;
        Object obj2 = this.f14104c;
        C1768p<Object> c1768p = this.f14103b;
        if (i10 == 0) {
            p020ai.r.b(obj);
            c1768p.l.setValue(obj2);
            Ck.e0 e0Var = new Ck.e0(c1768p, 1);
            a aVar2 = new a(this.f14105d, c1768p, null);
            this.f14102a = 1;
            if (C1758k.b(e0Var, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        if (c1768p.f14160a.invoke(obj2).booleanValue()) {
            c1768p.f14172n.a(c1768p.c().c(obj2), c1768p.f14170k.a());
            c1768p.f14167h.setValue(obj2);
            c1768p.f14166g.setValue(obj2);
        }
        return Unit.f62964a;
    }
}
