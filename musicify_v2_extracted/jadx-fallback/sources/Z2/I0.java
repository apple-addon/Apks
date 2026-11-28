package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27649a;

    public /* synthetic */ I0(int r1) {
            r0 = this;
            r1 = 1
            r0.f27649a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ I0(int r1, byte r2) {
            r0 = this;
            r0.f27649a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            int r4 = r4.f27649a
            switch(r4) {
                case 0: goto L3a;
                case 1: goto L28;
                default: goto L5;
            }
        L5:
            java.lang.Float r5 = (java.lang.Float) r5
            float r4 = r5.floatValue()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            double r0 = (double) r4
            r2 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r0 = r0 * r2
            r4 = 1127481344(0x43340000, float:180.0)
            double r2 = (double) r4
            double r0 = r0 / r2
            double r0 = java.lang.Math.cos(r0)
            double r4 = (double) r5
            double r0 = r0 * r4
            int r4 = (int) r0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        L28:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            r4 = 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            com.apple.android.music.player2.C4004v.b(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L3a:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r4 = r5.intValue()
            X2.s$b r6 = (X2.s.b) r6
            boolean r5 = r6 instanceof Y2.b
            if (r5 == 0) goto L48
            int r4 = r4 + 1
        L48:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
    }
}
