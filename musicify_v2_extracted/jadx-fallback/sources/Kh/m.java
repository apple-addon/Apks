package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m<T> extends p522zh.i<T> implements Dh.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.library.a f11111a;

    public m(com.apple.android.music.library.a r1) {
            r0 = this;
            r0.<init>()
            r0.f11111a = r1
            return
    }

    @Override // Dh.i
    public final T get() throws java.lang.Throwable {
            r1 = this;
            com.apple.android.music.library.a r1 = r1.f11111a
            java.lang.Object r1 = r1.call()
            Rh.f$a r0 = Rh.f.f18301a
            return r1
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r3) {
            r2 = this;
            Hh.g r0 = new Hh.g
            r0.<init>(r3)
            r3.a(r0)
            boolean r1 = r0.e()
            if (r1 == 0) goto Lf
            goto L2c
        Lf:
            com.apple.android.music.library.a r2 = r2.f11111a     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r2 = r2.call()     // Catch: java.lang.Throwable -> L1b
            Rh.f$a r3 = Rh.f.f18301a     // Catch: java.lang.Throwable -> L1b
            r0.d(r2)
            return
        L1b:
            r2 = move-exception
            Bh.b.j(r2)
            boolean r0 = r0.e()
            if (r0 != 0) goto L29
            r3.onError(r2)
            goto L2c
        L29:
            Vh.a.a(r2)
        L2c:
            return
    }
}
