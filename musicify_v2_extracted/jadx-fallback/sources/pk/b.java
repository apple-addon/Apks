package pk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements ok.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.y f68628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final nk.g f68629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wk.C f68630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wk.B f68631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final pk.a f68633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public jk.t f68634g;

    /* JADX INFO: compiled from: MusicApp */
    public abstract class a implements wk.I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final wk.o f68635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f68636b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ pk.b f68637c;

        public a(pk.b r2) {
                r1 = this;
                r1.<init>()
                r1.f68637c = r2
                wk.o r0 = new wk.o
                wk.C r2 = r2.f68630c
                wk.I r2 = r2.f82376a
                wk.J r2 = r2.q()
                r0.<init>(r2)
                r1.f68635a = r0
                return
        }

        public final void a() {
                r4 = this;
                pk.b r0 = r4.f68637c
                int r1 = r0.f68632e
                r2 = 6
                if (r1 != r2) goto L8
                return
            L8:
                r3 = 5
                if (r1 != r3) goto L13
                wk.o r4 = r4.f68635a
                pk.b.i(r0, r4)
                r0.f68632e = r2
                return
            L13:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "state: "
                r1.<init>(r2)
                int r0 = r0.f68632e
                r1.append(r0)
                java.lang.String r0 = r1.toString()
                r4.<init>(r0)
                throw r4
        }

        @Override // wk.I
        public long m0(wk.C6716f r3, long r4) {
                r2 = this;
                pk.b r0 = r2.f68637c
                java.lang.String r1 = "sink"
                kotlin.jvm.internal.l.g(r3, r1)
                wk.C r1 = r0.f68630c     // Catch: java.io.IOException -> Le
                long r2 = r1.m0(r3, r4)     // Catch: java.io.IOException -> Le
                return r2
            Le:
                r3 = move-exception
                nk.g r4 = r0.f68629b
                r4.k()
                r2.a()
                throw r3
        }

        @Override // wk.I
        public final wk.J q() {
                r0 = this;
                wk.o r0 = r0.f68635a
                return r0
        }
    }

    /* JADX INFO: renamed from: pk.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0806b implements wk.G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final wk.o f68638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f68639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ pk.b f68640c;

        public C0806b(pk.b r2) {
                r1 = this;
                r1.<init>()
                r1.f68640c = r2
                wk.o r0 = new wk.o
                wk.B r2 = r2.f68631d
                wk.G r2 = r2.f82373a
                wk.J r2 = r2.q()
                r0.<init>(r2)
                r1.f68638a = r0
                return
        }

        @Override // wk.G
        public final void a0(wk.C6716f r5, long r6) {
                r4 = this;
                java.lang.String r0 = "source"
                kotlin.jvm.internal.l.g(r5, r0)
                boolean r0 = r4.f68639b
                java.lang.String r1 = "closed"
                if (r0 != 0) goto L36
                r2 = 0
                int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r0 != 0) goto L12
                return
            L12:
                pk.b r4 = r4.f68640c
                wk.B r0 = r4.f68631d
                boolean r2 = r0.f82375c
                if (r2 != 0) goto L30
                wk.f r1 = r0.f82374b
                r1.A0(r6)
                r0.a()
                wk.B r4 = r4.f68631d
                java.lang.String r0 = "\r\n"
                r4.P(r0)
                r4.a0(r5, r6)
                r4.P(r0)
                return
            L30:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                r4.<init>(r1)
                throw r4
            L36:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                r4.<init>(r1)
                throw r4
        }

        @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
                r2 = this;
                monitor-enter(r2)
                boolean r0 = r2.f68639b     // Catch: java.lang.Throwable -> L21
                if (r0 == 0) goto L7
                monitor-exit(r2)
                return
            L7:
                r0 = 1
                r2.f68639b = r0     // Catch: java.lang.Throwable -> L21
                pk.b r0 = r2.f68640c     // Catch: java.lang.Throwable -> L21
                wk.B r0 = r0.f68631d     // Catch: java.lang.Throwable -> L21
                java.lang.String r1 = "0\r\n\r\n"
                r0.P(r1)     // Catch: java.lang.Throwable -> L21
                pk.b r0 = r2.f68640c     // Catch: java.lang.Throwable -> L21
                wk.o r1 = r2.f68638a     // Catch: java.lang.Throwable -> L21
                pk.b.i(r0, r1)     // Catch: java.lang.Throwable -> L21
                pk.b r0 = r2.f68640c     // Catch: java.lang.Throwable -> L21
                r1 = 3
                r0.f68632e = r1     // Catch: java.lang.Throwable -> L21
                monitor-exit(r2)
                return
            L21:
                r0 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L21
                throw r0
        }

        @Override // wk.G, java.io.Flushable
        public final synchronized void flush() {
                r1 = this;
                monitor-enter(r1)
                boolean r0 = r1.f68639b     // Catch: java.lang.Throwable -> L10
                if (r0 == 0) goto L7
                monitor-exit(r1)
                return
            L7:
                pk.b r0 = r1.f68640c     // Catch: java.lang.Throwable -> L10
                wk.B r0 = r0.f68631d     // Catch: java.lang.Throwable -> L10
                r0.flush()     // Catch: java.lang.Throwable -> L10
                monitor-exit(r1)
                return
            L10:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
                throw r0
        }

        @Override // wk.G
        public final wk.J q() {
                r0 = this;
                wk.o r0 = r0.f68638a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends pk.b.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final jk.u f68641d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f68642e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f68643f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ pk.b f68644g;

        public c(pk.b r2, jk.u r3) {
                r1 = this;
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.f68644g = r2
                r1.<init>(r2)
                r1.f68641d = r3
                r2 = -1
                r1.f68642e = r2
                r2 = 1
                r1.f68643f = r2
                return
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
                r1 = this;
                boolean r0 = r1.f68636b
                if (r0 == 0) goto L5
                return
            L5:
                boolean r0 = r1.f68643f
                if (r0 == 0) goto L1b
                java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
                boolean r0 = kk.b.h(r1)
                if (r0 != 0) goto L1b
                pk.b r0 = r1.f68644g
                nk.g r0 = r0.f68629b
                r0.k()
                r1.a()
            L1b:
                r0 = 1
                r1.f68636b = r0
                return
        }

        @Override // pk.b.a, wk.I
        public final long m0(wk.C6716f r19, long r20) {
                r18 = this;
                r0 = r18
                r1 = r19
                r2 = r20
                java.lang.String r4 = "sink"
                kotlin.jvm.internal.l.g(r1, r4)
                r4 = 0
                int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r6 < 0) goto L15e
                boolean r6 = r0.f68636b
                if (r6 != 0) goto L156
                boolean r6 = r0.f68643f
                r7 = -1
                if (r6 != 0) goto L1d
                goto L10a
            L1d:
                long r9 = r0.f68642e
                int r6 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
                pk.b r11 = r0.f68644g
                if (r6 == 0) goto L29
                int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                if (r6 != 0) goto L10b
            L29:
                java.lang.String r6 = "expected chunk size and optional extensions but was \""
                int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                if (r9 == 0) goto L39
                wk.C r9 = r11.f68630c
                r12 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r9.o(r12)
            L39:
                wk.C r9 = r11.f68630c     // Catch: java.lang.NumberFormatException -> L14b
                r12 = 1
                r9.p(r12)     // Catch: java.lang.NumberFormatException -> L14b
                r10 = 0
                r12 = r10
            L42:
                int r13 = r12 + 1
                long r14 = (long) r13     // Catch: java.lang.NumberFormatException -> L14b
                boolean r14 = r9.s(r14)     // Catch: java.lang.NumberFormatException -> L14b
                wk.f r15 = r9.f82377b     // Catch: java.lang.NumberFormatException -> L14b
                if (r14 == 0) goto L8e
                r16 = r4
                long r4 = (long) r12     // Catch: java.lang.NumberFormatException -> L14b
                byte r4 = r15.i(r4)     // Catch: java.lang.NumberFormatException -> L14b
                r5 = 48
                if (r4 < r5) goto L5c
                r5 = 57
                if (r4 <= r5) goto L6d
            L5c:
                r5 = 97
                if (r4 < r5) goto L64
                r5 = 102(0x66, float:1.43E-43)
                if (r4 <= r5) goto L6d
            L64:
                r5 = 65
                if (r4 < r5) goto L71
                r5 = 70
                if (r4 <= r5) goto L6d
                goto L71
            L6d:
                r12 = r13
                r4 = r16
                goto L42
            L71:
                if (r12 == 0) goto L74
                goto L90
            L74:
                java.lang.NumberFormatException r0 = new java.lang.NumberFormatException     // Catch: java.lang.NumberFormatException -> L14b
                r1 = 16
                Gj.C1149a.h(r1)     // Catch: java.lang.NumberFormatException -> L14b
                java.lang.String r1 = java.lang.Integer.toString(r4, r1)     // Catch: java.lang.NumberFormatException -> L14b
                java.lang.String r2 = "toString(...)"
                kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.NumberFormatException -> L14b
                java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
                java.lang.String r1 = r2.concat(r1)     // Catch: java.lang.NumberFormatException -> L14b
                r0.<init>(r1)     // Catch: java.lang.NumberFormatException -> L14b
                throw r0     // Catch: java.lang.NumberFormatException -> L14b
            L8e:
                r16 = r4
            L90:
                long r4 = r15.r()     // Catch: java.lang.NumberFormatException -> L14b
                r0.f68642e = r4     // Catch: java.lang.NumberFormatException -> L14b
                wk.C r4 = r11.f68630c     // Catch: java.lang.NumberFormatException -> L14b
                r12 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                java.lang.String r4 = r4.o(r12)     // Catch: java.lang.NumberFormatException -> L14b
                java.lang.CharSequence r4 = Gj.A.k0(r4)     // Catch: java.lang.NumberFormatException -> L14b
                java.lang.String r4 = r4.toString()     // Catch: java.lang.NumberFormatException -> L14b
                long r12 = r0.f68642e     // Catch: java.lang.NumberFormatException -> L14b
                int r5 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
                if (r5 < 0) goto L12f
                int r5 = r4.length()     // Catch: java.lang.NumberFormatException -> L14b
                if (r5 <= 0) goto Lbd
                java.lang.String r5 = ";"
                boolean r5 = Gj.w.E(r4, r5, r10)     // Catch: java.lang.NumberFormatException -> L14b
                if (r5 == 0) goto L12f
            Lbd:
                long r4 = r0.f68642e
                int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
                if (r4 != 0) goto L106
                r0.f68643f = r10
                pk.a r4 = r11.f68633f
                r4.getClass()
                jk.t$a r5 = new jk.t$a
                r5.<init>()
            Lcf:
                wk.C r6 = r4.f68626a
                long r9 = r4.f68627b
                java.lang.String r6 = r6.o(r9)
                long r9 = r4.f68627b
                int r12 = r6.length()
                long r12 = (long) r12
                long r9 = r9 - r12
                r4.f68627b = r9
                int r9 = r6.length()
                if (r9 != 0) goto L102
                jk.t r4 = r5.e()
                r11.f68634g = r4
                jk.y r4 = r11.f68628a
                kotlin.jvm.internal.l.d(r4)
                jk.t r5 = r11.f68634g
                kotlin.jvm.internal.l.d(r5)
                jk.m r4 = r4.f61517k
                jk.u r6 = r0.f68641d
                ok.e.b(r4, r6, r5)
                r0.a()
                goto L106
            L102:
                r5.b(r6)
                goto Lcf
            L106:
                boolean r4 = r0.f68643f
                if (r4 != 0) goto L10b
            L10a:
                return r7
            L10b:
                long r4 = r0.f68642e
                long r2 = java.lang.Math.min(r2, r4)
                long r1 = super.m0(r1, r2)
                int r3 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
                if (r3 == 0) goto L11f
                long r3 = r0.f68642e
                long r3 = r3 - r1
                r0.f68642e = r3
                return r1
            L11f:
                nk.g r1 = r11.f68629b
                r1.k()
                java.net.ProtocolException r1 = new java.net.ProtocolException
                java.lang.String r2 = "unexpected end of stream"
                r1.<init>(r2)
                r0.a()
                throw r1
            L12f:
                java.net.ProtocolException r1 = new java.net.ProtocolException     // Catch: java.lang.NumberFormatException -> L14b
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L14b
                r2.<init>(r6)     // Catch: java.lang.NumberFormatException -> L14b
                long r5 = r0.f68642e     // Catch: java.lang.NumberFormatException -> L14b
                r2.append(r5)     // Catch: java.lang.NumberFormatException -> L14b
                r2.append(r4)     // Catch: java.lang.NumberFormatException -> L14b
                r0 = 34
                r2.append(r0)     // Catch: java.lang.NumberFormatException -> L14b
                java.lang.String r0 = r2.toString()     // Catch: java.lang.NumberFormatException -> L14b
                r1.<init>(r0)     // Catch: java.lang.NumberFormatException -> L14b
                throw r1     // Catch: java.lang.NumberFormatException -> L14b
            L14b:
                r0 = move-exception
                java.net.ProtocolException r1 = new java.net.ProtocolException
                java.lang.String r0 = r0.getMessage()
                r1.<init>(r0)
                throw r1
            L156:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "closed"
                r0.<init>(r1)
                throw r0
            L15e:
                java.lang.String r0 = "byteCount < 0: "
                java.lang.String r0 = C3.J.b(r2, r0)
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d extends pk.b.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f68645d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ pk.b f68646e;

        public d(pk.b r3, long r4) {
                r2 = this;
                r2.f68646e = r3
                r2.<init>(r3)
                r2.f68645d = r4
                r0 = 0
                int r3 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r3 != 0) goto L10
                r2.a()
            L10:
                return
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
                r4 = this;
                boolean r0 = r4.f68636b
                if (r0 == 0) goto L5
                return
            L5:
                long r0 = r4.f68645d
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L1f
                java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
                boolean r0 = kk.b.h(r4)
                if (r0 != 0) goto L1f
                pk.b r0 = r4.f68646e
                nk.g r0 = r0.f68629b
                r0.k()
                r4.a()
            L1f:
                r0 = 1
                r4.f68636b = r0
                return
        }

        @Override // pk.b.a, wk.I
        public final long m0(wk.C6716f r8, long r9) {
                r7 = this;
                java.lang.String r0 = "sink"
                kotlin.jvm.internal.l.g(r8, r0)
                r0 = 0
                int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r2 < 0) goto L4b
                boolean r2 = r7.f68636b
                if (r2 != 0) goto L43
                long r2 = r7.f68645d
                int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                r5 = -1
                if (r4 != 0) goto L18
                return r5
            L18:
                long r9 = java.lang.Math.min(r2, r9)
                long r8 = super.m0(r8, r9)
                int r10 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
                if (r10 == 0) goto L31
                long r2 = r7.f68645d
                long r2 = r2 - r8
                r7.f68645d = r2
                int r10 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r10 != 0) goto L30
                r7.a()
            L30:
                return r8
            L31:
                pk.b r8 = r7.f68646e
                nk.g r8 = r8.f68629b
                r8.k()
                java.net.ProtocolException r8 = new java.net.ProtocolException
                java.lang.String r9 = "unexpected end of stream"
                r8.<init>(r9)
                r7.a()
                throw r8
            L43:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "closed"
                r7.<init>(r8)
                throw r7
            L4b:
                java.lang.String r7 = "byteCount < 0: "
                java.lang.String r7 = C3.J.b(r9, r7)
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                java.lang.String r7 = r7.toString()
                r8.<init>(r7)
                throw r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e implements wk.G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final wk.o f68647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f68648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ pk.b f68649c;

        public e(pk.b r2) {
                r1 = this;
                r1.<init>()
                r1.f68649c = r2
                wk.o r0 = new wk.o
                wk.B r2 = r2.f68631d
                wk.G r2 = r2.f82373a
                wk.J r2 = r2.q()
                r0.<init>(r2)
                r1.f68647a = r0
                return
        }

        @Override // wk.G
        public final void a0(wk.C6716f r8, long r9) {
                r7 = this;
                java.lang.String r0 = "source"
                kotlin.jvm.internal.l.g(r8, r0)
                boolean r0 = r7.f68648b
                if (r0 != 0) goto L19
                long r1 = r8.f82414b
                r3 = 0
                r5 = r9
                kk.b.c(r1, r3, r5)
                pk.b r7 = r7.f68649c
                wk.B r7 = r7.f68631d
                r7.a0(r8, r5)
                return
            L19:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "closed"
                r7.<init>(r8)
                throw r7
        }

        @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
                r1 = this;
                boolean r0 = r1.f68648b
                if (r0 == 0) goto L5
                return
            L5:
                r0 = 1
                r1.f68648b = r0
                pk.b r0 = r1.f68649c
                wk.o r1 = r1.f68647a
                pk.b.i(r0, r1)
                r1 = 3
                r0.f68632e = r1
                return
        }

        @Override // wk.G, java.io.Flushable
        public final void flush() {
                r1 = this;
                boolean r0 = r1.f68648b
                if (r0 == 0) goto L5
                return
            L5:
                pk.b r1 = r1.f68649c
                wk.B r1 = r1.f68631d
                r1.flush()
                return
        }

        @Override // wk.G
        public final wk.J q() {
                r0 = this;
                wk.o r0 = r0.f68647a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class f extends pk.b.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f68650d;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
                r1 = this;
                boolean r0 = r1.f68636b
                if (r0 == 0) goto L5
                return
            L5:
                boolean r0 = r1.f68650d
                if (r0 != 0) goto Lc
                r1.a()
            Lc:
                r0 = 1
                r1.f68636b = r0
                return
        }

        @Override // pk.b.a, wk.I
        public final long m0(wk.C6716f r4, long r5) {
                r3 = this;
                java.lang.String r0 = "sink"
                kotlin.jvm.internal.l.g(r4, r0)
                r0 = 0
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 < 0) goto L2e
                boolean r0 = r3.f68636b
                if (r0 != 0) goto L26
                boolean r0 = r3.f68650d
                r1 = -1
                if (r0 == 0) goto L16
                return r1
            L16:
                long r4 = super.m0(r4, r5)
                int r6 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r6 != 0) goto L25
                r4 = 1
                r3.f68650d = r4
                r3.a()
                return r1
            L25:
                return r4
            L26:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "closed"
                r3.<init>(r4)
                throw r3
            L2e:
                java.lang.String r3 = "byteCount < 0: "
                java.lang.String r3 = C3.J.b(r5, r3)
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r3 = r3.toString()
                r4.<init>(r3)
                throw r4
        }
    }

    public b(jk.y r2, nk.g r3, wk.C r4, wk.B r5) {
            r1 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f68628a = r2
            r1.f68629b = r3
            r1.f68630c = r4
            r1.f68631d = r5
            pk.a r2 = new pk.a
            r2.<init>(r4)
            r1.f68633f = r2
            return
    }

    public static final void i(pk.b r2, wk.o r3) {
            r2.getClass()
            wk.J r2 = r3.f82437e
            wk.J$a r0 = wk.J.f82393d
            java.lang.String r1 = "delegate"
            kotlin.jvm.internal.l.g(r0, r1)
            r3.f82437e = r0
            r2.a()
            r2.b()
            return
    }

    @Override // ok.d
    public final void a() {
            r0 = this;
            wk.B r0 = r0.f68631d
            r0.flush()
            return
    }

    @Override // ok.d
    public final nk.g b() {
            r0 = this;
            nk.g r0 = r0.f68629b
            return r0
    }

    @Override // ok.d
    public final wk.I c(jk.D r9) {
            r8 = this;
            boolean r0 = ok.e.a(r9)
            if (r0 != 0) goto Ld
            r0 = 0
            pk.b$d r8 = r8.j(r0)
            return r8
        Ld:
            java.lang.String r0 = "Transfer-Encoding"
            java.lang.String r0 = jk.D.b(r0, r9)
            java.lang.String r1 = "chunked"
            boolean r0 = r1.equalsIgnoreCase(r0)
            java.lang.String r1 = "state: "
            r2 = 5
            r3 = 4
            if (r0 == 0) goto L47
            jk.A r9 = r9.f61293a
            jk.u r9 = r9.f61278a
            int r0 = r8.f68632e
            if (r0 != r3) goto L2f
            r8.f68632e = r2
            pk.b$c r0 = new pk.b$c
            r0.<init>(r8, r9)
            return r0
        L2f:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r1)
            int r8 = r8.f68632e
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        L47:
            long r4 = kk.b.k(r9)
            r6 = -1
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 == 0) goto L56
            pk.b$d r8 = r8.j(r4)
            return r8
        L56:
            int r9 = r8.f68632e
            if (r9 != r3) goto L67
            r8.f68632e = r2
            nk.g r9 = r8.f68629b
            r9.k()
            pk.b$f r9 = new pk.b$f
            r9.<init>(r8)
            return r9
        L67:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r1)
            int r8 = r8.f68632e
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
    }

    @Override // ok.d
    public final void cancel() {
            r0 = this;
            nk.g r0 = r0.f68629b
            java.net.Socket r0 = r0.f66205c
            if (r0 == 0) goto L9
            kk.b.e(r0)
        L9:
            return
    }

    @Override // ok.d
    public final void d(jk.A r5) {
            r4 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r5, r0)
            nk.g r0 = r4.f68629b
            jk.G r0 = r0.f66204b
            java.net.Proxy r0 = r0.f61321b
            java.net.Proxy$Type r0 = r0.type()
            java.lang.String r1 = "connection.route().proxy.type()"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r5.f61279b
            r1.append(r2)
            r2 = 32
            r1.append(r2)
            jk.u r2 = r5.f61278a
            boolean r3 = r2.f61461j
            if (r3 != 0) goto L31
            java.net.Proxy$Type r3 = java.net.Proxy.Type.HTTP
            if (r0 != r3) goto L31
            r1.append(r2)
            goto L52
        L31:
            java.lang.String r0 = r2.b()
            java.lang.String r2 = r2.d()
            if (r2 == 0) goto L4f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            r0 = 63
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = r3.toString()
        L4f:
            r1.append(r0)
        L52:
            java.lang.String r0 = " HTTP/1.1"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.l.f(r0, r1)
            jk.t r5 = r5.f61280c
            r4.k(r5, r0)
            return
    }

    @Override // ok.d
    public final wk.G e(jk.A r6, long r7) {
            r5 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r6, r0)
            jk.t r6 = r6.f61280c
            java.lang.String r0 = "Transfer-Encoding"
            java.lang.String r6 = r6.d(r0)
            java.lang.String r0 = "chunked"
            boolean r6 = r0.equalsIgnoreCase(r6)
            java.lang.String r0 = "state: "
            r1 = 2
            r2 = 1
            if (r6 == 0) goto L3d
            int r6 = r5.f68632e
            if (r6 != r2) goto L25
            r5.f68632e = r1
            pk.b$b r6 = new pk.b$b
            r6.<init>(r5)
            return r6
        L25:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r0)
            int r5 = r5.f68632e
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L3d:
            r3 = -1
            int r6 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r6 == 0) goto L67
            int r6 = r5.f68632e
            if (r6 != r2) goto L4f
            r5.f68632e = r1
            pk.b$e r6 = new pk.b$e
            r6.<init>(r5)
            return r6
        L4f:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r0)
            int r5 = r5.f68632e
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L67:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Cannot stream a request body without chunked encoding or a known content length!"
            r5.<init>(r6)
            throw r5
    }

    @Override // ok.d
    public final jk.D.a f(boolean r11) {
            r10 = this;
            pk.a r0 = r10.f68633f
            int r1 = r10.f68632e
            r2 = 1
            r3 = 3
            if (r1 == r2) goto L28
            r2 = 2
            if (r1 == r2) goto L28
            if (r1 != r3) goto Le
            goto L28
        Le:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "state: "
            r11.<init>(r0)
            int r10 = r10.f68632e
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
        L28:
            wk.C r1 = r0.f68626a     // Catch: java.io.EOFException -> L85
            long r4 = r0.f68627b     // Catch: java.io.EOFException -> L85
            java.lang.String r1 = r1.o(r4)     // Catch: java.io.EOFException -> L85
            long r4 = r0.f68627b     // Catch: java.io.EOFException -> L85
            int r2 = r1.length()     // Catch: java.io.EOFException -> L85
            long r6 = (long) r2     // Catch: java.io.EOFException -> L85
            long r4 = r4 - r6
            r0.f68627b = r4     // Catch: java.io.EOFException -> L85
            ok.i r1 = ok.i.a.a(r1)     // Catch: java.io.EOFException -> L85
            int r2 = r1.f67448b
            jk.D$a r4 = new jk.D$a     // Catch: java.io.EOFException -> L85
            r4.<init>()     // Catch: java.io.EOFException -> L85
            jk.z r5 = r1.f67447a     // Catch: java.io.EOFException -> L85
            java.lang.String r6 = "protocol"
            kotlin.jvm.internal.l.g(r5, r6)     // Catch: java.io.EOFException -> L85
            r4.f61306b = r5     // Catch: java.io.EOFException -> L85
            r4.f61307c = r2     // Catch: java.io.EOFException -> L85
            java.lang.String r1 = r1.f67449c     // Catch: java.io.EOFException -> L85
            r4.f61308d = r1     // Catch: java.io.EOFException -> L85
            jk.t$a r1 = new jk.t$a     // Catch: java.io.EOFException -> L85
            r1.<init>()     // Catch: java.io.EOFException -> L85
        L59:
            wk.C r5 = r0.f68626a     // Catch: java.io.EOFException -> L85
            long r6 = r0.f68627b     // Catch: java.io.EOFException -> L85
            java.lang.String r5 = r5.o(r6)     // Catch: java.io.EOFException -> L85
            long r6 = r0.f68627b     // Catch: java.io.EOFException -> L85
            int r8 = r5.length()     // Catch: java.io.EOFException -> L85
            long r8 = (long) r8     // Catch: java.io.EOFException -> L85
            long r6 = r6 - r8
            r0.f68627b = r6     // Catch: java.io.EOFException -> L85
            int r6 = r5.length()     // Catch: java.io.EOFException -> L85
            if (r6 != 0) goto L96
            jk.t r0 = r1.e()     // Catch: java.io.EOFException -> L85
            r4.c(r0)     // Catch: java.io.EOFException -> L85
            r0 = 100
            if (r11 == 0) goto L80
            if (r2 != r0) goto L80
            r10 = 0
            return r10
        L80:
            if (r2 != r0) goto L87
            r10.f68632e = r3     // Catch: java.io.EOFException -> L85
            return r4
        L85:
            r11 = move-exception
            goto L9a
        L87:
            r11 = 102(0x66, float:1.43E-43)
            if (r11 > r2) goto L92
            r11 = 200(0xc8, float:2.8E-43)
            if (r2 >= r11) goto L92
            r10.f68632e = r3     // Catch: java.io.EOFException -> L85
            return r4
        L92:
            r11 = 4
            r10.f68632e = r11     // Catch: java.io.EOFException -> L85
            return r4
        L96:
            r1.b(r5)     // Catch: java.io.EOFException -> L85
            goto L59
        L9a:
            nk.g r10 = r10.f68629b
            jk.G r10 = r10.f66204b
            jk.a r10 = r10.f61320a
            jk.u r10 = r10.f61331i
            java.lang.String r10 = r10.h()
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "unexpected end of stream on "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10, r11)
            throw r0
    }

    @Override // ok.d
    public final void g() {
            r0 = this;
            wk.B r0 = r0.f68631d
            r0.flush()
            return
    }

    @Override // ok.d
    public final long h(jk.D r2) {
            r1 = this;
            boolean r1 = ok.e.a(r2)
            if (r1 != 0) goto L9
            r1 = 0
            return r1
        L9:
            java.lang.String r1 = "Transfer-Encoding"
            java.lang.String r1 = jk.D.b(r1, r2)
            java.lang.String r0 = "chunked"
            boolean r1 = r0.equalsIgnoreCase(r1)
            if (r1 == 0) goto L1a
            r1 = -1
            return r1
        L1a:
            long r1 = kk.b.k(r2)
            return r1
    }

    public final pk.b.d j(long r3) {
            r2 = this;
            int r0 = r2.f68632e
            r1 = 4
            if (r0 != r1) goto Le
            r0 = 5
            r2.f68632e = r0
            pk.b$d r0 = new pk.b$d
            r0.<init>(r2, r3)
            return r0
        Le:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "state: "
            r3.<init>(r4)
            int r2 = r2.f68632e
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public final void k(jk.t r5, java.lang.String r6) {
            r4 = this;
            java.lang.String r0 = "requestLine"
            kotlin.jvm.internal.l.g(r6, r0)
            int r0 = r4.f68632e
            if (r0 != 0) goto L3a
            wk.B r0 = r4.f68631d
            r0.P(r6)
            java.lang.String r6 = "\r\n"
            r0.P(r6)
            int r1 = r5.size()
            r2 = 0
        L18:
            if (r2 >= r1) goto L33
            java.lang.String r3 = r5.e(r2)
            r0.P(r3)
            java.lang.String r3 = ": "
            r0.P(r3)
            java.lang.String r3 = r5.q(r2)
            r0.P(r3)
            r0.P(r6)
            int r2 = r2 + 1
            goto L18
        L33:
            r0.P(r6)
            r5 = 1
            r4.f68632e = r5
            return
        L3a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "state: "
            r5.<init>(r6)
            int r4 = r4.f68632e
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }
}
