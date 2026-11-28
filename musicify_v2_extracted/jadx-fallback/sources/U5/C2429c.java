package U5;

/* JADX INFO: renamed from: U5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2429c implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f22131b;

    public /* synthetic */ C2429c(java.lang.String r1, int r2) {
            r0 = this;
            r0.f22130a = r2
            r0.f22131b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f22130a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            i3.d r5 = (p175i3.d) r5
            java.lang.String r4 = r4.f22131b
            java.util.List r4 = Bd.c.l(r4)
            java.util.List r4 = (java.util.List) r4
            r5.a(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L15:
            java.lang.String r4 = r4.f22131b
            o5.a r5 = (p295o5.a) r5
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?"
            o5.c r5 = r5.J0(r0)
            r0 = 1
            r5.J(r0, r4)     // Catch: java.lang.Throwable -> L3a
            boolean r4 = r5.H0()     // Catch: java.lang.Throwable -> L3a
            r1 = 0
            if (r4 == 0) goto L3c
            long r2 = r5.n0(r1)     // Catch: java.lang.Throwable -> L3a
            int r4 = (int) r2
            if (r4 == 0) goto L37
            goto L38
        L37:
            r0 = r1
        L38:
            r1 = r0
            goto L3c
        L3a:
            r4 = move-exception
            goto L44
        L3c:
            r5.close()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            return r4
        L44:
            r5.close()
            throw r4
    }
}
