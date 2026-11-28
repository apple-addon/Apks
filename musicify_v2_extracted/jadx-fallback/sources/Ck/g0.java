package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2329a;

    public /* synthetic */ g0(int r1) {
            r0 = this;
            r0.f2329a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r2 = r2.f2329a
            switch(r2) {
                case 0: goto L28;
                default: goto L5;
            }
        L5:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            O1.n r4 = (O1.n) r4
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            O1.n r3 = O1.n.Ltr
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r4 != r3) goto L18
            goto L1b
        L18:
            r3 = -1
            float r3 = (float) r3
            float r0 = r0 * r3
        L1b:
            r3 = 1
            float r3 = (float) r3
            float r3 = r3 + r0
            float r3 = r3 * r2
            int r2 = java.lang.Math.round(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L28:
            U0.d r3 = (U0.d) r3
            U0.d r4 = (U0.d) r4
            java.lang.String r2 = "draggingItem"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "item"
            kotlin.jvm.internal.l.g(r4, r2)
            long r0 = r4.d()
            r2 = 32
            long r0 = r0 >> r2
            int r2 = (int) r0
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r4 = r3.f21745a
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L50
            float r3 = r3.f21747c
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 >= 0) goto L50
            r2 = 1
            goto L51
        L50:
            r2 = 0
        L51:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
