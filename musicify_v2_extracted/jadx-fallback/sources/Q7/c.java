package Q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15697a;

    public /* synthetic */ c(int r1) {
            r0 = this;
            r0.f15697a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14) {
            r12 = this;
            int r12 = r12.f15697a
            switch(r12) {
                case 0: goto L3a;
                case 1: goto L31;
                case 2: goto L28;
                default: goto L5;
            }
        L5:
            java.lang.Float r13 = (java.lang.Float) r13
            float r12 = r13.floatValue()
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r13 = r14.intValue()
            double r0 = (double) r12
            r2 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r0 = r0 * r2
            r12 = 1127481344(0x43340000, float:180.0)
            double r2 = (double) r12
            double r0 = r0 / r2
            double r0 = java.lang.Math.sin(r0)
            double r12 = (double) r13
            double r0 = r0 * r12
            int r12 = (int) r0
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            return r12
        L28:
            g3.q r13 = (p135g3.q) r13
            X2.s r14 = (X2.s) r14
            r13.f58580a = r14
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L31:
            java.lang.Comparable r13 = (java.lang.Comparable) r13
            java.lang.Comparable r14 = (java.lang.Comparable) r14
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r12 = com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.g(r13, r14)
            return r12
        L3a:
            r2 = r13
            java.lang.String r2 = (java.lang.String) r2
            r5 = r14
            java.lang.Float r5 = (java.lang.Float) r5
            r5.getClass()
            java.lang.String r12 = "message"
            kotlin.jvm.internal.l.g(r2, r12)
            Q7.e r0 = new Q7.e
            Q7.e$a r1 = Q7.e.a.MLI_PROGRESS_INDICATOR
            r9 = 0
            r10 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r11 = 2012(0x7dc, float:2.82E-42)
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }
}
