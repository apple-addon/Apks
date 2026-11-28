package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A6.h f12526a;

    public b(A6.h r1) {
            r0 = this;
            r0.<init>()
            r0.f12526a = r1
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r2) {
            r1 = this;
            A6.h r1 = r1.f12526a     // Catch: java.lang.Throwable -> Lc
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> Lc
            zh.q r1 = (p522zh.q) r1     // Catch: java.lang.Throwable -> Lc
            r1.b(r2)
            return
        Lc:
            r1 = move-exception
            Bh.b.j(r1)
            Eh.c r0 = Eh.c.INSTANCE
            r2.a(r0)
            r2.onError(r1)
            return
    }
}
