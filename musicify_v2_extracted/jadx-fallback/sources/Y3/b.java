package Y3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.media3.exoplayer.a {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final H3.f f26607U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final C3.K f26608V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Y3.a f26609W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f26610X;

    public b() {
            r2 = this;
            r0 = 6
            r2.<init>(r0)
            H3.f r0 = new H3.f
            r1 = 1
            r0.<init>(r1)
            r2.f26607U = r0
            C3.K r0 = new C3.K
            r0.<init>()
            r2.f26608V = r0
            return
    }

    @Override // androidx.media3.exoplayer.k
    public final int a(p509z3.r r1) {
            r0 = this;
            java.lang.String r0 = "application/x-camera-motion"
            java.lang.String r1 = r1.f86915o
            boolean r0 = r0.equals(r1)
            r1 = 0
            if (r0 == 0) goto L11
            r0 = 4
            int r0 = androidx.media3.exoplayer.k.e(r0, r1, r1, r1)
            return r0
        L11:
            int r0 = androidx.media3.exoplayer.k.e(r1, r1, r1, r1)
            return r0
    }

    @Override // androidx.media3.exoplayer.j, androidx.media3.exoplayer.k
    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = "CameraMotionRenderer"
            return r0
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.i.b
    public final void handleMessage(int r2, java.lang.Object r3) throws I3.C1290k {
            r1 = this;
            r0 = 8
            if (r2 != r0) goto L8
            Y3.a r3 = (Y3.a) r3
            r1.f26609W = r3
        L8:
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean isReady() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.media3.exoplayer.a
    public final void p() {
            r0 = this;
            Y3.a r0 = r0.f26609W
            if (r0 == 0) goto L7
            r0.onCameraMotionReset()
        L7:
            return
    }

    @Override // androidx.media3.exoplayer.a
    public final void r(long r1, boolean r3, boolean r4) {
            r0 = this;
            r1 = -9223372036854775808
            r0.f26610X = r1
            Y3.a r0 = r0.f26609W
            if (r0 == 0) goto Lb
            r0.onCameraMotionReset()
        Lb:
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final void render(long r7, long r9) {
            r6 = this;
            r9 = 1
        L1:
            boolean r10 = r6.hasReadStreamToEnd()
            if (r10 != 0) goto L86
            long r0 = r6.f26610X
            r2 = 100000(0x186a0, double:4.94066E-319)
            long r2 = r2 + r7
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 >= 0) goto L86
            H3.f r10 = r6.f26607U
            r10.g()
            I3.b0 r0 = r6.f31650c
            r0.a()
            r1 = 0
            int r0 = r6.y(r0, r10, r1)
            r2 = -4
            if (r0 != r2) goto L86
            r0 = 4
            boolean r2 = r10.e(r0)
            if (r2 == 0) goto L2b
            goto L86
        L2b:
            long r2 = r10.f6070f
            r6.f26610X = r2
            long r4 = r6.f31658x
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L37
            r2 = r9
            goto L38
        L37:
            r2 = r1
        L38:
            Y3.a r3 = r6.f26609W
            if (r3 == 0) goto L1
            if (r2 == 0) goto L3f
            goto L1
        L3f:
            r10.p()
            java.nio.ByteBuffer r10 = r10.f6068d
            int r2 = C3.d0.f1720a
            int r2 = r10.remaining()
            r3 = 16
            if (r2 == r3) goto L50
            r10 = 0
            goto L77
        L50:
            byte[] r2 = r10.array()
            int r3 = r10.limit()
            C3.K r4 = r6.f26608V
            r4.L(r2, r3)
            int r10 = r10.arrayOffset()
            int r10 = r10 + r0
            r4.N(r10)
            r10 = 3
            float[] r0 = new float[r10]
        L68:
            if (r1 >= r10) goto L76
            int r2 = r4.o()
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r0[r1] = r2
            int r1 = r1 + r9
            goto L68
        L76:
            r10 = r0
        L77:
            if (r10 != 0) goto L7a
            goto L1
        L7a:
            Y3.a r0 = r6.f26609W
            long r1 = r6.f26610X
            long r3 = r6.l
            long r1 = r1 - r3
            r0.onCameraMotion(r1, r10)
            goto L1
        L86:
            return
    }
}
