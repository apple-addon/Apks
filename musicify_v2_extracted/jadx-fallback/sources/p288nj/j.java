package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends p288nj.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.i<p288nj.l> f66130b;

    public j(p408tj.l r3, p308oi.a<? extends p288nj.l> r4) {
            r2 = this;
            java.lang.String r0 = "storageManager"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            nj.i r0 = new nj.i
            r1 = 0
            r0.<init>(r1, r4)
            tj.c$h r3 = r3.c(r0)
            r2.f66130b = r3
            return
    }

    @Override // p288nj.a
    public final p288nj.l i() {
            r0 = this;
            tj.i<nj.l> r0 = r0.f66130b
            java.lang.Object r0 = r0.invoke()
            nj.l r0 = (p288nj.l) r0
            return r0
    }
}
