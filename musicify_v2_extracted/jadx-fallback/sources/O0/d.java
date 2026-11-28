package O0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements O0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14353a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements O0.c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f14354a;

        public a(float r1) {
                r0 = this;
                r0.<init>()
                r0.f14354a = r1
                return
        }

        @Override // O0.c.b
        public final int a(int r1, int r2, O1.n r3) {
                r0 = this;
                int r2 = r2 - r1
                float r1 = (float) r2
                r2 = 1073741824(0x40000000, float:2.0)
                float r1 = r1 / r2
                r2 = 1
                float r2 = (float) r2
                float r0 = r0.f14354a
                float r2 = r2 + r0
                float r2 = r2 * r1
                int r0 = java.lang.Math.round(r2)
                return r0
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof O0.d.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                O0.d$a r4 = (O0.d.a) r4
                float r3 = r3.f14354a
                float r4 = r4.f14354a
                int r3 = java.lang.Float.compare(r3, r4)
                if (r3 == 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                float r0 = r0.f14354a
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Horizontal(bias="
                r0.<init>(r1)
                float r2 = r2.f14354a
                r1 = 41
                java.lang.String r2 = H.C1151a.e(r0, r2, r1)
                return r2
        }
    }

    public d(float r1) {
            r0 = this;
            r0.<init>()
            r0.f14353a = r1
            return
    }

    @Override // O0.c
    public final long a(long r4, long r6, O1.n r8) {
            r3 = this;
            r8 = 32
            long r0 = r6 >> r8
            int r0 = (int) r0
            long r1 = r4 >> r8
            int r1 = (int) r1
            int r0 = r0 - r1
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r1
            int r6 = (int) r6
            long r4 = r4 & r1
            int r4 = (int) r4
            int r6 = r6 - r4
            long r4 = (long) r0
            long r4 = r4 << r8
            long r6 = (long) r6
            long r6 = r6 & r1
            long r4 = r4 | r6
            long r6 = r4 >> r8
            int r6 = (int) r6
            float r6 = (float) r6
            r7 = 1073741824(0x40000000, float:2.0)
            float r6 = r6 / r7
            long r4 = r4 & r1
            int r4 = (int) r4
            float r4 = (float) r4
            float r4 = r4 / r7
            r5 = 1
            float r5 = (float) r5
            float r3 = r3.f14353a
            float r3 = r3 + r5
            float r3 = r3 * r6
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r5 = r5 + r6
            float r5 = r5 * r4
            int r3 = java.lang.Math.round(r3)
            int r4 = java.lang.Math.round(r5)
            long r5 = (long) r3
            long r5 = r5 << r8
            long r3 = (long) r4
            long r3 = r3 & r1
            long r3 = r3 | r5
            return r3
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L1f
        L3:
            boolean r0 = r2 instanceof O0.d
            if (r0 != 0) goto L8
            goto L1d
        L8:
            O0.d r2 = (O0.d) r2
            float r2 = r2.f14353a
            float r1 = r1.f14353a
            int r1 = java.lang.Float.compare(r1, r2)
            if (r1 == 0) goto L15
            goto L1d
        L15:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r1 = java.lang.Float.compare(r1, r1)
            if (r1 == 0) goto L1f
        L1d:
            r1 = 0
            return r1
        L1f:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r1 = this;
            float r1 = r1.f14353a
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 * 31
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BiasAbsoluteAlignment(horizontalBias="
            r0.<init>(r1)
            float r2 = r2.f14353a
            r0.append(r2)
            java.lang.String r2 = ", verticalBias=-1.0)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
