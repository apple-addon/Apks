package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Ic.d, Re.Q, Xc.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Oc.c f14928b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14929a;

    public /* synthetic */ c(int r1) {
            r0 = this;
            r0.f14929a = r1
            r0.<init>()
            return
    }

    public static final boolean d(p173i1.x r1) {
            boolean r0 = r1.b()
            if (r0 != 0) goto L10
            boolean r0 = r1.f59538h
            if (r0 != 0) goto L10
            boolean r1 = r1.f59534d
            if (r1 == 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public static final boolean e(p173i1.x r1) {
            boolean r0 = r1.f59538h
            if (r0 != 0) goto La
            boolean r1 = r1.f59534d
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public static final boolean f(p173i1.x r1) {
            boolean r0 = r1.b()
            if (r0 != 0) goto L10
            boolean r0 = r1.f59538h
            if (r0 == 0) goto L10
            boolean r1 = r1.f59534d
            if (r1 != 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public static final boolean g(p173i1.x r1) {
            boolean r0 = r1.f59538h
            if (r0 == 0) goto La
            boolean r1 = r1.f59534d
            if (r1 != 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public static final p243lb.a h() {
            java.lang.Class<lb.a> r0 = p243lb.a.class
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            monitor-enter(r0)
            lb.a r1 = p243lb.a.f64288f     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L17
            lb.a r1 = new lb.a     // Catch: java.lang.Throwable -> L15
            r1.<init>()     // Catch: java.lang.Throwable -> L15
            p243lb.a.f64288f = r1     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r1 = move-exception
            goto L26
        L17:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L15
            monitor-exit(r0)
            lb.a r0 = p243lb.a.f64288f
            if (r0 == 0) goto L1f
            return r0
        L1f:
            java.lang.String r0 = "sEnvironmentInstance"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
        L26:
            monitor-exit(r0)
            throw r1
    }

    public static int i(int r1, int r2) {
            r0 = -12
            if (r1 > r0) goto Ld
            r0 = -65
            if (r2 <= r0) goto L9
            goto Ld
        L9:
            int r2 = r2 << 8
            r1 = r1 ^ r2
            return r1
        Ld:
            r1 = -1
            return r1
    }

    public static int j(byte[] r5, int r6, int r7) {
            int r0 = r6 + (-1)
            r0 = r5[r0]
            int r7 = r7 - r6
            r1 = -1
            r2 = -12
            if (r7 == 0) goto L33
            r3 = 1
            if (r7 == r3) goto L2c
            r4 = 2
            if (r7 != r4) goto L26
            r7 = r5[r6]
            int r6 = r6 + r3
            r5 = r5[r6]
            if (r0 > r2) goto L25
            r6 = -65
            if (r7 > r6) goto L25
            if (r5 <= r6) goto L1e
            goto L25
        L1e:
            int r6 = r7 << 8
            r6 = r6 ^ r0
            int r5 = r5 << 16
            r5 = r5 ^ r6
            return r5
        L25:
            return r1
        L26:
            java.lang.AssertionError r5 = new java.lang.AssertionError
            r5.<init>()
            throw r5
        L2c:
            r5 = r5[r6]
            int r5 = i(r0, r5)
            return r5
        L33:
            if (r0 <= r2) goto L36
            return r1
        L36:
            return r0
    }

    public static final boolean k(p173i1.x r10, long r11, long r13) {
            int r0 = r10.f59539i
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            long r3 = r10.f59533c
            r10 = 32
            long r5 = r3 >> r10
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r6
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            long r8 = r13 >> r10
            int r4 = (int) r8
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r0 = (float) r0
            float r4 = r4 * r0
            long r8 = r11 >> r10
            int r10 = (int) r8
            float r10 = (float) r10
            float r10 = r10 + r4
            long r13 = r13 & r6
            int r13 = (int) r13
            float r13 = java.lang.Float.intBitsToFloat(r13)
            float r13 = r13 * r0
            long r11 = r11 & r6
            int r11 = (int) r11
            float r11 = (float) r11
            float r11 = r11 + r13
            float r12 = -r4
            int r12 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r12 >= 0) goto L3f
            r12 = r2
            goto L40
        L3f:
            r12 = r1
        L40:
            int r10 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r10 <= 0) goto L46
            r10 = r2
            goto L47
        L46:
            r10 = r1
        L47:
            r10 = r10 | r12
            float r12 = -r13
            int r12 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r12 >= 0) goto L4f
            r12 = r2
            goto L50
        L4f:
            r12 = r1
        L50:
            r10 = r10 | r12
            int r11 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r11 <= 0) goto L56
            r1 = r2
        L56:
            r10 = r10 | r1
            return r10
    }

    public static int l(byte[] r7, int r8, int r9) {
        L0:
            if (r8 >= r9) goto L9
            r0 = r7[r8]
            if (r0 < 0) goto L9
            int r8 = r8 + 1
            goto L0
        L9:
            r0 = 0
            if (r8 < r9) goto Ld
            return r0
        Ld:
            if (r8 < r9) goto L10
            return r0
        L10:
            int r1 = r8 + 1
            r2 = r7[r8]
            if (r2 >= 0) goto L76
            r3 = -32
            r4 = -65
            if (r2 >= r3) goto L2a
            if (r1 < r9) goto L1f
            return r2
        L1f:
            r3 = -62
            if (r2 < r3) goto L74
            int r8 = r8 + 2
            r1 = r7[r1]
            if (r1 <= r4) goto Ld
            goto L74
        L2a:
            r5 = -16
            if (r2 >= r5) goto L50
            int r5 = r9 + (-1)
            if (r1 < r5) goto L37
            int r7 = j(r7, r1, r9)
            return r7
        L37:
            int r5 = r8 + 2
            r1 = r7[r1]
            if (r1 > r4) goto L74
            r6 = -96
            if (r2 != r3) goto L43
            if (r1 < r6) goto L74
        L43:
            r3 = -19
            if (r2 != r3) goto L49
            if (r1 >= r6) goto L74
        L49:
            int r8 = r8 + 3
            r1 = r7[r5]
            if (r1 <= r4) goto Ld
            goto L74
        L50:
            int r3 = r9 + (-2)
            if (r1 < r3) goto L59
            int r7 = j(r7, r1, r9)
            return r7
        L59:
            int r3 = r8 + 2
            r1 = r7[r1]
            if (r1 > r4) goto L74
            int r2 = r2 << 28
            int r1 = r1 + 112
            int r1 = r1 + r2
            int r1 = r1 >> 30
            if (r1 != 0) goto L74
            int r1 = r8 + 3
            r2 = r7[r3]
            if (r2 > r4) goto L74
            int r8 = r8 + 4
            r1 = r7[r1]
            if (r1 <= r4) goto Ld
        L74:
            r7 = -1
            return r7
        L76:
            r8 = r1
            goto Ld
    }

    public static final long m(p173i1.x r4, boolean r5) {
            long r0 = r4.f59537g
            long r2 = r4.f59533c
            long r0 = U0.c.e(r2, r0)
            if (r5 != 0) goto L13
            boolean r4 = r4.b()
            if (r4 == 0) goto L13
            r4 = 0
            return r4
        L13:
            return r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            int r0 = r0.f14929a
            switch(r0) {
                case 1: goto L12;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r0 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.L4 r0 = (com.google.android.gms.internal.measurement.L4) r0
            java.lang.String r0 = r0.O()
            return r0
        L12:
            com.google.android.gms.internal.measurement.O4 r0 = com.google.android.gms.internal.measurement.O4.f53576b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.R4 r0 = (com.google.android.gms.internal.measurement.R4) r0
            boolean r0 = r0.a()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // Ic.d
    public boolean c(java.lang.Object r1, java.io.File r2, Ic.i r3) {
            r0 = this;
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
            p103ed.a.d(r1, r2)     // Catch: java.io.IOException -> L7
            r0 = 1
            return r0
        L7:
            java.lang.String r0 = "ByteBufferEncoder"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            r0 = 0
            return r0
    }
}
