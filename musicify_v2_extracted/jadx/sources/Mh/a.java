package Mh;

import I3.C1283d;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.p<T> f12524a;

    /* JADX INFO: renamed from: Mh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0120a<T> extends AtomicReference<Ah.b> implements p522zh.n<T>, Ah.b {
        private static final long serialVersionUID = -2467358622224974244L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12525a;

        public C0120a(p522zh.o<? super T> oVar) {
            this.f12525a = oVar;
        }

        public final void a(T t9) {
            Ah.b andSet;
            Ah.b bVar = get();
            Eh.b bVar2 = Eh.b.DISPOSED;
            if (bVar == bVar2 || (andSet = getAndSet(bVar2)) == bVar2) {
                return;
            }
            p522zh.o<? super T> oVar = this.f12525a;
            try {
                if (t9 == null) {
                    oVar.onError(Rh.f.a("onSuccess called with a null value."));
                } else {
                    oVar.onSuccess(t9);
                }
                if (andSet != null) {
                    andSet.dispose();
                }
            } catch (Throwable th2) {
                if (andSet != null) {
                    andSet.dispose();
                }
                throw th2;
            }
        }

        public final void b(Dh.d dVar) {
            Eh.a aVar = new Eh.a(dVar);
            while (true) {
                Ah.b bVar = get();
                if (bVar == Eh.b.DISPOSED) {
                    aVar.dispose();
                    return;
                }
                do {
                    if (compareAndSet(bVar, aVar)) {
                        if (bVar != null) {
                            bVar.dispose();
                            return;
                        }
                        return;
                    }
                } while (get() == bVar);
            }
        }

        public final boolean c(Throwable th2) {
            Ah.b andSet;
            Ah.b bVar = get();
            Eh.b bVar2 = Eh.b.DISPOSED;
            if (bVar == bVar2 || (andSet = getAndSet(bVar2)) == bVar2) {
                return false;
            }
            try {
                this.f12525a.onError(th2);
            } finally {
                if (andSet != null) {
                    andSet.dispose();
                }
            }
        }

        @Override // Ah.b
        public final void dispose() {
            Eh.b.a(this);
        }

        @Override // Ah.b
        public final boolean e() {
            return Eh.b.g(get());
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public final String toString() {
            return C1283d.d(C0120a.class.getSimpleName(), "{", super.toString(), "}");
        }
    }

    public a(p522zh.p<T> pVar) {
        this.f12524a = pVar;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        C0120a c0120a = new C0120a(oVar);
        oVar.a(c0120a);
        try {
            this.f12524a.subscribe(c0120a);
        } catch (Throwable th2) {
            Bh.b.j(th2);
            if (c0120a.c(th2)) {
                return;
            }
            Vh.a.a(th2);
        }
    }
}
