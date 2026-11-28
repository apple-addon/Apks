package p392t2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p448w2.a<t2.k.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p392t2.c f75844a;

    public h(p392t2.c r1) {
            r0 = this;
            r0.<init>()
            r0.f75844a = r1
            return
    }

    @Override // p448w2.a
    public final void accept(t2.k.a r2) {
            r1 = this;
            t2.k$a r2 = (t2.k.a) r2
            if (r2 != 0) goto La
            t2.k$a r2 = new t2.k$a
            r0 = -3
            r2.<init>(r0)
        La:
            t2.c r1 = r1.f75844a
            r1.a(r2)
            return
    }
}
