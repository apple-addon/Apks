package U5;

/* JADX INFO: renamed from: U5.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2442p implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f22152b;

    public /* synthetic */ C2442p(java.lang.String r1, int r2) {
            r0 = this;
            r0.f22151a = r2
            r0.f22152b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f22151a
            switch(r0) {
                case 0: goto L31;
                case 1: goto L22;
                case 2: goto L18;
                default: goto L5;
            }
        L5:
            w1.L r2 = (p447w1.L) r2
            java.lang.String r0 = "$this$semantics"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            p447w1.H.n(r2, r0)
            java.lang.String r1 = r1.f22152b
            p447w1.H.h(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L18:
            w1.L r2 = (p447w1.L) r2
            java.lang.String r1 = r1.f22152b
            p447w1.H.h(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L22:
            w1.L r2 = (p447w1.L) r2
            java.lang.String r0 = "$this$semantics"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r1 = r1.f22152b
            p447w1.H.h(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L31:
            java.lang.String r1 = r1.f22152b
            o5.a r2 = (p295o5.a) r2
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "DELETE FROM SystemIdInfo where work_spec_id=?"
            o5.c r2 = r2.J0(r0)
            r0 = 1
            r2.J(r0, r1)     // Catch: java.lang.Throwable -> L4d
            r2.H0()     // Catch: java.lang.Throwable -> L4d
            r2.close()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L4d:
            r1 = move-exception
            r2.close()
            throw r1
    }
}
