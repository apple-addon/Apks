package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1183c;

    public /* synthetic */ r(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1181a = r2
            r0.f1183c = r3
            r0.f1182b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f1181a
            switch(r0) {
                case 0: goto L2f;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f1183c
            java.lang.String r0 = (java.lang.String) r0
            int r3 = r3.f1182b
            o5.a r4 = (p295o5.a) r4
            java.lang.String r1 = "_connection"
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)"
            o5.c r4 = r4.J0(r1)
            r1 = 1
            r4.J(r1, r0)     // Catch: java.lang.Throwable -> L2a
            r0 = 2
            long r1 = (long) r3     // Catch: java.lang.Throwable -> L2a
            r4.y(r0, r1)     // Catch: java.lang.Throwable -> L2a
            r4.H0()     // Catch: java.lang.Throwable -> L2a
            r4.close()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L2a:
            r3 = move-exception
            r4.close()
            throw r3
        L2f:
            X0.c r4 = (X0.c) r4
            java.lang.String r0 = "$this$drawWithContent"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.Z1()
            float r0 = Ba.C.f989b
            float r0 = r4.A1(r0)
            java.lang.Object r1 = r3.f1183c
            K.p1 r1 = (K.p1) r1
            z0.A0 r1 = r1.f9759a
            int r1 = r1.p()
            float r1 = (float) r1
            int r3 = r3.f1182b
            float r3 = (float) r3
            float r3 = r3 - r1
            float r3 = r3 - r0
            float r3 = java.lang.Math.min(r1, r3)
            float r3 = r3 / r0
            Ba.C r0 = Ba.C.f988a
            r0.getClass()
            r0 = 1
            Ba.C.q(r4, r0, r3)
            r3 = 0
            r0 = 1065353216(0x3f800000, float:1.0)
            Ba.C.q(r4, r3, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
