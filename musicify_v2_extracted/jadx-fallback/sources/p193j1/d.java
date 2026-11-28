package p193j1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f59987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j1.d.a f59988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p193j1.a[] f59990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f59991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f59992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f59993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f59994h;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<j1.d.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ j1.d.a[] $VALUES = null;
        public static final j1.d.a Impulse = null;
        public static final j1.d.a Lsq2 = null;

        static {
                j1.d$a r0 = new j1.d$a
                java.lang.String r1 = "Lsq2"
                r2 = 0
                r0.<init>(r1, r2)
                j1.d.a.Lsq2 = r0
                j1.d$a r1 = new j1.d$a
                java.lang.String r2 = "Impulse"
                r3 = 1
                r1.<init>(r2, r3)
                j1.d.a.Impulse = r1
                j1.d$a[] r0 = new j1.d.a[]{r0, r1}
                j1.d.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                j1.d.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static j1.d.a valueOf(java.lang.String r1) {
                java.lang.Class<j1.d$a> r0 = j1.d.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                j1.d$a r1 = (j1.d.a) r1
                return r1
        }

        public static j1.d.a[] values() {
                j1.d$a[] r0 = j1.d.a.$VALUES
                java.lang.Object r0 = r0.clone()
                j1.d$a[] r0 = (j1.d.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59995a = null;

        static {
                j1.d$a[] r0 = j1.d.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                j1.d$a r1 = j1.d.a.Impulse     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                j1.d$a r1 = j1.d.a.Lsq2     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                j1.d.b.f59995a = r0
                return
        }
    }

    public d() {
            r2 = this;
            r0 = 1
            j1.d$a r1 = j1.d.a.Impulse
            r2.<init>(r0, r1)
            return
    }

    public d(boolean r3, j1.d.a r4) {
            r2 = this;
            r2.<init>()
            r2.f59987a = r3
            r2.f59988b = r4
            if (r3 == 0) goto L1a
            j1.d$a r3 = j1.d.a.Lsq2
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L12
            goto L1a
        L12:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Lsq2 not (yet) supported for differential axes"
            r2.<init>(r3)
            throw r2
        L1a:
            int[] r3 = j1.d.b.f59995a
            int r4 = r4.ordinal()
            r3 = r3[r4]
            r4 = 1
            r0 = 3
            r1 = 2
            if (r3 == r4) goto L31
            if (r3 != r1) goto L2b
            r1 = r0
            goto L31
        L2b:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L31:
            r2.f59989c = r1
            r3 = 20
            j1.a[] r4 = new p193j1.a[r3]
            r2.f59990d = r4
            float[] r4 = new float[r3]
            r2.f59992f = r4
            float[] r3 = new float[r3]
            r2.f59993g = r3
            float[] r3 = new float[r0]
            r2.f59994h = r3
            return
    }

    public final void a(long r3, float r5) {
            r2 = this;
            int r0 = r2.f59991e
            int r0 = r0 + 1
            int r0 = r0 % 20
            r2.f59991e = r0
            j1.a[] r2 = r2.f59990d
            r1 = r2[r0]
            if (r1 != 0) goto L1a
            j1.a r1 = new j1.a
            r1.<init>()
            r1.f59980a = r3
            r1.f59981b = r5
            r2[r0] = r1
            return
        L1a:
            r1.f59980a = r3
            r1.f59981b = r5
            return
    }

    public final float b(float r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 <= 0) goto La
            goto L1b
        La:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "maximumVelocity should be a positive value. You specified="
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            p234l1.a.b(r3)
        L1b:
            int r3 = r0.f59991e
            j1.a[] r4 = r0.f59990d
            r5 = r4[r3]
            if (r5 != 0) goto L28
            r0 = r2
            r16 = r0
            goto Lfb
        L28:
            r6 = 0
            r7 = r5
        L2a:
            r8 = r4[r3]
            boolean r10 = r0.f59987a
            j1.d$a r11 = r0.f59988b
            float[] r12 = r0.f59992f
            float[] r13 = r0.f59993g
            if (r8 != 0) goto L3c
            r16 = r2
            r18 = r10
            r15 = 1
            goto L80
        L3c:
            long r14 = r5.f59980a
            r16 = r2
            r17 = r3
            long r2 = r8.f59980a
            long r14 = r14 - r2
            float r14 = (float) r14
            r18 = r10
            r15 = 1
            long r9 = r7.f59980a
            long r2 = r2 - r9
            long r2 = java.lang.Math.abs(r2)
            float r2 = (float) r2
            j1.d$a r3 = j1.d.a.Lsq2
            if (r11 == r3) goto L5a
            if (r18 == 0) goto L58
            goto L5a
        L58:
            r7 = r5
            goto L5b
        L5a:
            r7 = r8
        L5b:
            r3 = 1120403456(0x42c80000, float:100.0)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 > 0) goto L80
            r3 = 1109393408(0x42200000, float:40.0)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L68
            goto L80
        L68:
            float r2 = r8.f59981b
            r12[r6] = r2
            float r2 = -r14
            r13[r6] = r2
            r2 = 20
            if (r17 != 0) goto L75
            r3 = r2
            goto L77
        L75:
            r3 = r17
        L77:
            int r3 = r3 - r15
            int r6 = r6 + 1
            if (r6 < r2) goto L7d
            goto L80
        L7d:
            r2 = r16
            goto L2a
        L80:
            int r2 = r0.f59989c
            if (r6 < r2) goto Lf9
            int[] r2 = j1.d.b.f59995a
            int r3 = r11.ordinal()
            r2 = r2[r3]
            r3 = 2
            if (r2 == r15) goto La2
            if (r2 != r3) goto L9c
            float[] r0 = r0.f59994h     // Catch: java.lang.IllegalArgumentException -> L99
            com.apple.android.music.library3.librarypin.p.m(r13, r12, r6, r0)     // Catch: java.lang.IllegalArgumentException -> L99
            r0 = r0[r15]     // Catch: java.lang.IllegalArgumentException -> L99
            goto Lf4
        L99:
            r0 = r16
            goto Lf4
        L9c:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        La2:
            int r6 = r6 - r15
            r0 = r13[r6]
            r2 = r6
            r4 = r16
        La8:
            if (r2 <= 0) goto Le3
            int r5 = r2 + (-1)
            r7 = r13[r5]
            int r8 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r8 != 0) goto Lb3
            goto Ldf
        Lb3:
            if (r18 == 0) goto Lb9
            r5 = r12[r5]
            float r5 = -r5
            goto Lbf
        Lb9:
            r8 = r12[r2]
            r5 = r12[r5]
            float r5 = r8 - r5
        Lbf:
            float r0 = r0 - r7
            float r5 = r5 / r0
            float r0 = java.lang.Math.signum(r4)
            float r8 = (float) r3
            float r9 = java.lang.Math.abs(r4)
            float r9 = r9 * r8
            double r8 = (double) r9
            double r8 = java.lang.Math.sqrt(r8)
            float r8 = (float) r8
            float r0 = r0 * r8
            float r0 = r5 - r0
            float r5 = java.lang.Math.abs(r5)
            float r5 = r5 * r0
            float r4 = r4 + r5
            if (r2 != r6) goto Ldf
            r0 = 1056964608(0x3f000000, float:0.5)
            float r4 = r4 * r0
        Ldf:
            int r2 = r2 + (-1)
            r0 = r7
            goto La8
        Le3:
            float r0 = java.lang.Math.signum(r4)
            float r2 = (float) r3
            float r3 = java.lang.Math.abs(r4)
            float r3 = r3 * r2
            double r2 = (double) r3
            double r2 = java.lang.Math.sqrt(r2)
            float r2 = (float) r2
            float r0 = r0 * r2
        Lf4:
            r2 = 1000(0x3e8, float:1.401E-42)
            float r2 = (float) r2
            float r0 = r0 * r2
            goto Lfb
        Lf9:
            r0 = r16
        Lfb:
            int r2 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r2 != 0) goto L100
            goto L106
        L100:
            boolean r2 = java.lang.Float.isNaN(r0)
            if (r2 == 0) goto L109
        L106:
            r2 = r16
            goto L11a
        L109:
            int r2 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r2 <= 0) goto L114
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 <= 0) goto L112
            r0 = r1
        L112:
            r2 = r0
            goto L11a
        L114:
            float r1 = -r1
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 >= 0) goto L112
            r2 = r1
        L11a:
            return r2
    }
}
