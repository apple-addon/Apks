package V0;

/* JADX INFO: renamed from: V0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C2538d implements android.content.ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V0.C2540f f23241a;

    public ComponentCallbacks2C2538d(V0.C2540f r1) {
            r0 = this;
            r0.<init>()
            r0.f23241a = r1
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
            r0 = 40
            if (r3 < r0) goto L27
            V0.f r2 = r2.f23241a
            a1.a r3 = r2.f23252d
            r0 = 0
            if (r3 == 0) goto L25
            monitor-enter(r3)
            F.K<a1.a$a, a1.e> r1 = r3.f28636c     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            r1.g()     // Catch: java.lang.Throwable -> L14
            goto L16
        L14:
            r2 = move-exception
            goto L23
        L16:
            F.K<a1.a$a, a1.h> r1 = r3.f28637d     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L1d
            r1.g()     // Catch: java.lang.Throwable -> L14
        L1d:
            r3.f28638e = r0     // Catch: java.lang.Throwable -> L14
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)
            goto L25
        L23:
            monitor-exit(r3)
            throw r2
        L25:
            r2.f23252d = r0
        L27:
            return
    }
}
