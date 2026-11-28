package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d1 implements I.G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H.R0 f5784a;

    public d1(O1.c r3) {
            r2 = this;
            r2.<init>()
            H.R0 r0 = new H.R0
            float r1 = H.e1.f5788a
            r0.<init>(r1, r3)
            r2.f5784a = r0
            return
    }

    @Override // I.G
    public final float a(float r5, float r6, long r7) {
            r4 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r7 = r7 / r0
            H.R0 r4 = r4.f5784a
            H.R0$a r4 = r4.a(r6)
            r0 = 0
            long r2 = r4.f5696c
            int r6 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r6 <= 0) goto L16
            float r6 = (float) r7
            float r7 = (float) r2
            float r6 = r6 / r7
            goto L18
        L16:
            r6 = 1065353216(0x3f800000, float:1.0)
        L18:
            float r7 = r4.f5694a
            float r7 = java.lang.Math.signum(r7)
            float r4 = r4.f5695b
            float r7 = r7 * r4
            H.b$a r4 = H.C1153b.a(r6)
            float r4 = r4.f5736a
            float r7 = r7 * r4
            float r7 = r7 + r5
            return r7
    }

    @Override // I.G
    public final float b() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // I.G
    public final long c(float r5) {
            r4 = this;
            H.R0 r4 = r4.f5784a
            double r4 = r4.b(r5)
            float r0 = H.S0.f5697a
            double r0 = (double) r0
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 - r2
            double r4 = r4 / r0
            double r4 = java.lang.Math.exp(r4)
            r0 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r4 = r4 * r0
            long r4 = (long) r4
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r4 * r0
            return r4
    }

    @Override // I.G
    public final float d(float r9, float r10) {
            r8 = this;
            H.R0 r8 = r8.f5784a
            double r0 = r8.b(r10)
            float r2 = H.S0.f5697a
            double r2 = (double) r2
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r2 - r4
            float r6 = r8.f5691a
            float r8 = r8.f5693c
            float r6 = r6 * r8
            double r6 = (double) r6
            double r2 = r2 / r4
            double r2 = r2 * r0
            double r0 = java.lang.Math.exp(r2)
            double r0 = r0 * r6
            float r8 = (float) r0
            float r10 = java.lang.Math.signum(r10)
            float r10 = r10 * r8
            float r10 = r10 + r9
            return r10
    }

    @Override // I.G
    public final float e(long r5, float r7) {
            r4 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r5 = r5 / r0
            H.R0 r4 = r4.f5784a
            H.R0$a r4 = r4.a(r7)
            r0 = 0
            long r2 = r4.f5696c
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 <= 0) goto L16
            float r5 = (float) r5
            float r6 = (float) r2
            float r5 = r5 / r6
            goto L18
        L16:
            r5 = 1065353216(0x3f800000, float:1.0)
        L18:
            H.b$a r5 = H.C1153b.a(r5)
            float r6 = r4.f5694a
            float r6 = java.lang.Math.signum(r6)
            float r5 = r5.f5737b
            float r6 = r6 * r5
            float r4 = r4.f5695b
            float r6 = r6 * r4
            float r4 = (float) r2
            float r6 = r6 / r4
            r4 = 1148846080(0x447a0000, float:1000.0)
            float r6 = r6 * r4
            return r6
    }
}
