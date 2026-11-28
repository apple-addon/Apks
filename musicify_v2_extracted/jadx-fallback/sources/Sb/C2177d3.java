package Sb;

/* JADX INFO: renamed from: Sb.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2177d3 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20120a;

    public /* synthetic */ C2177d3(int r1) {
            r0 = this;
            r0.f20120a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r6, java.lang.Object r7) {
            r5 = this;
            int r5 = r5.f20120a
            switch(r5) {
                case 0: goto L55;
                case 1: goto L4a;
                case 2: goto L10;
                default: goto L5;
            }
        L5:
            L0.w r6 = (L0.w) r6
            G1.b r7 = (G1.b) r7
            java.util.Locale r5 = r7.f4536a
            java.lang.String r5 = r5.toLanguageTag()
            return r5
        L10:
            int[] r6 = (int[]) r6
            int[] r7 = (int[]) r7
            java.lang.String r5 = "keysTextSize"
            kotlin.jvm.internal.l.g(r6, r5)
            java.lang.String r5 = "valuesFontUnit"
            kotlin.jvm.internal.l.g(r7, r5)
            int r5 = r6.length
            int r0 = r7.length
            if (r5 != r0) goto L42
            java.util.TreeMap r5 = new java.util.TreeMap
            r5.<init>()
            int r0 = r6.length
            r1 = 0
        L29:
            if (r1 >= r0) goto L41
            r2 = r6[r1]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = r7[r1]
            float r3 = (float) r3
            r4 = 1157627904(0x45000000, float:2048.0)
            float r3 = r3 / r4
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r5.put(r2, r3)
            int r1 = r1 + 1
            goto L29
        L41:
            return r5
        L42:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Attempting to build a map of \"textSize\" keys to \"em units\" values, but the individual arrays have different sizes. This should never happen!"
            r5.<init>(r6)
            throw r5
        L4a:
            X2.n r6 = (X2.n) r6
            g3.m r7 = (p135g3.m) r7
            int r5 = r7.f58571a
            r6.f25527e = r5
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L55:
            X0.e r6 = (X0.e) r6
            U0.c r7 = (U0.c) r7
            java.lang.String r5 = "$this$Track"
            kotlin.jvm.internal.l.g(r6, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
