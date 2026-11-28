package J4;

/* JADX INFO: renamed from: J4.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1442o2 implements android.os.Handler.Callback {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f8877H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final long f8878L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int f8879M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J4.AbstractServiceC1423k3 f8880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J4.C1434n f8881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.app.NotificationManager f8882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.os.Handler f8883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J4.ExecutorC1392e2 f8884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.content.Intent f8885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f8886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.HashMap f8887h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J4.C1382c2.a f8888j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8889k;
    public J4.C1382c2 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f8890x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f8891y;

    /* JADX INFO: renamed from: J4.o2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J4.D f8892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f8893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f8894c;

        public a(J4.D r1) {
                r0 = this;
                r0.<init>()
                r0.f8892a = r1
                return
        }
    }

    /* JADX INFO: renamed from: J4.o2$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements J4.B.a, z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J4.AbstractServiceC1423k3 f8895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final J4.C1452q2 f8896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J4.C1442o2 f8897c;

        public b(J4.C1442o2 r1, J4.AbstractServiceC1423k3 r2, J4.C1452q2 r3) {
                r0 = this;
                r0.<init>()
                r0.f8897c = r1
                r0.f8895a = r2
                r0.f8896b = r3
                return
        }

        @Override // J4.B.a
        public final Zf.q<J4.v4> i(J4.B r1, J4.r4 r2, android.os.Bundle r3) {
                r0 = this;
                java.lang.String r1 = r2.f8990b
                java.lang.String r2 = "androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY"
                boolean r1 = r1.equals(r2)
                if (r1 == 0) goto L1d
                J4.o2 r1 = r0.f8897c
                java.util.HashMap r1 = r1.f8887h
                J4.q2 r0 = r0.f8896b
                java.lang.Object r0 = r1.get(r0)
                J4.o2$a r0 = (J4.C1442o2.a) r0
                if (r0 == 0) goto L1b
                r1 = 1
                r0.f8893b = r1
            L1b:
                r0 = 0
                goto L1e
            L1d:
                r0 = -6
            L1e:
                Zf.o r0 = F9.i.e(r0)
                return r0
        }

        @Override // J4.B.a
        public final void j() {
                r2 = this;
                J4.q2 r0 = r2.f8896b
                r1 = 0
                J4.k3 r2 = r2.f8895a
                r2.g(r0, r1)
                return
        }

        @Override // J4.B.a
        public final void l(J4.B r2) {
                r1 = this;
                J4.q2 r2 = r1.f8896b
                J4.k3 r1 = r1.f8895a
                boolean r0 = r1.e(r2)
                if (r0 == 0) goto Ld
                r1.h(r2)
            Ld:
                r0 = 0
                r1.g(r2, r0)
                return
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F r4, z3.F.b r5) {
                r3 = this;
                r4 = 4
                r0 = 5
                r1 = 14
                r2 = 0
                int[] r4 = new int[]{r4, r0, r1, r2}
                z3.q r5 = r5.f86462a
                boolean r4 = r5.a(r4)
                if (r4 == 0) goto L18
                J4.q2 r4 = r3.f8896b
                J4.k3 r3 = r3.f8895a
                r3.g(r4, r2)
            L18:
                return
        }

        @Override // J4.B.a
        public final void y() {
                r2 = this;
                J4.q2 r0 = r2.f8896b
                r1 = 0
                J4.k3 r2 = r2.f8895a
                r2.g(r0, r1)
                return
        }
    }

    public C1442o2(J4.AbstractServiceC1423k3 r1, J4.C1382c2.a r2, J4.C1434n r3) {
            r0 = this;
            r0.<init>()
            r0.f8880a = r1
            r0.f8888j = r2
            r0.f8881b = r3
            java.lang.String r2 = "notification"
            java.lang.Object r2 = r1.getSystemService(r2)
            android.app.NotificationManager r2 = (android.app.NotificationManager) r2
            r2.getClass()
            r0.f8882c = r2
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            int r3 = C3.d0.f1720a
            android.os.Handler r3 = new android.os.Handler
            r3.<init>(r2, r0)
            r0.f8883d = r3
            J4.e2 r2 = new J4.e2
            r2.<init>(r0)
            r0.f8884e = r2
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class r3 = r1.getClass()
            r2.<init>(r1, r3)
            r0.f8885f = r2
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            r0.f8886g = r1
            java.lang.String r3 = "androidx.media3.session.intent.uid"
            r2.putExtra(r3, r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f8887h = r1
            r1 = 0
            r0.f8890x = r1
            r1 = 1
            r0.f8877H = r1
            r1 = 600000(0x927c0, double:2.964394E-318)
            r0.f8878L = r1
            r1 = 3
            r0.f8879M = r1
            return
    }

    public final android.util.Pair a(J4.AbstractServiceC1423k3 r5) {
            r4 = this;
            J4.c2$a r0 = r4.f8888j
            J4.p r0 = (J4.C1444p) r0
            android.content.Context r1 = r0.f8908a
            int r0 = r0.f8909b
            java.lang.String r0 = r1.getString(r0)
            int r1 = C3.d0.f1720a
            android.app.NotificationManager r4 = r4.f8882c
            java.lang.String r1 = "default_channel_id"
            android.app.NotificationChannel r2 = r4.getNotificationChannel(r1)
            r3 = 2
            if (r2 == 0) goto L1a
            goto L22
        L1a:
            android.app.NotificationChannel r2 = new android.app.NotificationChannel
            r2.<init>(r1, r0, r3)
            r4.createNotificationChannel(r2)
        L22:
            k2.m r4 = new k2.m
            r4.<init>(r5, r1)
            int r5 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r5 < r0) goto L2f
            r4.f61804u = r3
        L2f:
            r5 = 8
            r0 = 1
            r4.d(r5, r0)
            android.app.Notification r5 = r4.w
            r0 = 2131232485(0x7f0806e5, float:1.808108E38)
            r5.icon = r0
            r5 = -1
            r4.f61802s = r5
            r5 = 0
            r4.d(r3, r5)
            android.app.Notification r4 = r4.a()
            android.util.Pair r5 = new android.util.Pair
            r0 = 20938(0x51ca, float:2.934E-41)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.<init>(r0, r4)
            return r5
    }

    public final void b() {
            r4 = this;
            r0 = 0
            r4.f8877H = r0
            android.os.Handler r1 = r4.f8883d
            r2 = 1
            boolean r3 = r1.hasMessages(r2)
            if (r3 == 0) goto L28
            r1.removeMessages(r2)
            J4.k3 r4 = r4.f8880a
            java.util.ArrayList r1 = r4.d()
            r2 = r0
        L16:
            int r3 = r1.size()
            if (r2 >= r3) goto L28
            java.lang.Object r3 = r1.get(r2)
            J4.q2 r3 = (J4.C1452q2) r3
            r4.g(r3, r0)
            int r2 = r2 + 1
            goto L16
        L28:
            return
    }

    public final J4.B c(J4.C1452q2 r1) {
            r0 = this;
            java.util.HashMap r0 = r0.f8887h
            java.lang.Object r0 = r0.get(r1)
            J4.o2$a r0 = (J4.C1442o2.a) r0
            if (r0 == 0) goto L21
            J4.D r0 = r0.f8892a
            boolean r1 = r0.isDone()
            if (r1 != 0) goto L13
            goto L21
        L13:
            java.lang.Object r0 = Zf.m.i1(r0)     // Catch: java.util.concurrent.ExecutionException -> L1a
            J4.B r0 = (J4.B) r0     // Catch: java.util.concurrent.ExecutionException -> L1a
            return r0
        L1a:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L21:
            r0 = 0
            return r0
    }

    public final boolean d(boolean r8) {
            r7 = this;
            J4.k3 r0 = r7.f8880a
            java.util.ArrayList r0 = r0.d()
            r1 = 0
            r2 = r1
        L8:
            int r3 = r0.size()
            r4 = 1
            if (r2 >= r3) goto L36
            java.lang.Object r3 = r0.get(r2)
            J4.q2 r3 = (J4.C1452q2) r3
            J4.B r3 = r7.c(r3)
            if (r3 == 0) goto L33
            boolean r5 = r3.getPlayWhenReady()
            if (r5 != 0) goto L23
            if (r8 == 0) goto L33
        L23:
            int r5 = r3.getPlaybackState()
            r6 = 3
            if (r5 == r6) goto L31
            int r3 = r3.getPlaybackState()
            r5 = 2
            if (r3 != r5) goto L33
        L31:
            r8 = r4
            goto L37
        L33:
            int r2 = r2 + 1
            goto L8
        L36:
            r8 = r1
        L37:
            boolean r0 = r7.f8877H
            long r2 = r7.f8878L
            if (r0 == 0) goto L45
            r5 = 0
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 <= 0) goto L45
            r0 = r4
            goto L46
        L45:
            r0 = r1
        L46:
            boolean r5 = r7.f8891y
            android.os.Handler r6 = r7.f8883d
            if (r5 == 0) goto L54
            if (r8 != 0) goto L54
            if (r0 == 0) goto L54
            r6.sendEmptyMessageDelayed(r4, r2)
            goto L59
        L54:
            if (r8 == 0) goto L59
            r6.removeMessages(r4)
        L59:
            r7.f8891y = r8
            boolean r7 = r6.hasMessages(r4)
            if (r8 != 0) goto L65
            if (r7 == 0) goto L64
            goto L65
        L64:
            return r1
        L65:
            return r4
    }

    public final boolean e(J4.C1452q2 r4) {
            r3 = this;
            J4.B r0 = r3.c(r4)
            r1 = 0
            if (r0 == 0) goto L46
            z3.M r2 = r0.getCurrentTimeline()
            boolean r2 = r2.p()
            if (r2 == 0) goto L12
            goto L46
        L12:
            java.util.HashMap r2 = r3.f8887h
            java.lang.Object r4 = r2.get(r4)
            J4.o2$a r4 = (J4.C1442o2.a) r4
            r4.getClass()
            int r0 = r0.getPlaybackState()
            r2 = 1
            if (r0 == r2) goto L29
            r4.f8893b = r1
            r4.f8894c = r2
            return r2
        L29:
            int r3 = r3.f8879M
            if (r3 == r2) goto L42
            r0 = 2
            if (r3 == r0) goto L46
            r0 = 3
            if (r3 != r0) goto L3c
            boolean r3 = r4.f8893b
            if (r3 != 0) goto L46
            boolean r3 = r4.f8894c
            if (r3 == 0) goto L46
            return r2
        L3c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>()
            throw r3
        L42:
            boolean r3 = r4.f8893b
            r3 = r3 ^ r2
            return r3
        L46:
            return r1
    }

    @android.annotation.SuppressLint({"MissingPermission"})
    public final void f(J4.C1452q2 r4, J4.C1382c2 r5, boolean r6) {
            r3 = this;
            J4.G2 r4 = r4.f8937a
            android.media.session.MediaSession$Token r4 = r4.j()
            android.app.Notification r0 = r5.f8458a
            android.os.Bundle r1 = r0.extras
            java.lang.String r2 = "android.mediaSession"
            r1.putParcelable(r2, r4)
            r3.l = r5
            r4 = 2
            J4.k3 r5 = r3.f8880a
            r1 = 1001(0x3e9, float:1.403E-42)
            if (r6 == 0) goto L2d
            android.content.Intent r6 = r3.f8885f
            r5.startForegroundService(r6)
            int r6 = C3.d0.f1720a
            r5.startForeground(r1, r0, r4)     // Catch: java.lang.RuntimeException -> L26
            r4 = 1
            r3.f8890x = r4
            return
        L26:
            r3 = move-exception
            java.lang.String r4 = "The service must be declared with a foregroundServiceType that includes mediaPlayback"
            C3.C1005x.d(r4)
            throw r3
        L2d:
            android.app.NotificationManager r3 = r3.f8882c
            r3.notify(r1, r0)
            int r3 = C3.d0.f1720a
            r5.stopForeground(r4)
            return
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r5) {
            r4 = this;
            int r5 = r5.what
            r0 = 0
            r1 = 1
            if (r5 != r1) goto L20
            J4.k3 r4 = r4.f8880a
            java.util.ArrayList r5 = r4.d()
            r2 = r0
        Ld:
            int r3 = r5.size()
            if (r2 >= r3) goto L1f
            java.lang.Object r3 = r5.get(r2)
            J4.q2 r3 = (J4.C1452q2) r3
            r4.g(r3, r0)
            int r2 = r2 + 1
            goto Ld
        L1f:
            return r1
        L20:
            return r0
    }
}
