package Zf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k<V> extends Zf.j<V> implements Zf.q<V> {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<V> extends Zf.k<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Zf.b f28423a;

        public a(Zf.b r1) {
                r0 = this;
                r0.<init>()
                r0.f28423a = r1
                return
        }

        @Override // Uf.AbstractC2499z
        public final java.lang.Object a() {
                r0 = this;
                Zf.b r0 = r0.f28423a
                return r0
        }
    }

    @Override // Zf.q
    public final void o(java.lang.Runnable r1, java.util.concurrent.Executor r2) {
            r0 = this;
            Zf.k$a r0 = (Zf.k.a) r0
            Zf.b r0 = r0.f28423a
            r0.o(r1, r2)
            return
    }
}
