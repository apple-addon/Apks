package V4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V4.b.a f23470e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f23471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.C1093a f23472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.util.SparseBooleanArray f23473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V4.b.d f23474d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements V4.b.c {
        @Override // V4.b.c
        public final boolean a(float[] r4) {
                r3 = this;
                r3 = 2
                r3 = r4[r3]
                r0 = 1064514355(0x3f733333, float:0.95)
                int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                r1 = 0
                if (r0 < 0) goto Lc
                goto L2c
            Lc:
                r0 = 1028443341(0x3d4ccccd, float:0.05)
                int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r3 > 0) goto L14
                goto L2c
            L14:
                r3 = r4[r1]
                r0 = 1092616192(0x41200000, float:10.0)
                int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                r2 = 1
                if (r0 < 0) goto L2d
                r0 = 1108606976(0x42140000, float:37.0)
                int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r3 > 0) goto L2d
                r3 = r4[r2]
                r4 = 1062333317(0x3f51eb85, float:0.82)
                int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                if (r3 > 0) goto L2d
            L2c:
                return r1
            L2d:
                return r2
        }
    }

    /* JADX INFO: renamed from: V4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0244b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Bitmap f23475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f23476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f23477c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f23478d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f23479e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.util.ArrayList f23480f;

        public C0244b(android.graphics.Bitmap r4) {
                r3 = this;
                r3.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.f23476b = r0
                r1 = 16
                r3.f23477c = r1
                r1 = 12544(0x3100, float:1.7578E-41)
                r3.f23478d = r1
                r1 = -1
                r3.f23479e = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r3.f23480f = r1
                boolean r2 = r4.isRecycled()
                if (r2 != 0) goto L48
                V4.b$a r2 = V4.b.f23470e
                r1.add(r2)
                r3.f23475a = r4
                V4.c r3 = V4.c.f23490d
                r0.add(r3)
                V4.c r3 = V4.c.f23491e
                r0.add(r3)
                V4.c r3 = V4.c.f23492f
                r0.add(r3)
                V4.c r3 = V4.c.f23493g
                r0.add(r3)
                V4.c r3 = V4.c.f23494h
                r0.add(r3)
                V4.c r3 = V4.c.f23495i
                r0.add(r3)
                return
            L48:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "Bitmap is not valid"
                r3.<init>(r4)
                throw r3
        }

        public final V4.b a() {
                r24 = this;
                r0 = r24
                android.graphics.Bitmap r1 = r0.f23475a
                if (r1 == 0) goto L1ad
                int r2 = r0.f23478d
                r3 = -4616189618054758400(0xbff0000000000000, double:-1.0)
                if (r2 <= 0) goto L1f
                int r5 = r1.getWidth()
                int r6 = r1.getHeight()
                int r6 = r6 * r5
                if (r6 <= r2) goto L35
                double r2 = (double) r2
                double r4 = (double) r6
                double r2 = r2 / r4
                double r3 = java.lang.Math.sqrt(r2)
                goto L35
            L1f:
                int r2 = r0.f23479e
                if (r2 <= 0) goto L35
                int r5 = r1.getWidth()
                int r6 = r1.getHeight()
                int r5 = java.lang.Math.max(r5, r6)
                if (r5 <= r2) goto L35
                double r2 = (double) r2
                double r4 = (double) r5
                double r3 = r2 / r4
            L35:
                r5 = 0
                int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                r5 = 0
                if (r2 > 0) goto L3e
                r6 = r1
                goto L59
            L3e:
                int r2 = r1.getWidth()
                double r6 = (double) r2
                double r6 = r6 * r3
                double r6 = java.lang.Math.ceil(r6)
                int r2 = (int) r6
                int r6 = r1.getHeight()
                double r6 = (double) r6
                double r6 = r6 * r3
                double r3 = java.lang.Math.ceil(r6)
                int r3 = (int) r3
                android.graphics.Bitmap r2 = android.graphics.Bitmap.createScaledBitmap(r1, r2, r3, r5)
                r6 = r2
            L59:
                V4.a r2 = new V4.a
                int r9 = r6.getWidth()
                int r13 = r6.getHeight()
                int r3 = r9 * r13
                int[] r7 = new int[r3]
                r8 = 0
                r10 = 0
                r11 = 0
                r12 = r9
                r6.getPixels(r7, r8, r9, r10, r11, r12, r13)
                int r3 = r0.f23477c
                java.util.ArrayList r4 = r0.f23480f
                boolean r8 = r4.isEmpty()
                if (r8 == 0) goto L7a
                r4 = 0
                goto L86
            L7a:
                int r8 = r4.size()
                V4.b$c[] r8 = new V4.b.c[r8]
                java.lang.Object[] r4 = r4.toArray(r8)
                V4.b$c[] r4 = (V4.b.c[]) r4
            L86:
                r2.<init>(r7, r3, r4)
                if (r6 == r1) goto L8e
                r6.recycle()
            L8e:
                java.util.ArrayList r1 = r2.f23457c
                V4.b r2 = new V4.b
                java.util.ArrayList r0 = r0.f23476b
                r2.<init>(r1, r0)
                int r1 = r0.size()
                r3 = r5
            L9c:
                android.util.SparseBooleanArray r4 = r2.f23473c
                if (r3 >= r1) goto L1a9
                java.lang.Object r6 = r0.get(r3)
                V4.c r6 = (V4.c) r6
                float[] r7 = r6.f23498c
                int r8 = r7.length
                r10 = 0
                r11 = r5
                r12 = r10
            Lac:
                if (r11 >= r8) goto Lb8
                r13 = r7[r11]
                int r14 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
                if (r14 <= 0) goto Lb5
                float r12 = r12 + r13
            Lb5:
                int r11 = r11 + 1
                goto Lac
            Lb8:
                int r8 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
                if (r8 == 0) goto Lcc
                int r8 = r7.length
                r11 = r5
            Lbe:
                if (r11 >= r8) goto Lcc
                r13 = r7[r11]
                int r14 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
                if (r14 <= 0) goto Lc9
                float r13 = r13 / r12
                r7[r11] = r13
            Lc9:
                int r11 = r11 + 1
                goto Lbe
            Lcc:
                F.a r7 = r2.f23472b
                java.util.ArrayList r8 = r2.f23471a
                int r11 = r8.size()
                r12 = r5
                r14 = r10
                r13 = 0
            Ld7:
                r15 = 1
                if (r12 >= r11) goto L18b
                java.lang.Object r16 = r8.get(r12)
                r17 = r5
                r5 = r16
                V4.b$d r5 = (V4.b.d) r5
                float[] r16 = r5.b()
                r18 = r16[r15]
                float[] r9 = r6.f23496a
                r19 = r9[r17]
                int r19 = (r18 > r19 ? 1 : (r18 == r19 ? 0 : -1))
                if (r19 < 0) goto L179
                r19 = 2
                r20 = r9[r19]
                int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
                if (r18 > 0) goto L179
                r16 = r16[r19]
                r24 = r10
                float[] r10 = r6.f23497b
                r18 = r10[r17]
                int r18 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
                if (r18 < 0) goto L174
                r18 = r10[r19]
                int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
                if (r16 > 0) goto L174
                r16 = r15
                int r15 = r5.f23484d
                boolean r15 = r4.get(r15)
                if (r15 != 0) goto L174
                float[] r15 = r5.b()
                r18 = r0
                V4.b$d r0 = r2.f23474d
                if (r0 == 0) goto L125
                int r0 = r0.f23485e
            L122:
                r20 = r1
                goto L128
            L125:
                r0 = r16
                goto L122
            L128:
                float[] r1 = r6.f23498c
                r21 = r1[r17]
                int r22 = (r21 > r24 ? 1 : (r21 == r24 ? 0 : -1))
                r23 = 1065353216(0x3f800000, float:1.0)
                if (r22 <= 0) goto L141
                r22 = r15[r16]
                r9 = r9[r16]
                float r22 = r22 - r9
                float r9 = java.lang.Math.abs(r22)
                float r9 = r23 - r9
                float r9 = r9 * r21
                goto L143
            L141:
                r9 = r24
            L143:
                r21 = r1[r16]
                int r22 = (r21 > r24 ? 1 : (r21 == r24 ? 0 : -1))
                if (r22 <= 0) goto L157
                r15 = r15[r19]
                r10 = r10[r16]
                float r15 = r15 - r10
                float r10 = java.lang.Math.abs(r15)
                float r23 = r23 - r10
                float r23 = r23 * r21
                goto L159
            L157:
                r23 = r24
            L159:
                r1 = r1[r19]
                int r10 = (r1 > r24 ? 1 : (r1 == r24 ? 0 : -1))
                if (r10 <= 0) goto L166
                int r10 = r5.f23485e
                float r10 = (float) r10
                float r0 = (float) r0
                float r10 = r10 / r0
                float r10 = r10 * r1
                goto L168
            L166:
                r10 = r24
            L168:
                float r9 = r9 + r23
                float r9 = r9 + r10
                if (r13 == 0) goto L171
                int r0 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
                if (r0 <= 0) goto L17f
            L171:
                r13 = r5
                r14 = r9
                goto L17f
            L174:
                r18 = r0
                r20 = r1
                goto L17f
            L179:
                r18 = r0
                r20 = r1
                r24 = r10
            L17f:
                int r12 = r12 + 1
                r10 = r24
                r5 = r17
                r0 = r18
                r1 = r20
                goto Ld7
            L18b:
                r18 = r0
                r20 = r1
                r17 = r5
                r16 = r15
                if (r13 == 0) goto L19c
                int r0 = r13.f23484d
                r1 = r16
                r4.append(r0, r1)
            L19c:
                r7.put(r6, r13)
                int r3 = r3 + 1
                r5 = r17
                r0 = r18
                r1 = r20
                goto L9c
            L1a9:
                r4.clear()
                return r2
            L1ad:
                java.lang.AssertionError r0 = new java.lang.AssertionError
                r0.<init>()
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        boolean a(float[] r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f23482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f23484d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f23485e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f23486f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f23487g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f23488h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float[] f23489i;

        public d(int r2, int r3) {
                r1 = this;
                r1.<init>()
                int r0 = android.graphics.Color.red(r2)
                r1.f23481a = r0
                int r0 = android.graphics.Color.green(r2)
                r1.f23482b = r0
                int r0 = android.graphics.Color.blue(r2)
                r1.f23483c = r0
                r1.f23484d = r2
                r1.f23485e = r3
                return
        }

        public final void a() {
                r8 = this;
                boolean r0 = r8.f23486f
                if (r0 != 0) goto L60
                r0 = -1
                int r1 = r8.f23484d
                r2 = 1083179008(0x40900000, float:4.5)
                int r3 = p272n2.a.f(r2, r0, r1)
                r4 = 1077936128(0x40400000, float:3.0)
                int r5 = p272n2.a.f(r4, r0, r1)
                r6 = 1
                if (r3 == r0) goto L27
                if (r5 == r0) goto L27
                int r1 = p272n2.a.i(r0, r3)
                r8.f23488h = r1
                int r0 = p272n2.a.i(r0, r5)
                r8.f23487g = r0
                r8.f23486f = r6
                return
            L27:
                r7 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                int r2 = p272n2.a.f(r2, r7, r1)
                int r1 = p272n2.a.f(r4, r7, r1)
                if (r2 == r0) goto L44
                if (r1 == r0) goto L44
                int r0 = p272n2.a.i(r7, r2)
                r8.f23488h = r0
                int r0 = p272n2.a.i(r7, r1)
                r8.f23487g = r0
                r8.f23486f = r6
                return
            L44:
                if (r3 == r0) goto L4b
                int r2 = p272n2.a.i(r0, r3)
                goto L4f
            L4b:
                int r2 = p272n2.a.i(r7, r2)
            L4f:
                r8.f23488h = r2
                if (r5 == r0) goto L58
                int r0 = p272n2.a.i(r0, r5)
                goto L5c
            L58:
                int r0 = p272n2.a.i(r7, r1)
            L5c:
                r8.f23487g = r0
                r8.f23486f = r6
            L60:
                return
        }

        public final float[] b() {
                r4 = this;
                float[] r0 = r4.f23489i
                if (r0 != 0) goto L9
                r0 = 3
                float[] r0 = new float[r0]
                r4.f23489i = r0
            L9:
                int r0 = r4.f23483c
                float[] r1 = r4.f23489i
                int r2 = r4.f23481a
                int r3 = r4.f23482b
                p272n2.a.a(r2, r3, r0, r1)
                float[] r4 = r4.f23489i
                return r4
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L1f
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<V4.b$d> r3 = V4.b.d.class
                if (r3 == r2) goto L10
                goto L1f
            L10:
                V4.b$d r5 = (V4.b.d) r5
                int r2 = r4.f23485e
                int r3 = r5.f23485e
                if (r2 != r3) goto L1f
                int r4 = r4.f23484d
                int r5 = r5.f23484d
                if (r4 != r5) goto L1f
                return r0
            L1f:
                return r1
        }

        public final int hashCode() {
                r1 = this;
                int r0 = r1.f23484d
                int r0 = r0 * 31
                int r1 = r1.f23485e
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.Class<V4.b$d> r1 = V4.b.d.class
                java.lang.String r1 = r1.getSimpleName()
                r0.<init>(r1)
                java.lang.String r1 = " [RGB: #"
                r0.append(r1)
                int r1 = r2.f23484d
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = "] [HSL: "
                r0.append(r1)
                float[] r1 = r2.b()
                java.lang.String r1 = java.util.Arrays.toString(r1)
                r0.append(r1)
                java.lang.String r1 = "] [Population: "
                r0.append(r1)
                int r1 = r2.f23485e
                r0.append(r1)
                java.lang.String r1 = "] [Title Text: #"
                r0.append(r1)
                r2.a()
                int r1 = r2.f23487g
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = "] [Body Text: #"
                r0.append(r1)
                r2.a()
                int r2 = r2.f23488h
                java.lang.String r2 = java.lang.Integer.toHexString(r2)
                r0.append(r2)
                r2 = 93
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    static {
            V4.b$a r0 = new V4.b$a
            r0.<init>()
            V4.b.f23470e = r0
            return
    }

    public b(java.util.ArrayList r6, java.util.ArrayList r7) {
            r5 = this;
            r5.<init>()
            r5.f23471a = r6
            android.util.SparseBooleanArray r7 = new android.util.SparseBooleanArray
            r7.<init>()
            r5.f23473c = r7
            F.a r7 = new F.a
            r7.<init>()
            r5.f23472b = r7
            int r7 = r6.size()
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = 0
            r2 = 0
        L1b:
            if (r2 >= r7) goto L2c
            java.lang.Object r3 = r6.get(r2)
            V4.b$d r3 = (V4.b.d) r3
            int r4 = r3.f23485e
            if (r4 <= r0) goto L29
            r1 = r3
            r0 = r4
        L29:
            int r2 = r2 + 1
            goto L1b
        L2c:
            r5.f23474d = r1
            return
    }
}
