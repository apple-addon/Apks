package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26782b;

    public /* synthetic */ t(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f26781a = r2
            r0.f26782b = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f26781a
            switch(r0) {
                case 0: goto L16;
                default: goto L5;
            }
        L5:
            w1.y r2 = (p447w1.y) r2
            int r2 = r2.f80192g
            java.lang.Object r1 = r1.f26782b
            F.B r1 = (F.B) r1
            boolean r1 = r1.a(r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L16:
            w1.L r2 = (p447w1.L) r2
            java.lang.Object r1 = r1.f26782b
            java.lang.String r1 = (java.lang.String) r1
            p447w1.H.h(r1, r2)
            r1 = 5
            p447w1.H.n(r2, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
