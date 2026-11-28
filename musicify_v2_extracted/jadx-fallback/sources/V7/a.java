package V7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends Bf.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.List<java.lang.Float> f23510d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.List<java.lang.Float> f23511e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f23512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f23513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23514c;

    static {
            r0 = 1059481190(0x3f266666, float:0.65)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 0
            java.lang.Float r2 = java.lang.Float.valueOf(r1)
            r3 = 1058642330(0x3f19999a, float:0.6)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r4 = 1064514355(0x3f733333, float:0.95)
            java.lang.Float r5 = java.lang.Float.valueOf(r4)
            java.lang.Float[] r0 = new java.lang.Float[]{r0, r2, r3, r5}
            java.util.List r0 = p042bi.o.t(r0)
            V7.a.f23510d = r0
            r0 = 1061158912(0x3f400000, float:0.75)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r2 = 1060487823(0x3f35c28f, float:0.71)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Float r3 = java.lang.Float.valueOf(r4)
            java.lang.Float[] r0 = new java.lang.Float[]{r0, r1, r2, r3}
            java.util.List r0 = p042bi.o.t(r0)
            V7.a.f23511e = r0
            return
    }

    public a(float r1, float r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f23512a = r1
            r0.f23513b = r2
            r0.f23514c = r3
            return
    }

    @Override // Bf.f
    public final void a(float r14, float r15, float r16, Bf.m r17) {
            r13 = this;
            r0 = r17
            java.lang.String r1 = "shapePath"
            kotlin.jvm.internal.l.g(r0, r1)
            float r1 = r13.f23513b
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L10
            r5 = r15
            goto L11
        L10:
            r5 = r1
        L11:
            boolean r1 = r13.f23514c
            if (r1 == 0) goto L1a
            r3 = 1073095901(0x3ff624dd, float:1.923)
        L18:
            r7 = r3
            goto L1d
        L1a:
            r3 = 1067450368(0x3fa00000, float:1.25)
            goto L18
        L1d:
            if (r1 == 0) goto L22
            java.util.List<java.lang.Float> r1 = V7.a.f23511e
            goto L24
        L22:
            java.util.List<java.lang.Float> r1 = V7.a.f23510d
        L24:
            r3 = 0
            java.lang.Object r3 = r1.get(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            float r8 = r3.floatValue()
            r3 = 1
            java.lang.Object r3 = r1.get(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r4 = 2
            java.lang.Object r4 = r1.get(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            float r9 = r4.floatValue()
            r4 = 3
            java.lang.Object r1 = r1.get(r4)
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r13 = r13.f23512a
            float r4 = r7 * r13
            float r4 = r5 - r4
            r0.e(r4, r2)
            float r6 = -r13
            float r6 = r6 * r16
            float r10 = r5 - r4
            float r11 = r6 - r2
            float r12 = r8 * r10
            float r12 = r12 + r4
            float r3 = r3 * r11
            float r3 = r3 + r2
            float r10 = r10 * r9
            float r10 = r10 + r4
            float r1 = r1 * r11
            float r2 = r2 + r1
            r4 = r2
            r2 = r3
            r3 = r10
            r1 = r12
            r0.d(r1, r2, r3, r4, r5, r6)
            float r7 = r7 * r13
            float r7 = r7 + r5
            float r13 = r7 - r5
            float r9 = r9 * r13
            float r0 = -r9
            float r1 = r0 + r7
            float r8 = r8 * r13
            float r13 = -r8
            float r3 = r13 + r7
            r6 = 0
            r0 = r4
            r4 = r2
            r2 = r0
            r0 = r17
            r5 = r7
            r0.d(r1, r2, r3, r4, r5, r6)
            r0.e(r14, r6)
            return
    }
}
