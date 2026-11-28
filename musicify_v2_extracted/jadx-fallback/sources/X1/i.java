package X1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends X1.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f25447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f25448e;

    @Override // X1.c
    public final double a(double r12) {
            r11 = this;
            double r0 = r11.f25448e
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            double r3 = r11.f25447d
            if (r2 >= 0) goto Lf
            double r5 = r0 * r12
            double r0 = r0 - r12
            double r0 = r0 * r3
            double r0 = r0 + r12
            double r5 = r5 / r0
            return r5
        Lf:
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = r5 - r0
            double r9 = r12 - r5
            double r9 = r9 * r7
            double r5 = r5 - r12
            double r0 = r0 - r12
            double r0 = r0 * r3
            double r5 = r5 - r0
            double r9 = r9 / r5
            return r9
    }

    @Override // X1.c
    public final double b(double r12) {
            r11 = this;
            double r0 = r11.f25448e
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            double r3 = r11.f25447d
            if (r2 >= 0) goto L11
            double r5 = r3 * r0
            double r5 = r5 * r0
            double r0 = r0 - r12
            double r0 = r0 * r3
            double r0 = r0 + r12
            double r0 = r0 * r0
            double r5 = r5 / r0
            return r5
        L11:
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = r0 - r5
            double r9 = r7 * r3
            double r9 = r9 * r7
            double r2 = -r3
            double r0 = r0 - r12
            double r0 = r0 * r2
            double r0 = r0 - r12
            double r0 = r0 + r5
            double r0 = r0 * r0
            double r9 = r9 / r0
            return r9
    }
}
