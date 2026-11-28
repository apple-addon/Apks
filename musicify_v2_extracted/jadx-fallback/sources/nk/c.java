package nk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nk.e f66157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.p f66158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final nk.d f66159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ok.d f66160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f66161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final nk.g f66162f;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends wk.m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f66163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f66164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f66165d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f66166e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ nk.c f66167f;

        public a(nk.c r2, wk.G r3, long r4) {
                r1 = this;
                java.lang.String r0 = "delegate"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.f66167f = r2
                r1.<init>(r3)
                r1.f66163b = r4
                return
        }

        public final <E extends java.io.IOException> E a(E r8) {
                r7 = this;
                boolean r0 = r7.f66164c
                if (r0 == 0) goto L5
                return r8
            L5:
                r0 = 1
                r7.f66164c = r0
                long r2 = r7.f66165d
                r5 = 1
                nk.c r1 = r7.f66167f
                r4 = 0
                r6 = r8
                java.io.IOException r7 = r1.a(r2, r4, r5, r6)
                return r7
        }

        @Override // wk.m, wk.G
        public final void a0(wk.C6716f r5, long r6) throws java.io.IOException {
                r4 = this;
                java.lang.String r0 = "source"
                kotlin.jvm.internal.l.g(r5, r0)
                boolean r0 = r4.f66166e
                if (r0 != 0) goto L40
                long r0 = r4.f66163b
                r2 = -1
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 == 0) goto L31
                long r2 = r4.f66165d
                long r2 = r2 + r6
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 > 0) goto L19
                goto L31
            L19:
                java.net.ProtocolException r5 = new java.net.ProtocolException
                java.lang.String r2 = "expected "
                java.lang.String r3 = " bytes but received "
                java.lang.StringBuilder r0 = H.C1151a.g(r0, r2, r3)
                long r1 = r4.f66165d
                long r1 = r1 + r6
                r0.append(r1)
                java.lang.String r4 = r0.toString()
                r5.<init>(r4)
                throw r5
            L31:
                super.a0(r5, r6)     // Catch: java.io.IOException -> L3a
                long r0 = r4.f66165d     // Catch: java.io.IOException -> L3a
                long r0 = r0 + r6
                r4.f66165d = r0     // Catch: java.io.IOException -> L3a
                return
            L3a:
                r5 = move-exception
                java.io.IOException r4 = r4.a(r5)
                throw r4
            L40:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "closed"
                r4.<init>(r5)
                throw r4
        }

        @Override // wk.m, wk.G, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws java.io.IOException {
                r4 = this;
                boolean r0 = r4.f66166e
                if (r0 == 0) goto L5
                return
            L5:
                r0 = 1
                r4.f66166e = r0
                long r0 = r4.f66163b
                r2 = -1
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 == 0) goto L1f
                long r2 = r4.f66165d
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 != 0) goto L17
                goto L1f
            L17:
                java.net.ProtocolException r4 = new java.net.ProtocolException
                java.lang.String r0 = "unexpected end of stream"
                r4.<init>(r0)
                throw r4
            L1f:
                super.close()     // Catch: java.io.IOException -> L27
                r0 = 0
                r4.a(r0)     // Catch: java.io.IOException -> L27
                return
            L27:
                r0 = move-exception
                java.io.IOException r4 = r4.a(r0)
                throw r4
        }

        @Override // wk.m, wk.G, java.io.Flushable
        public final void flush() throws java.io.IOException {
                r1 = this;
                super.flush()     // Catch: java.io.IOException -> L4
                return
            L4:
                r0 = move-exception
                java.io.IOException r1 = r1.a(r0)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends wk.n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f66168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f66169c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f66170d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f66171e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f66172f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ nk.c f66173g;

        public b(nk.c r2, wk.I r3, long r4) {
                r1 = this;
                java.lang.String r0 = "delegate"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.f66173g = r2
                r1.<init>(r3)
                r1.f66168b = r4
                r2 = 1
                r1.f66170d = r2
                r2 = 0
                int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r2 != 0) goto L19
                r2 = 0
                r1.a(r2)
            L19:
                return
        }

        public final <E extends java.io.IOException> E a(E r9) {
                r8 = this;
                boolean r0 = r8.f66171e
                if (r0 == 0) goto L5
                return r9
            L5:
                r0 = 1
                r8.f66171e = r0
                if (r9 != 0) goto L1a
                boolean r0 = r8.f66170d
                if (r0 == 0) goto L1a
                r0 = 0
                r8.f66170d = r0
                nk.c r0 = r8.f66173g
                jk.p r1 = r0.f66158b
                nk.e r0 = r0.f66157a
                r1.responseBodyStart(r0)
            L1a:
                long r3 = r8.f66169c
                r6 = 0
                nk.c r2 = r8.f66173g
                r5 = 1
                r7 = r9
                java.io.IOException r8 = r2.a(r3, r5, r6, r7)
                return r8
        }

        @Override // wk.n, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws java.io.IOException {
                r1 = this;
                boolean r0 = r1.f66172f
                if (r0 == 0) goto L5
                return
            L5:
                r0 = 1
                r1.f66172f = r0
                super.close()     // Catch: java.io.IOException -> L10
                r0 = 0
                r1.a(r0)     // Catch: java.io.IOException -> L10
                return
            L10:
                r0 = move-exception
                java.io.IOException r1 = r1.a(r0)
                throw r1
        }

        @Override // wk.n, wk.I
        public final long m0(wk.C6716f r9, long r10) throws java.io.IOException {
                r8 = this;
                java.lang.String r0 = "expected "
                java.lang.String r1 = "sink"
                kotlin.jvm.internal.l.g(r9, r1)
                boolean r1 = r8.f66172f
                if (r1 != 0) goto L66
                wk.I r1 = r8.f82436a     // Catch: java.io.IOException -> L22
                long r9 = r1.m0(r9, r10)     // Catch: java.io.IOException -> L22
                boolean r11 = r8.f66170d     // Catch: java.io.IOException -> L22
                if (r11 == 0) goto L24
                r11 = 0
                r8.f66170d = r11     // Catch: java.io.IOException -> L22
                nk.c r11 = r8.f66173g     // Catch: java.io.IOException -> L22
                jk.p r1 = r11.f66158b     // Catch: java.io.IOException -> L22
                nk.e r11 = r11.f66157a     // Catch: java.io.IOException -> L22
                r1.responseBodyStart(r11)     // Catch: java.io.IOException -> L22
                goto L24
            L22:
                r9 = move-exception
                goto L61
            L24:
                r1 = -1
                int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
                r3 = 0
                if (r11 != 0) goto L2f
                r8.a(r3)     // Catch: java.io.IOException -> L22
                return r1
            L2f:
                long r4 = r8.f66169c     // Catch: java.io.IOException -> L22
                long r4 = r4 + r9
                long r6 = r8.f66168b
                int r11 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r11 == 0) goto L57
                int r11 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r11 > 0) goto L3d
                goto L57
            L3d:
                java.net.ProtocolException r9 = new java.net.ProtocolException     // Catch: java.io.IOException -> L22
                java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L22
                r10.<init>(r0)     // Catch: java.io.IOException -> L22
                r10.append(r6)     // Catch: java.io.IOException -> L22
                java.lang.String r11 = " bytes but received "
                r10.append(r11)     // Catch: java.io.IOException -> L22
                r10.append(r4)     // Catch: java.io.IOException -> L22
                java.lang.String r10 = r10.toString()     // Catch: java.io.IOException -> L22
                r9.<init>(r10)     // Catch: java.io.IOException -> L22
                throw r9     // Catch: java.io.IOException -> L22
            L57:
                r8.f66169c = r4     // Catch: java.io.IOException -> L22
                int r11 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r11 != 0) goto L60
                r8.a(r3)     // Catch: java.io.IOException -> L22
            L60:
                return r9
            L61:
                java.io.IOException r8 = r8.a(r9)
                throw r8
            L66:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "closed"
                r8.<init>(r9)
                throw r8
        }
    }

    public c(nk.e r2, jk.p r3, nk.d r4, ok.d r5) {
            r1 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "eventListener"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "finder"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f66157a = r2
            r1.f66158b = r3
            r1.f66159c = r4
            r1.f66160d = r5
            nk.g r2 = r5.b()
            r1.f66162f = r2
            return
    }

    public final <E extends java.io.IOException> E a(long r3, boolean r5, boolean r6, E r7) {
            r2 = this;
            if (r7 == 0) goto L5
            r2.d(r7)
        L5:
            jk.p r0 = r2.f66158b
            nk.e r1 = r2.f66157a
            if (r6 == 0) goto L14
            if (r7 == 0) goto L11
            r0.requestFailed(r1, r7)
            goto L14
        L11:
            r0.requestBodyEnd(r1, r3)
        L14:
            if (r5 == 0) goto L1f
            if (r7 == 0) goto L1c
            r0.responseFailed(r1, r7)
            goto L1f
        L1c:
            r0.responseBodyEnd(r1, r3)
        L1f:
            java.io.IOException r2 = r1.g(r2, r6, r5, r7)
            return r2
    }

    public final ok.g b(jk.D r5) throws java.io.IOException {
            r4 = this;
            ok.d r0 = r4.f66160d
            java.lang.String r1 = "Content-Type"
            java.lang.String r1 = jk.D.b(r1, r5)     // Catch: java.io.IOException -> L1f
            long r2 = r0.h(r5)     // Catch: java.io.IOException -> L1f
            wk.I r5 = r0.c(r5)     // Catch: java.io.IOException -> L1f
            nk.c$b r0 = new nk.c$b     // Catch: java.io.IOException -> L1f
            r0.<init>(r4, r5, r2)     // Catch: java.io.IOException -> L1f
            ok.g r5 = new ok.g     // Catch: java.io.IOException -> L1f
            wk.C r0 = wk.v.b(r0)     // Catch: java.io.IOException -> L1f
            r5.<init>(r1, r2, r0)     // Catch: java.io.IOException -> L1f
            return r5
        L1f:
            r5 = move-exception
            jk.p r0 = r4.f66158b
            nk.e r1 = r4.f66157a
            r0.responseFailed(r1, r5)
            r4.d(r5)
            throw r5
    }

    public final jk.D.a c(boolean r3) throws java.io.IOException {
            r2 = this;
            ok.d r0 = r2.f66160d     // Catch: java.io.IOException -> Lb
            jk.D$a r3 = r0.f(r3)     // Catch: java.io.IOException -> Lb
            if (r3 == 0) goto La
            r3.f61316m = r2     // Catch: java.io.IOException -> Lb
        La:
            return r3
        Lb:
            r3 = move-exception
            jk.p r0 = r2.f66158b
            nk.e r1 = r2.f66157a
            r0.responseFailed(r1, r3)
            r2.d(r3)
            throw r3
    }

    public final void d(java.io.IOException r5) {
            r4 = this;
            r0 = 1
            r4.f66161e = r0
            nk.d r1 = r4.f66159c
            r1.c(r5)
            ok.d r1 = r4.f66160d
            nk.g r1 = r1.b()
            nk.e r4 = r4.f66157a
            monitor-enter(r1)
            java.lang.String r2 = "call"
            kotlin.jvm.internal.l.g(r4, r2)     // Catch: java.lang.Throwable -> L32
            boolean r2 = r5 instanceof qk.w     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L48
            r2 = r5
            qk.w r2 = (qk.w) r2     // Catch: java.lang.Throwable -> L32
            qk.b r2 = r2.f74648a     // Catch: java.lang.Throwable -> L32
            qk.b r3 = qk.b.REFUSED_STREAM     // Catch: java.lang.Throwable -> L32
            if (r2 != r3) goto L34
            int r4 = r1.f66215n     // Catch: java.lang.Throwable -> L32
            int r4 = r4 + r0
            r1.f66215n = r4     // Catch: java.lang.Throwable -> L32
            if (r4 <= r0) goto L67
            r1.f66212j = r0     // Catch: java.lang.Throwable -> L32
            int r4 = r1.l     // Catch: java.lang.Throwable -> L32
            int r4 = r4 + r0
            r1.l = r4     // Catch: java.lang.Throwable -> L32
            goto L67
        L32:
            r4 = move-exception
            goto L69
        L34:
            qk.w r5 = (qk.w) r5     // Catch: java.lang.Throwable -> L32
            qk.b r5 = r5.f74648a     // Catch: java.lang.Throwable -> L32
            qk.b r2 = qk.b.CANCEL     // Catch: java.lang.Throwable -> L32
            if (r5 != r2) goto L40
            boolean r4 = r4.f66184H     // Catch: java.lang.Throwable -> L32
            if (r4 != 0) goto L67
        L40:
            r1.f66212j = r0     // Catch: java.lang.Throwable -> L32
            int r4 = r1.l     // Catch: java.lang.Throwable -> L32
            int r4 = r4 + r0
            r1.l = r4     // Catch: java.lang.Throwable -> L32
            goto L67
        L48:
            qk.f r2 = r1.f66209g     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L4e
            r2 = r0
            goto L4f
        L4e:
            r2 = 0
        L4f:
            if (r2 == 0) goto L55
            boolean r2 = r5 instanceof qk.a     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L67
        L55:
            r1.f66212j = r0     // Catch: java.lang.Throwable -> L32
            int r2 = r1.f66214m     // Catch: java.lang.Throwable -> L32
            if (r2 != 0) goto L67
            jk.y r4 = r4.f66187a     // Catch: java.lang.Throwable -> L32
            jk.G r2 = r1.f66204b     // Catch: java.lang.Throwable -> L32
            nk.g.d(r4, r2, r5)     // Catch: java.lang.Throwable -> L32
            int r4 = r1.l     // Catch: java.lang.Throwable -> L32
            int r4 = r4 + r0
            r1.l = r4     // Catch: java.lang.Throwable -> L32
        L67:
            monitor-exit(r1)
            return
        L69:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L32
            throw r4
    }
}
