package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f66136b;

    public /* synthetic */ p(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f66135a = r2
            r0.f66136b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f66135a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            yi.Z$a r0 = new yi.Z$a
            java.lang.Object r1 = r1.f66136b
            yi.Z r1 = (p503yi.Z) r1
            r0.<init>(r1)
            return r0
        Lf:
            java.lang.Object r1 = r1.f66136b
            nj.q r1 = (p288nj.q) r1
            boolean r0 = r1.f66139c
            if (r0 == 0) goto L22
            sj.j r1 = r1.f66138b
            Hi.T r1 = p151gj.g.e(r1)
            java.util.List r1 = p042bi.o.u(r1)
            goto L24
        L22:
            bi.x r1 = p042bi.x.f36258a
        L24:
            return r1
    }
}
