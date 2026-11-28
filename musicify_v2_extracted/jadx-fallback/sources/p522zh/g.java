package p522zh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g<T> {
    public g() {
            r0 = this;
            r0.<init>()
            return
    }

    public final Jh.b a(Dh.e r2, Dh.e r3) {
            r1 = this;
            java.lang.String r0 = "onSuccess is null"
            java.util.Objects.requireNonNull(r2, r0)
            Jh.b r0 = new Jh.b
            r0.<init>(r2, r3)
            r1.b(r0)
            return r0
    }

    public final void b(p522zh.h<? super T> r2) {
            r1 = this;
            r1.c(r2)     // Catch: java.lang.Throwable -> L4 java.lang.NullPointerException -> L13
            return
        L4:
            r1 = move-exception
            Bh.b.j(r1)
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r0 = "subscribeActual failed"
            r2.<init>(r0)
            r2.initCause(r1)
            throw r2
        L13:
            r1 = move-exception
            throw r1
    }

    public abstract void c(p522zh.h<? super T> r1);
}
