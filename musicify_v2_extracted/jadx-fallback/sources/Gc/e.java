package Gc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Gc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f5280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f5281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Gc.a.InterfaceC0057a f5282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.nio.ByteBuffer f5283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f5284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short[] f5285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f5286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f5287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f5288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f5289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5290k;
    public Gc.c l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public android.graphics.Bitmap f5291m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f5292n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5293o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5294p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f5295q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f5296r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public java.lang.Boolean f5297s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public android.graphics.Bitmap.Config f5298t;

    public e(Gc.a.InterfaceC0057a r2, Gc.c r3, java.nio.ByteBuffer r4, int r5) {
            r1 = this;
            r1.<init>()
            r0 = 256(0x100, float:3.59E-43)
            int[] r0 = new int[r0]
            r1.f5281b = r0
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.f5298t = r0
            r1.f5282c = r2
            Gc.c r2 = new Gc.c
            r2.<init>()
            r1.l = r2
            java.lang.String r2 = "Sample size must be >=0, not: "
            monitor-enter(r1)
            if (r5 <= 0) goto L96
            int r2 = java.lang.Integer.highestOneBit(r5)     // Catch: java.lang.Throwable -> L54
            r5 = 0
            r1.f5293o = r5     // Catch: java.lang.Throwable -> L54
            r1.l = r3     // Catch: java.lang.Throwable -> L54
            r0 = -1
            r1.f5290k = r0     // Catch: java.lang.Throwable -> L54
            java.nio.ByteBuffer r4 = r4.asReadOnlyBuffer()     // Catch: java.lang.Throwable -> L54
            r1.f5283d = r4     // Catch: java.lang.Throwable -> L54
            r4.position(r5)     // Catch: java.lang.Throwable -> L54
            java.nio.ByteBuffer r4 = r1.f5283d     // Catch: java.lang.Throwable -> L54
            java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.lang.Throwable -> L54
            r4.order(r0)     // Catch: java.lang.Throwable -> L54
            r1.f5292n = r5     // Catch: java.lang.Throwable -> L54
            java.util.ArrayList r4 = r3.f5269e     // Catch: java.lang.Throwable -> L54
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L54
        L3f:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L54
            if (r5 == 0) goto L56
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L54
            Gc.b r5 = (Gc.b) r5     // Catch: java.lang.Throwable -> L54
            int r5 = r5.f5260g     // Catch: java.lang.Throwable -> L54
            r0 = 3
            if (r5 != r0) goto L3f
            r4 = 1
            r1.f5292n = r4     // Catch: java.lang.Throwable -> L54
            goto L56
        L54:
            r2 = move-exception
            goto La8
        L56:
            r1.f5294p = r2     // Catch: java.lang.Throwable -> L54
            int r4 = r3.f5270f     // Catch: java.lang.Throwable -> L54
            int r5 = r4 / r2
            r1.f5296r = r5     // Catch: java.lang.Throwable -> L54
            int r3 = r3.f5271g     // Catch: java.lang.Throwable -> L54
            int r2 = r3 / r2
            r1.f5295q = r2     // Catch: java.lang.Throwable -> L54
            Gc.a$a r2 = r1.f5282c     // Catch: java.lang.Throwable -> L54
            int r4 = r4 * r3
            Vc.b r2 = (Vc.b) r2     // Catch: java.lang.Throwable -> L54
            Lc.g r2 = r2.f24118b     // Catch: java.lang.Throwable -> L54
            if (r2 != 0) goto L70
            byte[] r2 = new byte[r4]     // Catch: java.lang.Throwable -> L54
            goto L78
        L70:
            java.lang.Class<byte[]> r3 = byte[].class
            java.lang.Object r2 = r2.d(r4, r3)     // Catch: java.lang.Throwable -> L54
            byte[] r2 = (byte[]) r2     // Catch: java.lang.Throwable -> L54
        L78:
            r1.f5288i = r2     // Catch: java.lang.Throwable -> L54
            Gc.a$a r2 = r1.f5282c     // Catch: java.lang.Throwable -> L54
            int r3 = r1.f5296r     // Catch: java.lang.Throwable -> L54
            int r4 = r1.f5295q     // Catch: java.lang.Throwable -> L54
            int r3 = r3 * r4
            Vc.b r2 = (Vc.b) r2     // Catch: java.lang.Throwable -> L54
            Lc.g r2 = r2.f24118b     // Catch: java.lang.Throwable -> L54
            if (r2 != 0) goto L8a
            int[] r2 = new int[r3]     // Catch: java.lang.Throwable -> L54
            goto L92
        L8a:
            java.lang.Class<int[]> r4 = int[].class
            java.lang.Object r2 = r2.d(r3, r4)     // Catch: java.lang.Throwable -> L54
            int[] r2 = (int[]) r2     // Catch: java.lang.Throwable -> L54
        L92:
            r1.f5289j = r2     // Catch: java.lang.Throwable -> L54
            monitor-exit(r1)
            return
        L96:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L54
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L54
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L54
            r4.append(r5)     // Catch: java.lang.Throwable -> L54
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> L54
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L54
            throw r3     // Catch: java.lang.Throwable -> L54
        La8:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L54
            throw r2
    }

    @Override // Gc.a
    public final synchronized android.graphics.Bitmap a() {
            r8 = this;
            monitor-enter(r8)
            Gc.c r0 = r8.l     // Catch: java.lang.Throwable -> Le
            int r0 = r0.f5267c     // Catch: java.lang.Throwable -> Le
            r1 = 3
            r2 = 1
            if (r0 <= 0) goto L11
            int r0 = r8.f5290k     // Catch: java.lang.Throwable -> Le
            if (r0 >= 0) goto L1f
            goto L11
        Le:
            r0 = move-exception
            goto La5
        L11:
            java.lang.String r0 = "e"
            boolean r0 = android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L1d
            Gc.c r0 = r8.l     // Catch: java.lang.Throwable -> Le
            int r0 = r0.f5267c     // Catch: java.lang.Throwable -> Le
        L1d:
            r8.f5293o = r2     // Catch: java.lang.Throwable -> Le
        L1f:
            int r0 = r8.f5293o     // Catch: java.lang.Throwable -> Le
            r3 = 0
            if (r0 == r2) goto L9e
            r4 = 2
            if (r0 != r4) goto L29
            goto L9e
        L29:
            r0 = 0
            r8.f5293o = r0     // Catch: java.lang.Throwable -> Le
            byte[] r5 = r8.f5284e     // Catch: java.lang.Throwable -> Le
            if (r5 != 0) goto L47
            Gc.a$a r5 = r8.f5282c     // Catch: java.lang.Throwable -> Le
            Vc.b r5 = (Vc.b) r5     // Catch: java.lang.Throwable -> Le
            Lc.g r5 = r5.f24118b     // Catch: java.lang.Throwable -> Le
            r6 = 255(0xff, float:3.57E-43)
            if (r5 != 0) goto L3d
            byte[] r5 = new byte[r6]     // Catch: java.lang.Throwable -> Le
            goto L45
        L3d:
            java.lang.Class<byte[]> r7 = byte[].class
            java.lang.Object r5 = r5.d(r6, r7)     // Catch: java.lang.Throwable -> Le
            byte[] r5 = (byte[]) r5     // Catch: java.lang.Throwable -> Le
        L45:
            r8.f5284e = r5     // Catch: java.lang.Throwable -> Le
        L47:
            Gc.c r5 = r8.l     // Catch: java.lang.Throwable -> Le
            java.util.ArrayList r5 = r5.f5269e     // Catch: java.lang.Throwable -> Le
            int r6 = r8.f5290k     // Catch: java.lang.Throwable -> Le
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Throwable -> Le
            Gc.b r5 = (Gc.b) r5     // Catch: java.lang.Throwable -> Le
            int r6 = r8.f5290k     // Catch: java.lang.Throwable -> Le
            int r6 = r6 - r2
            if (r6 < 0) goto L63
            Gc.c r7 = r8.l     // Catch: java.lang.Throwable -> Le
            java.util.ArrayList r7 = r7.f5269e     // Catch: java.lang.Throwable -> Le
            java.lang.Object r6 = r7.get(r6)     // Catch: java.lang.Throwable -> Le
            Gc.b r6 = (Gc.b) r6     // Catch: java.lang.Throwable -> Le
            goto L64
        L63:
            r6 = r3
        L64:
            int[] r7 = r5.f5264k     // Catch: java.lang.Throwable -> Le
            if (r7 == 0) goto L69
            goto L6d
        L69:
            Gc.c r7 = r8.l     // Catch: java.lang.Throwable -> Le
            int[] r7 = r7.f5265a     // Catch: java.lang.Throwable -> Le
        L6d:
            r8.f5280a = r7     // Catch: java.lang.Throwable -> Le
            if (r7 != 0) goto L7a
            java.lang.String r0 = "e"
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> Le
            r8.f5293o = r2     // Catch: java.lang.Throwable -> Le
            monitor-exit(r8)
            return r3
        L7a:
            boolean r1 = r5.f5259f     // Catch: java.lang.Throwable -> Le
            if (r1 == 0) goto L98
            int[] r1 = r8.f5281b     // Catch: java.lang.Throwable -> Le
            int r2 = r7.length     // Catch: java.lang.Throwable -> Le
            java.lang.System.arraycopy(r7, r0, r1, r0, r2)     // Catch: java.lang.Throwable -> Le
            int[] r1 = r8.f5281b     // Catch: java.lang.Throwable -> Le
            r8.f5280a = r1     // Catch: java.lang.Throwable -> Le
            int r2 = r5.f5261h     // Catch: java.lang.Throwable -> Le
            r1[r2] = r0     // Catch: java.lang.Throwable -> Le
            int r0 = r5.f5260g     // Catch: java.lang.Throwable -> Le
            if (r0 != r4) goto L98
            int r0 = r8.f5290k     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L98
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> Le
            r8.f5297s = r0     // Catch: java.lang.Throwable -> Le
        L98:
            android.graphics.Bitmap r0 = r8.e(r5, r6)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r8)
            return r0
        L9e:
            java.lang.String r0 = "e"
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r8)
            return r3
        La5:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Le
            throw r0
    }

    public final void b() {
            r2 = this;
            int r0 = r2.f5290k
            int r0 = r0 + 1
            Gc.c r1 = r2.l
            int r1 = r1.f5267c
            int r0 = r0 % r1
            r2.f5290k = r0
            return
    }

    public final android.graphics.Bitmap c() {
            r3 = this;
            java.lang.Boolean r0 = r3.f5297s
            if (r0 == 0) goto Le
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb
            goto Le
        Lb:
            android.graphics.Bitmap$Config r0 = r3.f5298t
            goto L10
        Le:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
        L10:
            int r1 = r3.f5296r
            int r2 = r3.f5295q
            Gc.a$a r3 = r3.f5282c
            Vc.b r3 = (Vc.b) r3
            Lc.b r3 = r3.f24117a
            android.graphics.Bitmap r3 = r3.b(r1, r2, r0)
            r0 = 1
            r3.setHasAlpha(r0)
            return r3
    }

    public final void d(android.graphics.Bitmap.Config r5) {
            r4 = this;
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            if (r5 == r0) goto L2d
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.RGB_565
            if (r5 != r1) goto L9
            goto L2d
        L9:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unsupported format: "
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r5 = ", must be one of "
            r2.append(r5)
            r2.append(r0)
            java.lang.String r5 = " or "
            r2.append(r5)
            r2.append(r1)
            java.lang.String r5 = r2.toString()
            r4.<init>(r5)
            throw r4
        L2d:
            r4.f5298t = r5
            return
    }

    public final android.graphics.Bitmap e(Gc.b r36, Gc.b r37) {
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            int[] r3 = r0.f5289j
            Gc.a$a r10 = r0.f5282c
            r11 = 0
            if (r2 != 0) goto L1f
            android.graphics.Bitmap r4 = r0.f5291m
            if (r4 == 0) goto L19
            r5 = r10
            Vc.b r5 = (Vc.b) r5
            Lc.b r5 = r5.f24117a
            r5.c(r4)
        L19:
            r4 = 0
            r0.f5291m = r4
            java.util.Arrays.fill(r3, r11)
        L1f:
            r12 = 3
            if (r2 == 0) goto L2d
            int r4 = r2.f5260g
            if (r4 != r12) goto L2d
            android.graphics.Bitmap r4 = r0.f5291m
            if (r4 != 0) goto L2d
            java.util.Arrays.fill(r3, r11)
        L2d:
            r13 = 2
            if (r2 == 0) goto L6d
            int r4 = r2.f5260g
            if (r4 <= 0) goto L6d
            if (r4 != r13) goto L6f
            boolean r4 = r1.f5259f
            if (r4 != 0) goto L48
            Gc.c r4 = r0.l
            int r5 = r4.f5275k
            int[] r6 = r1.f5264k
            if (r6 == 0) goto L49
            int r4 = r4.f5274j
            int r6 = r1.f5261h
            if (r4 != r6) goto L49
        L48:
            r5 = r11
        L49:
            int r4 = r2.f5257d
            int r6 = r0.f5294p
            int r4 = r4 / r6
            int r7 = r2.f5255b
            int r7 = r7 / r6
            int r8 = r2.f5256c
            int r8 = r8 / r6
            int r2 = r2.f5254a
            int r2 = r2 / r6
            int r6 = r0.f5296r
            int r7 = r7 * r6
            int r7 = r7 + r2
            int r4 = r4 * r6
            int r4 = r4 + r7
        L5d:
            if (r7 >= r4) goto L6d
            int r2 = r7 + r8
            r6 = r7
        L62:
            if (r6 >= r2) goto L69
            r3[r6] = r5
            int r6 = r6 + 1
            goto L62
        L69:
            int r2 = r0.f5296r
            int r7 = r7 + r2
            goto L5d
        L6d:
            r2 = r3
            goto L81
        L6f:
            if (r4 != r12) goto L6d
            android.graphics.Bitmap r2 = r0.f5291m
            if (r2 == 0) goto L6d
            int r5 = r0.f5296r
            int r9 = r0.f5295q
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = r5
            r2.getPixels(r3, r4, r5, r6, r7, r8, r9)
            goto L6d
        L81:
            java.nio.ByteBuffer r3 = r0.f5283d
            int r4 = r1.f5263j
            r3.position(r4)
            int r3 = r1.f5256c
            int r4 = r1.f5257d
            int r3 = r3 * r4
            byte[] r4 = r0.f5288i
            if (r4 == 0) goto L94
            int r4 = r4.length
            if (r4 >= r3) goto La7
        L94:
            Vc.b r10 = (Vc.b) r10
            Lc.g r4 = r10.f24118b
            if (r4 != 0) goto L9d
            byte[] r4 = new byte[r3]
            goto La5
        L9d:
            java.lang.Class<byte[]> r5 = byte[].class
            java.lang.Object r4 = r4.d(r3, r5)
            byte[] r4 = (byte[]) r4
        La5:
            r0.f5288i = r4
        La7:
            byte[] r4 = r0.f5288i
            short[] r5 = r0.f5285f
            r6 = 4096(0x1000, float:5.74E-42)
            if (r5 != 0) goto Lb3
            short[] r5 = new short[r6]
            r0.f5285f = r5
        Lb3:
            short[] r5 = r0.f5285f
            byte[] r7 = r0.f5286g
            if (r7 != 0) goto Lbd
            byte[] r7 = new byte[r6]
            r0.f5286g = r7
        Lbd:
            byte[] r7 = r0.f5286g
            byte[] r8 = r0.f5287h
            if (r8 != 0) goto Lc9
            r8 = 4097(0x1001, float:5.741E-42)
            byte[] r8 = new byte[r8]
            r0.f5287h = r8
        Lc9:
            byte[] r8 = r0.f5287h
            java.nio.ByteBuffer r9 = r0.f5283d
            byte r9 = r9.get()
            r9 = r9 & 255(0xff, float:3.57E-43)
            r10 = 1
            int r14 = r10 << r9
            int r15 = r14 + 1
            int r16 = r14 + 2
            int r9 = r9 + r10
            int r17 = r10 << r9
            int r17 = r17 + (-1)
            r13 = r11
        Le0:
            if (r13 >= r14) goto Lee
            r5[r13] = r11
            r37 = r10
            byte r10 = (byte) r13
            r7[r13] = r10
            int r13 = r13 + 1
            r10 = r37
            goto Le0
        Lee:
            r37 = r10
            byte[] r10 = r0.f5284e
            r26 = r9
            r6 = r11
            r19 = r6
            r20 = r19
            r21 = r20
            r22 = r21
            r23 = r22
            r28 = r23
            r29 = r28
            r24 = r16
            r25 = r17
            r27 = -1
        L109:
            r30 = 8
            if (r6 >= r3) goto L1f6
            if (r19 != 0) goto L143
            r31 = -1
            java.nio.ByteBuffer r13 = r0.f5283d
            byte r13 = r13.get()
            r13 = r13 & 255(0xff, float:3.57E-43)
            if (r13 > 0) goto L120
            r32 = r2
            r33 = r5
            goto L134
        L120:
            java.nio.ByteBuffer r12 = r0.f5283d
            byte[] r11 = r0.f5284e
            r32 = r2
            int r2 = r12.remaining()
            int r2 = java.lang.Math.min(r13, r2)
            r33 = r5
            r5 = 0
            r12.get(r11, r5, r2)
        L134:
            if (r13 > 0) goto L13e
            r2 = 3
            r0.f5293o = r2
            r5 = 0
        L13a:
            r11 = r23
            goto L1fb
        L13e:
            r19 = r13
            r20 = 0
            goto L149
        L143:
            r32 = r2
            r33 = r5
            r31 = -1
        L149:
            r2 = r10[r20]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r21
            int r22 = r22 + r2
            int r21 = r21 + 8
            int r20 = r20 + 1
            int r19 = r19 + (-1)
            r2 = r21
            r5 = r24
            r11 = r26
            r12 = r27
            r13 = r28
        L161:
            r21 = r2
            if (r2 < r11) goto L1e4
            r2 = r22 & r25
            int r22 = r22 >> r11
            int r21 = r21 - r11
            if (r2 != r14) goto L177
            r11 = r9
            r5 = r16
            r25 = r17
            r2 = r21
            r12 = r31
            goto L161
        L177:
            if (r2 != r15) goto L188
            r24 = r5
            r26 = r11
            r27 = r12
            r28 = r13
            r2 = r32
            r5 = r33
            r11 = 0
            r12 = 3
            goto L109
        L188:
            r24 = r6
            r6 = r31
            if (r12 != r6) goto L19d
            r6 = r7[r2]
            r4[r23] = r6
            int r23 = r23 + 1
            int r6 = r24 + 1
            r12 = r2
            r13 = r12
            r2 = r21
        L19a:
            r31 = -1
            goto L161
        L19d:
            if (r2 < r5) goto L1a6
            byte r6 = (byte) r13
            r8[r29] = r6
            int r29 = r29 + 1
            r6 = r12
            goto L1a7
        L1a6:
            r6 = r2
        L1a7:
            if (r6 < r14) goto L1b2
            r13 = r7[r6]
            r8[r29] = r13
            int r29 = r29 + 1
            short r6 = r33[r6]
            goto L1a7
        L1b2:
            r6 = r7[r6]
            r13 = r6 & 255(0xff, float:3.57E-43)
            byte r6 = (byte) r13
            r4[r23] = r6
        L1b9:
            int r23 = r23 + 1
            int r24 = r24 + 1
            if (r29 <= 0) goto L1c6
            int r29 = r29 + (-1)
            r26 = r8[r29]
            r4[r23] = r26
            goto L1b9
        L1c6:
            r26 = r2
            r2 = 4096(0x1000, float:5.74E-42)
            if (r5 >= r2) goto L1dd
            short r12 = (short) r12
            r33[r5] = r12
            r7[r5] = r6
            int r5 = r5 + 1
            r6 = r5 & r25
            if (r6 != 0) goto L1dd
            if (r5 >= r2) goto L1dd
            int r11 = r11 + 1
            int r25 = r25 + r5
        L1dd:
            r2 = r21
            r6 = r24
            r12 = r26
            goto L19a
        L1e4:
            r24 = r6
            r26 = r11
            r27 = r12
            r28 = r13
            r2 = r32
            r11 = 0
            r12 = 3
            r24 = r5
            r5 = r33
            goto L109
        L1f6:
            r32 = r2
            r5 = r11
            goto L13a
        L1fb:
            java.util.Arrays.fill(r4, r11, r3, r5)
            boolean r2 = r1.f5258e
            if (r2 != 0) goto L276
            int r2 = r0.f5294p
            r3 = r37
            if (r2 == r3) goto L20a
            goto L276
        L20a:
            int[] r2 = r0.f5289j
            int r3 = r1.f5257d
            int r4 = r1.f5255b
            int r6 = r1.f5256c
            int r7 = r1.f5254a
            int r8 = r0.f5290k
            if (r8 != 0) goto L21a
            r8 = 1
            goto L21b
        L21a:
            r8 = r5
        L21b:
            int r9 = r0.f5296r
            byte[] r10 = r0.f5288i
            int[] r11 = r0.f5280a
            r12 = r5
            r13 = -1
        L223:
            if (r12 >= r3) goto L258
            int r14 = r12 + r4
            int r14 = r14 * r9
            int r15 = r14 + r7
            int r5 = r15 + r6
            int r14 = r14 + r9
            if (r14 >= r5) goto L230
            r5 = r14
        L230:
            int r14 = r1.f5256c
            int r14 = r14 * r12
        L233:
            if (r15 >= r5) goto L250
            r16 = r2
            r2 = r10[r14]
            r17 = r3
            r3 = r2 & 255(0xff, float:3.57E-43)
            if (r3 == r13) goto L247
            r3 = r11[r3]
            if (r3 == 0) goto L246
            r16[r15] = r3
            goto L247
        L246:
            r13 = r2
        L247:
            int r14 = r14 + 1
            int r15 = r15 + 1
            r2 = r16
            r3 = r17
            goto L233
        L250:
            r16 = r2
            r17 = r3
            int r12 = r12 + 1
            r5 = 0
            goto L223
        L258:
            java.lang.Boolean r2 = r0.f5297s
            if (r2 == 0) goto L262
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L26b
        L262:
            java.lang.Boolean r2 = r0.f5297s
            if (r2 != 0) goto L26d
            if (r8 == 0) goto L26d
            r6 = -1
            if (r13 == r6) goto L26d
        L26b:
            r11 = 1
            goto L26e
        L26d:
            r11 = 0
        L26e:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r11)
            r0.f5297s = r2
            goto L3e5
        L276:
            int[] r2 = r0.f5289j
            int r3 = r1.f5257d
            int r4 = r0.f5294p
            int r3 = r3 / r4
            int r5 = r1.f5255b
            int r5 = r5 / r4
            int r6 = r1.f5256c
            int r6 = r6 / r4
            int r7 = r1.f5254a
            int r7 = r7 / r4
            int r8 = r0.f5290k
            if (r8 != 0) goto L28c
            r8 = 1
            goto L28d
        L28c:
            r8 = 0
        L28d:
            int r9 = r0.f5296r
            int r10 = r0.f5295q
            byte[] r11 = r0.f5288i
            int[] r12 = r0.f5280a
            java.lang.Boolean r13 = r0.f5297s
            r16 = r13
            r17 = r30
            r13 = 0
            r14 = 1
            r15 = 0
        L29e:
            if (r15 >= r3) goto L3d3
            r18 = r2
            boolean r2 = r1.f5258e
            if (r2 == 0) goto L2c2
            if (r13 < r3) goto L2bf
            int r14 = r14 + 1
            r2 = 2
            if (r14 == r2) goto L2bd
            r2 = 3
            if (r14 == r2) goto L2b8
            r2 = 4
            if (r14 == r2) goto L2b4
            goto L2bf
        L2b4:
            r13 = 1
            r17 = 2
            goto L2bf
        L2b8:
            r2 = 4
            r17 = r2
            r13 = 2
            goto L2bf
        L2bd:
            r2 = 4
            r13 = r2
        L2bf:
            int r2 = r13 + r17
            goto L2c4
        L2c2:
            r2 = r13
            r13 = r15
        L2c4:
            int r13 = r13 + r5
            r19 = r2
            r2 = 1
            if (r4 != r2) goto L2cc
            r2 = 1
            goto L2cd
        L2cc:
            r2 = 0
        L2cd:
            if (r13 >= r10) goto L3c1
            int r13 = r13 * r9
            int r20 = r13 + r7
            r21 = r2
            int r2 = r20 + r6
            int r13 = r13 + r9
            if (r13 >= r2) goto L2da
            r2 = r13
        L2da:
            int r13 = r15 * r4
            r22 = r3
            int r3 = r1.f5256c
            int r13 = r13 * r3
            if (r21 == 0) goto L306
            r3 = r20
        L2e5:
            if (r3 >= r2) goto L300
            r20 = r3
            r3 = r11[r13]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r3 = r12[r3]
            if (r3 == 0) goto L2f4
            r18[r20] = r3
            goto L2fc
        L2f4:
            if (r8 == 0) goto L2fc
            if (r16 != 0) goto L2fc
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r16 = r3
        L2fc:
            int r13 = r13 + r4
            int r3 = r20 + 1
            goto L2e5
        L300:
            r20 = r4
        L302:
            r31 = r5
            goto L3c5
        L306:
            int r3 = r2 - r20
            int r3 = r3 * r4
            int r3 = r3 + r13
            r34 = r20
            r20 = r4
            r4 = r34
        L310:
            if (r4 >= r2) goto L302
            r21 = r2
            int r2 = r1.f5256c
            r28 = r2
            r29 = r4
            r2 = r13
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
        L325:
            int r4 = r0.f5294p
            int r4 = r4 + r13
            if (r2 >= r4) goto L35a
            byte[] r4 = r0.f5288i
            r31 = r5
            int r5 = r4.length
            if (r2 >= r5) goto L35c
            if (r2 >= r3) goto L35c
            r4 = r4[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int[] r5 = r0.f5280a
            r4 = r5[r4]
            if (r4 == 0) goto L355
            int r5 = r4 >> 24
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r23 = r23 + r5
            int r5 = r4 >> 16
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r24 = r24 + r5
            int r5 = r4 >> 8
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r25 = r25 + r5
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r26 = r26 + r4
            int r27 = r27 + 1
        L355:
            int r2 = r2 + 1
            r5 = r31
            goto L325
        L35a:
            r31 = r5
        L35c:
            int r2 = r13 + r28
            r4 = r2
        L35f:
            int r5 = r0.f5294p
            int r5 = r5 + r2
            if (r4 >= r5) goto L394
            byte[] r5 = r0.f5288i
            r28 = r2
            int r2 = r5.length
            if (r4 >= r2) goto L394
            if (r4 >= r3) goto L394
            r2 = r5[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int[] r5 = r0.f5280a
            r2 = r5[r2]
            if (r2 == 0) goto L38f
            int r5 = r2 >> 24
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r23 = r23 + r5
            int r5 = r2 >> 16
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r24 = r24 + r5
            int r5 = r2 >> 8
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r25 = r25 + r5
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r26 = r26 + r2
            int r27 = r27 + 1
        L38f:
            int r4 = r4 + 1
            r2 = r28
            goto L35f
        L394:
            if (r27 != 0) goto L398
            r5 = 0
            goto L3aa
        L398:
            int r23 = r23 / r27
            int r2 = r23 << 24
            int r24 = r24 / r27
            int r4 = r24 << 16
            r2 = r2 | r4
            int r25 = r25 / r27
            int r4 = r25 << 8
            r2 = r2 | r4
            int r26 = r26 / r27
            r5 = r2 | r26
        L3aa:
            if (r5 == 0) goto L3af
            r18[r29] = r5
            goto L3b7
        L3af:
            if (r8 == 0) goto L3b7
            if (r16 != 0) goto L3b7
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r16 = r2
        L3b7:
            int r13 = r13 + r20
            int r4 = r29 + 1
            r2 = r21
            r5 = r31
            goto L310
        L3c1:
            r22 = r3
            goto L300
        L3c5:
            int r15 = r15 + 1
            r2 = r18
            r13 = r19
            r4 = r20
            r3 = r22
            r5 = r31
            goto L29e
        L3d3:
            java.lang.Boolean r2 = r0.f5297s
            if (r2 != 0) goto L3e5
            if (r16 != 0) goto L3db
            r11 = 0
            goto L3df
        L3db:
            boolean r11 = r16.booleanValue()
        L3df:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r11)
            r0.f5297s = r2
        L3e5:
            boolean r2 = r0.f5292n
            if (r2 == 0) goto L3f1
            int r1 = r1.f5260g
            if (r1 == 0) goto L3f4
            r2 = 1
            if (r1 != r2) goto L3f1
            goto L3f4
        L3f1:
            r2 = r32
            goto L40d
        L3f4:
            android.graphics.Bitmap r1 = r0.f5291m
            if (r1 != 0) goto L3fe
            android.graphics.Bitmap r1 = r0.c()
            r0.f5291m = r1
        L3fe:
            android.graphics.Bitmap r1 = r0.f5291m
            int r4 = r0.f5296r
            int r8 = r0.f5295q
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = r4
            r2 = r32
            r1.setPixels(r2, r3, r4, r5, r6, r7, r8)
        L40d:
            android.graphics.Bitmap r1 = r0.c()
            int r3 = r0.f5296r
            int r7 = r0.f5295q
            r32 = r2
            r2 = 0
            r4 = 0
            r5 = 0
            r6 = r3
            r0 = r1
            r1 = r32
            r0.setPixels(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }
}
