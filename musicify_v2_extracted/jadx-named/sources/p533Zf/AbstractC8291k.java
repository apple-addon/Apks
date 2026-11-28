package p533Zf;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Zf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC8291k<V> extends AbstractFutureC8290j<V> implements InterfaceFutureC8297q<V> {

    /* JADX INFO: renamed from: Zf.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<V> extends AbstractC8291k<V> {

        /* JADX INFO: renamed from: a */
        public final AbstractC8282b f28830a;

        public a(AbstractC8282b abstractC8282b) {
            this.f28830a = abstractC8282b;
        }

        @Override // p434Uf.AbstractC6836z
        /* JADX INFO: renamed from: a */
        public final Object mo2221a() {
            return this.f28830a;
        }
    }

    @Override // p533Zf.InterfaceFutureC8297q
    /* JADX INFO: renamed from: o */
    public final void mo8594o(Runnable runnable, Executor executor) {
        ((a) this).f28830a.mo8594o(runnable, executor);
    }
}
