package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d6 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f20129b;

    public /* synthetic */ d6(java.lang.String r1, int r2) {
            r0 = this;
            r0.f20128a = r2
            r0.f20129b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f20128a
            switch(r0) {
                case 0: goto L3f;
                case 1: goto L18;
                default: goto L5;
            }
        L5:
            w1.L r3 = (p447w1.L) r3
            java.lang.String r0 = "$this$semantics"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            p447w1.H.n(r3, r0)
            java.lang.String r2 = r2.f20129b
            p447w1.H.h(r2, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L18:
            java.lang.String r2 = r2.f20129b
            o5.a r3 = (p295o5.a) r3
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "UPDATE workspec SET run_attempt_count=0 WHERE id=?"
            o5.c r0 = r3.J0(r0)
            r1 = 1
            r0.J(r1, r2)     // Catch: java.lang.Throwable -> L3a
            r0.H0()     // Catch: java.lang.Throwable -> L3a
            int r2 = D0.n.g(r3)     // Catch: java.lang.Throwable -> L3a
            r0.close()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L3a:
            r2 = move-exception
            r0.close()
            throw r2
        L3f:
            w1.L r3 = (p447w1.L) r3
            java.lang.String r0 = "$this$semantics"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            p447w1.H.n(r3, r0)
            java.lang.String r2 = r2.f20129b
            p447w1.H.h(r2, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
