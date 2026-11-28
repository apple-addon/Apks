package K;

/* JADX INFO: renamed from: K.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1531e0 {
    public static float a(android.widget.EdgeEffect r8, float r9, float r10, O1.c r11) {
            float r0 = K.C1533f0.f9670a
            r0 = 1136724797(0x43c10b3d, float:386.0878)
            float r11 = r11.getDensity()
            float r11 = r11 * r0
            r0 = 1126170624(0x43200000, float:160.0)
            float r11 = r11 * r0
            r0 = 1062668861(0x3f570a3d, float:0.84)
            float r11 = r11 * r0
            double r0 = (double) r11
            r11 = 1051931443(0x3eb33333, float:0.35)
            float r2 = java.lang.Math.abs(r9)
            float r2 = r2 * r11
            double r2 = (double) r2
            float r11 = K.C1533f0.f9670a
            double r4 = (double) r11
            double r4 = r4 * r0
            double r2 = r2 / r4
            double r0 = java.lang.Math.log(r2)
            double r2 = K.C1533f0.f9671b
            double r6 = K.C1533f0.f9672c
            double r2 = r2 / r6
            double r2 = r2 * r0
            double r0 = java.lang.Math.exp(r2)
            double r0 = r0 * r4
            float r11 = (float) r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 0
            r2 = 31
            if (r0 < r2) goto L3c
            float r3 = K.C1561u.b(r8)
            goto L3d
        L3c:
            r3 = r1
        L3d:
            float r3 = r3 * r10
            int r10 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r10 > 0) goto L56
            int r10 = p347qi.a.b(r9)
            if (r0 < r2) goto L4c
            r8.onAbsorb(r10)
            return r9
        L4c:
            boolean r11 = r8.isFinished()
            if (r11 == 0) goto L55
            r8.onAbsorb(r10)
        L55:
            return r9
        L56:
            return r1
    }
}
