package Hi;

/* JADX INFO: renamed from: Hi.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1204c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f6481b;

    public /* synthetic */ C1204c(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6480a = r2
            r0.f6481b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f6480a
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f6481b
            yi.y r2 = (p503yi.C6951y) r2
            Ei.e r0 = r2.B()
            uj.H r0 = r0.m()
            nj.l r0 = r0.l()
            yi.E$c r1 = yi.E.c.INHERITED
            java.util.Collection r2 = r2.r(r0, r1)
            return r2
        L1c:
            Hi.E r0 = new Hi.E
            java.lang.Object r2 = r2.f6481b
            Hi.d r2 = (Hi.AbstractC1205d) r2
            r0.<init>(r2)
            return r0
    }
}
