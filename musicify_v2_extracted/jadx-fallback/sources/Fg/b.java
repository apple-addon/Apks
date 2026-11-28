package Fg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p385sg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fg.a f4410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f4412c;

    public b(Fg.a r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f4410a = r1
            r0.f4411b = r2
            return
    }

    @Override // p385sg.a
    public final p385sg.e a(java.lang.String r2) {
            r1 = this;
            Fg.e r0 = new Fg.e
            Fg.a r1 = r1.f4410a
            Fg.d r1 = r1.b(r2)
            r0.<init>(r1)
            return r0
    }

    @Override // p385sg.a
    public final boolean b() {
            r1 = this;
            java.lang.String r0 = r1.f4412c
            if (r0 == 0) goto Lc
            boolean r1 = r1.d(r0)
            if (r1 == 0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // p385sg.a
    public final synchronized void c(java.lang.String r7, long r8, p501yg.B r10) {
            r6 = this;
            monitor-enter(r6)
            r6.f4412c = r7     // Catch: java.lang.Throwable -> L18
            com.google.firebase.crashlytics.ndk.b r0 = new com.google.firebase.crashlytics.ndk.b     // Catch: java.lang.Throwable -> L18
            r1 = r6
            r2 = r7
            r3 = r8
            r5 = r10
            r0.<init>(r1, r2, r3, r5)     // Catch: java.lang.Throwable -> L15
            boolean r6 = r1.f4411b     // Catch: java.lang.Throwable -> L15
            if (r6 == 0) goto L13
            r0.a()     // Catch: java.lang.Throwable -> L15
        L13:
            monitor-exit(r1)
            return
        L15:
            r0 = move-exception
        L16:
            r6 = r0
            goto L1b
        L18:
            r0 = move-exception
            r1 = r6
            goto L16
        L1b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            throw r6
    }

    @Override // p385sg.a
    public final boolean d(java.lang.String r1) {
            r0 = this;
            Fg.a r0 = r0.f4410a
            Fg.d r0 = r0.b(r1)
            Fg.d$b r0 = r0.f4413a
            if (r0 == 0) goto L1a
            java.io.File r1 = r0.f4425a
            if (r1 == 0) goto L14
            boolean r1 = r1.exists()
            if (r1 != 0) goto L18
        L14:
            yg.c r0 = r0.f4426b
            if (r0 == 0) goto L1a
        L18:
            r0 = 1
            return r0
        L1a:
            r0 = 0
            return r0
    }
}
