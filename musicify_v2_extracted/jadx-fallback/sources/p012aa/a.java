package p012aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Z9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y9.f f28926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p320pa.e f28927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f28928c;

    public a(Y9.f r2, p320pa.e r3, java.util.ArrayList r4) {
            r1 = this;
            java.lang.String r0 = "wranglerPlayerController"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "remoteClient"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "listeners"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f28926a = r2
            r1.f28927b = r3
            java.util.ArrayList r2 = p042bi.v.O0(r4)
            r1.f28928c = r2
            return
    }

    @Override // Z9.a
    public final void a(Z9.a.InterfaceC0318a r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f28928c
            monitor-enter(r0)
            java.util.ArrayList r1 = r1.f28928c     // Catch: java.lang.Throwable -> La
            r1.add(r2)     // Catch: java.lang.Throwable -> La
            monitor-exit(r0)
            return
        La:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // Z9.a
    public final void b() {
            r5 = this;
            pa.e r5 = r5.f28927b
            sa.f r0 = r5.f68229e
            r0.c()
            int r0 = r5.f68231g
            r1 = -1
            if (r0 == r1) goto L24
            android.content.Context r0 = r5.f68225a
            java.lang.String r2 = "audio"
            java.lang.Object r0 = r0.getSystemService(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.media.AudioManager"
            kotlin.jvm.internal.l.e(r0, r2)
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            int r2 = r5.f68231g
            r3 = 0
            r4 = 3
            r0.setStreamVolume(r4, r2, r3)
            r5.f68231g = r1
        L24:
            return
    }

    @Override // Z9.a
    public final java.lang.String c() {
            r0 = this;
            pa.e r0 = r0.f28927b
            sa.f r0 = r0.f68229e
            pa.a r0 = r0.f75514j
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.f68202h
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // Z9.a
    public final p458wc.a[] d() {
            r6 = this;
            pa.e r6 = r6.f28927b
            sa.f r6 = r6.f68229e
            wc.a[] r6 = r6.f75511g
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r6.length
            r2 = 0
            r3 = r2
        Le:
            if (r3 >= r1) goto L1c
            r4 = r6[r3]
            boolean r5 = r4.f82304g
            if (r5 != 0) goto L19
            r0.add(r4)
        L19:
            int r3 = r3 + 1
            goto Le
        L1c:
            wc.a[] r6 = new p458wc.a[r2]
            java.lang.Object[] r6 = r0.toArray(r6)
            wc.a[] r6 = (p458wc.a[]) r6
            return r6
    }

    @Override // Z9.a
    public final java.lang.String e() {
            r0 = this;
            pa.e r0 = r0.f28927b
            sa.f r0 = r0.f68229e
            pa.a r0 = r0.f75514j
            if (r0 == 0) goto Le
            java.lang.String r0 = r0.f68203i
            if (r0 != 0) goto Ld
            goto Le
        Ld:
            return r0
        Le:
            java.lang.String r0 = ""
            return r0
    }

    @Override // Z9.a
    public final void f(Z9.a.InterfaceC0318a r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.ArrayList r0 = r1.f28928c
            monitor-enter(r0)
            java.util.ArrayList r1 = r1.f28928c     // Catch: java.lang.Throwable -> Lf
            r1.remove(r2)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return
        Lf:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // Z9.a
    public final boolean k() {
            r1 = this;
            pa.e r1 = r1.f28927b
            sa.f r1 = r1.f68229e
            sa.f$a r1 = r1.f75508d
            sa.f$a r0 = sa.f.a.Connected
            if (r1 != r0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // Z9.a
    public final void setVolume(float r4) {
            r3 = this;
            r0 = -1110651699(0xffffffffbdcccccd, float:-0.1)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L1e
            Y9.f r3 = r3.f28926a
            r3.getClass()
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            Y9.q r1 = new Y9.q
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
        L1e:
            return
    }
}
