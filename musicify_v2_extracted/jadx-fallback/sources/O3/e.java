package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements O3.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.media.MediaCodec f14435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O3.g f14436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O3.p f14437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O3.n f14438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14440f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements O3.o.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O3.c f14441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final O3.d f14442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14443c;

        public a(O3.c r1, O3.d r2) {
                r0 = this;
                r0.<init>()
                r0.f14441a = r1
                r0.f14442b = r2
                r1 = 1
                r0.f14443c = r1
                return
        }

        @Override // O3.o.b
        public final /* bridge */ /* synthetic */ O3.o a(O3.o.a r1) throws java.io.IOException {
                r0 = this;
                O3.e r0 = r0.b(r1)
                return r0
        }

        public final O3.e b(O3.o.a r7) throws java.io.IOException {
                r6 = this;
                java.lang.String r0 = "createCodec:"
                O3.r r1 = r7.f14480a
                java.lang.String r1 = r1.f14487a
                r2 = 0
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6b
                r3.<init>(r0)     // Catch: java.lang.Exception -> L6b
                r3.append(r1)     // Catch: java.lang.Exception -> L6b
                java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> L6b
                android.os.Trace.beginSection(r0)     // Catch: java.lang.Exception -> L6b
                android.media.MediaCodec r0 = android.media.MediaCodec.createByCodecName(r1)     // Catch: java.lang.Exception -> L6b
                boolean r1 = r6.f14443c     // Catch: java.lang.Exception -> L2b
                if (r1 == 0) goto L2d
                int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L2b
                r3 = 36
                if (r1 < r3) goto L2d
                O3.B r1 = new O3.B     // Catch: java.lang.Exception -> L2b
                r1.<init>(r0)     // Catch: java.lang.Exception -> L2b
                r3 = 4
                goto L3b
            L2b:
                r6 = move-exception
                goto L6d
            L2d:
                O3.f r1 = new O3.f     // Catch: java.lang.Exception -> L2b
                O3.d r3 = r6.f14442b     // Catch: java.lang.Exception -> L2b
                java.lang.Object r3 = r3.get()     // Catch: java.lang.Exception -> L2b
                android.os.HandlerThread r3 = (android.os.HandlerThread) r3     // Catch: java.lang.Exception -> L2b
                r1.<init>(r0, r3)     // Catch: java.lang.Exception -> L2b
                r3 = 0
            L3b:
                O3.e r4 = new O3.e     // Catch: java.lang.Exception -> L2b
                O3.c r6 = r6.f14441a     // Catch: java.lang.Exception -> L2b
                java.lang.Object r6 = r6.get()     // Catch: java.lang.Exception -> L2b
                android.os.HandlerThread r6 = (android.os.HandlerThread) r6     // Catch: java.lang.Exception -> L2b
                O3.n r5 = r7.f14485f     // Catch: java.lang.Exception -> L2b
                r4.<init>(r0, r6, r1, r5)     // Catch: java.lang.Exception -> L2b
                android.os.Trace.endSection()     // Catch: java.lang.Exception -> L60
                android.view.Surface r6 = r7.f14483d     // Catch: java.lang.Exception -> L60
                if (r6 != 0) goto L63
                O3.r r1 = r7.f14480a     // Catch: java.lang.Exception -> L60
                boolean r1 = r1.f14494h     // Catch: java.lang.Exception -> L60
                if (r1 == 0) goto L63
                int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L60
                r2 = 35
                if (r1 < r2) goto L63
                r3 = r3 | 8
                goto L63
            L60:
                r6 = move-exception
                r2 = r4
                goto L6d
            L63:
                android.media.MediaFormat r1 = r7.f14481b     // Catch: java.lang.Exception -> L60
                android.media.MediaCrypto r7 = r7.f14484e     // Catch: java.lang.Exception -> L60
                O3.e.r(r4, r1, r6, r7, r3)     // Catch: java.lang.Exception -> L60
                return r4
            L6b:
                r6 = move-exception
                r0 = r2
            L6d:
                if (r2 != 0) goto L75
                if (r0 == 0) goto L78
                r0.release()
                goto L78
            L75:
                r2.release()
            L78:
                throw r6
        }
    }

    public e(android.media.MediaCodec r1, android.os.HandlerThread r2, O3.p r3, O3.n r4) {
            r0 = this;
            r0.<init>()
            r0.f14435a = r1
            O3.g r1 = new O3.g
            r1.<init>(r2)
            r0.f14436b = r1
            r0.f14437c = r3
            r0.f14438d = r4
            r1 = 0
            r0.f14440f = r1
            return
    }

    public static void r(O3.e r4, android.media.MediaFormat r5, android.view.Surface r6, android.media.MediaCrypto r7, int r8) {
            java.util.Objects.toString(r5)
            java.util.Objects.toString(r6)
            java.util.Objects.toString(r7)
            O3.g r0 = r4.f14436b
            android.os.Handler r1 = r0.f14460c
            r2 = 1
            if (r1 != 0) goto L12
            r1 = r2
            goto L13
        L12:
            r1 = 0
        L13:
            F3.m.y(r1)
            android.os.HandlerThread r1 = r0.f14459b
            r1.start()
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r1 = r1.getLooper()
            r3.<init>(r1)
            android.media.MediaCodec r1 = r4.f14435a
            r1.setCallback(r0, r3)
            r0.f14460c = r3
            r1.getName()
            java.lang.String r0 = "configureCodec"
            android.os.Trace.beginSection(r0)
            r1.configure(r5, r6, r7, r8)
            android.os.Trace.endSection()
            O3.p r5 = r4.f14437c
            r5.start()
            java.lang.String r5 = "startCodec"
            android.os.Trace.beginSection(r5)
            r1.start()
            android.os.Trace.endSection()
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 35
            if (r5 < r6) goto L67
            O3.n r5 = r4.f14438d
            if (r5 == 0) goto L67
            android.media.LoudnessCodecController r6 = r5.f14477c
            if (r6 == 0) goto L5e
            boolean r6 = O3.j.b(r6, r1)
            if (r6 != 0) goto L5e
            goto L67
        L5e:
            java.util.HashSet<android.media.MediaCodec> r5 = r5.f14475a
            boolean r5 = r5.add(r1)
            F3.m.y(r5)
        L67:
            r4.f14440f = r2
            return
    }

    public static java.lang.String s(int r1, java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r2 = 1
            if (r1 != r2) goto Le
            java.lang.String r1 = "Audio"
            r0.append(r1)
            goto L24
        Le:
            r2 = 2
            if (r1 != r2) goto L17
            java.lang.String r1 = "Video"
            r0.append(r1)
            goto L24
        L17:
            java.lang.String r2 = "Unknown("
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
        L24:
            java.lang.String r1 = r0.toString()
            return r1
    }

    @Override // O3.o
    public final void a(int r1, H3.c r2, long r3, int r5) {
            r0 = this;
            O3.p r0 = r0.f14437c
            r0.a(r1, r2, r3, r5)
            return
    }

    @Override // O3.o
    public final void b(android.os.Bundle r1) {
            r0 = this;
            O3.p r0 = r0.f14437c
            r0.b(r1)
            return
    }

    @Override // O3.o
    public final void c(int r1, int r2, long r3, int r5) {
            r0 = this;
            O3.p r0 = r0.f14437c
            r0.c(r1, r2, r3, r5)
            return
    }

    @Override // O3.o
    public final void d(O3.t r2) {
            r1 = this;
            J4.A2 r0 = new J4.A2
            r0.<init>(r1, r2)
            O3.g r1 = r1.f14436b
            java.lang.Object r2 = r1.f14458a
            monitor-enter(r2)
            r1.b()     // Catch: java.lang.Throwable -> L12
            r0.run()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return
        L12:
            r1 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r1
    }

    @Override // O3.o
    public final boolean e(O3.u.b r2) {
            r1 = this;
            O3.g r1 = r1.f14436b
            java.lang.Object r0 = r1.f14458a
            monitor-enter(r0)
            r1.f14471o = r2     // Catch: java.lang.Throwable -> La
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La
            r1 = 1
            return r1
        La:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La
            throw r1
    }

    @Override // O3.o
    public final android.media.MediaFormat f() {
            r1 = this;
            O3.g r1 = r1.f14436b
            java.lang.Object r0 = r1.f14458a
            monitor-enter(r0)
            android.media.MediaFormat r1 = r1.f14465h     // Catch: java.lang.Throwable -> Lb
            if (r1 == 0) goto Ld
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return r1
        Lb:
            r1 = move-exception
            goto L13
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb
            r1.<init>()     // Catch: java.lang.Throwable -> Lb
            throw r1     // Catch: java.lang.Throwable -> Lb
        L13:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r1
    }

    @Override // O3.o
    public final void flush() {
            r6 = this;
            O3.p r0 = r6.f14437c
            r0.flush()
            android.media.MediaCodec r0 = r6.f14435a     // Catch: android.media.MediaCodec.CodecException -> L2d
            r0.flush()     // Catch: android.media.MediaCodec.CodecException -> L2d
            O3.g r0 = r6.f14436b
            java.lang.Object r1 = r0.f14458a
            monitor-enter(r1)
            long r2 = r0.l     // Catch: java.lang.Throwable -> L2a
            r4 = 1
            long r2 = r2 + r4
            r0.l = r2     // Catch: java.lang.Throwable -> L2a
            android.os.Handler r2 = r0.f14460c     // Catch: java.lang.Throwable -> L2a
            int r3 = C3.d0.f1720a     // Catch: java.lang.Throwable -> L2a
            J4.B2 r3 = new J4.B2     // Catch: java.lang.Throwable -> L2a
            r4 = 1
            r3.<init>(r0, r4)     // Catch: java.lang.Throwable -> L2a
            r2.post(r3)     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2a
            android.media.MediaCodec r6 = r6.f14435a
            r6.start()
            return
        L2a:
            r6 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2a
            throw r6
        L2d:
            r0 = move-exception
            android.media.MediaCodec r6 = r6.f14435a
            r6.getName()
            java.lang.String r6 = android.os.Build.MODEL
            throw r0
    }

    @Override // O3.o
    public final void g() {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14435a
            O3.C1789a.a(r0)
            return
    }

    @Override // O3.o
    public final java.nio.ByteBuffer h(int r1) {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14435a
            java.nio.ByteBuffer r0 = r0.getInputBuffer(r1)
            return r0
    }

    @Override // O3.o
    public final void i(android.view.Surface r1) {
            r0 = this;
            java.util.Objects.toString(r1)
            android.media.MediaCodec r0 = r0.f14435a
            r0.setOutputSurface(r1)
            return
    }

    @Override // O3.o
    public final void j(int r2) {
            r1 = this;
            r0 = 0
            android.media.MediaCodec r1 = r1.f14435a
            r1.releaseOutputBuffer(r2, r0)
            return
    }

    @Override // O3.o
    public final void k(int r1, long r2) {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14435a
            r0.releaseOutputBuffer(r1, r2)
            return
    }

    @Override // O3.o
    public final int l() {
            r6 = this;
            O3.p r0 = r6.f14437c
            r0.d()
            O3.g r6 = r6.f14436b
            java.lang.Object r0 = r6.f14458a
            monitor-enter(r0)
            r6.b()     // Catch: java.lang.Throwable -> L24
            long r1 = r6.l     // Catch: java.lang.Throwable -> L24
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 0
            r3 = 1
            if (r1 > 0) goto L1e
            boolean r1 = r6.f14469m     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L1c
            goto L1e
        L1c:
            r1 = r2
            goto L1f
        L1e:
            r1 = r3
        L1f:
            r4 = -1
            if (r1 == 0) goto L26
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            return r4
        L24:
            r6 = move-exception
            goto L46
        L26:
            C3.i r6 = r6.f14461d     // Catch: java.lang.Throwable -> L24
            int r1 = r6.f1758b     // Catch: java.lang.Throwable -> L24
            int r5 = r6.f1759c     // Catch: java.lang.Throwable -> L24
            if (r1 != r5) goto L2f
            r2 = r3
        L2f:
            if (r2 == 0) goto L32
            goto L3e
        L32:
            if (r1 == r5) goto L40
            int[] r2 = r6.f1757a     // Catch: java.lang.Throwable -> L24
            r4 = r2[r1]     // Catch: java.lang.Throwable -> L24
            int r1 = r1 + r3
            int r2 = r6.f1760d     // Catch: java.lang.Throwable -> L24
            r1 = r1 & r2
            r6.f1758b = r1     // Catch: java.lang.Throwable -> L24
        L3e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            return r4
        L40:
            java.lang.ArrayIndexOutOfBoundsException r6 = new java.lang.ArrayIndexOutOfBoundsException     // Catch: java.lang.Throwable -> L24
            r6.<init>()     // Catch: java.lang.Throwable -> L24
            throw r6     // Catch: java.lang.Throwable -> L24
        L46:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            throw r6
    }

    @Override // O3.o
    public final int m(android.media.MediaCodec.BufferInfo r10) {
            r9 = this;
            O3.p r0 = r9.f14437c
            r0.d()
            O3.g r9 = r9.f14436b
            java.lang.Object r1 = r9.f14458a
            monitor-enter(r1)
            r9.b()     // Catch: java.lang.Throwable -> L24
            long r2 = r9.l     // Catch: java.lang.Throwable -> L24
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r2 = 0
            r3 = 1
            if (r0 > 0) goto L1e
            boolean r0 = r9.f14469m     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L1c
            goto L1e
        L1c:
            r0 = r2
            goto L1f
        L1e:
            r0 = r3
        L1f:
            r4 = -1
            if (r0 == 0) goto L27
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            return r4
        L24:
            r0 = move-exception
            r9 = r0
            goto L71
        L27:
            C3.i r0 = r9.f14462e     // Catch: java.lang.Throwable -> L24
            int r5 = r0.f1758b     // Catch: java.lang.Throwable -> L24
            int r6 = r0.f1759c     // Catch: java.lang.Throwable -> L24
            if (r5 != r6) goto L30
            r2 = r3
        L30:
            if (r2 == 0) goto L34
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            return r4
        L34:
            if (r5 == r6) goto L6b
            int[] r2 = r0.f1757a     // Catch: java.lang.Throwable -> L24
            r2 = r2[r5]     // Catch: java.lang.Throwable -> L24
            int r5 = r5 + r3
            int r3 = r0.f1760d     // Catch: java.lang.Throwable -> L24
            r3 = r3 & r5
            r0.f1758b = r3     // Catch: java.lang.Throwable -> L24
            if (r2 < 0) goto L5c
            android.media.MediaFormat r0 = r9.f14465h     // Catch: java.lang.Throwable -> L24
            r0.getClass()     // Catch: java.lang.Throwable -> L24
            java.util.ArrayDeque<android.media.MediaCodec$BufferInfo> r9 = r9.f14463f     // Catch: java.lang.Throwable -> L24
            java.lang.Object r9 = r9.remove()     // Catch: java.lang.Throwable -> L24
            android.media.MediaCodec$BufferInfo r9 = (android.media.MediaCodec.BufferInfo) r9     // Catch: java.lang.Throwable -> L24
            int r4 = r9.offset     // Catch: java.lang.Throwable -> L24
            int r5 = r9.size     // Catch: java.lang.Throwable -> L24
            long r6 = r9.presentationTimeUs     // Catch: java.lang.Throwable -> L24
            int r8 = r9.flags     // Catch: java.lang.Throwable -> L24
            r3 = r10
            r3.set(r4, r5, r6, r8)     // Catch: java.lang.Throwable -> L24
            goto L69
        L5c:
            r10 = -2
            if (r2 != r10) goto L69
            java.util.ArrayDeque<android.media.MediaFormat> r10 = r9.f14464g     // Catch: java.lang.Throwable -> L24
            java.lang.Object r10 = r10.remove()     // Catch: java.lang.Throwable -> L24
            android.media.MediaFormat r10 = (android.media.MediaFormat) r10     // Catch: java.lang.Throwable -> L24
            r9.f14465h = r10     // Catch: java.lang.Throwable -> L24
        L69:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            return r2
        L6b:
            java.lang.ArrayIndexOutOfBoundsException r9 = new java.lang.ArrayIndexOutOfBoundsException     // Catch: java.lang.Throwable -> L24
            r9.<init>()     // Catch: java.lang.Throwable -> L24
            throw r9     // Catch: java.lang.Throwable -> L24
        L71:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            throw r9
    }

    @Override // O3.o
    public final java.nio.ByteBuffer n(int r1) {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14435a
            java.nio.ByteBuffer r0 = r0.getOutputBuffer(r1)
            return r0
    }

    @Override // O3.o
    public final void o(java.util.ArrayList r1) {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14435a
            J3.C1329b0.b(r0, r1)
            return
    }

    @Override // O3.o
    public final void p(java.util.ArrayList r1) {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14435a
            J3.C1327a0.b(r0, r1)
            return
    }

    @Override // O3.o
    public final void q(X3.C2715i.e r2, android.os.Handler r3) {
            r1 = this;
            O3.b r0 = new O3.b
            r0.<init>(r1, r2)
            android.media.MediaCodec r1 = r1.f14435a
            r1.setOnFrameRenderedListener(r0, r3)
            return
    }

    @Override // O3.o
    public final void release() {
            r6 = this;
            r0 = 33
            r1 = 35
            r2 = 1
            int r3 = r6.f14440f     // Catch: java.lang.Throwable -> L22
            if (r3 != r2) goto L24
            O3.p r3 = r6.f14437c     // Catch: java.lang.Throwable -> L22
            r3.shutdown()     // Catch: java.lang.Throwable -> L22
            O3.g r3 = r6.f14436b     // Catch: java.lang.Throwable -> L22
            java.lang.Object r4 = r3.f14458a     // Catch: java.lang.Throwable -> L22
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L22
            r3.f14469m = r2     // Catch: java.lang.Throwable -> L1f
            android.os.HandlerThread r5 = r3.f14459b     // Catch: java.lang.Throwable -> L1f
            r5.quit()     // Catch: java.lang.Throwable -> L1f
            r3.a()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1f
            goto L24
        L1f:
            r3 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1f
            throw r3     // Catch: java.lang.Throwable -> L22
        L22:
            r3 = move-exception
            goto L60
        L24:
            r3 = 2
            r6.f14440f = r3     // Catch: java.lang.Throwable -> L22
            boolean r3 = r6.f14439e
            if (r3 != 0) goto L5f
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L35
            if (r3 >= r0) goto L37
            android.media.MediaCodec r0 = r6.f14435a     // Catch: java.lang.Throwable -> L35
            r0.stop()     // Catch: java.lang.Throwable -> L35
            goto L37
        L35:
            r0 = move-exception
            goto L4a
        L37:
            if (r3 < r1) goto L42
            O3.n r0 = r6.f14438d
            if (r0 == 0) goto L42
            android.media.MediaCodec r1 = r6.f14435a
            r0.a(r1)
        L42:
            android.media.MediaCodec r0 = r6.f14435a
            r0.release()
            r6.f14439e = r2
            return
        L4a:
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r1) goto L57
            O3.n r1 = r6.f14438d
            if (r1 == 0) goto L57
            android.media.MediaCodec r3 = r6.f14435a
            r1.a(r3)
        L57:
            android.media.MediaCodec r1 = r6.f14435a
            r1.release()
            r6.f14439e = r2
            throw r0
        L5f:
            return
        L60:
            boolean r4 = r6.f14439e
            if (r4 != 0) goto L98
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L6e
            if (r4 >= r0) goto L70
            android.media.MediaCodec r0 = r6.f14435a     // Catch: java.lang.Throwable -> L6e
            r0.stop()     // Catch: java.lang.Throwable -> L6e
            goto L70
        L6e:
            r0 = move-exception
            goto L83
        L70:
            if (r4 < r1) goto L7b
            O3.n r0 = r6.f14438d
            if (r0 == 0) goto L7b
            android.media.MediaCodec r1 = r6.f14435a
            r0.a(r1)
        L7b:
            android.media.MediaCodec r0 = r6.f14435a
            r0.release()
            r6.f14439e = r2
            goto L98
        L83:
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r1) goto L90
            O3.n r1 = r6.f14438d
            if (r1 == 0) goto L90
            android.media.MediaCodec r3 = r6.f14435a
            r1.a(r3)
        L90:
            android.media.MediaCodec r1 = r6.f14435a
            r1.release()
            r6.f14439e = r2
            throw r0
        L98:
            throw r3
    }

    @Override // O3.o
    public final void setVideoScalingMode(int r1) {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14435a
            r0.setVideoScalingMode(r1)
            return
    }
}
