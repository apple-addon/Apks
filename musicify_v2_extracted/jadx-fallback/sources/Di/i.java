package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f2931b;

    public /* synthetic */ i(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2930a = r2
            r0.f2931b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f2930a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            yi.Y$a r0 = new yi.Y$a
            java.lang.Object r1 = r1.f2931b
            yi.Y r1 = (p503yi.Y) r1
            r0.<init>(r1)
            return r0
        Lf:
            Di.k$b r0 = new Di.k$b
            java.lang.Object r1 = r1.f2931b
            Hi.N r1 = (Hi.N) r1
            r0.<init>(r1)
            return r0
    }
}
