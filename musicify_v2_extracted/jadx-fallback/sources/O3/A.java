package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements O3.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.media.MediaCodec f14428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O3.n f14429b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements O3.o.b {
        public static android.media.MediaCodec b(O3.o.a r2) throws java.io.IOException {
                O3.r r2 = r2.f14480a
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "createCodec:"
                r0.<init>(r1)
                java.lang.String r2 = r2.f14487a
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                android.os.Trace.beginSection(r0)
                android.media.MediaCodec r2 = android.media.MediaCodec.createByCodecName(r2)
                android.os.Trace.endSection()
                return r2
        }

        @Override // O3.o.b
        @android.annotation.SuppressLint({"WrongConstant"})
        public final O3.o a(O3.o.a r5) throws java.io.IOException {
                r4 = this;
                r4 = 0
                android.media.MediaCodec r4 = b(r5)     // Catch: java.lang.Throwable -> L1d
                java.lang.String r0 = "configureCodec"
                android.os.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> L1d
                android.view.Surface r0 = r5.f14483d     // Catch: java.lang.Throwable -> L1d
                if (r0 != 0) goto L1f
                O3.r r1 = r5.f14480a     // Catch: java.lang.Throwable -> L1d
                boolean r1 = r1.f14494h     // Catch: java.lang.Throwable -> L1d
                if (r1 == 0) goto L1f
                int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L1d
                r2 = 35
                if (r1 < r2) goto L1f
                r1 = 8
                goto L20
            L1d:
                r5 = move-exception
                goto L3d
            L1f:
                r1 = 0
            L20:
                android.media.MediaFormat r2 = r5.f14481b     // Catch: java.lang.Throwable -> L1d
                android.media.MediaCrypto r3 = r5.f14484e     // Catch: java.lang.Throwable -> L1d
                r4.configure(r2, r0, r3, r1)     // Catch: java.lang.Throwable -> L1d
                android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L1d
                java.lang.String r0 = "startCodec"
                android.os.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> L1d
                r4.start()     // Catch: java.lang.Throwable -> L1d
                android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L1d
                O3.A r0 = new O3.A     // Catch: java.lang.Throwable -> L1d
                O3.n r5 = r5.f14485f     // Catch: java.lang.Throwable -> L1d
                r0.<init>(r4, r5)     // Catch: java.lang.Throwable -> L1d
                return r0
            L3d:
                if (r4 == 0) goto L42
                r4.release()
            L42:
                throw r5
        }
    }

    public A(android.media.MediaCodec r2, O3.n r3) {
            r1 = this;
            r1.<init>()
            r1.f14428a = r2
            r1.f14429b = r3
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 35
            if (r1 < r0) goto L23
            if (r3 == 0) goto L23
            android.media.LoudnessCodecController r1 = r3.f14477c
            if (r1 == 0) goto L1a
            boolean r1 = O3.j.b(r1, r2)
            if (r1 != 0) goto L1a
            goto L23
        L1a:
            java.util.HashSet<android.media.MediaCodec> r1 = r3.f14475a
            boolean r1 = r1.add(r2)
            F3.m.y(r1)
        L23:
            return
    }

    @Override // O3.o
    public final void a(int r8, H3.c r9, long r10, int r12) {
            r7 = this;
            java.util.Objects.toString(r9)
            android.media.MediaCodec$CryptoInfo r3 = r9.f6062i
            android.media.MediaCodec r0 = r7.f14428a
            r2 = 0
            r1 = r8
            r4 = r10
            r6 = r12
            r0.queueSecureInputBuffer(r1, r2, r3, r4, r6)
            return
    }

    @Override // O3.o
    public final void b(android.os.Bundle r1) {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14428a
            r0.setParameters(r1)
            return
    }

    @Override // O3.o
    public final void c(int r8, int r9, long r10, int r12) {
            r7 = this;
            android.media.MediaCodec r0 = r7.f14428a
            r2 = 0
            r1 = r8
            r3 = r9
            r4 = r10
            r6 = r12
            r0.queueInputBuffer(r1, r2, r3, r4, r6)
            return
    }

    @Override // O3.o
    public final android.media.MediaFormat f() {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14428a
            android.media.MediaFormat r0 = r0.getOutputFormat()
            return r0
    }

    @Override // O3.o
    public final void flush() {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14428a
            r0.flush()
            return
    }

    @Override // O3.o
    public final void g() {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14428a
            O3.C1789a.a(r0)
            return
    }

    @Override // O3.o
    public final java.nio.ByteBuffer h(int r1) {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14428a
            java.nio.ByteBuffer r0 = r0.getInputBuffer(r1)
            return r0
    }

    @Override // O3.o
    public final void i(android.view.Surface r1) {
            r0 = this;
            java.util.Objects.toString(r1)
            android.media.MediaCodec r0 = r0.f14428a
            r0.setOutputSurface(r1)
            return
    }

    @Override // O3.o
    public final void j(int r2) {
            r1 = this;
            android.media.MediaCodec r1 = r1.f14428a
            r0 = 0
            r1.releaseOutputBuffer(r2, r0)
            return
    }

    @Override // O3.o
    public final void k(int r1, long r2) {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14428a
            r0.releaseOutputBuffer(r1, r2)
            return
    }

    @Override // O3.o
    public final int l() {
            r2 = this;
            android.media.MediaCodec r2 = r2.f14428a
            r0 = 0
            int r2 = r2.dequeueInputBuffer(r0)
            return r2
    }

    @Override // O3.o
    public final int m(android.media.MediaCodec.BufferInfo r4) {
            r3 = this;
        L0:
            android.media.MediaCodec r0 = r3.f14428a
            r1 = 0
            int r0 = r0.dequeueOutputBuffer(r4, r1)
            r1 = -3
            if (r0 == r1) goto L0
            return r0
    }

    @Override // O3.o
    public final java.nio.ByteBuffer n(int r1) {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14428a
            java.nio.ByteBuffer r0 = r0.getOutputBuffer(r1)
            return r0
    }

    @Override // O3.o
    public final void o(java.util.ArrayList r1) {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14428a
            J3.C1329b0.b(r0, r1)
            return
    }

    @Override // O3.o
    public final void p(java.util.ArrayList r1) {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14428a
            J3.C1327a0.b(r0, r1)
            return
    }

    @Override // O3.o
    public final void q(X3.C2715i.e r2, android.os.Handler r3) {
            r1 = this;
            O3.z r0 = new O3.z
            r0.<init>(r1, r2)
            android.media.MediaCodec r1 = r1.f14428a
            r1.setOnFrameRenderedListener(r0, r3)
            return
    }

    @Override // O3.o
    public final void release() {
            r4 = this;
            O3.n r0 = r4.f14429b
            android.media.MediaCodec r4 = r4.f14428a
            r1 = 35
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L10
            r3 = 33
            if (r2 >= r3) goto L12
            r4.stop()     // Catch: java.lang.Throwable -> L10
            goto L12
        L10:
            r2 = move-exception
            goto L1d
        L12:
            if (r2 < r1) goto L19
            if (r0 == 0) goto L19
            r0.a(r4)
        L19:
            r4.release()
            return
        L1d:
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r1) goto L26
            if (r0 == 0) goto L26
            r0.a(r4)
        L26:
            r4.release()
            throw r2
    }

    @Override // O3.o
    public final void setVideoScalingMode(int r1) {
            r0 = this;
            android.media.MediaCodec r0 = r0.f14428a
            r0.setVideoScalingMode(r1)
            return
    }
}
