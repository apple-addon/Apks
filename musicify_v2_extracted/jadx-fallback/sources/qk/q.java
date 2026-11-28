package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements java.io.Closeable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.logging.Logger f74599d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk.C f74600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qk.q.b f74601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qk.d.a f74602c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static int a(int r2, int r3, int r4) throws java.io.IOException {
                r3 = r3 & 8
                if (r3 == 0) goto L6
                int r2 = r2 + (-1)
            L6:
                if (r4 > r2) goto La
                int r2 = r2 - r4
                return r2
            La:
                java.io.IOException r3 = new java.io.IOException
                java.lang.String r0 = "PROTOCOL_ERROR padding "
                java.lang.String r1 = " > remaining length "
                java.lang.String r2 = J3.r.d(r4, r2, r0, r1)
                r3.<init>(r2)
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements wk.I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final wk.C f74603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f74604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f74605c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f74606d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f74607e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f74608f;

        public b(wk.C r2) {
                r1 = this;
                java.lang.String r0 = "source"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f74603a = r2
                return
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws java.io.IOException {
                r0 = this;
                return
        }

        @Override // wk.I
        public final long m0(wk.C6716f r9, long r10) throws java.io.IOException {
                r8 = this;
                java.lang.String r0 = "sink"
                kotlin.jvm.internal.l.g(r9, r0)
            L5:
                int r0 = r8.f74607e
                r1 = -1
                wk.C r3 = r8.f74603a
                if (r0 != 0) goto L82
                int r0 = r8.f74608f
                long r4 = (long) r0
                r3.r(r4)
                r0 = 0
                r8.f74608f = r0
                int r0 = r8.f74605c
                r0 = r0 & 4
                if (r0 == 0) goto L1d
                goto L8f
            L1d:
                int r0 = r8.f74606d
                int r1 = kk.b.t(r3)
                r8.f74607e = r1
                r8.f74604b = r1
                byte r1 = r3.c()
                r1 = r1 & 255(0xff, float:3.57E-43)
                byte r2 = r3.c()
                r2 = r2 & 255(0xff, float:3.57E-43)
                r8.f74605c = r2
                java.util.logging.Logger r2 = qk.q.f74599d
                java.util.logging.Level r4 = java.util.logging.Level.FINE
                boolean r4 = r2.isLoggable(r4)
                if (r4 == 0) goto L52
                qk.e r4 = qk.e.f74523a
                int r5 = r8.f74606d
                int r6 = r8.f74604b
                int r7 = r8.f74605c
                r4.getClass()
                r4 = 1
                java.lang.String r4 = qk.e.a(r4, r5, r6, r1, r7)
                r2.fine(r4)
            L52:
                int r2 = r3.i()
                r3 = 2147483647(0x7fffffff, float:NaN)
                r2 = r2 & r3
                r8.f74606d = r2
                r3 = 9
                if (r1 != r3) goto L6b
                if (r2 != r0) goto L63
                goto L5
            L63:
                java.io.IOException r8 = new java.io.IOException
                java.lang.String r9 = "TYPE_CONTINUATION streamId changed"
                r8.<init>(r9)
                throw r8
            L6b:
                java.io.IOException r8 = new java.io.IOException
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>()
                r9.append(r1)
                java.lang.String r10 = " != TYPE_CONTINUATION"
                r9.append(r10)
                java.lang.String r9 = r9.toString()
                r8.<init>(r9)
                throw r8
            L82:
                long r4 = (long) r0
                long r10 = java.lang.Math.min(r10, r4)
                long r9 = r3.m0(r9, r10)
                int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
                if (r11 != 0) goto L90
            L8f:
                return r1
            L90:
                int r11 = r8.f74607e
                int r0 = (int) r9
                int r11 = r11 - r0
                r8.f74607e = r11
                return r9
        }

        @Override // wk.I
        public final wk.J q() {
                r0 = this;
                wk.C r0 = r0.f74603a
                wk.I r0 = r0.f82376a
                wk.J r0 = r0.q()
                return r0
        }
    }

    static {
            java.lang.Class<qk.e> r0 = qk.e.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            java.lang.String r1 = "getLogger(Http2::class.java.name)"
            kotlin.jvm.internal.l.f(r0, r1)
            qk.q.f74599d = r0
            return
    }

    public q(wk.C r2) {
            r1 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f74600a = r2
            qk.q$b r0 = new qk.q$b
            r0.<init>(r2)
            r1.f74601b = r0
            qk.d$a r2 = new qk.d$a
            r2.<init>(r0)
            r1.f74602c = r2
            return
    }

    public final boolean a(boolean r21, qk.f.c r22) throws java.io.IOException {
            r20 = this;
            r0 = r20
            r1 = r22
            r3 = 8
            r4 = 1
            wk.C r5 = r0.f74600a
            r6 = 9
            r5.p(r6)     // Catch: java.io.EOFException -> L3c5
            int r6 = kk.b.t(r5)
            r7 = 16384(0x4000, float:2.2959E-41)
            if (r6 > r7) goto L3b9
            byte r9 = r5.c()
            r9 = r9 & 255(0xff, float:3.57E-43)
            byte r10 = r5.c()
            r11 = r10 & 255(0xff, float:3.57E-43)
            int r12 = r5.i()
            r13 = 2147483647(0x7fffffff, float:NaN)
            r14 = r12 & r13
            java.util.logging.Level r15 = java.util.logging.Level.FINE
            r16 = r13
            java.util.logging.Logger r13 = qk.q.f74599d
            boolean r15 = r13.isLoggable(r15)
            if (r15 == 0) goto L43
            qk.e r15 = qk.e.f74523a
            r15.getClass()
            java.lang.String r15 = qk.e.a(r4, r14, r6, r9, r11)
            r13.fine(r15)
        L43:
            r13 = 4
            if (r21 == 0) goto L78
            if (r9 != r13) goto L49
            goto L78
        L49:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected a SETTINGS frame but was "
            r1.<init>(r2)
            qk.e r2 = qk.e.f74523a
            r2.getClass()
            java.lang.String[] r2 = qk.e.f74525c
            int r3 = r2.length
            if (r9 >= r3) goto L5f
            r2 = r2[r9]
            goto L6d
        L5f:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "0x%02x"
            java.lang.String r2 = kk.b.i(r3, r2)
        L6d:
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L78:
            r15 = 3
            r17 = 0
            r7 = 0
            r19 = 6
            r2 = 5
            switch(r9) {
                case 0: goto L384;
                case 1: goto L353;
                case 2: goto L335;
                case 3: goto L2b4;
                case 4: goto L1fa;
                case 5: goto L1d1;
                case 6: goto L16b;
                case 7: goto Ld9;
                case 8: goto L88;
                default: goto L83;
            }
        L83:
            long r0 = (long) r6
            r5.r(r0)
            return r4
        L88:
            if (r6 != r13) goto Lcd
            int r0 = r5.i()
            long r2 = (long) r0
            r5 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r2 = r2 & r5
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 == 0) goto Lc5
            if (r14 != 0) goto Lab
            qk.f r1 = r1.f74562b
            monitor-enter(r1)
            long r5 = r1.f74536W     // Catch: java.lang.Throwable -> La8
            long r5 = r5 + r2
            r1.f74536W = r5     // Catch: java.lang.Throwable -> La8
            r1.notifyAll()     // Catch: java.lang.Throwable -> La8
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> La8
            monitor-exit(r1)
            return r4
        La8:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        Lab:
            qk.f r1 = r1.f74562b
            qk.r r1 = r1.c(r14)
            if (r1 == 0) goto L312
            monitor-enter(r1)
            long r5 = r1.f74614f     // Catch: java.lang.Throwable -> Lc2
            long r5 = r5 + r2
            r1.f74614f = r5     // Catch: java.lang.Throwable -> Lc2
            if (r0 <= 0) goto Lbe
            r1.notifyAll()     // Catch: java.lang.Throwable -> Lc2
        Lbe:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc2
            monitor-exit(r1)
            return r4
        Lc2:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        Lc5:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "windowSizeIncrement was 0"
            r0.<init>(r1)
            throw r0
        Lcd:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "TYPE_WINDOW_UPDATE length !=4: "
            java.lang.String r1 = F9.c.a(r6, r1)
            r0.<init>(r1)
            throw r0
        Ld9:
            if (r6 < r3) goto L15f
            if (r14 != 0) goto L157
            int r0 = r5.i()
            int r2 = r5.i()
            int r6 = r6 - r3
            qk.b$a r3 = qk.b.Companion
            r3.getClass()
            qk.b[] r3 = qk.b.values()
            int r7 = r3.length
            r8 = 0
        Lf1:
            if (r8 >= r7) goto L100
            r9 = r3[r8]
            int r10 = r9.a()
            if (r10 != r2) goto Lfe
            r17 = r9
            goto L100
        Lfe:
            int r8 = r8 + r4
            goto Lf1
        L100:
            if (r17 == 0) goto L14b
            wk.i r2 = wk.C6719i.f82416d
            if (r6 <= 0) goto L10b
            long r2 = (long) r6
            wk.i r2 = r5.h(r2)
        L10b:
            java.lang.String r3 = "debugData"
            kotlin.jvm.internal.l.g(r2, r3)
            r2.n()
            qk.f r2 = r1.f74562b
            monitor-enter(r2)
            java.util.LinkedHashMap r3 = r2.f74542b     // Catch: java.lang.Throwable -> L148
            java.util.Collection r3 = r3.values()     // Catch: java.lang.Throwable -> L148
            r5 = 0
            qk.r[] r6 = new qk.r[r5]     // Catch: java.lang.Throwable -> L148
            java.lang.Object[] r3 = r3.toArray(r6)     // Catch: java.lang.Throwable -> L148
            r2.f74546f = r4     // Catch: java.lang.Throwable -> L148
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L148
            monitor-exit(r2)
            qk.r[] r3 = (qk.r[]) r3
            int r2 = r3.length
            r8 = 0
        L12c:
            if (r8 >= r2) goto L312
            r5 = r3[r8]
            int r6 = r5.f74609a
            if (r6 <= r0) goto L146
            boolean r6 = r5.g()
            if (r6 == 0) goto L146
            qk.b r6 = qk.b.REFUSED_STREAM
            r5.j(r6)
            qk.f r6 = r1.f74562b
            int r5 = r5.f74609a
            r6.h(r5)
        L146:
            int r8 = r8 + r4
            goto L12c
        L148:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L14b:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "TYPE_GOAWAY unexpected error code: "
            java.lang.String r1 = F9.c.a(r2, r1)
            r0.<init>(r1)
            throw r0
        L157:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "TYPE_GOAWAY streamId != 0"
            r0.<init>(r1)
            throw r0
        L15f:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "TYPE_GOAWAY length < 8: "
            java.lang.String r1 = F9.c.a(r6, r1)
            r0.<init>(r1)
            throw r0
        L16b:
            if (r6 != r3) goto L1c5
            if (r14 != 0) goto L1bd
            int r0 = r5.i()
            int r2 = r5.i()
            r3 = r10 & 1
            if (r3 == 0) goto L19f
            qk.f r1 = r1.f74562b
            monitor-enter(r1)
            r2 = 1
            if (r0 == r4) goto L196
            r5 = 2
            if (r0 == r5) goto L190
            if (r0 == r15) goto L18c
        L187:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L18a
            goto L19b
        L18a:
            r0 = move-exception
            goto L19d
        L18c:
            r1.notifyAll()     // Catch: java.lang.Throwable -> L18a
            goto L187
        L190:
            long r5 = r1.f74529H     // Catch: java.lang.Throwable -> L18a
            long r5 = r5 + r2
            r1.f74529H = r5     // Catch: java.lang.Throwable -> L18a
            goto L19b
        L196:
            long r5 = r1.f74551x     // Catch: java.lang.Throwable -> L18a
            long r5 = r5 + r2
            r1.f74551x = r5     // Catch: java.lang.Throwable -> L18a
        L19b:
            monitor-exit(r1)
            return r4
        L19d:
            monitor-exit(r1)
            throw r0
        L19f:
            qk.f r3 = r1.f74562b
            mk.c r3 = r3.f74548h
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            qk.f r6 = r1.f74562b
            java.lang.String r6 = r6.f74543c
            java.lang.String r9 = " ping"
            java.lang.String r5 = J3.B.a(r5, r6, r9)
            qk.f r1 = r1.f74562b
            qk.i r6 = new qk.i
            r6.<init>(r5, r1, r0, r2)
            r3.c(r6, r7)
            return r4
        L1bd:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "TYPE_PING streamId != 0"
            r0.<init>(r1)
            throw r0
        L1c5:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "TYPE_PING length != 8: "
            java.lang.String r1 = F9.c.a(r6, r1)
            r0.<init>(r1)
            throw r0
        L1d1:
            if (r14 == 0) goto L1f2
            r2 = r10 & 8
            if (r2 == 0) goto L1de
            byte r2 = r5.c()
            r8 = r2 & 255(0xff, float:3.57E-43)
            goto L1df
        L1de:
            r8 = 0
        L1df:
            int r2 = r5.i()
            r2 = r2 & r16
            int r6 = r6 - r13
            int r3 = qk.q.a.a(r6, r11, r8)
            java.util.List r0 = r0.b(r3, r8, r11, r14)
            r1.c(r2, r0)
            return r4
        L1f2:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0"
            r0.<init>(r1)
            throw r0
        L1fa:
            if (r14 != 0) goto L2ac
            r0 = r10 & 1
            if (r0 == 0) goto L20c
            if (r6 != 0) goto L204
            goto L312
        L204:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "FRAME_SIZE_ERROR ack frame should be empty!"
            r0.<init>(r1)
            throw r0
        L20c:
            int r0 = r6 % 6
            if (r0 != 0) goto L2a0
            qk.v r0 = new qk.v
            r0.<init>()
            r3 = 0
            ui.f r3 = p425ui.j.n(r3, r6)
            r6 = r19
            ui.d r3 = p425ui.j.m(r6, r3)
            int r6 = r3.f76976a
            int r9 = r3.f76977b
            int r3 = r3.f76978c
            if (r3 <= 0) goto L22a
            if (r6 <= r9) goto L22e
        L22a:
            if (r3 >= 0) goto L286
            if (r9 > r6) goto L286
        L22e:
            short r10 = r5.l()
            byte[] r11 = kk.b.f62957a
            r11 = 65535(0xffff, float:9.1834E-41)
            r10 = r10 & r11
            int r11 = r5.i()
            r12 = 2
            if (r10 == r12) goto L270
            if (r10 == r15) goto L26c
            if (r10 == r13) goto L25e
            if (r10 == r2) goto L248
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L27f
        L248:
            r14 = 16384(0x4000, float:2.2959E-41)
            if (r11 < r14) goto L252
            r12 = 16777215(0xffffff, float:2.3509886E-38)
            if (r11 > r12) goto L252
            goto L27f
        L252:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "
            java.lang.String r1 = F9.c.a(r11, r1)
            r0.<init>(r1)
            throw r0
        L25e:
            r14 = 16384(0x4000, float:2.2959E-41)
            if (r11 < 0) goto L264
            r10 = 7
            goto L27f
        L264:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1"
            r0.<init>(r1)
            throw r0
        L26c:
            r14 = 16384(0x4000, float:2.2959E-41)
            r10 = r13
            goto L27f
        L270:
            r14 = 16384(0x4000, float:2.2959E-41)
            if (r11 == 0) goto L27f
            if (r11 != r4) goto L277
            goto L27f
        L277:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1"
            r0.<init>(r1)
            throw r0
        L27f:
            r0.c(r10, r11)
            if (r6 == r9) goto L286
            int r6 = r6 + r3
            goto L22e
        L286:
            qk.f r2 = r1.f74562b
            mk.c r3 = r2.f74548h
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r2 = r2.f74543c
            java.lang.String r6 = " applyAndAckSettings"
            java.lang.String r2 = J3.B.a(r5, r2, r6)
            qk.j r5 = new qk.j
            r5.<init>(r2, r1, r0)
            r3.c(r5, r7)
            return r4
        L2a0:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "TYPE_SETTINGS length % 6 != 0: "
            java.lang.String r1 = F9.c.a(r6, r1)
            r0.<init>(r1)
            throw r0
        L2ac:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "TYPE_SETTINGS streamId != 0"
            r0.<init>(r1)
            throw r0
        L2b4:
            if (r6 != r13) goto L327
            if (r14 == 0) goto L31f
            int r0 = r5.i()
            qk.b$a r2 = qk.b.Companion
            r2.getClass()
            qk.b[] r2 = qk.b.values()
            int r3 = r2.length
            r5 = 0
        L2c7:
            if (r5 >= r3) goto L2d4
            r6 = r2[r5]
            int r9 = r6.a()
            if (r9 != r0) goto L2d2
            goto L2d6
        L2d2:
            int r5 = r5 + r4
            goto L2c7
        L2d4:
            r6 = r17
        L2d6:
            if (r6 == 0) goto L313
            qk.f r0 = r1.f74562b
            r0.getClass()
            if (r14 == 0) goto L309
            r1 = r12 & 1
            if (r1 != 0) goto L309
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r0.f74543c
            r1.append(r2)
            r2 = 91
            r1.append(r2)
            r1.append(r14)
            java.lang.String r2 = "] onReset"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            qk.n r2 = new qk.n
            r2.<init>(r1, r0, r14, r6)
            mk.c r0 = r0.f74549j
            r0.c(r2, r7)
            return r4
        L309:
            qk.r r0 = r0.h(r14)
            if (r0 == 0) goto L312
            r0.j(r6)
        L312:
            return r4
        L313:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "TYPE_RST_STREAM unexpected error code: "
            java.lang.String r0 = F9.c.a(r0, r2)
            r1.<init>(r0)
            throw r1
        L31f:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "TYPE_RST_STREAM streamId == 0"
            r0.<init>(r1)
            throw r0
        L327:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "TYPE_RST_STREAM length: "
            java.lang.String r2 = " != 4"
            java.lang.String r1 = J3.C1358q.d(r6, r1, r2)
            r0.<init>(r1)
            throw r0
        L335:
            if (r6 != r2) goto L345
            if (r14 == 0) goto L33d
            r0.c(r1, r14)
            return r4
        L33d:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "TYPE_PRIORITY streamId == 0"
            r0.<init>(r1)
            throw r0
        L345:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "TYPE_PRIORITY length: "
            java.lang.String r2 = " != 5"
            java.lang.String r1 = J3.C1358q.d(r6, r1, r2)
            r0.<init>(r1)
            throw r0
        L353:
            if (r14 == 0) goto L37c
            r2 = r10 & 1
            if (r2 == 0) goto L35b
            r2 = r4
            goto L35c
        L35b:
            r2 = 0
        L35c:
            r3 = r3 & r10
            if (r3 == 0) goto L366
            byte r3 = r5.c()
            r8 = r3 & 255(0xff, float:3.57E-43)
            goto L367
        L366:
            r8 = 0
        L367:
            r3 = r10 & 32
            if (r3 == 0) goto L370
            r0.c(r1, r14)
            int r6 = r6 + (-5)
        L370:
            int r3 = qk.q.a.a(r6, r11, r8)
            java.util.List r0 = r0.b(r3, r8, r11, r14)
            r1.b(r14, r0, r2)
            return r4
        L37c:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "PROTOCOL_ERROR: TYPE_HEADERS streamId == 0"
            r0.<init>(r1)
            throw r0
        L384:
            if (r14 == 0) goto L3b1
            r0 = r10 & 1
            if (r0 == 0) goto L38c
            r0 = r4
            goto L38d
        L38c:
            r0 = 0
        L38d:
            r2 = r10 & 32
            if (r2 != 0) goto L3a9
            r2 = r10 & 8
            if (r2 == 0) goto L39c
            byte r2 = r5.c()
            r8 = r2 & 255(0xff, float:3.57E-43)
            goto L39d
        L39c:
            r8 = 0
        L39d:
            int r2 = qk.q.a.a(r6, r11, r8)
            r1.a(r0, r14, r5, r2)
            long r0 = (long) r8
            r5.r(r0)
            return r4
        L3a9:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA"
            r0.<init>(r1)
            throw r0
        L3b1:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "PROTOCOL_ERROR: TYPE_DATA streamId == 0"
            r0.<init>(r1)
            throw r0
        L3b9:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "FRAME_SIZE_ERROR: "
            java.lang.String r1 = F9.c.a(r6, r1)
            r0.<init>(r1)
            throw r0
        L3c5:
            r18 = 0
            return r18
    }

    public final java.util.List<qk.c> b(int r6, int r7, int r8, int r9) throws java.io.IOException {
            r5 = this;
            r0 = 32
            r1 = 64
            r2 = 128(0x80, float:1.8E-43)
            qk.q$b r3 = r5.f74601b
            r3.f74607e = r6
            r3.f74604b = r6
            r3.f74608f = r7
            r3.f74605c = r8
            r3.f74606d = r9
        L12:
            qk.d$a r6 = r5.f74602c
            wk.C r7 = r6.f74510c
            boolean r8 = r7.a()
            java.util.ArrayList r9 = r6.f74509b
            if (r8 != 0) goto L125
            byte r7 = r7.c()
            byte[] r8 = kk.b.f62957a
            r8 = r7 & 255(0xff, float:3.57E-43)
            if (r8 == r2) goto L11d
            r3 = r7 & 128(0x80, float:1.8E-43)
            if (r3 != r2) goto L68
            r7 = 127(0x7f, float:1.78E-43)
            int r7 = r6.e(r8, r7)
            int r8 = r7 + (-1)
            if (r8 < 0) goto L43
            qk.c[] r3 = qk.d.f74506a
            int r4 = r3.length
            int r4 = r4 + (-1)
            if (r8 > r4) goto L43
            r6 = r3[r8]
            r9.add(r6)
            goto L12
        L43:
            qk.c[] r3 = qk.d.f74506a
            int r3 = r3.length
            int r8 = r8 - r3
            int r3 = r6.f74512e
            int r3 = r3 + 1
            int r3 = r3 + r8
            if (r3 < 0) goto L5c
            qk.c[] r6 = r6.f74511d
            int r8 = r6.length
            if (r3 >= r8) goto L5c
            r6 = r6[r3]
            kotlin.jvm.internal.l.d(r6)
            r9.add(r6)
            goto L12
        L5c:
            java.io.IOException r5 = new java.io.IOException
            java.lang.String r6 = "Header index too large "
            java.lang.String r6 = F9.c.a(r7, r6)
            r5.<init>(r6)
            throw r5
        L68:
            if (r8 != r1) goto L80
            qk.c[] r7 = qk.d.f74506a
            wk.i r7 = r6.d()
            qk.d.a(r7)
            wk.i r8 = r6.d()
            qk.c r9 = new qk.c
            r9.<init>(r7, r8)
            r6.c(r9)
            goto L12
        L80:
            r3 = r7 & 64
            if (r3 != r1) goto L9e
            r7 = 63
            int r7 = r6.e(r8, r7)
            int r7 = r7 + (-1)
            wk.i r7 = r6.b(r7)
            wk.i r8 = r6.d()
            qk.c r9 = new qk.c
            r9.<init>(r7, r8)
            r6.c(r9)
            goto L12
        L9e:
            r7 = r7 & r0
            if (r7 != r0) goto Le5
            r7 = 31
            int r7 = r6.e(r8, r7)
            r6.f74508a = r7
            if (r7 < 0) goto Lcf
            r8 = 4096(0x1000, float:5.74E-42)
            if (r7 > r8) goto Lcf
            int r8 = r6.f74514g
            if (r7 >= r8) goto L12
            if (r7 != 0) goto Lc9
            qk.c[] r7 = r6.f74511d
            r8 = 0
            p242la.C5335f0.y(r7, r8)
            qk.c[] r7 = r6.f74511d
            int r7 = r7.length
            int r7 = r7 + (-1)
            r6.f74512e = r7
            r7 = 0
            r6.f74513f = r7
            r6.f74514g = r7
            goto L12
        Lc9:
            int r8 = r8 - r7
            r6.a(r8)
            goto L12
        Lcf:
            java.io.IOException r5 = new java.io.IOException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Invalid dynamic table size update "
            r7.<init>(r8)
            int r6 = r6.f74508a
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r5.<init>(r6)
            throw r5
        Le5:
            r7 = 16
            if (r8 == r7) goto L106
            if (r8 != 0) goto Lec
            goto L106
        Lec:
            r7 = 15
            int r7 = r6.e(r8, r7)
            int r7 = r7 + (-1)
            wk.i r7 = r6.b(r7)
            wk.i r6 = r6.d()
            qk.c r8 = new qk.c
            r8.<init>(r7, r6)
            r9.add(r8)
            goto L12
        L106:
            qk.c[] r7 = qk.d.f74506a
            wk.i r7 = r6.d()
            qk.d.a(r7)
            wk.i r6 = r6.d()
            qk.c r8 = new qk.c
            r8.<init>(r7, r6)
            r9.add(r8)
            goto L12
        L11d:
            java.io.IOException r5 = new java.io.IOException
            java.lang.String r6 = "index == 0"
            r5.<init>(r6)
            throw r5
        L125:
            java.util.List r5 = p042bi.v.M0(r9)
            r9.clear()
            return r5
    }

    public final void c(qk.f.c r1, int r2) throws java.io.IOException {
            r0 = this;
            wk.C r0 = r0.f74600a
            r0.i()
            r0.c()
            byte[] r0 = kk.b.f62957a
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
            r0 = this;
            wk.C r0 = r0.f74600a
            r0.close()
            return
    }
}
