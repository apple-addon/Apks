package V0;

/* JADX INFO: renamed from: V0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2540f implements V0.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f23249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f23250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p004a1.a f23252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V0.ComponentCallbacks2C2538d f23253e;

    public C2540f(androidx.compose.ui.platform.a r4) {
            r3 = this;
            r3.<init>()
            r3.f23249a = r4
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r3.f23250b = r0
            V0.d r0 = new V0.d
            r0.<init>(r3)
            r3.f23253e = r0
            boolean r1 = r4.isAttachedToWindow()
            if (r1 == 0) goto L2b
            android.content.Context r1 = r4.getContext()
            boolean r2 = r3.f23251c
            if (r2 != 0) goto L2b
            android.content.Context r1 = r1.getApplicationContext()
            r1.registerComponentCallbacks(r0)
            r0 = 1
            r3.f23251c = r0
        L2b:
            V0.e r0 = new V0.e
            r0.<init>(r3)
            r4.addOnAttachStateChangeListener(r0)
            return
    }

    @Override // V0.I
    public final void a(Y0.e r2) {
            r1 = this;
            java.lang.Object r1 = r1.f23250b
            monitor-enter(r1)
            boolean r0 = r2.f26559s     // Catch: java.lang.Throwable -> L11
            if (r0 != 0) goto Ld
            r0 = 1
            r2.f26559s = r0     // Catch: java.lang.Throwable -> L11
            r2.b()     // Catch: java.lang.Throwable -> L11
        Ld:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L11
            monitor-exit(r1)
            return
        L11:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
    }

    @Override // V0.I
    public final p004a1.k b() {
            r1 = this;
            a1.a r0 = r1.f23252d
            if (r0 != 0) goto Lb
            a1.a r0 = new a1.a
            r0.<init>()
            r1.f23252d = r0
        Lb:
            return r0
    }

    @Override // V0.I
    public final Y0.e c() {
            r2 = this;
            java.lang.Object r0 = r2.f23250b
            monitor-enter(r0)
            androidx.compose.ui.platform.a r2 = r2.f23249a     // Catch: java.lang.Throwable -> L14
            r2.getUniqueDrawingId()     // Catch: java.lang.Throwable -> L14
            Y0.h r2 = new Y0.h     // Catch: java.lang.Throwable -> L14
            r2.<init>()     // Catch: java.lang.Throwable -> L14
            Y0.e r1 = new Y0.e     // Catch: java.lang.Throwable -> L14
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r0)
            return r1
        L14:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }
}
