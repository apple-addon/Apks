package Z2;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Z2.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidget$resize$2", f = "GlanceAppWidget.kt", l = {192}, m = "invokeSuspend", v = 1)
public final class C2747c0 extends p150gi.i implements p308oi.r<p195j3.t, C2764l, Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ C2764l f27737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f27738c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2747c0(Bundle bundle, Continuation<? super C2747c0> continuation) {
        super(4, continuation);
        this.f27738c = bundle;
    }

    @Override // p308oi.r
    public final Object invoke(p195j3.t tVar, C2764l c2764l, Boolean bool, Continuation<? super Unit> continuation) {
        bool.getClass();
        C2747c0 c2747c0 = new C2747c0(this.f27738c, continuation);
        c2747c0.f27737b = c2764l;
        return c2747c0.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f27736a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C2764l c2764l = this.f27737b;
            this.f27736a = 1;
            c2764l.getClass();
            Object objI = c2764l.i(new C2764l.b(this.f27738c), this);
            if (objI != aVar) {
                objI = Unit.f62964a;
            }
            if (objI == aVar) {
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
