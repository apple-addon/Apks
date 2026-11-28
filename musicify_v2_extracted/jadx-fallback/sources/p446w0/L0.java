package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f78342b;

    public /* synthetic */ L0(java.lang.String r1, int r2) {
            r0 = this;
            r0.f78341a = r2
            r0.f78342b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            java.lang.String r1 = r2.f78342b
            int r2 = r2.f78341a
            w1.L r3 = (p447w1.L) r3
            switch(r2) {
                case 0: goto L22;
                case 1: goto L18;
                default: goto La;
            }
        La:
            java.lang.String r2 = "$this$semantics"
            kotlin.jvm.internal.l.g(r3, r2)
            p447w1.H.n(r3, r0)
            p447w1.H.h(r1, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L18:
            p447w1.H.h(r1, r3)
            r2 = 5
            p447w1.H.n(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L22:
            z1.c r2 = new z1.c
            r2.<init>(r1)
            vi.l<java.lang.Object>[] r1 = p447w1.H.f80111a
            w1.K<java.util.List<z1.c>> r1 = p447w1.D.f80051B
            java.util.List r2 = Bd.c.l(r2)
            r3.d(r1, r2)
            p447w1.H.n(r3, r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
