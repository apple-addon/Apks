package Zf;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k<V> extends j<V> implements q<V> {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<V> extends k<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f28423a;

        public a(b bVar) {
            this.f28423a = bVar;
        }

        @Override // Uf.AbstractC2499z
        public final Object a() {
            return this.f28423a;
        }
    }

    @Override // Zf.q
    public final void o(Runnable runnable, Executor executor) {
        ((a) this).f28423a.o(runnable, executor);
    }
}
