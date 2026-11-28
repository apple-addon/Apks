package androidx.glance.appwidget;

import Nj.G;
import Z2.C2758i;
import android.util.Log;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory$loadData$1", f = "GlanceRemoteViewsService.kt", l = {110}, m = "invokeSuspend", v = 1)
public final class c extends i implements p<G, Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GlanceRemoteViewsService.a f31215b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(GlanceRemoteViewsService.a aVar, Continuation<? super c> continuation) {
        super(2, continuation);
        this.f31215b = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.f31215b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Object> continuation) {
        return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f31214a;
        try {
            if (i10 == 0) {
                r.b(obj);
                GlanceRemoteViewsService.a aVar2 = this.f31215b;
                C2758i c2758i = new C2758i(aVar2.f31173b);
                this.f31214a = 1;
                if (GlanceRemoteViewsService.a.a(aVar2, c2758i, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        } catch (Throwable th2) {
            return new Integer(Log.e("GlanceRemoteViewService", "Error when trying to start session for list items", th2));
        }
    }
}
