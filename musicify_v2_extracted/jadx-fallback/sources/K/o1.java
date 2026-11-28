package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9753a;

    public /* synthetic */ o1(int r1) {
            r0 = this;
            r0.f9753a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r0 = r0.f9753a
            switch(r0) {
                case 0: goto L23;
                case 1: goto L16;
                default: goto L5;
            }
        L5:
            m1.u r1 = (p252m1.InterfaceC5472u) r1
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r0 = r2.intValue()
            int r0 = r1.o(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L16:
            l3.a r1 = (p236l3.a) r1
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r0 = r2.intValue()
            r1.f25534c = r0
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L23:
            L0.w r1 = (L0.w) r1
            K.p1 r2 = (K.p1) r2
            z0.A0 r0 = r2.f9759a
            int r0 = r0.p()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }
}
