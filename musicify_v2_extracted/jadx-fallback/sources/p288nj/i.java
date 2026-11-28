package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a f66129b;

    public /* synthetic */ i(int r1, p308oi.a r2) {
            r0 = this;
            r0.f66128a = r1
            r0.f66129b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f66128a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            yi.X$a r0 = new yi.X$a
            oi.a r1 = r1.f66129b
            yi.X r1 = (p503yi.X) r1
            r0.<init>(r1)
            return r0
        Lf:
            oi.a r1 = r1.f66129b
            java.lang.Object r1 = r1.invoke()
            nj.l r1 = (p288nj.l) r1
            boolean r0 = r1 instanceof p288nj.a
            if (r0 == 0) goto L21
            nj.a r1 = (p288nj.a) r1
            nj.l r1 = r1.h()
        L21:
            return r1
    }
}
