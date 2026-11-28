package R4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f16883b;

    public /* synthetic */ k(java.lang.String r1, int r2) {
            r0 = this;
            r0.f16882a = r2
            r0.f16883b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f16882a
            switch(r0) {
                case 0: goto L26;
                default: goto L5;
            }
        L5:
            java.lang.String r1 = r1.f16883b
            o5.a r2 = (p295o5.a) r2
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "DELETE FROM workspec WHERE id=?"
            o5.c r2 = r2.J0(r0)
            r0 = 1
            r2.J(r0, r1)     // Catch: java.lang.Throwable -> L21
            r2.H0()     // Catch: java.lang.Throwable -> L21
            r2.close()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L21:
            r1 = move-exception
            r2.close()
            throw r1
        L26:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r1 = r1.f16883b
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
