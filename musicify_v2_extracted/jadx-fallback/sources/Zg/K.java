package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K implements android.app.Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Zg.K f28472a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f28473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Zg.F f28474c;

    static {
            Zg.K r0 = new Zg.K
            r0.<init>()
            Zg.K.f28472a = r0
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(android.app.Activity r1, android.os.Bundle r2) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(android.app.Activity r1) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(android.app.Activity r1) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            Zg.F r0 = Zg.K.f28474c
            if (r0 == 0) goto Ld
            r1 = 2
            r0.b(r1)
        Ld:
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(android.app.Activity r1) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            Zg.F r0 = Zg.K.f28474c
            r1 = 1
            if (r0 == 0) goto L10
            r0.b(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 != 0) goto L15
            Zg.K.f28473b = r1
        L15:
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(android.app.Activity r1, android.os.Bundle r2) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(android.app.Activity r1) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(android.app.Activity r1) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }
}
