package androidx.glance.appwidget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory$loadData$1", f = "GlanceRemoteViewsService.kt", l = {110}, m = "invokeSuspend", v = 1)
public final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.glance.appwidget.GlanceRemoteViewsService.a f31215b;

    public c(androidx.glance.appwidget.GlanceRemoteViewsService.a r1, kotlin.coroutines.Continuation<? super androidx.glance.appwidget.c> r2) {
            r0 = this;
            r0.f31215b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            androidx.glance.appwidget.c r1 = new androidx.glance.appwidget.c
            androidx.glance.appwidget.GlanceRemoteViewsService$a r0 = r0.f31215b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.glance.appwidget.c r0 = (androidx.glance.appwidget.c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f31214a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)     // Catch: java.lang.Throwable -> L2d
            goto L2a
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            Z2.i r5 = new Z2.i
            androidx.glance.appwidget.GlanceRemoteViewsService$a r1 = r4.f31215b
            int r3 = r1.f31173b
            r5.<init>(r3)
            r4.f31214a = r2     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r4 = androidx.glance.appwidget.GlanceRemoteViewsService.a.a(r1, r5, r4)     // Catch: java.lang.Throwable -> L2d
            if (r4 != r0) goto L2a
            return r0
        L2a:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2d
            return r4
        L2d:
            r4 = move-exception
            java.lang.String r5 = "GlanceRemoteViewService"
            java.lang.String r0 = "Error when trying to start session for list items"
            int r4 = android.util.Log.e(r5, r0, r4)
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r4)
            return r5
    }
}
