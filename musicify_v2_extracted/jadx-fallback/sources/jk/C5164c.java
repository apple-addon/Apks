package jk;

/* JADX INFO: renamed from: jk.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5164c implements java.io.Closeable, java.io.Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final lk.d f61335a;

    /* JADX INFO: renamed from: jk.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends jk.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final lk.d.c f61336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f61337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f61338c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final wk.C f61339d;

        /* JADX INFO: renamed from: jk.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0731a extends wk.n {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ jk.C5164c.a f61340b;

            public C0731a(wk.I r1, jk.C5164c.a r2) {
                    r0 = this;
                    r0.f61340b = r2
                    r0.<init>(r1)
                    return
            }

            @Override // wk.n, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws java.io.IOException {
                    r1 = this;
                    jk.c$a r0 = r1.f61340b
                    lk.d$c r0 = r0.f61336a
                    r0.close()
                    super.close()
                    return
            }
        }

        public a(lk.d.c r1, java.lang.String r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                r0.f61336a = r1
                r0.f61337b = r2
                r0.f61338c = r3
                java.util.ArrayList r1 = r1.f64598c
                r2 = 1
                java.lang.Object r1 = r1.get(r2)
                wk.I r1 = (wk.I) r1
                jk.c$a$a r2 = new jk.c$a$a
                r2.<init>(r1, r0)
                wk.C r1 = wk.v.b(r2)
                r0.f61339d = r1
                return
        }

        @Override // jk.F
        public final long b() {
                r3 = this;
                r0 = -1
                java.lang.String r3 = r3.f61338c
                if (r3 == 0) goto Lc
                byte[] r2 = kk.b.f62957a
                long r0 = java.lang.Long.parseLong(r3)     // Catch: java.lang.NumberFormatException -> Lc
            Lc:
                return r0
        }

        @Override // jk.F
        public final jk.w c() {
                r1 = this;
                java.lang.String r1 = r1.f61337b
                if (r1 == 0) goto Lb
                java.util.regex.Pattern r0 = jk.w.f61470e
                jk.w r1 = jk.w.a.b(r1)
                return r1
            Lb:
                r1 = 0
                return r1
        }

        @Override // jk.F
        public final wk.InterfaceC6718h h() {
                r0 = this;
                wk.C r0 = r0.f61339d
                return r0
        }
    }

    /* JADX INFO: renamed from: jk.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static java.lang.String a(jk.u r1) {
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r1, r0)
                wk.i r0 = wk.C6719i.f82416d
                java.lang.String r1 = r1.f61460i
                wk.i r1 = wk.C6719i.a.c(r1)
                java.lang.String r0 = "MD5"
                wk.i r1 = r1.g(r0)
                java.lang.String r1 = r1.o()
                return r1
        }

        public static int b(wk.C r12) throws java.io.IOException {
                java.lang.String r0 = "expected an int but was \""
                r1 = 1
                r12.p(r1)     // Catch: java.lang.NumberFormatException -> L82
                r3 = 0
                r5 = r3
            La:
                long r7 = r5 + r1
                boolean r9 = r12.s(r7)     // Catch: java.lang.NumberFormatException -> L82
                wk.f r10 = r12.f82377b     // Catch: java.lang.NumberFormatException -> L82
                if (r9 == 0) goto L48
                byte r9 = r10.i(r5)     // Catch: java.lang.NumberFormatException -> L82
                r11 = 48
                if (r9 < r11) goto L20
                r11 = 57
                if (r9 <= r11) goto L29
            L20:
                int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r5 != 0) goto L2b
                r6 = 45
                if (r9 == r6) goto L29
                goto L2b
            L29:
                r5 = r7
                goto La
            L2b:
                if (r5 == 0) goto L2e
                goto L48
            L2e:
                java.lang.NumberFormatException r12 = new java.lang.NumberFormatException     // Catch: java.lang.NumberFormatException -> L82
                r0 = 16
                Gj.C1149a.h(r0)     // Catch: java.lang.NumberFormatException -> L82
                java.lang.String r0 = java.lang.Integer.toString(r9, r0)     // Catch: java.lang.NumberFormatException -> L82
                java.lang.String r1 = "toString(...)"
                kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.NumberFormatException -> L82
                java.lang.String r1 = "Expected a digit or '-' but was 0x"
                java.lang.String r0 = r1.concat(r0)     // Catch: java.lang.NumberFormatException -> L82
                r12.<init>(r0)     // Catch: java.lang.NumberFormatException -> L82
                throw r12     // Catch: java.lang.NumberFormatException -> L82
            L48:
                long r1 = r10.p()     // Catch: java.lang.NumberFormatException -> L82
                r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                java.lang.String r12 = r12.o(r5)     // Catch: java.lang.NumberFormatException -> L82
                int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r3 < 0) goto L68
                r3 = 2147483647(0x7fffffff, double:1.060997895E-314)
                int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r3 > 0) goto L68
                int r3 = r12.length()     // Catch: java.lang.NumberFormatException -> L82
                if (r3 > 0) goto L68
                int r12 = (int) r1     // Catch: java.lang.NumberFormatException -> L82
                return r12
            L68:
                java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.NumberFormatException -> L82
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L82
                r4.<init>(r0)     // Catch: java.lang.NumberFormatException -> L82
                r4.append(r1)     // Catch: java.lang.NumberFormatException -> L82
                r4.append(r12)     // Catch: java.lang.NumberFormatException -> L82
                r12 = 34
                r4.append(r12)     // Catch: java.lang.NumberFormatException -> L82
                java.lang.String r12 = r4.toString()     // Catch: java.lang.NumberFormatException -> L82
                r3.<init>(r12)     // Catch: java.lang.NumberFormatException -> L82
                throw r3     // Catch: java.lang.NumberFormatException -> L82
            L82:
                r12 = move-exception
                java.io.IOException r0 = new java.io.IOException
                java.lang.String r12 = r12.getMessage()
                r0.<init>(r12)
                throw r0
        }

        public static java.util.Set c(jk.t r8) {
                r0 = 1
                int r1 = r8.size()
                r2 = 0
                r3 = 0
                r4 = r3
            L8:
                if (r4 >= r1) goto L51
                java.lang.String r5 = r8.e(r4)
                java.lang.String r6 = "Vary"
                boolean r5 = r6.equalsIgnoreCase(r5)
                if (r5 != 0) goto L17
                goto L4f
            L17:
                java.lang.String r5 = r8.q(r4)
                if (r2 != 0) goto L29
                java.util.TreeSet r2 = new java.util.TreeSet
                java.util.Comparator r6 = java.lang.String.CASE_INSENSITIVE_ORDER
                java.lang.String r7 = "CASE_INSENSITIVE_ORDER"
                kotlin.jvm.internal.l.f(r6, r7)
                r2.<init>(r6)
            L29:
                char[] r6 = new char[r0]
                r7 = 44
                r6[r3] = r7
                java.util.List r5 = Gj.A.b0(r5, r6)
                java.util.Iterator r5 = r5.iterator()
            L37:
                boolean r6 = r5.hasNext()
                if (r6 == 0) goto L4f
                java.lang.Object r6 = r5.next()
                java.lang.String r6 = (java.lang.String) r6
                java.lang.CharSequence r6 = Gj.A.k0(r6)
                java.lang.String r6 = r6.toString()
                r2.add(r6)
                goto L37
            L4f:
                int r4 = r4 + r0
                goto L8
            L51:
                if (r2 != 0) goto L56
                bi.z r8 = p042bi.z.f36260a
                return r8
            L56:
                return r2
        }
    }

    /* JADX INFO: renamed from: jk.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0732c {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final java.lang.String f61341k = null;
        public static final java.lang.String l = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final jk.u f61342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final jk.t f61343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f61344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final jk.z f61345d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f61346e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f61347f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final jk.t f61348g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final jk.s f61349h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f61350i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f61351j;

        static {
                sk.h r0 = sk.h.f75819a
                sk.h r0 = sk.h.f75819a
                r0.getClass()
                java.lang.String r0 = "OkHttp-Sent-Millis"
                jk.C5164c.C0732c.f61341k = r0
                sk.h r0 = sk.h.f75819a
                r0.getClass()
                java.lang.String r0 = "OkHttp-Received-Millis"
                jk.C5164c.C0732c.l = r0
                return
        }

        public C0732c(jk.D r10) {
                r9 = this;
                r9.<init>()
                jk.A r0 = r10.f61293a
                jk.u r1 = r0.f61278a
                r9.f61342a = r1
                jk.D r1 = r10.f61300h
                kotlin.jvm.internal.l.d(r1)
                jk.A r1 = r1.f61293a
                jk.t r1 = r1.f61280c
                jk.t r2 = r10.f61298f
                java.util.Set r3 = jk.C5164c.b.c(r2)
                boolean r4 = r3.isEmpty()
                if (r4 == 0) goto L21
                jk.t r1 = kk.b.f62958b
                goto L45
            L21:
                jk.t$a r4 = new jk.t$a
                r4.<init>()
                int r5 = r1.size()
                r6 = 0
            L2b:
                if (r6 >= r5) goto L41
                java.lang.String r7 = r1.e(r6)
                boolean r8 = r3.contains(r7)
                if (r8 == 0) goto L3e
                java.lang.String r8 = r1.q(r6)
                r4.a(r7, r8)
            L3e:
                int r6 = r6 + 1
                goto L2b
            L41:
                jk.t r1 = r4.e()
            L45:
                r9.f61343b = r1
                java.lang.String r0 = r0.f61279b
                r9.f61344c = r0
                jk.z r0 = r10.f61294b
                r9.f61345d = r0
                int r0 = r10.f61296d
                r9.f61346e = r0
                java.lang.String r0 = r10.f61295c
                r9.f61347f = r0
                r9.f61348g = r2
                jk.s r0 = r10.f61297e
                r9.f61349h = r0
                long r0 = r10.l
                r9.f61350i = r0
                long r0 = r10.f61303x
                r9.f61351j = r0
                return
        }

        public C0732c(wk.I r12) throws java.io.IOException {
                r11 = this;
                java.lang.String r0 = "Cache corruption for "
                java.lang.String r1 = "rawSource"
                kotlin.jvm.internal.l.g(r12, r1)
                r11.<init>()
                wk.C r1 = wk.v.b(r12)     // Catch: java.lang.Throwable -> L47
                r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                java.lang.String r4 = r1.o(r2)     // Catch: java.lang.Throwable -> L47
                r5 = 0
                jk.u$a r6 = new jk.u$a     // Catch: java.lang.IllegalArgumentException -> L25 java.lang.Throwable -> L47
                r6.<init>()     // Catch: java.lang.IllegalArgumentException -> L25 java.lang.Throwable -> L47
                r6.d(r5, r4)     // Catch: java.lang.IllegalArgumentException -> L25 java.lang.Throwable -> L47
                jk.u r6 = r6.b()     // Catch: java.lang.IllegalArgumentException -> L25 java.lang.Throwable -> L47
                goto L26
            L25:
                r6 = r5
            L26:
                if (r6 == 0) goto L121
                r11.f61342a = r6     // Catch: java.lang.Throwable -> L47
                java.lang.String r0 = r1.o(r2)     // Catch: java.lang.Throwable -> L47
                r11.f61344c = r0     // Catch: java.lang.Throwable -> L47
                jk.t$a r0 = new jk.t$a     // Catch: java.lang.Throwable -> L47
                r0.<init>()     // Catch: java.lang.Throwable -> L47
                int r4 = jk.C5164c.b.b(r1)     // Catch: java.lang.Throwable -> L47
                r6 = 0
                r7 = r6
            L3b:
                if (r7 >= r4) goto L4a
                java.lang.String r8 = r1.o(r2)     // Catch: java.lang.Throwable -> L47
                r0.b(r8)     // Catch: java.lang.Throwable -> L47
                int r7 = r7 + 1
                goto L3b
            L47:
                r11 = move-exception
                goto L138
            L4a:
                jk.t r0 = r0.e()     // Catch: java.lang.Throwable -> L47
                r11.f61343b = r0     // Catch: java.lang.Throwable -> L47
                java.lang.String r0 = r1.o(r2)     // Catch: java.lang.Throwable -> L47
                ok.i r0 = ok.i.a.a(r0)     // Catch: java.lang.Throwable -> L47
                jk.z r4 = r0.f67447a     // Catch: java.lang.Throwable -> L47
                r11.f61345d = r4     // Catch: java.lang.Throwable -> L47
                int r4 = r0.f67448b     // Catch: java.lang.Throwable -> L47
                r11.f61346e = r4     // Catch: java.lang.Throwable -> L47
                java.lang.String r0 = r0.f67449c     // Catch: java.lang.Throwable -> L47
                r11.f61347f = r0     // Catch: java.lang.Throwable -> L47
                jk.t$a r0 = new jk.t$a     // Catch: java.lang.Throwable -> L47
                r0.<init>()     // Catch: java.lang.Throwable -> L47
                int r4 = jk.C5164c.b.b(r1)     // Catch: java.lang.Throwable -> L47
            L6d:
                if (r6 >= r4) goto L79
                java.lang.String r7 = r1.o(r2)     // Catch: java.lang.Throwable -> L47
                r0.b(r7)     // Catch: java.lang.Throwable -> L47
                int r6 = r6 + 1
                goto L6d
            L79:
                java.lang.String r4 = jk.C5164c.C0732c.f61341k     // Catch: java.lang.Throwable -> L47
                java.lang.String r6 = r0.f(r4)     // Catch: java.lang.Throwable -> L47
                java.lang.String r7 = jk.C5164c.C0732c.l     // Catch: java.lang.Throwable -> L47
                java.lang.String r8 = r0.f(r7)     // Catch: java.lang.Throwable -> L47
                r0.g(r4)     // Catch: java.lang.Throwable -> L47
                r0.g(r7)     // Catch: java.lang.Throwable -> L47
                r9 = 0
                if (r6 == 0) goto L94
                long r6 = java.lang.Long.parseLong(r6)     // Catch: java.lang.Throwable -> L47
                goto L95
            L94:
                r6 = r9
            L95:
                r11.f61350i = r6     // Catch: java.lang.Throwable -> L47
                if (r8 == 0) goto L9d
                long r9 = java.lang.Long.parseLong(r8)     // Catch: java.lang.Throwable -> L47
            L9d:
                r11.f61351j = r9     // Catch: java.lang.Throwable -> L47
                jk.t r0 = r0.e()     // Catch: java.lang.Throwable -> L47
                r11.f61348g = r0     // Catch: java.lang.Throwable -> L47
                jk.u r0 = r11.f61342a     // Catch: java.lang.Throwable -> L47
                java.lang.String r0 = r0.f61452a     // Catch: java.lang.Throwable -> L47
                java.lang.String r4 = "https"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r4)     // Catch: java.lang.Throwable -> L47
                if (r0 == 0) goto L119
                java.lang.String r0 = r1.o(r2)     // Catch: java.lang.Throwable -> L47
                int r4 = r0.length()     // Catch: java.lang.Throwable -> L47
                if (r4 > 0) goto Lfd
                java.lang.String r0 = r1.o(r2)     // Catch: java.lang.Throwable -> L47
                jk.i$b r4 = jk.i.f61383b     // Catch: java.lang.Throwable -> L47
                jk.i r0 = r4.b(r0)     // Catch: java.lang.Throwable -> L47
                java.util.List r4 = a(r1)     // Catch: java.lang.Throwable -> L47
                java.util.List r5 = a(r1)     // Catch: java.lang.Throwable -> L47
                boolean r6 = r1.a()     // Catch: java.lang.Throwable -> L47
                if (r6 != 0) goto Le1
                jk.H$a r6 = jk.H.Companion     // Catch: java.lang.Throwable -> L47
                java.lang.String r1 = r1.o(r2)     // Catch: java.lang.Throwable -> L47
                r6.getClass()     // Catch: java.lang.Throwable -> L47
                jk.H r1 = jk.H.a.a(r1)     // Catch: java.lang.Throwable -> L47
                goto Le3
            Le1:
                jk.H r1 = jk.H.SSL_3_0     // Catch: java.lang.Throwable -> L47
            Le3:
                java.lang.String r2 = "tlsVersion"
                kotlin.jvm.internal.l.g(r1, r2)     // Catch: java.lang.Throwable -> L47
                java.util.List r2 = kk.b.x(r4)     // Catch: java.lang.Throwable -> L47
                jk.s r3 = new jk.s     // Catch: java.lang.Throwable -> L47
                java.util.List r4 = kk.b.x(r5)     // Catch: java.lang.Throwable -> L47
                jk.r r5 = new jk.r     // Catch: java.lang.Throwable -> L47
                r5.<init>(r2)     // Catch: java.lang.Throwable -> L47
                r3.<init>(r1, r0, r4, r5)     // Catch: java.lang.Throwable -> L47
                r11.f61349h = r3     // Catch: java.lang.Throwable -> L47
                goto L11b
            Lfd:
                java.io.IOException r11 = new java.io.IOException     // Catch: java.lang.Throwable -> L47
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L47
                r1.<init>()     // Catch: java.lang.Throwable -> L47
                java.lang.String r2 = "expected \"\" but was \""
                r1.append(r2)     // Catch: java.lang.Throwable -> L47
                r1.append(r0)     // Catch: java.lang.Throwable -> L47
                r0 = 34
                r1.append(r0)     // Catch: java.lang.Throwable -> L47
                java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L47
                r11.<init>(r0)     // Catch: java.lang.Throwable -> L47
                throw r11     // Catch: java.lang.Throwable -> L47
            L119:
                r11.f61349h = r5     // Catch: java.lang.Throwable -> L47
            L11b:
                kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L47
                r12.close()
                return
            L121:
                java.io.IOException r11 = new java.io.IOException     // Catch: java.lang.Throwable -> L47
                java.lang.String r0 = r0.concat(r4)     // Catch: java.lang.Throwable -> L47
                r11.<init>(r0)     // Catch: java.lang.Throwable -> L47
                sk.h r0 = sk.h.f75819a     // Catch: java.lang.Throwable -> L47
                sk.h r0 = sk.h.f75819a     // Catch: java.lang.Throwable -> L47
                java.lang.String r1 = "cache corruption"
                r0.getClass()     // Catch: java.lang.Throwable -> L47
                r0 = 5
                sk.h.g(r0, r1, r11)     // Catch: java.lang.Throwable -> L47
                throw r11     // Catch: java.lang.Throwable -> L47
            L138:
                throw r11     // Catch: java.lang.Throwable -> L139
            L139:
                r0 = move-exception
                Bd.c.g(r12, r11)
                throw r0
        }

        public static java.util.List a(wk.C r7) throws java.io.IOException {
                int r0 = jk.C5164c.b.b(r7)
                r1 = -1
                if (r0 != r1) goto La
                bi.x r7 = p042bi.x.f36258a
                return r7
            La:
                java.lang.String r1 = "X.509"
                java.security.cert.CertificateFactory r1 = java.security.cert.CertificateFactory.getInstance(r1)     // Catch: java.security.cert.CertificateException -> L49
                java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.security.cert.CertificateException -> L49
                r2.<init>(r0)     // Catch: java.security.cert.CertificateException -> L49
                r3 = 0
            L16:
                if (r3 >= r0) goto L48
                r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                java.lang.String r4 = r7.o(r4)     // Catch: java.security.cert.CertificateException -> L49
                wk.f r5 = new wk.f     // Catch: java.security.cert.CertificateException -> L49
                r5.<init>()     // Catch: java.security.cert.CertificateException -> L49
                wk.i r6 = wk.C6719i.f82416d     // Catch: java.security.cert.CertificateException -> L49
                wk.i r4 = wk.C6719i.a.a(r4)     // Catch: java.security.cert.CertificateException -> L49
                if (r4 == 0) goto L40
                r5.e0(r4)     // Catch: java.security.cert.CertificateException -> L49
                wk.f$a r4 = new wk.f$a     // Catch: java.security.cert.CertificateException -> L49
                r4.<init>(r5)     // Catch: java.security.cert.CertificateException -> L49
                java.security.cert.Certificate r4 = r1.generateCertificate(r4)     // Catch: java.security.cert.CertificateException -> L49
                r2.add(r4)     // Catch: java.security.cert.CertificateException -> L49
                int r3 = r3 + 1
                goto L16
            L40:
                java.io.IOException r7 = new java.io.IOException     // Catch: java.security.cert.CertificateException -> L49
                java.lang.String r0 = "Corrupt certificate in cache entry"
                r7.<init>(r0)     // Catch: java.security.cert.CertificateException -> L49
                throw r7     // Catch: java.security.cert.CertificateException -> L49
            L48:
                return r2
            L49:
                r7 = move-exception
                java.io.IOException r0 = new java.io.IOException
                java.lang.String r7 = r7.getMessage()
                r0.<init>(r7)
                throw r0
        }

        public static void b(wk.B r3, java.util.List r4) throws java.io.IOException {
                int r0 = r4.size()     // Catch: java.security.cert.CertificateEncodingException -> L38
                long r0 = (long) r0     // Catch: java.security.cert.CertificateEncodingException -> L38
                r3.Z(r0)     // Catch: java.security.cert.CertificateEncodingException -> L38
                r0 = 10
                r3.k0(r0)     // Catch: java.security.cert.CertificateEncodingException -> L38
                java.util.Iterator r4 = r4.iterator()     // Catch: java.security.cert.CertificateEncodingException -> L38
            L11:
                boolean r1 = r4.hasNext()     // Catch: java.security.cert.CertificateEncodingException -> L38
                if (r1 == 0) goto L37
                java.lang.Object r1 = r4.next()     // Catch: java.security.cert.CertificateEncodingException -> L38
                java.security.cert.Certificate r1 = (java.security.cert.Certificate) r1     // Catch: java.security.cert.CertificateEncodingException -> L38
                byte[] r1 = r1.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L38
                wk.i r2 = wk.C6719i.f82416d     // Catch: java.security.cert.CertificateEncodingException -> L38
                java.lang.String r2 = "bytes"
                kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.security.cert.CertificateEncodingException -> L38
                wk.i r1 = wk.C6719i.a.d(r1)     // Catch: java.security.cert.CertificateEncodingException -> L38
                java.lang.String r1 = r1.a()     // Catch: java.security.cert.CertificateEncodingException -> L38
                r3.P(r1)     // Catch: java.security.cert.CertificateEncodingException -> L38
                r3.k0(r0)     // Catch: java.security.cert.CertificateEncodingException -> L38
                goto L11
            L37:
                return
            L38:
                r3 = move-exception
                java.io.IOException r4 = new java.io.IOException
                java.lang.String r3 = r3.getMessage()
                r4.<init>(r3)
                throw r4
        }

        public final void c(lk.d.a r12) throws java.io.IOException {
                r11 = this;
                jk.u r0 = r11.f61342a
                jk.s r1 = r11.f61349h
                jk.t r2 = r11.f61348g
                jk.t r3 = r11.f61343b
                r4 = 0
                wk.G r12 = r12.d(r4)
                wk.B r12 = wk.v.a(r12)
                java.lang.String r5 = r0.f61460i     // Catch: java.lang.Throwable -> L4e
                r12.P(r5)     // Catch: java.lang.Throwable -> L4e
                r5 = 10
                r12.k0(r5)     // Catch: java.lang.Throwable -> L4e
                java.lang.String r6 = r11.f61344c     // Catch: java.lang.Throwable -> L4e
                r12.P(r6)     // Catch: java.lang.Throwable -> L4e
                r12.k0(r5)     // Catch: java.lang.Throwable -> L4e
                int r6 = r3.size()     // Catch: java.lang.Throwable -> L4e
                long r6 = (long) r6     // Catch: java.lang.Throwable -> L4e
                r12.Z(r6)     // Catch: java.lang.Throwable -> L4e
                r12.k0(r5)     // Catch: java.lang.Throwable -> L4e
                int r6 = r3.size()     // Catch: java.lang.Throwable -> L4e
                r7 = r4
            L33:
                java.lang.String r8 = ": "
                if (r7 >= r6) goto L51
                java.lang.String r9 = r3.e(r7)     // Catch: java.lang.Throwable -> L4e
                r12.P(r9)     // Catch: java.lang.Throwable -> L4e
                r12.P(r8)     // Catch: java.lang.Throwable -> L4e
                java.lang.String r8 = r3.q(r7)     // Catch: java.lang.Throwable -> L4e
                r12.P(r8)     // Catch: java.lang.Throwable -> L4e
                r12.k0(r5)     // Catch: java.lang.Throwable -> L4e
                int r7 = r7 + 1
                goto L33
            L4e:
                r11 = move-exception
                goto L114
            L51:
                jk.z r3 = r11.f61345d     // Catch: java.lang.Throwable -> L4e
                int r6 = r11.f61346e     // Catch: java.lang.Throwable -> L4e
                java.lang.String r7 = r11.f61347f     // Catch: java.lang.Throwable -> L4e
                java.lang.String r9 = "protocol"
                kotlin.jvm.internal.l.g(r3, r9)     // Catch: java.lang.Throwable -> L4e
                java.lang.String r9 = "message"
                kotlin.jvm.internal.l.g(r7, r9)     // Catch: java.lang.Throwable -> L4e
                java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4e
                r9.<init>()     // Catch: java.lang.Throwable -> L4e
                jk.z r10 = jk.z.HTTP_1_0     // Catch: java.lang.Throwable -> L4e
                if (r3 != r10) goto L70
                java.lang.String r3 = "HTTP/1.0"
                r9.append(r3)     // Catch: java.lang.Throwable -> L4e
                goto L75
            L70:
                java.lang.String r3 = "HTTP/1.1"
                r9.append(r3)     // Catch: java.lang.Throwable -> L4e
            L75:
                r3 = 32
                r9.append(r3)     // Catch: java.lang.Throwable -> L4e
                r9.append(r6)     // Catch: java.lang.Throwable -> L4e
                r9.append(r3)     // Catch: java.lang.Throwable -> L4e
                r9.append(r7)     // Catch: java.lang.Throwable -> L4e
                java.lang.String r3 = r9.toString()     // Catch: java.lang.Throwable -> L4e
                java.lang.String r6 = "StringBuilder().apply(builderAction).toString()"
                kotlin.jvm.internal.l.f(r3, r6)     // Catch: java.lang.Throwable -> L4e
                r12.P(r3)     // Catch: java.lang.Throwable -> L4e
                r12.k0(r5)     // Catch: java.lang.Throwable -> L4e
                int r3 = r2.size()     // Catch: java.lang.Throwable -> L4e
                int r3 = r3 + 2
                long r6 = (long) r3     // Catch: java.lang.Throwable -> L4e
                r12.Z(r6)     // Catch: java.lang.Throwable -> L4e
                r12.k0(r5)     // Catch: java.lang.Throwable -> L4e
                int r3 = r2.size()     // Catch: java.lang.Throwable -> L4e
            La3:
                if (r4 >= r3) goto Lbc
                java.lang.String r6 = r2.e(r4)     // Catch: java.lang.Throwable -> L4e
                r12.P(r6)     // Catch: java.lang.Throwable -> L4e
                r12.P(r8)     // Catch: java.lang.Throwable -> L4e
                java.lang.String r6 = r2.q(r4)     // Catch: java.lang.Throwable -> L4e
                r12.P(r6)     // Catch: java.lang.Throwable -> L4e
                r12.k0(r5)     // Catch: java.lang.Throwable -> L4e
                int r4 = r4 + 1
                goto La3
            Lbc:
                java.lang.String r2 = jk.C5164c.C0732c.f61341k     // Catch: java.lang.Throwable -> L4e
                r12.P(r2)     // Catch: java.lang.Throwable -> L4e
                r12.P(r8)     // Catch: java.lang.Throwable -> L4e
                long r2 = r11.f61350i     // Catch: java.lang.Throwable -> L4e
                r12.Z(r2)     // Catch: java.lang.Throwable -> L4e
                r12.k0(r5)     // Catch: java.lang.Throwable -> L4e
                java.lang.String r2 = jk.C5164c.C0732c.l     // Catch: java.lang.Throwable -> L4e
                r12.P(r2)     // Catch: java.lang.Throwable -> L4e
                r12.P(r8)     // Catch: java.lang.Throwable -> L4e
                long r2 = r11.f61351j     // Catch: java.lang.Throwable -> L4e
                r12.Z(r2)     // Catch: java.lang.Throwable -> L4e
                r12.k0(r5)     // Catch: java.lang.Throwable -> L4e
                java.lang.String r11 = r0.f61452a     // Catch: java.lang.Throwable -> L4e
                java.lang.String r0 = "https"
                boolean r11 = kotlin.jvm.internal.l.c(r11, r0)     // Catch: java.lang.Throwable -> L4e
                if (r11 == 0) goto L10e
                r12.k0(r5)     // Catch: java.lang.Throwable -> L4e
                kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L4e
                jk.i r11 = r1.f61444b     // Catch: java.lang.Throwable -> L4e
                java.lang.String r11 = r11.f61401a     // Catch: java.lang.Throwable -> L4e
                r12.P(r11)     // Catch: java.lang.Throwable -> L4e
                r12.k0(r5)     // Catch: java.lang.Throwable -> L4e
                java.util.List r11 = r1.a()     // Catch: java.lang.Throwable -> L4e
                b(r12, r11)     // Catch: java.lang.Throwable -> L4e
                java.util.List<java.security.cert.Certificate> r11 = r1.f61445c     // Catch: java.lang.Throwable -> L4e
                b(r12, r11)     // Catch: java.lang.Throwable -> L4e
                jk.H r11 = r1.f61443a     // Catch: java.lang.Throwable -> L4e
                java.lang.String r11 = r11.a()     // Catch: java.lang.Throwable -> L4e
                r12.P(r11)     // Catch: java.lang.Throwable -> L4e
                r12.k0(r5)     // Catch: java.lang.Throwable -> L4e
            L10e:
                kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4e
                r12.close()
                return
            L114:
                throw r11     // Catch: java.lang.Throwable -> L115
            L115:
                r0 = move-exception
                Bd.c.g(r12, r11)
                throw r0
        }
    }

    /* JADX INFO: renamed from: jk.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final lk.d.a f61352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final wk.G f61353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final jk.C5164c.d.a f61354c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f61355d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ jk.C5164c f61356e;

        /* JADX INFO: renamed from: jk.c$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends wk.m {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ jk.C5164c f61357b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ jk.C5164c.d f61358c;

            public a(jk.C5164c r1, jk.C5164c.d r2, wk.G r3) {
                    r0 = this;
                    r0.f61357b = r1
                    r0.f61358c = r2
                    r0.<init>(r3)
                    return
            }

            @Override // wk.m, wk.G, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws java.io.IOException {
                    r3 = this;
                    jk.c r0 = r3.f61357b
                    jk.c$d r1 = r3.f61358c
                    monitor-enter(r0)
                    boolean r2 = r1.f61355d     // Catch: java.lang.Throwable -> L1a
                    if (r2 == 0) goto Lb
                    monitor-exit(r0)
                    return
                Lb:
                    r2 = 1
                    r1.f61355d = r2     // Catch: java.lang.Throwable -> L1a
                    monitor-exit(r0)
                    super.close()
                    jk.c$d r3 = r3.f61358c
                    lk.d$a r3 = r3.f61352a
                    r3.b()
                    return
                L1a:
                    r3 = move-exception
                    monitor-exit(r0)
                    throw r3
            }
        }

        public d(jk.C5164c r2, lk.d.a r3) {
                r1 = this;
                r1.<init>()
                r1.f61356e = r2
                r1.f61352a = r3
                r0 = 1
                wk.G r3 = r3.d(r0)
                r1.f61353b = r3
                jk.c$d$a r0 = new jk.c$d$a
                r0.<init>(r2, r1, r3)
                r1.f61354c = r0
                return
        }

        public final void a() {
                r2 = this;
                jk.c r0 = r2.f61356e
                monitor-enter(r0)
                boolean r1 = r2.f61355d     // Catch: java.lang.Throwable -> L18
                if (r1 == 0) goto L9
                monitor-exit(r0)
                return
            L9:
                r1 = 1
                r2.f61355d = r1     // Catch: java.lang.Throwable -> L18
                monitor-exit(r0)
                wk.G r0 = r2.f61353b
                kk.b.d(r0)
                lk.d$a r2 = r2.f61352a     // Catch: java.io.IOException -> L17
                r2.a()     // Catch: java.io.IOException -> L17
            L17:
                return
            L18:
                r2 = move-exception
                monitor-exit(r0)
                throw r2
        }
    }

    public C5164c(java.io.File r3, long r4) {
            r2 = this;
            r2.<init>()
            lk.d r0 = new lk.d
            mk.d r1 = mk.d.f65635h
            r0.<init>(r3, r4, r1)
            r2.f61335a = r0
            return
    }

    public final void a(jk.A r5) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r5, r0)
            lk.d r4 = r4.f61335a
            jk.u r5 = r5.f61278a
            java.lang.String r5 = jk.C5164c.b.a(r5)
            monitor-enter(r4)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r5, r0)     // Catch: java.lang.Throwable -> L37
            r4.i()     // Catch: java.lang.Throwable -> L37
            r4.a()     // Catch: java.lang.Throwable -> L37
            lk.d.r(r5)     // Catch: java.lang.Throwable -> L37
            java.util.LinkedHashMap<java.lang.String, lk.d$b> r0 = r4.f64575h     // Catch: java.lang.Throwable -> L37
            java.lang.Object r5 = r0.get(r5)     // Catch: java.lang.Throwable -> L37
            lk.d$b r5 = (lk.d.b) r5     // Catch: java.lang.Throwable -> L37
            if (r5 != 0) goto L28
            monitor-exit(r4)
            return
        L28:
            r4.o(r5)     // Catch: java.lang.Throwable -> L37
            long r0 = r4.f64573f     // Catch: java.lang.Throwable -> L37
            long r2 = r4.f64569b     // Catch: java.lang.Throwable -> L37
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 > 0) goto L39
            r5 = 0
            r4.f64563H = r5     // Catch: java.lang.Throwable -> L37
            goto L39
        L37:
            r5 = move-exception
            goto L3b
        L39:
            monitor-exit(r4)
            return
        L3b:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L37
            throw r5
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r0 = this;
            lk.d r0 = r0.f61335a
            r0.close()
            return
    }

    @Override // java.io.Flushable
    public final void flush() throws java.io.IOException {
            r0 = this;
            lk.d r0 = r0.f61335a
            r0.flush()
            return
    }
}
