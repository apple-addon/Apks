package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R1 extends J4.ServiceC1438n3 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final J4.C1377b2 f8243x;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements J4.C1452q2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f8244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K4.B.b f8245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f8246c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ J4.R1 f8247d;

        public a(J4.R1 r1, K4.B.b r2) {
                r0 = this;
                r0.<init>()
                r0.f8247d = r1
                java.lang.Object r1 = new java.lang.Object
                r1.<init>()
                r0.f8244a = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.f8246c = r1
                r0.f8245b = r2
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L4
                r1 = 1
                return r1
            L4:
                boolean r0 = r2 instanceof J4.R1.a
                if (r0 != 0) goto La
                r1 = 0
                return r1
            La:
                J4.R1$a r2 = (J4.R1.a) r2
                K4.B$b r1 = r1.f8245b
                K4.B$b r2 = r2.f8245b
                boolean r1 = java.util.Objects.equals(r1, r2)
                return r1
        }

        @Override // J4.C1452q2.d
        public final void g(int r2, int r3, J4.A1.a r4, java.lang.String r5) throws android.os.RemoteException {
                r1 = this;
                if (r4 == 0) goto L5
                android.os.Bundle r2 = r4.f7985a
                goto L6
            L5:
                r2 = 0
            L6:
                if (r2 == 0) goto L9
                goto Lb
            L9:
                android.os.Bundle r2 = android.os.Bundle.EMPTY
            Lb:
                J4.R1 r3 = r1.f8247d
                r3.getClass()
                K4.B$b r1 = r1.f8245b
                if (r1 == 0) goto L3a
                if (r5 == 0) goto L32
                if (r2 == 0) goto L2a
                K4.g$f r3 = r3.f10565a
                r3.getClass()
                K4.g r4 = r3.f10591d
                K4.m r0 = new K4.m
                r0.<init>(r3, r1, r5, r2)
                K4.g$k r1 = r4.f10571g
                r1.post(r0)
                return
            L2a:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "options cannot be null in notifyChildrenChanged"
                r1.<init>(r2)
                throw r1
            L32:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "parentId cannot be null in notifyChildrenChanged"
                r1.<init>(r2)
                throw r1
            L3a:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "remoteUserInfo cannot be null in notifyChildrenChanged"
                r1.<init>(r2)
                throw r1
        }

        public final int hashCode() {
                r0 = this;
                K4.B$b r0 = r0.f8245b
                java.lang.Object[] r0 = new java.lang.Object[]{r0}
                int r0 = java.util.Objects.hash(r0)
                return r0
        }

        @Override // J4.C1452q2.d
        public final void i(int r4, int r5, J4.A1.a r6, java.lang.String r7) throws android.os.RemoteException {
                r3 = this;
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.lang.Object r5 = r3.f8244a
                monitor-enter(r5)
                java.util.ArrayList r6 = r3.f8246c     // Catch: java.lang.Throwable -> L35
                int r6 = r6.size()     // Catch: java.lang.Throwable -> L35
                int r6 = r6 + (-1)
            L10:
                if (r6 < 0) goto L3a
                java.util.ArrayList r0 = r3.f8246c     // Catch: java.lang.Throwable -> L35
                java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Throwable -> L35
                J4.R1$b r0 = (J4.R1.b) r0     // Catch: java.lang.Throwable -> L35
                K4.B$b r1 = r3.f8245b     // Catch: java.lang.Throwable -> L35
                K4.B$b r2 = r0.f8249b     // Catch: java.lang.Throwable -> L35
                boolean r1 = java.util.Objects.equals(r1, r2)     // Catch: java.lang.Throwable -> L35
                if (r1 == 0) goto L37
                java.lang.String r1 = r0.f8250c     // Catch: java.lang.Throwable -> L35
                boolean r1 = r1.equals(r7)     // Catch: java.lang.Throwable -> L35
                if (r1 == 0) goto L37
                r4.add(r0)     // Catch: java.lang.Throwable -> L35
                java.util.ArrayList r0 = r3.f8246c     // Catch: java.lang.Throwable -> L35
                r0.remove(r6)     // Catch: java.lang.Throwable -> L35
                goto L37
            L35:
                r3 = move-exception
                goto L53
            L37:
                int r6 = r6 + (-1)
                goto L10
            L3a:
                boolean r6 = r4.isEmpty()     // Catch: java.lang.Throwable -> L35
                if (r6 == 0) goto L42
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L35
                return
            L42:
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L35
                J4.R1 r5 = r3.f8247d
                J4.b2 r5 = r5.f8243x
                android.os.Handler r5 = r5.l
                J4.Q1 r6 = new J4.Q1
                r7 = 0
                r6.<init>(r3, r4, r7)
                C3.d0.S(r5, r6)
                return
            L53:
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L35
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J4.C1452q2.e f8248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K4.B.b f8249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f8250c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.os.Bundle f8251d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final K4.i f8252e;

        public b(J4.C1452q2.e r1, K4.B.b r2, java.lang.String r3, android.os.Bundle r4, K4.i r5) {
                r0 = this;
                r0.<init>()
                r0.f8248a = r1
                r0.f8249b = r2
                r0.f8250c = r3
                r0.f8251d = r4
                r0.f8252e = r5
                return
        }
    }

    public R1(J4.C1377b2 r1) {
            r0 = this;
            r0.<init>(r1)
            r0.f8243x = r1
            return
    }

    public static Zf.v m(J4.R1 r8, J4.C1468u r9) {
            r8.getClass()
            java.lang.String r0 = "LibraryResult must not be null"
            F3.m.u(r9, r0)
            Zf.v r6 = new Zf.v
            r6.<init>()
            int r0 = r9.f9023a
            r7 = 0
            if (r0 != 0) goto L72
            V r9 = r9.f9025c
            if (r9 != 0) goto L17
            goto L72
        L17:
            r4 = r9
            Uf.E r4 = (Uf.E) r4
            boolean r9 = r4.isEmpty()
            if (r9 == 0) goto L29
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r6.l(r8)
            return r6
        L29:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            J4.G1 r9 = new J4.G1
            r0 = 0
            r9.<init>(r6, r0, r5)
            Zf.h r0 = Zf.h.INSTANCE
            r6.o(r9, r0)
            java.util.concurrent.atomic.AtomicInteger r3 = new java.util.concurrent.atomic.AtomicInteger
            r9 = 0
            r3.<init>(r9)
            J4.H1 r1 = new J4.H1
            r2 = r8
            r1.<init>(r2, r3, r4, r5, r6)
        L45:
            int r8 = r4.size()
            if (r9 >= r8) goto L71
            java.lang.Object r8 = r4.get(r9)
            z3.w r8 = (p509z3.C7059w) r8
            z3.y r8 = r8.f86992d
            byte[] r8 = r8.f87179k
            if (r8 != 0) goto L5e
            r5.add(r7)
            r1.run()
            goto L6e
        L5e:
            J4.b2 r0 = r2.f8243x
            C3.g r0 = r0.f8088m
            Zf.q r8 = r0.c(r8)
            r5.add(r8)
            Zf.h r0 = Zf.h.INSTANCE
            r8.o(r1, r0)
        L6e:
            int r9 = r9 + 1
            goto L45
        L71:
            return r6
        L72:
            r6.l(r7)
            return r6
    }

    @Override // K4.g
    public final void b(java.lang.String r8, android.os.Bundle r9, K4.j r10) {
            r7 = this;
            J4.q2$e r3 = r7.n()
            if (r3 != 0) goto La
            r10.e()
            return
        La:
            r10.a()
            J4.b2 r0 = r7.f8243x
            android.os.Handler r6 = r0.l
            J4.J1 r0 = new J4.J1
            r1 = r7
            r2 = r8
            r5 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            C3.d0.S(r6, r0)
            return
    }

    @Override // J4.ServiceC1438n3, K4.g
    public final K4.g.b c(java.lang.String r8, int r9, android.os.Bundle r10) {
            r7 = this;
            K4.g$b r8 = super.c(r8, r9, r10)
            r9 = 0
            if (r8 != 0) goto L8
            goto L1a
        L8:
            J4.q2$e r3 = r7.n()
            if (r3 != 0) goto Lf
            goto L1a
        Lf:
            J4.k<K4.B$b> r8 = r7.l
            r0 = 50000(0xc350, float:7.0065E-41)
            boolean r0 = r8.m(r3, r0)
            if (r0 != 0) goto L1b
        L1a:
            return r9
        L1b:
            J4.b2 r6 = r7.f8243x
            android.content.Context r0 = r6.f8082f
            J4.A1$a r4 = J4.C1463t.h(r0, r10)
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            r2.<init>()
            C3.n r5 = new C3.n
            r5.<init>()
            android.os.Handler r10 = r6.l
            J4.C1 r0 = new J4.C1
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            C3.d0.S(r10, r0)
            r5.a()     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r7 = r2.get()     // Catch: java.lang.Throwable -> L4d
            Zf.q r7 = (Zf.q) r7     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r7 = r7.get()     // Catch: java.lang.Throwable -> L4d
            J4.u r7 = (J4.C1468u) r7     // Catch: java.lang.Throwable -> L4d
            java.lang.String r10 = "LibraryResult must not be null"
            F3.m.u(r7, r10)     // Catch: java.lang.Throwable -> L4d
            goto L55
        L4d:
            r0 = move-exception
            r7 = r0
            java.lang.String r10 = "Couldn't get a result from onGetLibraryRoot"
            C3.C1005x.e(r10, r7)
            r7 = r9
        L55:
            if (r7 == 0) goto L118
            int r10 = r7.f9023a
            if (r10 != 0) goto L118
            V r10 = r7.f9025c
            if (r10 == 0) goto L118
            r9 = 0
            J4.A1$a r7 = r7.f9027e
            if (r7 == 0) goto L9a
            android.os.Bundle r0 = new android.os.Bundle
            android.os.Bundle r1 = r7.f7985a
            r0.<init>(r1)
            java.lang.String r2 = "androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY"
            boolean r4 = r1.containsKey(r2)
            if (r4 == 0) goto L84
            boolean r1 = r1.getBoolean(r2, r9)
            r0.remove(r2)
            if (r1 == 0) goto L7e
            r1 = 1
            goto L7f
        L7e:
            r1 = 3
        L7f:
            java.lang.String r2 = "androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS"
            r0.putInt(r2, r1)
        L84:
            java.lang.String r1 = "android.service.media.extra.RECENT"
            boolean r2 = r7.f7986b
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "android.service.media.extra.OFFLINE"
            boolean r2 = r7.f7987c
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "android.service.media.extra.SUGGESTED"
            boolean r7 = r7.f7988d
            r0.putBoolean(r1, r7)
            goto L9f
        L9a:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
        L9f:
            r7 = 50005(0xc355, float:7.0072E-41)
            boolean r7 = r8.m(r3, r7)
            java.lang.String r8 = "android.media.browse.SEARCH_SUPPORTED"
            r0.putBoolean(r8, r7)
            Uf.l0 r7 = r6.f8093r
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto L10e
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        Lb8:
            int r1 = r7.f22822d
            if (r9 >= r1) goto L103
            java.lang.Object r1 = r7.get(r9)
            J4.f r1 = (J4.C1394f) r1
            J4.r4 r2 = r1.f8543a
            if (r2 == 0) goto L100
            int r3 = r2.f8989a
            if (r3 != 0) goto L100
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            if (r2 == 0) goto Ld8
            java.lang.String r4 = "androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_ID"
            java.lang.String r2 = r2.f8990b
            r3.putString(r4, r2)
        Ld8:
            java.lang.CharSequence r2 = r1.f8548f
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = "androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_LABEL"
            r3.putString(r4, r2)
            android.net.Uri r2 = r1.f8547e
            if (r2 == 0) goto Lf0
            java.lang.String r4 = "androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_ICON_URI"
            java.lang.String r2 = r2.toString()
            r3.putString(r4, r2)
        Lf0:
            android.os.Bundle r1 = r1.f8549g
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto Lfd
            java.lang.String r2 = "androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_EXTRAS"
            r3.putBundle(r2, r1)
        Lfd:
            r8.add(r3)
        L100:
            int r9 = r9 + 1
            goto Lb8
        L103:
            boolean r7 = r8.isEmpty()
            if (r7 != 0) goto L10e
            java.lang.String r7 = "androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ROOT_LIST"
            r0.putParcelableArrayList(r7, r8)
        L10e:
            K4.g$b r7 = new K4.g$b
            z3.w r10 = (p509z3.C7059w) r10
            java.lang.String r8 = r10.f86989a
            r7.<init>(r8, r0)
            return r7
        L118:
            if (r7 == 0) goto L11f
            int r7 = r7.f9023a
            if (r7 == 0) goto L11f
            goto L121
        L11f:
            K4.g$b r9 = J4.k4.f8686a
        L121:
            return r9
    }

    @Override // J4.ServiceC1438n3, K4.g
    public final void d(java.lang.String r2, K4.g.C0092g<java.util.List<K4.C1624d.h>> r3) {
            r1 = this;
            r0 = 0
            r1.e(r2, r3, r0)
            return
    }

    @Override // K4.g
    public final void e(java.lang.String r8, K4.g.C0092g<java.util.List<K4.C1624d.h>> r9, android.os.Bundle r10) {
            r7 = this;
            J4.q2$e r2 = r7.n()
            r0 = 0
            if (r2 != 0) goto Lb
            r9.f(r0)
            return
        Lb:
            boolean r1 = android.text.TextUtils.isEmpty(r8)
            if (r1 == 0) goto L26
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "onLoadChildren(): Ignoring empty parentId from "
            r7.<init>(r8)
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            C3.C1005x.g(r7)
            r9.f(r0)
            return
        L26:
            r9.a()
            J4.b2 r0 = r7.f8243x
            android.os.Handler r6 = r0.l
            J4.K1 r0 = new J4.K1
            r1 = r7
            r5 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            C3.d0.S(r6, r0)
            return
    }

    @Override // K4.g
    public final void f(java.lang.String r4, K4.g.C0092g<K4.C1624d.h> r5) {
            r3 = this;
            J4.q2$e r0 = r3.n()
            r1 = 0
            if (r0 != 0) goto Lb
            r5.f(r1)
            return
        Lb:
            boolean r2 = android.text.TextUtils.isEmpty(r4)
            if (r2 == 0) goto L26
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Ignoring empty itemId from "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            C3.C1005x.g(r3)
            r5.f(r1)
            return
        L26:
            r5.a()
            J4.b2 r1 = r3.f8243x
            android.os.Handler r1 = r1.l
            J4.L1 r2 = new J4.L1
            r2.<init>(r3, r0, r5, r4)
            C3.d0.S(r1, r2)
            return
    }

    @Override // K4.g
    public final void g(java.lang.String r8, android.os.Bundle r9, K4.i r10) {
            r7 = this;
            J4.q2$e r2 = r7.n()
            r0 = 0
            if (r2 != 0) goto Lb
            r10.f(r0)
            return
        Lb:
            boolean r1 = android.text.TextUtils.isEmpty(r8)
            if (r1 == 0) goto L26
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Ignoring empty query from "
            r7.<init>(r8)
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            C3.C1005x.g(r7)
            r10.f(r0)
            return
        L26:
            J4.q2$d r0 = r2.f8960d
            boolean r0 = r0 instanceof J4.R1.a
            if (r0 != 0) goto L2d
            return
        L2d:
            r10.a()
            J4.b2 r0 = r7.f8243x
            android.os.Handler r6 = r0.l
            J4.M1 r0 = new J4.M1
            r1 = r7
            r4 = r8
            r5 = r9
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            C3.d0.S(r6, r0)
            return
    }

    @Override // K4.g
    @android.annotation.SuppressLint({"RestrictedApi"})
    public final void h(java.lang.String r4, android.os.Bundle r5) {
            r3 = this;
            J4.q2$e r0 = r3.n()
            if (r0 != 0) goto L7
            return
        L7:
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 == 0) goto L1f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "onSubscribe(): Ignoring empty id from "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            C3.C1005x.g(r3)
            return
        L1f:
            J4.b2 r1 = r3.f8243x
            android.os.Handler r1 = r1.l
            J4.I1 r2 = new J4.I1
            r2.<init>(r3, r0, r5, r4)
            C3.d0.S(r1, r2)
            return
    }

    @Override // K4.g
    @android.annotation.SuppressLint({"RestrictedApi"})
    public final void i(java.lang.String r5) {
            r4 = this;
            J4.q2$e r0 = r4.n()
            if (r0 != 0) goto L7
            return
        L7:
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 == 0) goto L1f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "onUnsubscribe(): Ignoring empty id from "
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            C3.C1005x.g(r4)
            return
        L1f:
            J4.b2 r1 = r4.f8243x
            android.os.Handler r1 = r1.l
            J4.N1 r2 = new J4.N1
            r3 = 0
            r2.<init>(r4, r0, r5, r3)
            C3.d0.S(r1, r2)
            return
    }

    @Override // J4.ServiceC1438n3
    public final J4.C1452q2.e k(K4.B.b r8, android.os.Bundle r9) {
            r7 = this;
            J4.q2$e r0 = new J4.q2$e
            K4.B r1 = r7.f8832j
            boolean r4 = r1.b(r8)
            J4.R1$a r5 = new J4.R1$a
            r5.<init>(r7, r8)
            Uf.L<java.lang.String> r7 = J4.C1463t.f9003a
            java.lang.String r7 = "androidx.media.utils.MediaBrowserCompat.extras.CUSTOM_BROWSER_ACTION_LIMIT"
            r1 = 0
            int r7 = r9.getInt(r7, r1)
            java.lang.Math.max(r1, r7)
            r2 = 0
            r3 = 0
            r1 = r8
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final J4.C1452q2.e n() {
            r3 = this;
            K4.g$f r0 = r3.f10565a
            r0.getClass()
            K4.g r1 = r0.f10595f
            K4.g$c r2 = r1.f10570f
            if (r2 == 0) goto L27
            K4.g$c r1 = r1.f10567c
            if (r2 != r1) goto L1e
            K4.B$b r1 = new K4.B$b
            K4.g$d$a r0 = r0.f10589b
            r0.getClass()
            android.media.session.MediaSessionManager$RemoteUserInfo r0 = r0.getCurrentBrowserInfo()
            r1.<init>(r0)
            goto L20
        L1e:
            K4.B$b r1 = r2.f10583d
        L20:
            J4.k<K4.B$b> r3 = r3.l
            J4.q2$e r3 = r3.g(r1)
            return r3
        L27:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods"
            r3.<init>(r0)
            throw r3
    }
}
