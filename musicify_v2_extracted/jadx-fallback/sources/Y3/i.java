package Y3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements X3.n, Y3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f26647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f26648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y3.g f26649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Y3.c f26650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3.T<java.lang.Long> f26651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3.T<Y3.e> f26652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f26653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f26654h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f26655j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.graphics.SurfaceTexture f26656k;
    public volatile int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f26657x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public byte[] f26658y;

    public i() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>()
            r2.f26647a = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 1
            r0.<init>(r1)
            r2.f26648b = r0
            Y3.g r0 = new Y3.g
            r0.<init>()
            r2.f26649c = r0
            Y3.c r0 = new Y3.c
            r0.<init>()
            r2.f26650d = r0
            C3.T r0 = new C3.T
            r0.<init>()
            r2.f26651e = r0
            C3.T r0 = new C3.T
            r0.<init>()
            r2.f26652f = r0
            r0 = 16
            float[] r1 = new float[r0]
            r2.f26653g = r1
            float[] r0 = new float[r0]
            r2.f26654h = r0
            r0 = 0
            r2.l = r0
            r0 = -1
            r2.f26657x = r0
            return
    }

    @Override // X3.n
    public final void a(long r38, long r40, p509z3.r r42, android.media.MediaFormat r43) {
            r37 = this;
            r0 = r37
            r1 = r40
            r3 = r42
            C3.T<java.lang.Long> r4 = r0.f26651e
            java.lang.Long r5 = java.lang.Long.valueOf(r38)
            r4.a(r1, r5)
            byte[] r4 = r3.f86881C
            int r3 = r3.f86882D
            byte[] r5 = r0.f26658y
            int r6 = r0.f26657x
            r0.f26658y = r4
            r4 = -1
            if (r3 != r4) goto L1e
            int r3 = r0.l
        L1e:
            r0.f26657x = r3
            if (r6 != r3) goto L2c
            byte[] r3 = r0.f26658y
            boolean r3 = java.util.Arrays.equals(r5, r3)
            if (r3 == 0) goto L2c
            goto L1cf
        L2c:
            byte[] r3 = r0.f26658y
            r4 = 2
            r5 = 1
            r6 = 0
            r7 = 0
            if (r3 == 0) goto Lab
            int r8 = r0.f26657x
            C3.K r9 = new C3.K
            r9.<init>(r3)
            r3 = 4
            r9.O(r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L81
            int r3 = r9.m()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L81
            r9.N(r6)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L81
            r10 = 1886547818(0x70726f6a, float:3.0012025E29)
            if (r3 != r10) goto L7c
            r3 = 8
            r9.O(r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L81
            int r3 = r9.f1639b     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L81
            int r10 = r9.f1640c     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L81
        L54:
            if (r3 >= r10) goto L81
            int r11 = r9.m()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L81
            int r11 = r11 + r3
            if (r11 <= r3) goto L81
            if (r11 <= r10) goto L60
            goto L81
        L60:
            int r3 = r9.m()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L81
            r12 = 2037673328(0x79746d70, float:7.9321256E34)
            if (r3 == r12) goto L74
            r12 = 1836279920(0x6d736870, float:4.7081947E27)
            if (r3 != r12) goto L6f
            goto L74
        L6f:
            r9.N(r11)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L81
            r3 = r11
            goto L54
        L74:
            r9.M(r11)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L81
            java.util.ArrayList r3 = Y3.f.a(r9)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L81
            goto L82
        L7c:
            java.util.ArrayList r3 = Y3.f.a(r9)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L81
            goto L82
        L81:
            r3 = r7
        L82:
            if (r3 != 0) goto L85
            goto Lab
        L85:
            int r9 = r3.size()
            if (r9 == r5) goto La0
            if (r9 == r4) goto L8e
            goto Lab
        L8e:
            Y3.e r7 = new Y3.e
            java.lang.Object r9 = r3.get(r6)
            Y3.e$a r9 = (Y3.e.a) r9
            java.lang.Object r3 = r3.get(r5)
            Y3.e$a r3 = (Y3.e.a) r3
            r7.<init>(r9, r3, r8)
            goto Lab
        La0:
            Y3.e r7 = new Y3.e
            java.lang.Object r3 = r3.get(r6)
            Y3.e$a r3 = (Y3.e.a) r3
            r7.<init>(r3, r3, r8)
        Lab:
            if (r7 == 0) goto Lb5
            boolean r3 = Y3.g.b(r7)
            if (r3 == 0) goto Lb5
            goto L1ca
        Lb5:
            int r3 = r0.f26657x
            r7 = 1127481344(0x43340000, float:180.0)
            double r7 = (double) r7
            double r7 = java.lang.Math.toRadians(r7)
            float r7 = (float) r7
            r8 = 1135869952(0x43b40000, float:360.0)
            double r8 = (double) r8
            double r8 = java.lang.Math.toRadians(r8)
            float r8 = (float) r8
            r9 = 36
            float r10 = (float) r9
            float r10 = r7 / r10
            r11 = 72
            float r12 = (float) r11
            float r12 = r8 / r12
            r13 = 15984(0x3e70, float:2.2398E-41)
            float[] r13 = new float[r13]
            r14 = 10656(0x29a0, float:1.4932E-41)
            float[] r14 = new float[r14]
            r15 = r6
            r16 = r15
            r17 = r16
        Lde:
            if (r15 >= r9) goto L1b5
            float r9 = (float) r15
            float r9 = r9 * r10
            r18 = 1073741824(0x40000000, float:2.0)
            float r19 = r7 / r18
            float r9 = r9 - r19
            int r6 = r15 + 1
            float r5 = (float) r6
            float r5 = r5 * r10
            float r5 = r5 - r19
            r11 = 0
        Lef:
            r4 = 73
            if (r11 >= r4) goto L1a8
            r20 = r5
            r21 = r6
            r22 = r7
            r4 = r16
            r5 = r17
            r6 = 2
            r7 = 0
        Lff:
            if (r7 >= r6) goto L18f
            if (r7 != 0) goto L107
            r6 = r9
        L104:
            r23 = r8
            goto L10a
        L107:
            r6 = r20
            goto L104
        L10a:
            float r8 = (float) r11
            float r8 = r8 * r12
            r16 = 1078530011(0x40490fdb, float:3.1415927)
            float r16 = r8 + r16
            float r17 = r23 / r18
            r24 = r8
            float r8 = r16 - r17
            int r16 = r4 + 1
            r25 = r9
            r9 = 1112014848(0x42480000, float:50.0)
            r26 = r10
            double r9 = (double) r9
            r27 = r9
            double r8 = (double) r8
            double r29 = java.lang.Math.sin(r8)
            double r29 = r29 * r27
            r31 = r8
            double r8 = (double) r6
            double r33 = java.lang.Math.cos(r8)
            r35 = r8
            double r8 = r33 * r29
            float r6 = (float) r8
            float r6 = -r6
            r13[r4] = r6
            int r6 = r4 + 2
            double r8 = java.lang.Math.sin(r35)
            double r8 = r8 * r27
            float r8 = (float) r8
            r13[r16] = r8
            int r8 = r4 + 3
            double r9 = java.lang.Math.cos(r31)
            double r9 = r9 * r27
            double r16 = java.lang.Math.cos(r35)
            double r9 = r9 * r16
            float r9 = (float) r9
            r13[r6] = r9
            int r6 = r5 + 1
            float r9 = r24 / r23
            r14[r5] = r9
            int r9 = r5 + 2
            int r10 = r15 + r7
            float r10 = (float) r10
            float r10 = r10 * r26
            float r10 = r10 / r22
            r14[r6] = r10
            if (r11 != 0) goto L169
            if (r7 == 0) goto L16c
        L169:
            r6 = 72
            goto L16f
        L16c:
            r6 = 72
            goto L174
        L16f:
            if (r11 != r6) goto L181
            r10 = 1
            if (r7 != r10) goto L181
        L174:
            r10 = 3
            java.lang.System.arraycopy(r13, r4, r13, r8, r10)
            int r4 = r4 + 6
            r10 = 2
            java.lang.System.arraycopy(r14, r5, r14, r9, r10)
            int r5 = r5 + 4
            goto L184
        L181:
            r10 = 2
            r4 = r8
            r5 = r9
        L184:
            int r7 = r7 + 1
            r6 = r10
            r8 = r23
            r9 = r25
            r10 = r26
            goto Lff
        L18f:
            r23 = r8
            r25 = r9
            r26 = r10
            r10 = r6
            r6 = 72
            int r11 = r11 + 1
            r16 = r4
            r17 = r5
            r5 = r20
            r6 = r21
            r7 = r22
            r10 = r26
            goto Lef
        L1a8:
            r21 = r6
            r15 = r21
            r4 = 2
            r5 = 1
            r6 = 0
            r9 = 36
            r11 = 72
            goto Lde
        L1b5:
            Y3.e$b r4 = new Y3.e$b
            r5 = 0
            r10 = 1
            r4.<init>(r5, r13, r14, r10)
            Y3.e r7 = new Y3.e
            Y3.e$a r5 = new Y3.e$a
            Y3.e$b[] r4 = new Y3.e.b[]{r4}
            r5.<init>(r4)
            r7.<init>(r5, r5, r3)
        L1ca:
            C3.T<Y3.e> r0 = r0.f26652f
            r0.a(r1, r7)
        L1cf:
            return
    }

    public final android.graphics.SurfaceTexture b() {
            r4 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 1056964608(0x3f000000, float:0.5)
            android.opengl.GLES20.glClearColor(r1, r1, r1, r0)     // Catch: C3.C1000s.a -> L4f
            C3.C1000s.a()     // Catch: C3.C1000s.a -> L4f
            Y3.g r0 = r4.f26649c     // Catch: C3.C1000s.a -> L4f
            r0.a()     // Catch: C3.C1000s.a -> L4f
            C3.C1000s.a()     // Catch: C3.C1000s.a -> L4f
            r0 = 1
            int[] r1 = new int[r0]     // Catch: C3.C1000s.a -> L4f
            r2 = 0
            android.opengl.GLES20.glGenTextures(r0, r1, r2)     // Catch: C3.C1000s.a -> L4f
            C3.C1000s.a()     // Catch: C3.C1000s.a -> L4f
            r0 = r1[r2]     // Catch: C3.C1000s.a -> L4f
            r1 = 36197(0x8d65, float:5.0723E-41)
            android.opengl.GLES20.glBindTexture(r1, r0)     // Catch: C3.C1000s.a -> L4f
            C3.C1000s.a()     // Catch: C3.C1000s.a -> L4f
            r2 = 10240(0x2800, float:1.4349E-41)
            r3 = 9729(0x2601, float:1.3633E-41)
            android.opengl.GLES20.glTexParameteri(r1, r2, r3)     // Catch: C3.C1000s.a -> L4f
            C3.C1000s.a()     // Catch: C3.C1000s.a -> L4f
            r2 = 10241(0x2801, float:1.435E-41)
            android.opengl.GLES20.glTexParameteri(r1, r2, r3)     // Catch: C3.C1000s.a -> L4f
            C3.C1000s.a()     // Catch: C3.C1000s.a -> L4f
            r2 = 10242(0x2802, float:1.4352E-41)
            r3 = 33071(0x812f, float:4.6342E-41)
            android.opengl.GLES20.glTexParameteri(r1, r2, r3)     // Catch: C3.C1000s.a -> L4f
            C3.C1000s.a()     // Catch: C3.C1000s.a -> L4f
            r2 = 10243(0x2803, float:1.4354E-41)
            android.opengl.GLES20.glTexParameteri(r1, r2, r3)     // Catch: C3.C1000s.a -> L4f
            C3.C1000s.a()     // Catch: C3.C1000s.a -> L4f
            r4.f26655j = r0     // Catch: C3.C1000s.a -> L4f
            goto L55
        L4f:
            r0 = move-exception
            java.lang.String r1 = "Failed to initialize the renderer"
            C3.C1005x.e(r1, r0)
        L55:
            android.graphics.SurfaceTexture r0 = new android.graphics.SurfaceTexture
            int r1 = r4.f26655j
            r0.<init>(r1)
            r4.f26656k = r0
            Y3.h r1 = new Y3.h
            r1.<init>(r4)
            r0.setOnFrameAvailableListener(r1)
            android.graphics.SurfaceTexture r4 = r4.f26656k
            return r4
    }

    @Override // Y3.a
    public final void onCameraMotion(long r1, float[] r3) {
            r0 = this;
            Y3.c r0 = r0.f26650d
            C3.T<float[]> r0 = r0.f26613c
            r0.a(r1, r3)
            return
    }

    @Override // Y3.a
    public final void onCameraMotionReset() {
            r2 = this;
            C3.T<java.lang.Long> r0 = r2.f26651e
            r0.b()
            Y3.c r0 = r2.f26650d
            C3.T<float[]> r1 = r0.f26613c
            r1.b()
            r1 = 0
            r0.f26614d = r1
            java.util.concurrent.atomic.AtomicBoolean r2 = r2.f26648b
            r0 = 1
            r2.set(r0)
            return
    }
}
