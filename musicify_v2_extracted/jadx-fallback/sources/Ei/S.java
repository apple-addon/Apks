package Ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S implements Jd.b, p245le.InterfaceC5409n, p396t6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f3420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f3421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f3422d;

    public S(Ei.InterfaceC1076i r2, java.util.List r3, Ei.S r4) {
            r1 = this;
            r0 = 0
            r1.f3419a = r0
            java.lang.String r0 = "classifierDescriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "arguments"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f3420b = r2
            r1.f3421c = r3
            r1.f3422d = r4
            return
    }

    public /* synthetic */ S(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f3419a = r4
            r0.f3420b = r1
            r0.f3421c = r2
            r0.f3422d = r3
            r0.<init>()
            return
    }

    @Override // p396t6.b
    public void A() {
            r3 = this;
            int r0 = com.apple.android.music.navigation.deeplink.z.f45641b
            ja.c r0 = p202ja.C5107c.f60731a
            r0.getClass()
            ja.E0 r0 = p202ja.C5107c.f()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60737d
            r0.h(r2, r1)
            java.lang.Object r3 = r3.f3421c
            U5.G r3 = (U5.G) r3
            r0 = 0
            r3.invoke(r0)
            return
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            Ve.l r4 = (Ve.l) r4
            ge.K r3 = (p146ge.K) r3
            java.lang.Object r0 = r2.f3420b
            be.Q r0 = (p038be.Q) r0
            int r0 = r0.f35938G
            r1 = 1
            if (r0 == r1) goto Le
            goto Lf
        Le:
            r1 = 0
        Lf:
            java.lang.String r0 = "Not active connection"
            p283ne.C5538m.j(r0, r1)
            java.lang.Object r0 = r2.f3421c
            be.e$d r0 = (p038be.C3116e.d) r0
            if (r0 == 0) goto L37
            android.os.IInterface r3 = r3.z()
            ge.j r3 = (p146ge.C5001j) r3
            ke.c r0 = com.google.android.gms.internal.cast.C4498s2.a()
            android.os.Parcel r1 = r3.s()
            java.lang.Object r2 = r2.f3422d
            java.lang.String r2 = (java.lang.String) r2
            r1.writeString(r2)
            com.google.android.gms.internal.cast.C4369c0.b(r1, r0)
            r2 = 12
            r3.M3(r1, r2)
        L37:
            r2 = 0
            r4.b(r2)
            return
    }

    @Override // Zh.a
    public java.lang.Object get() {
            r3 = this;
            java.lang.Object r0 = r3.f3420b
            Jd.c r0 = (Jd.c) r0
            java.lang.Object r0 = r0.f9321a
            android.content.Context r0 = (android.content.Context) r0
            java.lang.Object r1 = r3.f3421c
            Zh.a r1 = (Zh.a) r1
            java.lang.Object r1 = r1.get()
            Od.d r1 = (Od.d) r1
            java.lang.Object r3 = r3.f3422d
            Ei.N r3 = (Ei.N) r3
            java.lang.Object r3 = r3.get()
            Nd.e r3 = (Nd.e) r3
            Nd.d r2 = new Nd.d
            r2.<init>(r0, r1, r3)
            return r2
    }

    public java.lang.String toString() {
            r3 = this;
            int r0 = r3.f3419a
            switch(r0) {
                case 2: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r3 = super.toString()
            return r3
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "NavDeepLinkRequest{"
            r0.<init>(r1)
            java.lang.Object r1 = r3.f3420b
            android.net.Uri r1 = (android.net.Uri) r1
            if (r1 == 0) goto L23
            java.lang.String r2 = " uri="
            r0.append(r2)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.append(r1)
        L23:
            java.lang.Object r1 = r3.f3421c
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L31
            java.lang.String r2 = " action="
            r0.append(r2)
            r0.append(r1)
        L31:
            java.lang.Object r3 = r3.f3422d
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L3f
            java.lang.String r1 = " mimetype="
            r0.append(r1)
            r0.append(r3)
        L3f:
            java.lang.String r3 = " }"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
    }

    @Override // p396t6.b
    public void u(int r6) {
            r5 = this;
            java.lang.String r0 = "install_referrer"
            ja.c r1 = p202ja.C5107c.f60731a
            r1.getClass()
            ja.E0 r1 = p202ja.C5107c.f()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r3 = p202ja.C5107c.f60737d
            r1.h(r3, r2)
            java.lang.Object r1 = r5.f3420b
            t6.a r1 = (p396t6.a) r1
            r2 = 0
            if (r6 != 0) goto L52
            java.lang.Object r6 = r5.f3422d
            com.apple.android.music.navigation.deeplink.z r6 = (com.apple.android.music.navigation.deeplink.z) r6
            Mf.c r3 = r1.h1()     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r3 = r3.f12486a
            android.os.Bundle r3 = (android.os.Bundle) r3
            int r4 = com.apple.android.music.navigation.deeplink.z.f45641b     // Catch: java.lang.Throwable -> L3d
            java.lang.String r4 = "install_version"
            r3.getString(r4)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r4 = "google_play_instant"
            r3.getBoolean(r4)     // Catch: java.lang.Throwable -> L3d
            r3.getString(r0)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r0 = r3.getString(r0)     // Catch: java.lang.Throwable -> L3d
            android.net.Uri r6 = com.apple.android.music.navigation.deeplink.z.a(r6, r0)     // Catch: java.lang.Throwable -> L3d
            goto L42
        L3d:
            r6 = move-exception
            ai.q$a r6 = p020ai.r.a(r6)
        L42:
            java.lang.Throwable r0 = p020ai.q.a(r6)
            if (r0 == 0) goto L4a
            int r0 = com.apple.android.music.navigation.deeplink.z.f45641b
        L4a:
            boolean r0 = r6 instanceof ai.q.a
            if (r0 == 0) goto L4f
            r6 = r2
        L4f:
            android.net.Uri r6 = (android.net.Uri) r6
            goto L55
        L52:
            int r6 = com.apple.android.music.navigation.deeplink.z.f45641b
            r6 = r2
        L55:
            int r0 = com.apple.android.music.navigation.deeplink.z.f45641b
            java.util.Objects.toString(r6)
            r0 = 3
            r1.f76103b = r0
            t6.a$a r0 = r1.f76106e
            if (r0 == 0) goto L70
            r0 = 2
            java.lang.String r3 = "InstallReferrerClient"
            android.util.Log.isLoggable(r3, r0)
            android.content.Context r0 = r1.f76104c
            t6.a$a r3 = r1.f76106e
            r0.unbindService(r3)
            r1.f76106e = r2
        L70:
            r1.f76105d = r2
            java.lang.Object r5 = r5.f3421c
            U5.G r5 = (U5.G) r5
            r5.invoke(r6)
            return
    }
}
