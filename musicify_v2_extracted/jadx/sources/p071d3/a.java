package p071d3;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.appwidget.state.GlanceAppWidgetStateKt$updateAppWidgetState$4", f = "GlanceAppWidgetState.kt", l = {74}, m = "invokeSuspend", v = 1)
public final class a extends i implements p<O2.e, Continuation<? super O2.e>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f56571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f56572c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(p<? super O2.a, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super a> continuation) {
        super(2, continuation);
        this.f56572c = (i) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        a aVar = new a(this.f56572c, continuation);
        aVar.f56571b = obj;
        return aVar;
    }

    @Override // p308oi.p
    public final Object invoke(O2.e eVar, Continuation<? super O2.e> continuation) {
        return ((a) create(eVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f56570a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            O2.a aVar2 = (O2.a) this.f56571b;
            r.b(obj);
            return aVar2;
        }
        r.b(obj);
        O2.a aVarD = ((O2.e) this.f56571b).d();
        this.f56571b = aVarD;
        this.f56570a = 1;
        return this.f56572c.invoke(aVarD, this) == aVar ? aVar : aVarD;
    }
}
