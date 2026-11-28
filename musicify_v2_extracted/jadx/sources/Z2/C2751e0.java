package Z2;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Z2.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidget$update$4", f = "GlanceAppWidget.kt", l = {BR.hasVariation}, m = "invokeSuspend", v = 1)
public final class C2751e0 extends p150gi.i implements p308oi.r<p195j3.t, C2764l, Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ C2764l f27748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f27749c;

    @Override // p308oi.r
    public final Object invoke(p195j3.t tVar, C2764l c2764l, Boolean bool, Continuation<? super Unit> continuation) {
        boolean zBooleanValue = bool.booleanValue();
        C2751e0 c2751e0 = new C2751e0(4, continuation);
        c2751e0.f27748b = c2764l;
        c2751e0.f27749c = zBooleanValue;
        return c2751e0.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f27747a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C2764l c2764l = this.f27748b;
            if (this.f27749c) {
                this.f27747a = 1;
                Object objI = c2764l.i(C2764l.c.f27807a, this);
                if (objI != aVar) {
                    objI = Unit.f62964a;
                }
                if (objI == aVar) {
                    return aVar;
                }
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
