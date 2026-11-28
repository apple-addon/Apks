package X3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f25741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f25742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f25743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.util.Range<java.lang.Double> f25744d;

    public p() {
            r6 = this;
            r6.<init>()
            android.util.Range r0 = new android.util.Range
            r1 = 0
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r4 = 1065353216(0x3f800000, float:1.0)
            double r4 = (double) r4
            double r2 = r2 / r4
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            r0.<init>(r1, r2)
            r6.f25744d = r0
            java.lang.Comparable r0 = r0.getUpper()
            java.lang.Double r0 = (java.lang.Double) r0
            double r0 = r0.doubleValue()
            r6.f25743c = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.f25741a = r0
            r6.f25742b = r0
            return
    }

    public final void a(long r7, long r9) {
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 == 0) goto Ld
            r2 = r4
            goto Le
        Ld:
            r2 = r3
        Le:
            F3.m.n(r2)
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 == 0) goto L16
            r3 = r4
        L16:
            F3.m.n(r3)
            long r2 = r6.f25741a
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 == 0) goto L31
            long r4 = r6.f25742b
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 == 0) goto L31
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 == 0) goto L31
            long r0 = r9 - r4
            double r0 = (double) r0
            long r2 = r7 - r2
            double r2 = (double) r2
            double r0 = r0 / r2
            goto L3d
        L31:
            android.util.Range<java.lang.Double> r0 = r6.f25744d
            java.lang.Comparable r0 = r0.getUpper()
            java.lang.Double r0 = (java.lang.Double) r0
            double r0 = r0.doubleValue()
        L3d:
            android.util.Range<java.lang.Double> r2 = r6.f25744d
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            java.lang.Comparable r0 = r2.clamp(r0)
            java.lang.Double r0 = (java.lang.Double) r0
            double r0 = r0.doubleValue()
            double r2 = r6.f25743c
            r4 = 4605380979056443392(0x3fe99999a0000000, double:0.800000011920929)
            double r2 = r2 * r4
            r4 = 4596373779801702400(0x3fc99999a0000000, double:0.20000000298023224)
            double r0 = r0 * r4
            double r0 = r0 + r2
            r6.f25743c = r0
            r6.f25741a = r7
            r6.f25742b = r9
            return
    }

    public final void b() {
            r2 = this;
            android.util.Range<java.lang.Double> r0 = r2.f25744d
            java.lang.Comparable r0 = r0.getUpper()
            java.lang.Double r0 = (java.lang.Double) r0
            double r0 = r0.doubleValue()
            r2.f25743c = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f25741a = r0
            r2.f25742b = r0
            return
    }

    public final void c(float r7) {
            r6 = this;
            r0 = 0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 <= 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            F3.m.n(r0)
            android.util.Range r0 = new android.util.Range
            r1 = 0
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = (double) r7
            double r2 = r2 / r4
            java.lang.Double r7 = java.lang.Double.valueOf(r2)
            r0.<init>(r1, r7)
            r6.f25744d = r0
            r6.b()
            return
    }
}
