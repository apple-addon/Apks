package androidx.glance.appwidget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory", f = "GlanceRemoteViewsService.kt", l = {119, 129, 132}, m = "startSessionIfNeededAndWaitUntilReady", v = 1)
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f31216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.glance.appwidget.GlanceRemoteViewsService.a f31217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31218c;

    public d(androidx.glance.appwidget.GlanceRemoteViewsService.a r1, p150gi.c r2) {
            r0 = this;
            r0.f31217b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f31216a = r2
            int r2 = r1.f31218c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f31218c = r2
            androidx.glance.appwidget.GlanceRemoteViewsService$a r2 = r1.f31217b
            r0 = 0
            java.lang.Object r1 = androidx.glance.appwidget.GlanceRemoteViewsService.a.a(r2, r0, r1)
            return r1
    }
}
