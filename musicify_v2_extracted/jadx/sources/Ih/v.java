package Ih;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v<T, U extends Collection<? super T>> extends b<T, U> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rh.b f7819c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U extends Collection<? super T>> extends Qh.c<U> implements p522zh.f<T> {
        private static final long serialVersionUID = -8134157938864266736L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public zk.c f7820c;

        @Override // zk.b
        public final void b() {
            e(this.f15859b);
        }

        @Override // zk.b
        public final void c(T t9) {
            Collection collection = (Collection) this.f15859b;
            if (collection != null) {
                collection.add(t9);
            }
        }

        @Override // zk.c
        public final void cancel() {
            set(4);
            this.f15859b = null;
            this.f7820c.cancel();
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            if (Qh.g.n(this.f7820c, cVar)) {
                this.f7820c = cVar;
                this.f15858a.d(this);
                cVar.s(Long.MAX_VALUE);
            }
        }

        @Override // zk.b
        public final void onError(Throwable th2) {
            this.f15859b = null;
            this.f15858a.onError(th2);
        }
    }

    public v(d dVar, Rh.b bVar) {
        super(dVar);
        this.f7819c = bVar;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        try {
            this.f7819c.getClass();
            T t9 = (T) new ArrayList();
            Rh.f.a aVar = Rh.f.f18301a;
            a aVar2 = new a(fVar);
            aVar2.f15859b = t9;
            this.f7640b.g(aVar2);
        } catch (Throwable th2) {
            Bh.b.j(th2);
            Qh.d.a(th2, fVar);
        }
    }
}
