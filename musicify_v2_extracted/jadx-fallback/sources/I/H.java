package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements I.G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6609b;

    public H() {
            r2 = this;
            r2.<init>()
            r0 = 869711765(0x33d6bf95, float:1.0E-7)
            r1 = 1036831949(0x3dcccccd, float:0.1)
            float r1 = java.lang.Math.abs(r1)
            float r0 = java.lang.Math.max(r0, r1)
            r2.f6608a = r0
            r0 = 953267991(0x38d1b717, float:1.0E-4)
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = java.lang.Math.max(r0, r1)
            r1 = -1064933786(0xffffffffc0866666, float:-4.2)
            float r0 = r0 * r1
            r2.f6609b = r0
            return
    }

    @Override // I.G
    public final float a(float r3, float r4, long r5) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r5 = r5 / r0
            float r2 = r2.f6609b
            float r0 = r4 / r2
            float r3 = r3 - r0
            float r4 = r4 / r2
            float r5 = (float) r5
            float r2 = r2 * r5
            r5 = 1148846080(0x447a0000, float:1000.0)
            float r2 = r2 / r5
            double r5 = (double) r2
            double r5 = java.lang.Math.exp(r5)
            float r2 = (float) r5
            float r4 = r4 * r2
            float r4 = r4 + r3
            return r4
    }

    @Override // I.G
    public final float b() {
            r0 = this;
            float r0 = r0.f6608a
            return r0
    }

    @Override // I.G
    public final long c(float r3) {
            r2 = this;
            float r3 = java.lang.Math.abs(r3)
            float r0 = r2.f6608a
            float r0 = r0 / r3
            double r0 = (double) r0
            double r0 = java.lang.Math.log(r0)
            float r3 = (float) r0
            r0 = 1148846080(0x447a0000, float:1000.0)
            float r3 = r3 * r0
            float r2 = r2.f6609b
            float r3 = r3 / r2
            long r2 = (long) r3
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r2 * r0
            return r2
    }

    @Override // I.G
    public final float d(float r5, float r6) {
            r4 = this;
            float r0 = java.lang.Math.abs(r6)
            float r1 = r4.f6608a
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto Lb
            return r5
        Lb:
            float r1 = r1 / r6
            float r0 = java.lang.Math.abs(r1)
            double r0 = (double) r0
            double r0 = java.lang.Math.log(r0)
            float r4 = r4.f6609b
            double r2 = (double) r4
            double r0 = r0 / r2
            r2 = 1000(0x3e8, float:1.401E-42)
            double r2 = (double) r2
            double r0 = r0 * r2
            float r2 = r6 / r4
            float r5 = r5 - r2
            float r6 = r6 / r4
            double r2 = (double) r4
            double r2 = r2 * r0
            r4 = 1148846080(0x447a0000, float:1000.0)
            double r0 = (double) r4
            double r2 = r2 / r0
            double r0 = java.lang.Math.exp(r2)
            float r4 = (float) r0
            float r6 = r6 * r4
            float r6 = r6 + r5
            return r6
    }

    @Override // I.G
    public final float e(long r3, float r5) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 / r0
            float r3 = (float) r3
            r4 = 1148846080(0x447a0000, float:1000.0)
            float r3 = r3 / r4
            float r2 = r2.f6609b
            float r3 = r3 * r2
            double r2 = (double) r3
            double r2 = java.lang.Math.exp(r2)
            float r2 = (float) r2
            float r5 = r5 * r2
            return r5
    }
}
