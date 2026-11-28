package p245le;

/* JADX INFO: renamed from: le.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ComponentCallbacks2C5397b implements android.app.Application.ActivityLifecycleCallbacks, android.content.ComponentCallbacks2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p245le.ComponentCallbacks2C5397b f64388e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f64389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f64390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f64391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f64392d;

    /* JADX INFO: renamed from: le.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(boolean r1);
    }

    static {
            le.b r0 = new le.b
            r0.<init>()
            p245le.ComponentCallbacks2C5397b.f64388e = r0
            return
    }

    public ComponentCallbacks2C5397b() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>()
            r1.f64389a = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>()
            r1.f64390b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f64391c = r0
            r0 = 0
            r1.f64392d = r0
            return
    }

    public static void a(android.app.Application r2) {
            le.b r0 = p245le.ComponentCallbacks2C5397b.f64388e
            monitor-enter(r0)
            boolean r1 = r0.f64392d     // Catch: java.lang.Throwable -> L11
            if (r1 != 0) goto L13
            r2.registerActivityLifecycleCallbacks(r0)     // Catch: java.lang.Throwable -> L11
            r2.registerComponentCallbacks(r0)     // Catch: java.lang.Throwable -> L11
            r2 = 1
            r0.f64392d = r2     // Catch: java.lang.Throwable -> L11
            goto L13
        L11:
            r2 = move-exception
            goto L15
        L13:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r2
    }

    public final void b(boolean r3) {
            r2 = this;
            le.b r0 = p245le.ComponentCallbacks2C5397b.f64388e
            monitor-enter(r0)
            java.util.ArrayList r2 = r2.f64391c     // Catch: java.lang.Throwable -> L19
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L19
        L9:
            boolean r1 = r2.hasNext()     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L19
            le.b$a r1 = (p245le.ComponentCallbacks2C5397b.a) r1     // Catch: java.lang.Throwable -> L19
            r1.a(r3)     // Catch: java.lang.Throwable -> L19
            goto L9
        L19:
            r2 = move-exception
            goto L1d
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return
        L1d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r2
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(android.app.Activity r3, android.os.Bundle r4) {
            r2 = this;
            java.util.concurrent.atomic.AtomicBoolean r3 = r2.f64390b
            java.util.concurrent.atomic.AtomicBoolean r4 = r2.f64389a
            r0 = 1
            r1 = 0
            boolean r4 = r4.compareAndSet(r0, r1)
            r3.set(r0)
            if (r4 == 0) goto L12
            r2.b(r1)
        L12:
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(android.app.Activity r1) {
            r0 = this;
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(android.app.Activity r1) {
            r0 = this;
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(android.app.Activity r4) {
            r3 = this;
            java.util.concurrent.atomic.AtomicBoolean r4 = r3.f64390b
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f64389a
            r1 = 1
            r2 = 0
            boolean r0 = r0.compareAndSet(r1, r2)
            r4.set(r1)
            if (r0 == 0) goto L12
            r3.b(r2)
        L12:
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(android.app.Activity r1, android.os.Bundle r2) {
            r0 = this;
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(android.app.Activity r1) {
            r0 = this;
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(android.app.Activity r1) {
            r0 = this;
            return
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            return
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
            r0 = this;
            return
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int r3) {
            r2 = this;
            r0 = 20
            if (r3 != r0) goto L16
            java.util.concurrent.atomic.AtomicBoolean r3 = r2.f64389a
            r0 = 0
            r1 = 1
            boolean r3 = r3.compareAndSet(r0, r1)
            if (r3 == 0) goto L16
            java.util.concurrent.atomic.AtomicBoolean r3 = r2.f64390b
            r3.set(r1)
            r2.b(r1)
        L16:
            return
    }
}
