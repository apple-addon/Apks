package p410u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i extends kotlin.jvm.internal.C5267k implements p308oi.l<java.lang.Float, java.lang.Float> {
    @Override // p308oi.l
    public final java.lang.Float invoke(java.lang.Float r8) {
            r7 = this;
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            java.lang.Object r7 = r7.receiver
            u0.m r7 = (p410u0.m) r7
            boolean r0 = r7.b()
            r1 = 0
            if (r0 == 0) goto L12
            goto L73
        L12:
            z0.z0 r0 = r7.f76383f
            float r2 = r0.a()
            float r2 = r2 + r8
            int r8 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r8 >= 0) goto L1e
            r2 = r1
        L1e:
            float r8 = r0.a()
            float r8 = r2 - r8
            r0.o(r2)
            float r0 = r7.a()
            z0.z0 r2 = r7.f76384g
            float r3 = r2.a()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 > 0) goto L3a
            float r0 = r7.a()
            goto L6d
        L3a:
            float r0 = r7.a()
            float r3 = r2.a()
            float r0 = r0 / r3
            float r0 = java.lang.Math.abs(r0)
            r3 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 - r3
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 >= 0) goto L4f
            goto L50
        L4f:
            r1 = r0
        L50:
            r0 = 1073741824(0x40000000, float:2.0)
            int r3 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r3 <= 0) goto L57
            r1 = r0
        L57:
            double r3 = (double) r1
            r0 = 2
            double r5 = (double) r0
            double r3 = java.lang.Math.pow(r3, r5)
            float r0 = (float) r3
            r3 = 4
            float r3 = (float) r3
            float r0 = r0 / r3
            float r1 = r1 - r0
            float r0 = r2.a()
            float r0 = r0 * r1
            float r1 = r2.a()
            float r0 = r0 + r1
        L6d:
            z0.z0 r7 = r7.f76382e
            r7.o(r0)
            r1 = r8
        L73:
            java.lang.Float r7 = java.lang.Float.valueOf(r1)
            return r7
    }
}
