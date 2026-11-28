package p079db;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f56722b;

    public /* synthetic */ h(java.lang.String r1, int r2) {
            r0 = this;
            r0.f56721a = r2
            r0.f56722b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            java.lang.String r0 = r1.f56722b
            int r1 = r1.f56721a
            switch(r1) {
                case 0: goto L13;
                default: goto L7;
            }
        L7:
            w1.L r2 = (p447w1.L) r2
            vi.l<java.lang.Object>[] r1 = p447w1.H.f80111a
            w1.K<java.lang.String> r1 = p447w1.D.f80061L
            r2.d(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L13:
            db.d r2 = (p079db.d) r2
            java.lang.String r1 = r2.f56706a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
