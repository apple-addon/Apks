package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O1.c f5692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5693c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f5694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f5695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f5696c;

        public a(float r1, float r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.f5694a = r1
                r0.f5695b = r2
                r0.f5696c = r3
                return
        }

        public final boolean equals(java.lang.Object r6) {
                r5 = this;
                r0 = 1
                if (r5 != r6) goto L4
                return r0
            L4:
                boolean r1 = r6 instanceof H.R0.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                H.R0$a r6 = (H.R0.a) r6
                float r1 = r6.f5694a
                float r3 = r5.f5694a
                int r1 = java.lang.Float.compare(r3, r1)
                if (r1 == 0) goto L17
                return r2
            L17:
                float r1 = r5.f5695b
                float r3 = r6.f5695b
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L22
                return r2
            L22:
                long r3 = r5.f5696c
                long r5 = r6.f5696c
                int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r5 == 0) goto L2b
                return r2
            L2b:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f5694a
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                float r2 = r3.f5695b
                int r0 = F9.g.b(r2, r0, r1)
                long r1 = r3.f5696c
                int r3 = java.lang.Long.hashCode(r1)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FlingInfo(initialVelocity="
                r0.<init>(r1)
                float r1 = r3.f5694a
                r0.append(r1)
                java.lang.String r1 = ", distance="
                r0.append(r1)
                float r1 = r3.f5695b
                r0.append(r1)
                java.lang.String r1 = ", duration="
                r0.append(r1)
                long r1 = r3.f5696c
                r0.append(r1)
                r3 = 41
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    public R0(float r1, O1.c r2) {
            r0 = this;
            r0.<init>()
            r0.f5691a = r1
            r0.f5692b = r2
            float r1 = r2.getDensity()
            float r2 = H.S0.f5697a
            r2 = 1136724797(0x43c10b3d, float:386.0878)
            float r1 = r1 * r2
            r2 = 1126170624(0x43200000, float:160.0)
            float r1 = r1 * r2
            r2 = 1062668861(0x3f570a3d, float:0.84)
            float r1 = r1 * r2
            r0.f5693c = r1
            return
    }

    public final H.R0.a a(float r10) {
            r9 = this;
            double r0 = r9.b(r10)
            float r2 = H.S0.f5697a
            double r2 = (double) r2
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r2 - r4
            H.R0$a r6 = new H.R0$a
            float r7 = r9.f5691a
            float r9 = r9.f5693c
            float r7 = r7 * r9
            double r7 = (double) r7
            double r2 = r2 / r4
            double r2 = r2 * r0
            double r2 = java.lang.Math.exp(r2)
            double r2 = r2 * r7
            float r9 = (float) r2
            double r0 = r0 / r4
            double r0 = java.lang.Math.exp(r0)
            r2 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r0 = r0 * r2
            long r0 = (long) r0
            r6.<init>(r10, r9, r0)
            return r6
    }

    public final double b(float r3) {
            r2 = this;
            float[] r0 = H.C1153b.f5735a
            float r0 = r2.f5691a
            float r2 = r2.f5693c
            float r0 = r0 * r2
            r2 = 1051931443(0x3eb33333, float:0.35)
            float r3 = java.lang.Math.abs(r3)
            float r3 = r3 * r2
            double r2 = (double) r3
            double r0 = (double) r0
            double r2 = r2 / r0
            double r2 = java.lang.Math.log(r2)
            return r2
    }
}
