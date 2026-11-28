package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.WidgetPreferencesManager$appWidgetVibrantBackgroundAllowedFlow$1", f = "WidgetPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class f1 extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f60817a;

    public f1() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            ja.f1 r1 = new ja.f1
            r0 = 2
            r1.<init>(r0, r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r1.f60817a = r2
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.booleanValue()
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.f1 r0 = (p202ja.f1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            boolean r1 = r1.f60817a
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r2 = p202ja.h1.f60831f
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.set(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
