package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fh.a.i f12549a;

    public h(Fh.a.i r1) {
            r0 = this;
            r0.<init>()
            r0.f12549a = r1
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r2) {
            r1 = this;
            Fh.a$i r1 = r1.f12549a     // Catch: java.lang.Throwable -> L7
            java.lang.Throwable r1 = r1.f4437a     // Catch: java.lang.Throwable -> L7
            Rh.f$a r0 = Rh.f.f18301a     // Catch: java.lang.Throwable -> L7
            goto Lb
        L7:
            r1 = move-exception
            Bh.b.j(r1)
        Lb:
            Eh.c r0 = Eh.c.INSTANCE
            r2.a(r0)
            r2.onError(r1)
            return
    }
}
