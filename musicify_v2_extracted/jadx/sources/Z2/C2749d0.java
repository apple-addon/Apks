package Z2;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Z2.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidget$triggerAction$2", f = "GlanceAppWidget.kt", l = {BR.hideTitle}, m = "invokeSuspend", v = 1)
public final class C2749d0 extends p150gi.i implements p308oi.r<p195j3.t, C2764l, Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ C2764l f27744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27745c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2749d0(String str, Continuation<? super C2749d0> continuation) {
        super(4, continuation);
        this.f27745c = str;
    }

    @Override // p308oi.r
    public final Object invoke(p195j3.t tVar, C2764l c2764l, Boolean bool, Continuation<? super Unit> continuation) {
        bool.getClass();
        C2749d0 c2749d0 = new C2749d0(this.f27745c, continuation);
        c2749d0.f27744b = c2764l;
        return c2749d0.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f27743a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C2764l c2764l = this.f27744b;
            this.f27743a = 1;
            c2764l.getClass();
            Object objI = c2764l.i(new C2764l.a(this.f27745c), this);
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
