package Jh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<T> extends p522zh.g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Throwable f9388a;

    public d(java.lang.Throwable r1) {
            r0 = this;
            r0.<init>()
            r0.f9388a = r1
            return
    }

    @Override // p522zh.g
    public final void c(p522zh.h<? super T> r2) {
            r1 = this;
            Eh.c r0 = Eh.c.INSTANCE
            r2.a(r0)
            java.lang.Throwable r1 = r1.f9388a
            r2.onError(r1)
            return
    }
}
