package androidx.media3.exoplayer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f31986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f31987c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f31988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f31989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f31990c;

        public a() {
                r3 = this;
                r3.<init>()
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r3.f31988a = r0
                r2 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                r3.f31989b = r2
                r3.f31990c = r0
                return
        }
    }

    public f(androidx.media3.exoplayer.f.a r3) {
            r2 = this;
            r2.<init>()
            long r0 = r3.f31988a
            r2.f31985a = r0
            float r0 = r3.f31989b
            r2.f31986b = r0
            long r0 = r3.f31990c
            r2.f31987c = r0
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.media3.exoplayer.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.media3.exoplayer.f r8 = (androidx.media3.exoplayer.f) r8
            long r3 = r8.f31985a
            long r5 = r7.f31985a
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L25
            float r1 = r7.f31986b
            float r3 = r8.f31986b
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L25
            long r3 = r7.f31987c
            long r7 = r8.f31987c
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 != 0) goto L25
            return r0
        L25:
            return r2
    }

    public final int hashCode() {
            r4 = this;
            long r0 = r4.f31985a
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            float r1 = r4.f31986b
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            long r2 = r4.f31987c
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r4}
            int r4 = java.util.Objects.hash(r4)
            return r4
    }
}
