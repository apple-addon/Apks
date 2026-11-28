package p158h6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.A f59065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p158h6.c f59066b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static jk.t a(jk.t r10, jk.t r11) {
                jk.t$a r0 = new jk.t$a
                r0.<init>()
                int r1 = r10.size()
                r2 = 0
                r3 = r2
            Lb:
                java.lang.String r4 = "Content-Type"
                java.lang.String r5 = "Content-Encoding"
                java.lang.String r6 = "Content-Length"
                if (r3 >= r1) goto L51
                java.lang.String r7 = r10.e(r3)
                java.lang.String r8 = r10.q(r3)
                java.lang.String r9 = "Warning"
                boolean r9 = r9.equalsIgnoreCase(r7)
                if (r9 == 0) goto L2c
                java.lang.String r9 = "1"
                boolean r9 = Gj.w.E(r8, r9, r2)
                if (r9 == 0) goto L2c
                goto L4e
            L2c:
                boolean r6 = r6.equalsIgnoreCase(r7)
                if (r6 != 0) goto L4b
                boolean r5 = r5.equalsIgnoreCase(r7)
                if (r5 != 0) goto L4b
                boolean r4 = r4.equalsIgnoreCase(r7)
                if (r4 == 0) goto L3f
                goto L4b
            L3f:
                boolean r4 = b(r7)
                if (r4 == 0) goto L4b
                java.lang.String r4 = r11.d(r7)
                if (r4 != 0) goto L4e
            L4b:
                r0.d(r7, r8)
            L4e:
                int r3 = r3 + 1
                goto Lb
            L51:
                int r10 = r11.size()
            L55:
                if (r2 >= r10) goto L7e
                java.lang.String r1 = r11.e(r2)
                boolean r3 = r6.equalsIgnoreCase(r1)
                if (r3 != 0) goto L7b
                boolean r3 = r5.equalsIgnoreCase(r1)
                if (r3 != 0) goto L7b
                boolean r3 = r4.equalsIgnoreCase(r1)
                if (r3 == 0) goto L6e
                goto L7b
            L6e:
                boolean r3 = b(r1)
                if (r3 == 0) goto L7b
                java.lang.String r3 = r11.q(r2)
                r0.d(r1, r3)
            L7b:
                int r2 = r2 + 1
                goto L55
            L7e:
                jk.t r10 = r0.e()
                return r10
        }

        public static boolean b(java.lang.String r1) {
                java.lang.String r0 = "Connection"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto L42
                java.lang.String r0 = "Keep-Alive"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto L42
                java.lang.String r0 = "Proxy-Authenticate"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto L42
                java.lang.String r0 = "Proxy-Authorization"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto L42
                java.lang.String r0 = "TE"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto L42
                java.lang.String r0 = "Trailers"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto L42
                java.lang.String r0 = "Transfer-Encoding"
                boolean r0 = r0.equalsIgnoreCase(r1)
                if (r0 != 0) goto L42
                java.lang.String r0 = "Upgrade"
                boolean r1 = r0.equalsIgnoreCase(r1)
                if (r1 != 0) goto L42
                r1 = 1
                return r1
            L42:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final jk.A f59067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p158h6.c f59068b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.Date f59069c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f59070d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.Date f59071e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f59072f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final java.util.Date f59073g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f59074h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f59075i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final java.lang.String f59076j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f59077k;

        public b(jk.A r9, p158h6.c r10) {
                r8 = this;
                r0 = 1
                r8.<init>()
                r8.f59067a = r9
                r8.f59068b = r10
                r9 = -1
                r8.f59077k = r9
                if (r10 == 0) goto Lb2
                long r1 = r10.f59061c
                r8.f59074h = r1
                long r1 = r10.f59062d
                r8.f59075i = r1
                jk.t r10 = r10.f59064f
                int r1 = r10.size()
                r2 = 0
                r3 = r2
            L1d:
                if (r3 >= r1) goto Lb2
                java.lang.String r4 = r10.e(r3)
                java.lang.String r5 = "Date"
                boolean r6 = Gj.w.y(r4, r5, r0)
                r7 = 0
                if (r6 == 0) goto L40
                java.lang.String r4 = r10.d(r5)
                if (r4 == 0) goto L36
                java.util.Date r7 = ok.c.a(r4)
            L36:
                r8.f59069c = r7
                java.lang.String r4 = r10.q(r3)
                r8.f59070d = r4
                goto Laf
            L40:
                java.lang.String r5 = "Expires"
                boolean r6 = Gj.w.y(r4, r5, r0)
                if (r6 == 0) goto L55
                java.lang.String r4 = r10.d(r5)
                if (r4 == 0) goto L52
                java.util.Date r7 = ok.c.a(r4)
            L52:
                r8.f59073g = r7
                goto Laf
            L55:
                java.lang.String r5 = "Last-Modified"
                boolean r6 = Gj.w.y(r4, r5, r0)
                if (r6 == 0) goto L70
                java.lang.String r4 = r10.d(r5)
                if (r4 == 0) goto L67
                java.util.Date r7 = ok.c.a(r4)
            L67:
                r8.f59071e = r7
                java.lang.String r4 = r10.q(r3)
                r8.f59072f = r4
                goto Laf
            L70:
                java.lang.String r5 = "ETag"
                boolean r5 = Gj.w.y(r4, r5, r0)
                if (r5 == 0) goto L7f
                java.lang.String r4 = r10.q(r3)
                r8.f59076j = r4
                goto Laf
            L7f:
                java.lang.String r5 = "Age"
                boolean r4 = Gj.w.y(r4, r5, r0)
                if (r4 == 0) goto Laf
                java.lang.String r4 = r10.q(r3)
                android.graphics.Bitmap$Config[] r5 = p276n6.g.f65741a
                java.lang.Long r4 = Gj.v.r(r4)
                if (r4 == 0) goto Lac
                long r4 = r4.longValue()
                r6 = 2147483647(0x7fffffff, double:1.060997895E-314)
                int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r6 <= 0) goto La2
                r4 = 2147483647(0x7fffffff, float:NaN)
                goto Lad
            La2:
                r6 = 0
                int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r6 >= 0) goto Laa
                r4 = r2
                goto Lad
            Laa:
                int r4 = (int) r4
                goto Lad
            Lac:
                r4 = r9
            Lad:
                r8.f59077k = r4
            Laf:
                int r3 = r3 + r0
                goto L1d
            Lb2:
                return
        }

        public final p158h6.d a() {
                r23 = this;
                r0 = r23
                jk.A r1 = r0.f59067a
                r2 = 0
                h6.c r3 = r0.f59068b
                if (r3 != 0) goto Lf
                h6.d r0 = new h6.d
                r0.<init>(r1, r2)
                return r0
            Lf:
                jk.u r4 = r1.f61278a
                boolean r5 = r4.f61461j
                if (r5 == 0) goto L1f
                boolean r5 = r3.f59063e
                if (r5 != 0) goto L1f
                h6.d r0 = new h6.d
                r0.<init>(r1, r2)
                return r0
            L1f:
                java.lang.Object r5 = r3.f59059a
                java.lang.Object r6 = r5.getValue()
                jk.d r6 = (jk.C5165d) r6
                jk.d r7 = r1.a()
                boolean r7 = r7.f61362b
                if (r7 != 0) goto L17c
                java.lang.Object r7 = r5.getValue()
                jk.d r7 = (jk.C5165d) r7
                boolean r7 = r7.f61362b
                if (r7 != 0) goto L17c
                java.lang.String r7 = "Vary"
                jk.t r8 = r3.f59064f
                java.lang.String r7 = r8.d(r7)
                java.lang.String r8 = "*"
                boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
                if (r7 != 0) goto L17c
                jk.d r7 = r1.a()
                boolean r8 = r7.f61361a
                if (r8 != 0) goto L176
                jk.t r8 = r1.f61280c
                java.lang.String r9 = "If-Modified-Since"
                java.lang.String r10 = r8.d(r9)
                if (r10 != 0) goto L176
                java.lang.String r10 = "If-None-Match"
                java.lang.String r8 = r8.d(r10)
                if (r8 == 0) goto L65
                goto L176
            L65:
                long r11 = r0.f59075i
                java.util.Date r8 = r0.f59069c
                r13 = 0
                if (r8 == 0) goto L7a
                long r15 = r8.getTime()
                r17 = r3
                long r2 = r11 - r15
                long r2 = java.lang.Math.max(r13, r2)
                goto L7d
            L7a:
                r17 = r3
                r2 = r13
            L7d:
                int r15 = r0.f59077k
                r18 = r13
                r13 = -1
                if (r15 == r13) goto L94
                java.util.concurrent.TimeUnit r14 = java.util.concurrent.TimeUnit.SECONDS
                r20 = r8
                r16 = r9
                long r8 = (long) r15
                long r8 = r14.toMillis(r8)
                long r2 = java.lang.Math.max(r2, r8)
                goto L98
            L94:
                r20 = r8
                r16 = r9
            L98:
                long r8 = r0.f59074h
                long r14 = r11 - r8
                n6.m$a r21 = p276n6.m.f65761a
                java.lang.Object r21 = r21.invoke()
                java.lang.Number r21 = (java.lang.Number) r21
                long r21 = r21.longValue()
                long r21 = r21 - r11
                long r2 = r2 + r14
                long r2 = r2 + r21
                java.lang.Object r5 = r5.getValue()
                jk.d r5 = (jk.C5165d) r5
                int r5 = r5.f61363c
                java.util.Date r14 = r0.f59071e
                if (r5 == r13) goto Lc1
                java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.SECONDS
                long r8 = (long) r5
                long r4 = r4.toMillis(r8)
                goto L102
            Lc1:
                java.util.Date r5 = r0.f59073g
                if (r5 == 0) goto Ld8
                if (r20 == 0) goto Lcb
                long r11 = r20.getTime()
            Lcb:
                long r4 = r5.getTime()
                long r4 = r4 - r11
                int r8 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
                if (r8 <= 0) goto Ld5
                goto L102
            Ld5:
                r4 = r18
                goto L102
            Ld8:
                if (r14 == 0) goto Ld5
                java.util.ArrayList r4 = r4.f61458g
                if (r4 != 0) goto Le0
                r4 = 0
                goto Lec
            Le0:
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                jk.u.b.e(r4, r5)
                java.lang.String r4 = r5.toString()
            Lec:
                if (r4 != 0) goto Ld5
                if (r20 == 0) goto Lf4
                long r8 = r20.getTime()
            Lf4:
                long r4 = r14.getTime()
                long r8 = r8 - r4
                int r4 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
                if (r4 <= 0) goto Ld5
                r4 = 10
                long r4 = (long) r4
                long r4 = r8 / r4
            L102:
                int r8 = r7.f61363c
                if (r8 == r13) goto L111
                java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS
                long r11 = (long) r8
                long r8 = r9.toMillis(r11)
                long r4 = java.lang.Math.min(r4, r8)
            L111:
                int r8 = r7.f61369i
                if (r8 == r13) goto L11d
                java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS
                long r11 = (long) r8
                long r8 = r9.toMillis(r11)
                goto L11f
            L11d:
                r8 = r18
            L11f:
                boolean r11 = r6.f61367g
                if (r11 != 0) goto L130
                int r7 = r7.f61368h
                if (r7 == r13) goto L130
                java.util.concurrent.TimeUnit r11 = java.util.concurrent.TimeUnit.SECONDS
                long r12 = (long) r7
                long r11 = r11.toMillis(r12)
                r18 = r11
            L130:
                boolean r6 = r6.f61361a
                if (r6 != 0) goto L144
                long r2 = r2 + r8
                long r4 = r4 + r18
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 >= 0) goto L144
                h6.d r0 = new h6.d
                r2 = r17
                r1 = 0
                r0.<init>(r1, r2)
                return r0
            L144:
                r2 = r17
                java.lang.String r3 = r0.f59076j
                if (r3 == 0) goto L14c
                r9 = r10
                goto L15e
            L14c:
                if (r14 == 0) goto L156
                java.lang.String r3 = r0.f59072f
                kotlin.jvm.internal.l.d(r3)
            L153:
                r9 = r16
                goto L15e
            L156:
                if (r20 == 0) goto L16f
                java.lang.String r3 = r0.f59070d
                kotlin.jvm.internal.l.d(r3)
                goto L153
            L15e:
                jk.A$a r0 = r1.b()
                r0.a(r9, r3)
                jk.A r0 = r0.b()
                h6.d r1 = new h6.d
                r1.<init>(r0, r2)
                return r1
            L16f:
                h6.d r0 = new h6.d
                r2 = 0
                r0.<init>(r1, r2)
                return r0
            L176:
                h6.d r0 = new h6.d
                r0.<init>(r1, r2)
                return r0
            L17c:
                h6.d r0 = new h6.d
                r0.<init>(r1, r2)
                return r0
        }
    }

    public d(jk.A r1, p158h6.c r2) {
            r0 = this;
            r0.<init>()
            r0.f59065a = r1
            r0.f59066b = r2
            return
    }
}
