package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements java.io.Closeable {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final qk.v f74528b0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f74529H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public long f74530L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final qk.v f74531M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public qk.v f74532Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public long f74533T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f74534U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public long f74535V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public long f74536W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final java.net.Socket f74537X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final qk.s f74538Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final qk.f.c f74539Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qk.f.b f74540a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final java.util.LinkedHashSet f74541a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap f74542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f74543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f74546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final mk.d f74547g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mk.c f74548h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final mk.c f74549j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final mk.c f74550k;
    public final qk.u l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f74551x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f74552y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final mk.d f74553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.net.Socket f74554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f74555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public wk.C f74556d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public wk.B f74557e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public qk.f.b f74558f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final qk.u f74559g;

        public a(mk.d r2) {
                r1 = this;
                java.lang.String r0 = "taskRunner"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f74553a = r2
                qk.f$b$a r2 = qk.f.b.f74560a
                r1.f74558f = r2
                qk.u r2 = qk.u.f74645a
                r1.f74559g = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final qk.f.b.a f74560a = null;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends qk.f.b {
            @Override // qk.f.b
            public final void b(qk.r r2) throws java.io.IOException {
                    r1 = this;
                    qk.b r1 = qk.b.REFUSED_STREAM
                    r0 = 0
                    r2.c(r1, r0)
                    return
            }
        }

        static {
                qk.f$b$a r0 = new qk.f$b$a
                r0.<init>()
                qk.f.b.f74560a = r0
                return
        }

        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public void a(qk.f r1, qk.v r2) {
                r0 = this;
                java.lang.String r0 = "connection"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "settings"
                kotlin.jvm.internal.l.g(r2, r0)
                return
        }

        public abstract void b(qk.r r1) throws java.io.IOException;
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final qk.q f74561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ qk.f f74562b;

        public c(qk.f r1, qk.q r2) {
                r0 = this;
                r0.<init>()
                r0.f74562b = r1
                r0.f74561a = r2
                return
        }

        public final void a(boolean r16, int r17, wk.C r18, int r19) throws java.io.IOException {
                r15 = this;
                r3 = r17
                r1 = r18
                r5 = r19
                r2 = 1
                java.lang.String r4 = "source"
                kotlin.jvm.internal.l.g(r1, r4)
                qk.f r4 = r15.f74562b
                r4.getClass()
                if (r3 == 0) goto L19
                r6 = r3 & 1
                if (r6 != 0) goto L19
                r6 = r2
                goto L1a
            L19:
                r6 = 0
            L1a:
                r7 = 0
                if (r6 == 0) goto L57
                qk.f r2 = r15.f74562b
                r2.getClass()
                wk.f r4 = new wk.f
                r4.<init>()
                long r9 = (long) r5
                r1.p(r9)
                r1.m0(r4, r9)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r2.f74543c
                r0.append(r1)
                r1 = 91
                r0.append(r1)
                r0.append(r3)
                java.lang.String r1 = "] onData"
                r0.append(r1)
                java.lang.String r1 = r0.toString()
                qk.k r0 = new qk.k
                r6 = r16
                r0.<init>(r1, r2, r3, r4, r5, r6)
                mk.c r1 = r2.f74549j
                r1.c(r0, r7)
                return
            L57:
                qk.f r6 = r15.f74562b
                qk.r r6 = r6.c(r3)
                if (r6 != 0) goto L70
                qk.f r2 = r15.f74562b
                qk.b r4 = qk.b.PROTOCOL_ERROR
                r2.l(r3, r4)
                qk.f r0 = r15.f74562b
                long r2 = (long) r5
                r0.j(r2)
                r1.r(r2)
                return
            L70:
                byte[] r0 = kk.b.f62957a
                qk.r$b r0 = r6.f74617i
                long r9 = (long) r5
                r0.getClass()
                r11 = r9
            L79:
                int r3 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
                if (r3 <= 0) goto Le5
                qk.r r3 = r0.f74631f
                monitor-enter(r3)
                boolean r5 = r0.f74627b     // Catch: java.lang.Throwable -> Le2
                wk.f r13 = r0.f74629d     // Catch: java.lang.Throwable -> Le2
                long r13 = r13.f82414b     // Catch: java.lang.Throwable -> Le2
                long r13 = r13 + r11
                r15 = r5
                long r4 = r0.f74626a     // Catch: java.lang.Throwable -> Le2
                int r4 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
                if (r4 <= 0) goto L90
                r4 = r2
                goto L91
            L90:
                r4 = 0
            L91:
                kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Le2
                monitor-exit(r3)
                if (r4 == 0) goto La1
                r1.r(r11)
                qk.r r0 = r0.f74631f
                qk.b r1 = qk.b.FLOW_CONTROL_ERROR
                r0.e(r1)
                goto Lee
            La1:
                if (r15 == 0) goto La7
                r1.r(r11)
                goto Lee
            La7:
                wk.f r3 = r0.f74628c
                long r3 = r1.m0(r3, r11)
                r13 = -1
                int r5 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
                if (r5 == 0) goto Ldc
                long r11 = r11 - r3
                qk.r r3 = r0.f74631f
                monitor-enter(r3)
                boolean r4 = r0.f74630e     // Catch: java.lang.Throwable -> Lc1
                if (r4 == 0) goto Lc3
                wk.f r4 = r0.f74628c     // Catch: java.lang.Throwable -> Lc1
                r4.a()     // Catch: java.lang.Throwable -> Lc1
                goto Ld8
            Lc1:
                r0 = move-exception
                goto Lda
            Lc3:
                wk.f r4 = r0.f74629d     // Catch: java.lang.Throwable -> Lc1
                long r13 = r4.f82414b     // Catch: java.lang.Throwable -> Lc1
                int r5 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
                if (r5 != 0) goto Lcd
                r5 = r2
                goto Lce
            Lcd:
                r5 = 0
            Lce:
                wk.f r13 = r0.f74628c     // Catch: java.lang.Throwable -> Lc1
                r4.f0(r13)     // Catch: java.lang.Throwable -> Lc1
                if (r5 == 0) goto Ld8
                r3.notifyAll()     // Catch: java.lang.Throwable -> Lc1
            Ld8:
                monitor-exit(r3)
                goto L79
            Lda:
                monitor-exit(r3)
                throw r0
            Ldc:
                java.io.EOFException r0 = new java.io.EOFException
                r0.<init>()
                throw r0
            Le2:
                r0 = move-exception
                monitor-exit(r3)
                throw r0
            Le5:
                byte[] r1 = kk.b.f62957a
                qk.r r0 = r0.f74631f
                qk.f r0 = r0.f74610b
                r0.j(r9)
            Lee:
                if (r16 == 0) goto Lf5
                jk.t r0 = kk.b.f62958b
                r6.i(r0, r2)
            Lf5:
                return
        }

        public final void b(int r12, java.util.List r13, boolean r14) {
                r11 = this;
                r0 = 1
                qk.f r1 = r11.f74562b
                r1.getClass()
                if (r12 == 0) goto Ld
                r1 = r12 & 1
                if (r1 != 0) goto Ld
                goto Le
            Ld:
                r0 = 0
            Le:
                r1 = 0
                r3 = 91
                if (r0 == 0) goto L40
                qk.f r6 = r11.f74562b
                r6.getClass()
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                r11.<init>()
                java.lang.String r0 = r6.f74543c
                r11.append(r0)
                r11.append(r3)
                r11.append(r12)
                java.lang.String r0 = "] onHeaders"
                r11.append(r0)
                java.lang.String r5 = r11.toString()
                qk.l r4 = new qk.l
                r7 = r12
                r8 = r13
                r9 = r14
                r4.<init>(r5, r6, r7, r8, r9)
                mk.c r11 = r6.f74549j
                r11.c(r4, r1)
                return
            L40:
                r6 = r12
                r8 = r13
                r9 = r14
                qk.f r7 = r11.f74562b
                monitor-enter(r7)
                qk.r r11 = r7.c(r6)     // Catch: java.lang.Throwable -> La0
                if (r11 != 0) goto La3
                boolean r11 = r7.f74546f     // Catch: java.lang.Throwable -> La0
                if (r11 == 0) goto L52
                monitor-exit(r7)
                return
            L52:
                int r11 = r7.f74544d     // Catch: java.lang.Throwable -> La0
                if (r6 > r11) goto L58
                monitor-exit(r7)
                return
            L58:
                int r12 = r6 % 2
                int r11 = r7.f74545e     // Catch: java.lang.Throwable -> La0
                int r11 = r11 % 2
                if (r12 != r11) goto L62
                monitor-exit(r7)
                return
            L62:
                jk.t r10 = kk.b.v(r8)     // Catch: java.lang.Throwable -> La0
                qk.r r5 = new qk.r     // Catch: java.lang.Throwable -> La0
                r8 = 0
                r5.<init>(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> La0
                r7.f74544d = r6     // Catch: java.lang.Throwable -> La0
                java.lang.Integer r11 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> La0
                java.util.LinkedHashMap r12 = r7.f74542b     // Catch: java.lang.Throwable -> La0
                r12.put(r11, r5)     // Catch: java.lang.Throwable -> La0
                mk.d r11 = r7.f74547g     // Catch: java.lang.Throwable -> La0
                mk.c r11 = r11.e()     // Catch: java.lang.Throwable -> La0
                java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La0
                r12.<init>()     // Catch: java.lang.Throwable -> La0
                java.lang.String r13 = r7.f74543c     // Catch: java.lang.Throwable -> La0
                r12.append(r13)     // Catch: java.lang.Throwable -> La0
                r12.append(r3)     // Catch: java.lang.Throwable -> La0
                r12.append(r6)     // Catch: java.lang.Throwable -> La0
                java.lang.String r13 = "] onStream"
                r12.append(r13)     // Catch: java.lang.Throwable -> La0
                java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> La0
                qk.h r13 = new qk.h     // Catch: java.lang.Throwable -> La0
                r13.<init>(r12, r7, r5)     // Catch: java.lang.Throwable -> La0
                r11.c(r13, r1)     // Catch: java.lang.Throwable -> La0
                monitor-exit(r7)
                return
            La0:
                r0 = move-exception
                r11 = r0
                goto Lae
            La3:
                kotlin.Unit r12 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> La0
                monitor-exit(r7)
                jk.t r12 = kk.b.v(r8)
                r11.i(r12, r9)
                return
            Lae:
                monitor-exit(r7)
                throw r11
        }

        public final void c(int r4, java.util.List r5) {
                r3 = this;
                qk.f r3 = r3.f74562b
                r3.getClass()
                monitor-enter(r3)
                java.util.LinkedHashSet r0 = r3.f74541a0     // Catch: java.lang.Throwable -> L19
                java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L19
                boolean r0 = r0.contains(r1)     // Catch: java.lang.Throwable -> L19
                if (r0 == 0) goto L1b
                qk.b r5 = qk.b.PROTOCOL_ERROR     // Catch: java.lang.Throwable -> L19
                r3.l(r4, r5)     // Catch: java.lang.Throwable -> L19
                monitor-exit(r3)
                return
            L19:
                r4 = move-exception
                goto L4d
            L1b:
                java.util.LinkedHashSet r0 = r3.f74541a0     // Catch: java.lang.Throwable -> L19
                java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L19
                r0.add(r1)     // Catch: java.lang.Throwable -> L19
                monitor-exit(r3)
                mk.c r0 = r3.f74549j
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = r3.f74543c
                r1.append(r2)
                r2 = 91
                r1.append(r2)
                r1.append(r4)
                java.lang.String r2 = "] onRequest"
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                qk.m r2 = new qk.m
                r2.<init>(r1, r3, r4, r5)
                r3 = 0
                r0.c(r2, r3)
                return
            L4d:
                monitor-exit(r3)
                throw r4
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r5 = this;
                qk.f r0 = r5.f74562b
                qk.q r1 = r5.f74561a
                qk.b r2 = qk.b.INTERNAL_ERROR
                r3 = 1
                r4 = 0
                boolean r3 = r1.a(r3, r5)     // Catch: java.io.IOException -> L28 java.lang.Throwable -> L36
                if (r3 == 0) goto L2c
            Le:
                r3 = 0
                boolean r3 = r1.a(r3, r5)     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L28
                if (r3 != 0) goto Le
                qk.b r5 = qk.b.NO_ERROR     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L28
                qk.b r2 = qk.b.CANCEL     // Catch: java.lang.Throwable -> L20 java.io.IOException -> L22
                r0.a(r5, r2, r4)
            L1c:
                kk.b.d(r1)
                goto L3e
            L20:
                r3 = move-exception
                goto L41
            L22:
                r3 = move-exception
                r4 = r3
                goto L38
            L25:
                r3 = move-exception
            L26:
                r5 = r2
                goto L41
            L28:
                r5 = move-exception
                r4 = r5
                r5 = r2
                goto L38
            L2c:
                java.io.IOException r5 = new java.io.IOException     // Catch: java.io.IOException -> L28 java.lang.Throwable -> L36
                java.lang.String r3 = "Required SETTINGS preface not received"
                r5.<init>(r3)     // Catch: java.io.IOException -> L28 java.lang.Throwable -> L36
                throw r5     // Catch: java.io.IOException -> L28 java.lang.Throwable -> L36
            L34:
                r3 = r5
                goto L26
            L36:
                r5 = move-exception
                goto L34
            L38:
                qk.b r5 = qk.b.PROTOCOL_ERROR     // Catch: java.lang.Throwable -> L20
                r0.a(r5, r5, r4)
                goto L1c
            L3e:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L41:
                r0.a(r5, r2, r4)
                kk.b.d(r1)
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends mk.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ qk.f f74563e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f74564f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ qk.b f74565g;

        public d(java.lang.String r1, qk.f r2, int r3, qk.b r4) {
                r0 = this;
                r0.f74563e = r2
                r0.f74564f = r3
                r0.f74565g = r4
                r2 = 1
                r0.<init>(r1, r2)
                return
        }

        @Override // mk.a
        public final long a() {
                r3 = this;
                qk.f r0 = r3.f74563e
                int r1 = r3.f74564f     // Catch: java.io.IOException -> L14
                qk.b r3 = r3.f74565g     // Catch: java.io.IOException -> L14
                r0.getClass()     // Catch: java.io.IOException -> L14
                java.lang.String r2 = "statusCode"
                kotlin.jvm.internal.l.g(r3, r2)     // Catch: java.io.IOException -> L14
                qk.s r2 = r0.f74538Y     // Catch: java.io.IOException -> L14
                r2.k(r1, r3)     // Catch: java.io.IOException -> L14
                goto L18
            L14:
                r3 = move-exception
                r0.b(r3)
            L18:
                r0 = -1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends mk.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ qk.f f74566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f74567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ long f74568g;

        public e(java.lang.String r1, qk.f r2, int r3, long r4) {
                r0 = this;
                r0.f74566e = r2
                r0.f74567f = r3
                r0.f74568g = r4
                r2 = 1
                r0.<init>(r1, r2)
                return
        }

        @Override // mk.a
        public final long a() {
                r5 = this;
                qk.f r0 = r5.f74566e
                qk.s r1 = r0.f74538Y     // Catch: java.io.IOException -> Lc
                int r2 = r5.f74567f     // Catch: java.io.IOException -> Lc
                long r3 = r5.f74568g     // Catch: java.io.IOException -> Lc
                r1.l(r2, r3)     // Catch: java.io.IOException -> Lc
                goto L10
            Lc:
                r5 = move-exception
                r0.b(r5)
            L10:
                r0 = -1
                return r0
        }
    }

    static {
            qk.v r0 = new qk.v
            r0.<init>()
            r1 = 7
            r2 = 65535(0xffff, float:9.1834E-41)
            r0.c(r1, r2)
            r1 = 5
            r2 = 16384(0x4000, float:2.2959E-41)
            r0.c(r1, r2)
            qk.f.f74528b0 = r0
            return
    }

    public f(qk.f.a r5) {
            r4 = this;
            r4.<init>()
            qk.f$b r0 = r5.f74558f
            r4.f74540a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r4.f74542b = r0
            java.lang.String r0 = r5.f74555c
            r1 = 0
            if (r0 == 0) goto L85
            r4.f74543c = r0
            r0 = 3
            r4.f74545e = r0
            mk.d r0 = r5.f74553a
            r4.f74547g = r0
            mk.c r2 = r0.e()
            r4.f74548h = r2
            mk.c r2 = r0.e()
            r4.f74549j = r2
            mk.c r0 = r0.e()
            r4.f74550k = r0
            qk.u r0 = r5.f74559g
            r4.l = r0
            qk.v r0 = new qk.v
            r0.<init>()
            r2 = 7
            r3 = 16777216(0x1000000, float:2.3509887E-38)
            r0.c(r2, r3)
            r4.f74531M = r0
            qk.v r0 = qk.f.f74528b0
            r4.f74532Q = r0
            int r0 = r0.a()
            long r2 = (long) r0
            r4.f74536W = r2
            java.net.Socket r0 = r5.f74554b
            if (r0 == 0) goto L7f
            r4.f74537X = r0
            qk.s r0 = new qk.s
            wk.B r2 = r5.f74557e
            if (r2 == 0) goto L79
            r0.<init>(r2)
            r4.f74538Y = r0
            qk.f$c r0 = new qk.f$c
            qk.q r2 = new qk.q
            wk.C r5 = r5.f74556d
            if (r5 == 0) goto L73
            r2.<init>(r5)
            r0.<init>(r4, r2)
            r4.f74539Z = r0
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            r5.<init>()
            r4.f74541a0 = r5
            return
        L73:
            java.lang.String r4 = "source"
            kotlin.jvm.internal.l.m(r4)
            throw r1
        L79:
            java.lang.String r4 = "sink"
            kotlin.jvm.internal.l.m(r4)
            throw r1
        L7f:
            java.lang.String r4 = "socket"
            kotlin.jvm.internal.l.m(r4)
            throw r1
        L85:
            java.lang.String r4 = "connectionName"
            kotlin.jvm.internal.l.m(r4)
            throw r1
    }

    public final void a(qk.b r4, qk.b r5, java.io.IOException r6) {
            r3 = this;
            java.lang.String r0 = "connectionCode"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "streamCode"
            kotlin.jvm.internal.l.g(r5, r0)
            byte[] r0 = kk.b.f62957a
            r3.i(r4)     // Catch: java.io.IOException -> Lf
        Lf:
            monitor-enter(r3)
            java.util.LinkedHashMap r4 = r3.f74542b     // Catch: java.lang.Throwable -> L2b
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L2b
            r0 = 0
            if (r4 != 0) goto L2d
            java.util.LinkedHashMap r4 = r3.f74542b     // Catch: java.lang.Throwable -> L2b
            java.util.Collection r4 = r4.values()     // Catch: java.lang.Throwable -> L2b
            qk.r[] r1 = new qk.r[r0]     // Catch: java.lang.Throwable -> L2b
            java.lang.Object[] r4 = r4.toArray(r1)     // Catch: java.lang.Throwable -> L2b
            java.util.LinkedHashMap r1 = r3.f74542b     // Catch: java.lang.Throwable -> L2b
            r1.clear()     // Catch: java.lang.Throwable -> L2b
            goto L2e
        L2b:
            r4 = move-exception
            goto L5a
        L2d:
            r4 = 0
        L2e:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r3)
            qk.r[] r4 = (qk.r[]) r4
            if (r4 == 0) goto L40
            int r1 = r4.length
        L36:
            if (r0 >= r1) goto L40
            r2 = r4[r0]
            r2.c(r5, r6)     // Catch: java.io.IOException -> L3d
        L3d:
            int r0 = r0 + 1
            goto L36
        L40:
            qk.s r4 = r3.f74538Y     // Catch: java.io.IOException -> L45
            r4.close()     // Catch: java.io.IOException -> L45
        L45:
            java.net.Socket r4 = r3.f74537X     // Catch: java.io.IOException -> L4a
            r4.close()     // Catch: java.io.IOException -> L4a
        L4a:
            mk.c r4 = r3.f74548h
            r4.f()
            mk.c r4 = r3.f74549j
            r4.f()
            mk.c r3 = r3.f74550k
            r3.f()
            return
        L5a:
            monitor-exit(r3)
            throw r4
    }

    public final void b(java.io.IOException r2) {
            r1 = this;
            qk.b r0 = qk.b.PROTOCOL_ERROR
            r1.a(r0, r0, r2)
            return
    }

    public final synchronized qk.r c(int r2) {
            r1 = this;
            monitor-enter(r1)
            java.util.LinkedHashMap r0 = r1.f74542b     // Catch: java.lang.Throwable -> Lf
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> Lf
            qk.r r2 = (qk.r) r2     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r1)
            return r2
        Lf:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r3 = this;
            qk.b r0 = qk.b.NO_ERROR
            qk.b r1 = qk.b.CANCEL
            r2 = 0
            r3.a(r0, r1, r2)
            return
    }

    public final void flush() throws java.io.IOException {
            r0 = this;
            qk.s r0 = r0.f74538Y
            r0.flush()
            return
    }

    public final synchronized qk.r h(int r2) {
            r1 = this;
            monitor-enter(r1)
            java.util.LinkedHashMap r0 = r1.f74542b     // Catch: java.lang.Throwable -> L12
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L12
            java.lang.Object r2 = r0.remove(r2)     // Catch: java.lang.Throwable -> L12
            qk.r r2 = (qk.r) r2     // Catch: java.lang.Throwable -> L12
            r1.notifyAll()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)
            return r2
        L12:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r2
    }

    public final void i(qk.b r4) throws java.io.IOException {
            r3 = this;
            java.lang.String r0 = "statusCode"
            kotlin.jvm.internal.l.g(r4, r0)
            qk.s r0 = r3.f74538Y
            monitor-enter(r0)
            kotlin.jvm.internal.D r1 = new kotlin.jvm.internal.D     // Catch: java.lang.Throwable -> L15
            r1.<init>()     // Catch: java.lang.Throwable -> L15
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L15
            boolean r2 = r3.f74546f     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L17
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L15
            monitor-exit(r0)
            return
        L15:
            r3 = move-exception
            goto L2d
        L17:
            r2 = 1
            r3.f74546f = r2     // Catch: java.lang.Throwable -> L2a
            int r2 = r3.f74544d     // Catch: java.lang.Throwable -> L2a
            r1.f62967a = r2     // Catch: java.lang.Throwable -> L2a
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L15
            qk.s r3 = r3.f74538Y     // Catch: java.lang.Throwable -> L15
            byte[] r1 = kk.b.f62957a     // Catch: java.lang.Throwable -> L15
            r3.h(r2, r4, r1)     // Catch: java.lang.Throwable -> L15
            monitor-exit(r0)
            return
        L2a:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L15
            throw r4     // Catch: java.lang.Throwable -> L15
        L2d:
            monitor-exit(r0)
            throw r3
    }

    public final synchronized void j(long r3) {
            r2 = this;
            monitor-enter(r2)
            long r0 = r2.f74533T     // Catch: java.lang.Throwable -> L20
            long r0 = r0 + r3
            r2.f74533T = r0     // Catch: java.lang.Throwable -> L20
            long r3 = r2.f74534U     // Catch: java.lang.Throwable -> L20
            long r0 = r0 - r3
            qk.v r3 = r2.f74531M     // Catch: java.lang.Throwable -> L20
            int r3 = r3.a()     // Catch: java.lang.Throwable -> L20
            int r3 = r3 / 2
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L20
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 < 0) goto L22
            r3 = 0
            r2.m(r3, r0)     // Catch: java.lang.Throwable -> L20
            long r3 = r2.f74534U     // Catch: java.lang.Throwable -> L20
            long r3 = r3 + r0
            r2.f74534U = r3     // Catch: java.lang.Throwable -> L20
            goto L22
        L20:
            r3 = move-exception
            goto L24
        L22:
            monitor-exit(r2)
            return
        L24:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r3
    }

    public final void k(int r9, boolean r10, wk.C6716f r11, long r12) throws java.io.IOException {
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            qk.s r8 = r8.f74538Y
            r8.b(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L6a
            monitor-enter(r8)
        L12:
            long r4 = r8.f74535V     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            long r6 = r8.f74536W     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L34
            java.util.LinkedHashMap r2 = r8.f74542b     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            if (r2 == 0) goto L2c
            r8.wait()     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            goto L12
        L2a:
            r9 = move-exception
            goto L68
        L2c:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            throw r9     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
        L34:
            long r6 = r6 - r4
            long r4 = java.lang.Math.min(r12, r6)     // Catch: java.lang.Throwable -> L2a
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L2a
            qk.s r4 = r8.f74538Y     // Catch: java.lang.Throwable -> L2a
            int r4 = r4.f74636c     // Catch: java.lang.Throwable -> L2a
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L2a
            long r4 = r8.f74535V     // Catch: java.lang.Throwable -> L2a
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L2a
            long r4 = r4 + r6
            r8.f74535V = r4     // Catch: java.lang.Throwable -> L2a
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            long r12 = r12 - r6
            qk.s r4 = r8.f74538Y
            if (r10 == 0) goto L56
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L56
            r5 = 1
            goto L57
        L56:
            r5 = r3
        L57:
            r4.b(r5, r9, r11, r2)
            goto Ld
        L5b:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2a
            r9.interrupt()     // Catch: java.lang.Throwable -> L2a
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2a
            r9.<init>()     // Catch: java.lang.Throwable -> L2a
            throw r9     // Catch: java.lang.Throwable -> L2a
        L68:
            monitor-exit(r8)
            throw r9
        L6a:
            return
    }

    public final void l(int r3, qk.b r4) {
            r2 = this;
            java.lang.String r0 = "errorCode"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f74543c
            r0.append(r1)
            r1 = 91
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = "] writeSynReset"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            qk.f$d r1 = new qk.f$d
            r1.<init>(r0, r2, r3, r4)
            mk.c r2 = r2.f74548h
            r3 = 0
            r2.c(r1, r3)
            return
    }

    public final void m(int r9, long r10) {
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r8.f74543c
            r0.append(r1)
            r1 = 91
            r0.append(r1)
            r0.append(r9)
            java.lang.String r1 = "] windowUpdate"
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            qk.f$e r2 = new qk.f$e
            r4 = r8
            r5 = r9
            r6 = r10
            r2.<init>(r3, r4, r5, r6)
            mk.c r8 = r4.f74548h
            r9 = 0
            r8.c(r2, r9)
            return
    }
}
