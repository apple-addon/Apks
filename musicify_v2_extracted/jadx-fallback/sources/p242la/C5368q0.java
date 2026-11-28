package p242la;

/* JADX INFO: renamed from: la.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5368q0 extends V0.d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f64135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f64136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f64137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f64138f;

    public C5368q0(float r1, float r2, java.util.ArrayList r3, java.util.ArrayList r4) {
            r0 = this;
            r0.f64135c = r1
            r0.f64136d = r2
            r0.f64137e = r3
            r0.f64138f = r4
            r0.<init>()
            return
    }

    @Override // V0.d0
    public final android.graphics.Shader b(long r10) {
            r9 = this;
            r0 = 32
            long r1 = r10 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r2 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 * r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = r10 & r3
            int r10 = (int) r10
            float r11 = java.lang.Float.intBitsToFloat(r10)
            float r5 = r9.f64135c
            float r11 = r11 * r5
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r5 = (long) r1
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            long r7 = (long) r11
            long r0 = r5 << r0
            long r3 = r3 & r7
            long r0 = r0 | r3
            float r10 = java.lang.Float.intBitsToFloat(r10)
            float r11 = r9.f64136d
            float r10 = r10 * r11
            r11 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r3 >= 0) goto L39
            r10 = r11
        L39:
            java.util.ArrayList r3 = r9.f64137e
            java.util.ArrayList r9 = r9.f64138f
            android.graphics.RadialGradient r9 = Qd.b.e(r10, r0, r9, r3)
            android.graphics.Matrix r10 = new android.graphics.Matrix
            r10.<init>()
            r10.setScale(r2, r11)
            r9.setLocalMatrix(r10)
            return r9
    }
}
