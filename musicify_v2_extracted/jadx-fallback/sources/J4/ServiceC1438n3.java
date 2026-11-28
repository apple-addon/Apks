package J4;

/* JADX INFO: renamed from: J4.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ServiceC1438n3 extends K4.g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final K4.B f8832j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final J4.G2 f8833k;
    public final J4.C1419k<K4.B.b> l;

    public ServiceC1438n3(J4.G2 r2) {
            r1 = this;
            r1.<init>()
            android.content.Context r0 = r2.f8082f
            K4.B r0 = K4.B.a(r0)
            r1.f8832j = r0
            r1.f8833k = r2
            J4.k r0 = new J4.k
            r0.<init>(r2)
            r1.l = r0
            return
    }

    @Override // K4.g
    public K4.g.b c(java.lang.String r4, int r5, android.os.Bundle r6) {
            r3 = this;
            K4.g$f r4 = r3.f10565a
            r4.getClass()
            K4.g r5 = r4.f10595f
            K4.g$c r0 = r5.f10570f
            if (r0 == 0) goto L5f
            K4.g$c r5 = r5.f10567c
            if (r0 != r5) goto L1e
            K4.B$b r5 = new K4.B$b
            K4.g$d$a r4 = r4.f10589b
            r4.getClass()
            android.media.session.MediaSessionManager$RemoteUserInfo r4 = r4.getCurrentBrowserInfo()
            r5.<init>(r4)
            goto L20
        L1e:
            K4.B$b r5 = r0.f10583d
        L20:
            if (r6 == 0) goto L23
            goto L25
        L23:
            android.os.Bundle r6 = android.os.Bundle.EMPTY
        L25:
            J4.q2$e r4 = r3.k(r5, r6)
            java.util.concurrent.atomic.AtomicReference r6 = new java.util.concurrent.atomic.AtomicReference
            r6.<init>()
            C3.n r0 = new C3.n
            r0.<init>()
            J4.G2 r1 = r3.f8833k
            android.os.Handler r1 = r1.l
            J4.m3 r2 = new J4.m3
            r2.<init>(r3, r6, r4, r0)
            C3.d0.S(r1, r2)
            r0.a()     // Catch: java.lang.InterruptedException -> L57
            java.lang.Object r6 = r6.get()
            J4.q2$c r6 = (J4.C1452q2.c) r6
            r6.getClass()
            z3.F$a r0 = r6.f8954b
            J4.k<K4.B$b> r3 = r3.l
            J4.s4 r6 = r6.f8953a
            r3.a(r5, r4, r6, r0)
            K4.g$b r3 = J4.k4.f8686a
            return r3
        L57:
            r3 = move-exception
            java.lang.String r4 = "Couldn't get a result from onConnect"
            C3.C1005x.e(r4, r3)
            r3 = 0
            return r3
        L5f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods"
            r3.<init>(r4)
            throw r3
    }

    @Override // K4.g
    public void d(java.lang.String r1, K4.g.C0092g<java.util.List<K4.C1624d.h>> r2) {
            r0 = this;
            r0 = 0
            r2.f(r0)
            return
    }

    public J4.C1452q2.e k(K4.B.b r8, android.os.Bundle r9) {
            r7 = this;
            J4.q2$e r0 = new J4.q2$e
            K4.B r7 = r7.f8832j
            boolean r4 = r7.b(r8)
            Uf.L<java.lang.String> r7 = J4.C1463t.f9003a
            java.lang.String r7 = "androidx.media.utils.MediaBrowserCompat.extras.CUSTOM_BROWSER_ACTION_LIMIT"
            r1 = 0
            int r7 = r9.getInt(r7, r1)
            java.lang.Math.max(r1, r7)
            r3 = 0
            r5 = 0
            r2 = 0
            r1 = r8
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final void l(K4.A.h r3) {
            r2 = this;
            J4.G2 r0 = r2.f8833k
            android.content.Context r0 = r0.f8082f
            r2.attachBaseContext(r0)
            r2.onCreate()
            if (r3 == 0) goto L2c
            K4.A$h r0 = r2.f10572h
            if (r0 != 0) goto L24
            r2.f10572h = r3
            K4.g$f r2 = r2.f10565a
            r2.getClass()
            K4.g r0 = r2.f10591d
            K4.k r1 = new K4.k
            r1.<init>(r2, r3)
            K4.g$k r2 = r0.f10571g
            r2.a(r1)
            return
        L24:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "The session token has already been set"
            r2.<init>(r3)
            throw r2
        L2c:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Session token may not be null"
            r2.<init>(r3)
            throw r2
    }
}
