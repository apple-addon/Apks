package U5;

/* JADX INFO: renamed from: U5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2430d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f22133b;

    public /* synthetic */ C2430d(java.lang.String r1, int r2) {
            r0 = this;
            r0.f22132a = r2
            r0.f22133b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f22132a
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            w1.L r2 = (p447w1.L) r2
            java.lang.String r0 = "$this$semantics"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r1 = r1.f22133b
            p447w1.H.h(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L14:
            java.lang.String r1 = r1.f22133b
            o5.a r2 = (p295o5.a) r2
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?"
            o5.c r2 = r2.J0(r0)
            r0 = 1
            r2.J(r0, r1)     // Catch: java.lang.Throwable -> L3b
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3b
            r1.<init>()     // Catch: java.lang.Throwable -> L3b
        L2c:
            boolean r0 = r2.H0()     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L3d
            r0 = 0
            java.lang.String r0 = r2.y0(r0)     // Catch: java.lang.Throwable -> L3b
            r1.add(r0)     // Catch: java.lang.Throwable -> L3b
            goto L2c
        L3b:
            r1 = move-exception
            goto L41
        L3d:
            r2.close()
            return r1
        L41:
            r2.close()
            throw r1
    }
}
