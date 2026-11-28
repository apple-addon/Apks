package K3;

/* JADX INFO: renamed from: K3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1600c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f10326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J4.C1416j1 f10327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Handler f10328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K3.C1600c.a f10329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K3.C1600c.C0086c f10330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K3.C1600c.b f10331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public W3.j f10332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public K3.C1598a f10333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public android.media.AudioDeviceInfo f10334i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p509z3.C7043f f10335j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10336k;

    /* JADX INFO: renamed from: K3.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends android.media.AudioDeviceCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ K3.C1600c f10337a;

        public a(K3.C1600c r1) {
                r0 = this;
                r0.f10337a = r1
                r0.<init>()
                return
        }

        @Override // android.media.AudioDeviceCallback
        public final void onAudioDevicesAdded(android.media.AudioDeviceInfo[] r1) {
                r0 = this;
                K3.c r0 = r0.f10337a
                r0.c()
                return
        }

        @Override // android.media.AudioDeviceCallback
        public final void onAudioDevicesRemoved(android.media.AudioDeviceInfo[] r2) {
                r1 = this;
                K3.c r1 = r1.f10337a
                android.media.AudioDeviceInfo r0 = r1.f10334i
                boolean r2 = C3.d0.m(r2, r0)
                if (r2 == 0) goto Ld
                r2 = 0
                r1.f10334i = r2
            Ld:
                r1.c()
                return
        }
    }

    /* JADX INFO: renamed from: K3.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends android.database.ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.ContentResolver f10338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.net.Uri f10339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ K3.C1600c f10340c;

        public b(K3.C1600c r1, android.os.Handler r2, android.content.ContentResolver r3, android.net.Uri r4) {
                r0 = this;
                r0.f10340c = r1
                r0.<init>(r2)
                r0.f10338a = r3
                r0.f10339b = r4
                return
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean r1) {
                r0 = this;
                K3.c r0 = r0.f10340c
                r0.c()
                return
        }
    }

    /* JADX INFO: renamed from: K3.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0086c extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ K3.C1600c f10341a;

        public C0086c(K3.C1600c r1) {
                r0 = this;
                r0.f10341a = r1
                r0.<init>()
                return
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(android.content.Context r4, android.content.Intent r5) {
                r3 = this;
                boolean r0 = r3.isInitialStickyBroadcast()
                if (r0 != 0) goto L17
                K3.c r3 = r3.f10341a
                Uf.l0 r0 = r3.a()
                z3.f r1 = r3.f10335j
                android.media.AudioDeviceInfo r2 = r3.f10334i
                K3.a r4 = K3.C1598a.b(r4, r5, r1, r2, r0)
                r3.b(r4)
            L17:
                return
        }
    }

    public C1600c(android.content.Context r2, J4.C1416j1 r3, p509z3.C7043f r4, android.media.AudioDeviceInfo r5) {
            r1 = this;
            r1.<init>()
            android.content.Context r2 = r2.getApplicationContext()
            r1.f10326a = r2
            r1.f10327b = r3
            r1.f10335j = r4
            r1.f10334i = r5
            int r3 = C3.d0.f1720a
            android.os.Looper r3 = android.os.Looper.myLooper()
            if (r3 == 0) goto L18
            goto L1c
        L18:
            android.os.Looper r3 = android.os.Looper.getMainLooper()
        L1c:
            android.os.Handler r4 = new android.os.Handler
            r5 = 0
            r4.<init>(r3, r5)
            r1.f10328c = r4
            K3.c$a r3 = new K3.c$a
            r3.<init>(r1)
            r1.f10329d = r3
            K3.c$c r3 = new K3.c$c
            r3.<init>(r1)
            r1.f10330e = r3
            Uf.l0 r3 = K3.C1598a.f10312e
            java.lang.String r3 = android.os.Build.MANUFACTURER
            java.lang.String r0 = "Amazon"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L49
            java.lang.String r0 = "Xiaomi"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L47
            goto L49
        L47:
            r3 = r5
            goto L4f
        L49:
            java.lang.String r3 = "external_surround_sound_enabled"
            android.net.Uri r3 = android.provider.Settings.Global.getUriFor(r3)
        L4f:
            if (r3 == 0) goto L5a
            K3.c$b r5 = new K3.c$b
            android.content.ContentResolver r2 = r2.getContentResolver()
            r5.<init>(r1, r4, r2, r3)
        L5a:
            r1.f10331f = r5
            return
    }

    public final Uf.l0 a() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 32
            if (r0 < r1) goto L32
            W3.j r2 = r2.f10332g
            if (r2 == 0) goto L32
            android.media.Spatializer r0 = r2.f24737a
            if (r0 == 0) goto L2d
            boolean r1 = r2.f24738b
            if (r1 == 0) goto L2d
            boolean r0 = W3.e.a(r0)
            if (r0 == 0) goto L2d
            android.media.Spatializer r2 = r2.f24737a
            if (r2 == 0) goto L2d
            boolean r2 = W3.f.a(r2)
            if (r2 == 0) goto L2d
            r2 = 252(0xfc, float:3.53E-43)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            Uf.l0 r2 = Uf.E.E(r2)
            return r2
        L2d:
            Uf.E$b r2 = Uf.E.f22670b
            Uf.l0 r2 = Uf.l0.f22820e
            return r2
        L32:
            Uf.E$b r2 = Uf.E.f22670b
            Uf.l0 r2 = Uf.l0.f22820e
            return r2
    }

    public final void b(K3.C1598a r2) {
            r1 = this;
            boolean r0 = r1.f10336k
            if (r0 == 0) goto L31
            K3.a r0 = r1.f10333h
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L31
            r1.f10333h = r2
            J4.j1 r1 = r1.f10327b
            java.lang.Object r1 = r1.f8643a
            K3.E r1 = (K3.E) r1
            r1.g()
            K3.a r0 = r1.f10146h
            if (r0 == 0) goto L31
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L31
            r1.f10146h = r2
            C3.w<K3.i$e> r1 = r1.f10144f
            if (r1 == 0) goto L31
            J3.G r2 = new J3.G
            r0 = 2
            r2.<init>(r0)
            r0 = -1
            r1.f(r0, r2)
        L31:
            return
    }

    public final void c() {
            r6 = this;
            Uf.l0 r0 = r6.a()
            z3.f r1 = r6.f10335j
            android.media.AudioDeviceInfo r2 = r6.f10334i
            Uf.l0 r3 = K3.C1598a.f10312e
            android.content.IntentFilter r3 = new android.content.IntentFilter
            java.lang.String r4 = "android.media.action.HDMI_AUDIO_PLUG"
            r3.<init>(r4)
            r4 = 0
            android.content.Context r5 = r6.f10326a
            android.content.Intent r3 = r5.registerReceiver(r4, r3)
            K3.a r0 = K3.C1598a.b(r5, r3, r1, r2, r0)
            r6.b(r0)
            return
    }
}
