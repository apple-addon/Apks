package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class W implements java.util.function.Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f60584b;

    public /* synthetic */ W(p308oi.l r1, int r2) {
            r0 = this;
            r0.f60583a = r2
            r0.f60584b = r1
            r0.<init>()
            return
    }

    @Override // java.util.function.Function
    public final java.lang.Object apply(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f60583a
            switch(r0) {
                case 0: goto L10;
                default: goto L5;
            }
        L5:
            oi.l r1 = r1.f60584b
            Bc.a r1 = (Bc.a) r1
            java.lang.Object r1 = r1.invoke(r2)
            V0.u r1 = (V0.C2554u) r1
            return r1
        L10:
            oi.l r1 = r1.f60584b
            bi.d r1 = (p042bi.C3140d) r1
            java.lang.Object r1 = r1.invoke(r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            return r1
    }
}
