package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements F3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f3777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f3778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F3.f f3779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F3.s f3780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public F3.C1118a f3781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F3.C1121d f3782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public F3.f f3783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F3.D f3784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public F3.e f3785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public F3.z f3786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public F3.f f3787k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements F3.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f3788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final F3.p.a f3789b;

        public a(android.content.Context r2) {
                r1 = this;
                F3.p$a r0 = new F3.p$a
                r0.<init>()
                r1.<init>()
                android.content.Context r2 = r2.getApplicationContext()
                r1.f3788a = r2
                r1.f3789b = r0
                return
        }

        @Override // F3.f.a
        public final F3.f createDataSource() {
                r2 = this;
                F3.o r0 = new F3.o
                F3.p$a r1 = r2.f3789b
                F3.f r1 = r1.createDataSource()
                android.content.Context r2 = r2.f3788a
                r0.<init>(r2, r1)
                return r0
        }
    }

    public o(android.content.Context r1, F3.f r2) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.f3777a = r1
            r2.getClass()
            r0.f3779c = r2
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f3778b = r1
            return
    }

    public static void d(F3.f r0, F3.C r1) {
            if (r0 == 0) goto L5
            r0.a(r1)
        L5:
            return
    }

    @Override // F3.f
    public final void a(F3.C r2) {
            r1 = this;
            r2.getClass()
            F3.f r0 = r1.f3779c
            r0.a(r2)
            java.util.ArrayList r0 = r1.f3778b
            r0.add(r2)
            F3.s r0 = r1.f3780d
            d(r0, r2)
            F3.a r0 = r1.f3781e
            d(r0, r2)
            F3.d r0 = r1.f3782f
            d(r0, r2)
            F3.f r0 = r1.f3783g
            d(r0, r2)
            F3.D r0 = r1.f3784h
            d(r0, r2)
            F3.e r0 = r1.f3785i
            d(r0, r2)
            F3.z r1 = r1.f3786j
            d(r1, r2)
            return
    }

    @Override // F3.f
    public final long b(F3.n r7) throws java.io.IOException {
            r6 = this;
            F3.f r0 = r6.f3787k
            r1 = 0
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = r1
        L8:
            F3.m.y(r0)
            android.net.Uri r0 = r7.f3759a
            java.lang.String r0 = r0.getScheme()
            int r2 = C3.d0.f1720a
            android.net.Uri r2 = r7.f3759a
            java.lang.String r3 = r2.getScheme()
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            android.content.Context r5 = r6.f3777a
            if (r4 != 0) goto L103
            java.lang.String r4 = "file"
            boolean r3 = java.util.Objects.equals(r3, r4)
            if (r3 == 0) goto L2b
            goto L103
        L2b:
            java.lang.String r2 = "asset"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L47
            F3.a r0 = r6.f3781e
            if (r0 != 0) goto L41
            F3.a r0 = new F3.a
            r0.<init>(r5)
            r6.f3781e = r0
            r6.c(r0)
        L41:
            F3.a r0 = r6.f3781e
            r6.f3787k = r0
            goto L136
        L47:
            java.lang.String r2 = "content"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L63
            F3.d r0 = r6.f3782f
            if (r0 != 0) goto L5d
            F3.d r0 = new F3.d
            r0.<init>(r5)
            r6.f3782f = r0
            r6.c(r0)
        L5d:
            F3.d r0 = r6.f3782f
            r6.f3787k = r0
            goto L136
        L63:
            java.lang.String r2 = "rtmp"
            boolean r2 = r2.equals(r0)
            F3.f r3 = r6.f3779c
            if (r2 == 0) goto La5
            F3.f r0 = r6.f3783g
            if (r0 != 0) goto L9f
            java.lang.String r0 = "androidx.media3.datasource.rtmp.RtmpDataSource"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Exception -> L8b java.lang.ClassNotFoundException -> L94
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L8b java.lang.ClassNotFoundException -> L94
            java.lang.reflect.Constructor r0 = r0.getConstructor(r2)     // Catch: java.lang.Exception -> L8b java.lang.ClassNotFoundException -> L94
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L8b java.lang.ClassNotFoundException -> L94
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.Exception -> L8b java.lang.ClassNotFoundException -> L94
            F3.f r0 = (F3.f) r0     // Catch: java.lang.Exception -> L8b java.lang.ClassNotFoundException -> L94
            r6.f3783g = r0     // Catch: java.lang.Exception -> L8b java.lang.ClassNotFoundException -> L94
            r6.c(r0)     // Catch: java.lang.Exception -> L8b java.lang.ClassNotFoundException -> L94
            goto L99
        L8b:
            r6 = move-exception
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            java.lang.String r0 = "Error instantiating RTMP extension"
            r7.<init>(r0, r6)
            throw r7
        L94:
            java.lang.String r0 = "Attempting to play RTMP stream without depending on the RTMP extension"
            C3.C1005x.g(r0)
        L99:
            F3.f r0 = r6.f3783g
            if (r0 != 0) goto L9f
            r6.f3783g = r3
        L9f:
            F3.f r0 = r6.f3783g
            r6.f3787k = r0
            goto L136
        La5:
            java.lang.String r2 = "udp"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto Lc1
            F3.D r0 = r6.f3784h
            if (r0 != 0) goto Lbb
            F3.D r0 = new F3.D
            r0.<init>()
            r6.f3784h = r0
            r6.c(r0)
        Lbb:
            F3.D r0 = r6.f3784h
            r6.f3787k = r0
            goto L136
        Lc1:
            java.lang.String r2 = "data"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto Ldc
            F3.e r0 = r6.f3785i
            if (r0 != 0) goto Ld7
            F3.e r0 = new F3.e
            r0.<init>(r1)
            r6.f3785i = r0
            r6.c(r0)
        Ld7:
            F3.e r0 = r6.f3785i
            r6.f3787k = r0
            goto L136
        Ldc:
            java.lang.String r1 = "rawresource"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto Lf0
            java.lang.String r1 = "android.resource"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Led
            goto Lf0
        Led:
            r6.f3787k = r3
            goto L136
        Lf0:
            F3.z r0 = r6.f3786j
            if (r0 != 0) goto Lfe
            F3.z r0 = new F3.z
            r0.<init>(r5)
            r6.f3786j = r0
            r6.c(r0)
        Lfe:
            F3.z r0 = r6.f3786j
            r6.f3787k = r0
            goto L136
        L103:
            java.lang.String r0 = r2.getPath()
            if (r0 == 0) goto L124
            java.lang.String r2 = "/android_asset/"
            boolean r0 = r0.startsWith(r2)
            if (r0 == 0) goto L124
            F3.a r0 = r6.f3781e
            if (r0 != 0) goto L11f
            F3.a r0 = new F3.a
            r0.<init>(r5)
            r6.f3781e = r0
            r6.c(r0)
        L11f:
            F3.a r0 = r6.f3781e
            r6.f3787k = r0
            goto L136
        L124:
            F3.s r0 = r6.f3780d
            if (r0 != 0) goto L132
            F3.s r0 = new F3.s
            r0.<init>(r1)
            r6.f3780d = r0
            r6.c(r0)
        L132:
            F3.s r0 = r6.f3780d
            r6.f3787k = r0
        L136:
            F3.f r6 = r6.f3787k
            long r6 = r6.b(r7)
            return r6
    }

    public final void c(F3.f r4) {
            r3 = this;
            r0 = 0
        L1:
            java.util.ArrayList r1 = r3.f3778b
            int r2 = r1.size()
            if (r0 >= r2) goto L15
            java.lang.Object r1 = r1.get(r0)
            F3.C r1 = (F3.C) r1
            r4.a(r1)
            int r0 = r0 + 1
            goto L1
        L15:
            return
    }

    @Override // F3.f
    public final void close() throws java.io.IOException {
            r2 = this;
            F3.f r0 = r2.f3787k
            if (r0 == 0) goto Lf
            r1 = 0
            r0.close()     // Catch: java.lang.Throwable -> Lb
            r2.f3787k = r1
            return
        Lb:
            r0 = move-exception
            r2.f3787k = r1
            throw r0
        Lf:
            return
    }

    @Override // F3.f
    public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            F3.f r0 = r0.f3787k
            if (r0 != 0) goto L7
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            return r0
        L7:
            java.util.Map r0 = r0.getResponseHeaders()
            return r0
    }

    @Override // F3.f
    public final android.net.Uri getUri() {
            r0 = this;
            F3.f r0 = r0.f3787k
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            android.net.Uri r0 = r0.getUri()
            return r0
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r1, int r2, int r3) throws java.io.IOException {
            r0 = this;
            F3.f r0 = r0.f3787k
            r0.getClass()
            int r0 = r0.read(r1, r2, r3)
            return r0
    }
}
