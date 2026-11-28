package Gc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.nio.ByteBuffer f5277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Gc.c f5278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5279d;

    public d() {
            r1 = this;
            r1.<init>()
            r0 = 256(0x100, float:3.59E-43)
            byte[] r0 = new byte[r0]
            r1.f5276a = r0
            r0 = 0
            r1.f5279d = r0
            return
    }

    public final boolean a() {
            r0 = this;
            Gc.c r0 = r0.f5278c
            int r0 = r0.f5266b
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public final Gc.c b() {
            r10 = this;
            java.nio.ByteBuffer r0 = r10.f5277b
            if (r0 == 0) goto L20c
            boolean r0 = r10.a()
            if (r0 == 0) goto Ld
            Gc.c r10 = r10.f5278c
            return r10
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r2 = r1
        L14:
            r3 = 6
            if (r2 >= r3) goto L22
            int r3 = r10.c()
            char r3 = (char) r3
            r0.append(r3)
            int r2 = r2 + 1
            goto L14
        L22:
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "GIF"
            boolean r0 = r0.startsWith(r2)
            r2 = 1
            r3 = 4611686018427387904(0x4000000000000000, double:2.0)
            if (r0 != 0) goto L36
            Gc.c r0 = r10.f5278c
            r0.f5266b = r2
            goto L94
        L36:
            Gc.c r0 = r10.f5278c
            java.nio.ByteBuffer r5 = r10.f5277b
            short r5 = r5.getShort()
            r0.f5270f = r5
            Gc.c r0 = r10.f5278c
            java.nio.ByteBuffer r5 = r10.f5277b
            short r5 = r5.getShort()
            r0.f5271g = r5
            int r0 = r10.c()
            Gc.c r5 = r10.f5278c
            r6 = r0 & 128(0x80, float:1.8E-43)
            if (r6 == 0) goto L56
            r6 = r2
            goto L57
        L56:
            r6 = r1
        L57:
            r5.f5272h = r6
            r0 = r0 & 7
            int r0 = r0 + r2
            double r6 = (double) r0
            double r6 = java.lang.Math.pow(r3, r6)
            int r0 = (int) r6
            r5.f5273i = r0
            Gc.c r0 = r10.f5278c
            int r5 = r10.c()
            r0.f5274j = r5
            Gc.c r0 = r10.f5278c
            r10.c()
            r0.getClass()
            Gc.c r0 = r10.f5278c
            boolean r0 = r0.f5272h
            if (r0 == 0) goto L94
            boolean r0 = r10.a()
            if (r0 != 0) goto L94
            Gc.c r0 = r10.f5278c
            int r5 = r0.f5273i
            int[] r5 = r10.e(r5)
            r0.f5265a = r5
            Gc.c r0 = r10.f5278c
            int[] r5 = r0.f5265a
            int r6 = r0.f5274j
            r5 = r5[r6]
            r0.f5275k = r5
        L94:
            boolean r0 = r10.a()
            if (r0 != 0) goto L209
            r0 = r1
        L9b:
            if (r0 != 0) goto L201
            boolean r5 = r10.a()
            if (r5 != 0) goto L201
            Gc.c r5 = r10.f5278c
            int r5 = r5.f5267c
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 > r6) goto L201
            int r5 = r10.c()
            r6 = 33
            if (r5 == r6) goto L157
            r6 = 44
            if (r5 == r6) goto Lc3
            r6 = 59
            if (r5 == r6) goto Lc1
            Gc.c r5 = r10.f5278c
            r5.f5266b = r2
            goto L9b
        Lc1:
            r0 = r2
            goto L9b
        Lc3:
            Gc.c r5 = r10.f5278c
            Gc.b r6 = r5.f5268d
            if (r6 != 0) goto Ld0
            Gc.b r6 = new Gc.b
            r6.<init>()
            r5.f5268d = r6
        Ld0:
            Gc.c r5 = r10.f5278c
            Gc.b r5 = r5.f5268d
            java.nio.ByteBuffer r6 = r10.f5277b
            short r6 = r6.getShort()
            r5.f5254a = r6
            Gc.c r5 = r10.f5278c
            Gc.b r5 = r5.f5268d
            java.nio.ByteBuffer r6 = r10.f5277b
            short r6 = r6.getShort()
            r5.f5255b = r6
            Gc.c r5 = r10.f5278c
            Gc.b r5 = r5.f5268d
            java.nio.ByteBuffer r6 = r10.f5277b
            short r6 = r6.getShort()
            r5.f5256c = r6
            Gc.c r5 = r10.f5278c
            Gc.b r5 = r5.f5268d
            java.nio.ByteBuffer r6 = r10.f5277b
            short r6 = r6.getShort()
            r5.f5257d = r6
            int r5 = r10.c()
            r6 = r5 & 128(0x80, float:1.8E-43)
            if (r6 == 0) goto L10a
            r6 = r2
            goto L10b
        L10a:
            r6 = r1
        L10b:
            r7 = r5 & 7
            int r7 = r7 + r2
            double r7 = (double) r7
            double r7 = java.lang.Math.pow(r3, r7)
            int r7 = (int) r7
            Gc.c r8 = r10.f5278c
            Gc.b r8 = r8.f5268d
            r5 = r5 & 64
            if (r5 == 0) goto L11e
            r5 = r2
            goto L11f
        L11e:
            r5 = r1
        L11f:
            r8.f5258e = r5
            if (r6 == 0) goto L12a
            int[] r5 = r10.e(r7)
            r8.f5264k = r5
            goto L12d
        L12a:
            r5 = 0
            r8.f5264k = r5
        L12d:
            Gc.c r5 = r10.f5278c
            Gc.b r5 = r5.f5268d
            java.nio.ByteBuffer r6 = r10.f5277b
            int r6 = r6.position()
            r5.f5263j = r6
            r10.c()
            r10.f()
            boolean r5 = r10.a()
            if (r5 == 0) goto L147
            goto L9b
        L147:
            Gc.c r5 = r10.f5278c
            int r6 = r5.f5267c
            int r6 = r6 + r2
            r5.f5267c = r6
            java.util.ArrayList r6 = r5.f5269e
            Gc.b r5 = r5.f5268d
            r6.add(r5)
            goto L9b
        L157:
            int r5 = r10.c()
            if (r5 == r2) goto L1fc
            r6 = 249(0xf9, float:3.49E-43)
            r7 = 2
            if (r5 == r6) goto L1b9
            r6 = 254(0xfe, float:3.56E-43)
            if (r5 == r6) goto L1b4
            r6 = 255(0xff, float:3.57E-43)
            if (r5 == r6) goto L16f
            r10.f()
            goto L9b
        L16f:
            r10.d()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r6 = r1
        L178:
            byte[] r8 = r10.f5276a
            r9 = 11
            if (r6 >= r9) goto L187
            r8 = r8[r6]
            char r8 = (char) r8
            r5.append(r8)
            int r6 = r6 + 1
            goto L178
        L187:
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "NETSCAPE2.0"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L1af
        L193:
            r10.d()
            r5 = r8[r1]
            if (r5 != r2) goto L1a3
            r5 = r8[r2]
            r5 = r8[r7]
            Gc.c r5 = r10.f5278c
            r5.getClass()
        L1a3:
            int r5 = r10.f5279d
            if (r5 <= 0) goto L9b
            boolean r5 = r10.a()
            if (r5 == 0) goto L193
            goto L9b
        L1af:
            r10.f()
            goto L9b
        L1b4:
            r10.f()
            goto L9b
        L1b9:
            Gc.c r5 = r10.f5278c
            Gc.b r6 = new Gc.b
            r6.<init>()
            r5.f5268d = r6
            r10.c()
            int r5 = r10.c()
            Gc.c r6 = r10.f5278c
            Gc.b r6 = r6.f5268d
            r8 = r5 & 28
            int r8 = r8 >> r7
            r6.f5260g = r8
            if (r8 != 0) goto L1d6
            r6.f5260g = r2
        L1d6:
            r5 = r5 & 1
            if (r5 == 0) goto L1dc
            r5 = r2
            goto L1dd
        L1dc:
            r5 = r1
        L1dd:
            r6.f5259f = r5
            java.nio.ByteBuffer r5 = r10.f5277b
            short r5 = r5.getShort()
            r6 = 10
            if (r5 >= r7) goto L1ea
            r5 = r6
        L1ea:
            Gc.c r7 = r10.f5278c
            Gc.b r7 = r7.f5268d
            int r5 = r5 * r6
            r7.f5262i = r5
            int r5 = r10.c()
            r7.f5261h = r5
            r10.c()
            goto L9b
        L1fc:
            r10.f()
            goto L9b
        L201:
            Gc.c r0 = r10.f5278c
            int r1 = r0.f5267c
            if (r1 >= 0) goto L209
            r0.f5266b = r2
        L209:
            Gc.c r10 = r10.f5278c
            return r10
        L20c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "You must call setData() before parseHeader()"
            r10.<init>(r0)
            throw r10
    }

    public final int c() {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.f5277b     // Catch: java.lang.Exception -> L9
            byte r1 = r0.get()     // Catch: java.lang.Exception -> L9
            r1 = r1 & 255(0xff, float:3.57E-43)
            return r1
        L9:
            Gc.c r1 = r1.f5278c
            r0 = 1
            r1.f5266b = r0
            r1 = 0
            return r1
    }

    public final void d() {
            r4 = this;
            int r0 = r4.c()
            r4.f5279d = r0
            if (r0 <= 0) goto L22
            r0 = 0
        L9:
            int r1 = r4.f5279d     // Catch: java.lang.Exception -> L17
            if (r0 >= r1) goto L22
            int r1 = r1 - r0
            java.nio.ByteBuffer r2 = r4.f5277b     // Catch: java.lang.Exception -> L17
            byte[] r3 = r4.f5276a     // Catch: java.lang.Exception -> L17
            r2.get(r3, r0, r1)     // Catch: java.lang.Exception -> L17
            int r0 = r0 + r1
            goto L9
        L17:
            java.lang.String r0 = "GifHeaderParser"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            Gc.c r4 = r4.f5278c
            r0 = 1
            r4.f5266b = r0
        L22:
            return
    }

    public final int[] e(int r10) {
            r9 = this;
            int r0 = r10 * 3
            byte[] r0 = new byte[r0]
            r1 = 0
            java.nio.ByteBuffer r2 = r9.f5277b     // Catch: java.nio.BufferUnderflowException -> L34
            r2.get(r0)     // Catch: java.nio.BufferUnderflowException -> L34
            r2 = 256(0x100, float:3.59E-43)
            int[] r1 = new int[r2]     // Catch: java.nio.BufferUnderflowException -> L34
            r2 = 0
            r3 = r2
        L10:
            if (r2 >= r10) goto L33
            int r4 = r3 + 1
            r5 = r0[r3]     // Catch: java.nio.BufferUnderflowException -> L34
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r6 = r3 + 2
            r4 = r0[r4]     // Catch: java.nio.BufferUnderflowException -> L34
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r3 = r3 + 3
            r6 = r0[r6]     // Catch: java.nio.BufferUnderflowException -> L34
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r7 = r2 + 1
            int r5 = r5 << 16
            r8 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r5 = r5 | r8
            int r4 = r4 << 8
            r4 = r4 | r5
            r4 = r4 | r6
            r1[r2] = r4     // Catch: java.nio.BufferUnderflowException -> L34
            r2 = r7
            goto L10
        L33:
            return r1
        L34:
            java.lang.String r10 = "GifHeaderParser"
            r0 = 3
            android.util.Log.isLoggable(r10, r0)
            Gc.c r9 = r9.f5278c
            r10 = 1
            r9.f5266b = r10
            return r1
    }

    public final void f() {
            r3 = this;
        L0:
            int r0 = r3.c()
            java.nio.ByteBuffer r1 = r3.f5277b
            int r1 = r1.position()
            int r1 = r1 + r0
            java.nio.ByteBuffer r2 = r3.f5277b
            int r2 = r2.limit()
            int r1 = java.lang.Math.min(r1, r2)
            java.nio.ByteBuffer r2 = r3.f5277b
            r2.position(r1)
            if (r0 > 0) goto L0
            return
    }
}
