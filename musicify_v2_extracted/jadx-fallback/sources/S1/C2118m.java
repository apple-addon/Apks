package S1;

/* JADX INFO: renamed from: S1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2118m extends kotlin.jvm.internal.n implements p308oi.l<p506z0.S, p506z0.Q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S1.L f19059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f19060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S1.T f19061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O1.n f19063e;

    public C2118m(S1.L r1, p308oi.a<kotlin.Unit> r2, S1.T r3, java.lang.String r4, O1.n r5) {
            r0 = this;
            r0.f19059a = r1
            r0.f19060b = r2
            r0.f19061c = r3
            r0.f19062d = r4
            r0.f19063e = r5
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final p506z0.Q invoke(p506z0.S r4) {
            r3 = this;
            z0.S r4 = (p506z0.S) r4
            S1.L r4 = r3.f19059a
            android.view.WindowManager$LayoutParams r0 = r4.f19000Q
            android.view.WindowManager r1 = r4.f18999M
            r1.addView(r4, r0)
            java.lang.String r0 = r3.f19062d
            O1.n r1 = r3.f19063e
            oi.a<kotlin.Unit> r2 = r3.f19060b
            S1.T r3 = r3.f19061c
            r4.l(r2, r3, r0, r1)
            S1.l r3 = new S1.l
            r3.<init>(r4)
            return r3
    }
}
