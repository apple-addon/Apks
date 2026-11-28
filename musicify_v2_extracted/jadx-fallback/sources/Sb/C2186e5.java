package Sb;

/* JADX INFO: renamed from: Sb.e5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2186e5 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f20139b;

    public /* synthetic */ C2186e5(java.lang.String r1, int r2) {
            r0 = this;
            r0.f20138a = r2
            r0.f20139b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f20138a
            switch(r0) {
                case 0: goto L3a;
                default: goto L5;
            }
        L5:
            java.lang.String r2 = r2.f20139b
            o5.a r3 = (p295o5.a) r3
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "SELECT long_value FROM Preference where `key`=?"
            o5.c r3 = r3.J0(r0)
            r0 = 1
            r3.J(r0, r2)     // Catch: java.lang.Throwable -> L30
            boolean r2 = r3.H0()     // Catch: java.lang.Throwable -> L30
            r0 = 0
            if (r2 == 0) goto L32
            r2 = 0
            boolean r1 = r3.N(r2)     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L27
            goto L32
        L27:
            long r0 = r3.n0(r2)     // Catch: java.lang.Throwable -> L30
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L30
            goto L32
        L30:
            r2 = move-exception
            goto L36
        L32:
            r3.close()
            return r0
        L36:
            r3.close()
            throw r2
        L3a:
            w1.L r3 = (p447w1.L) r3
            java.lang.String r0 = "$this$semantics"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r2 = r2.f20139b
            p447w1.H.h(r2, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
