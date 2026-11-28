package Kh;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicInteger implements Th.b<T>, Runnable {
        private static final long serialVersionUID = 3880992722410194083L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f11143b;

        public a(p522zh.k<? super T> kVar, T t9) {
            this.f11142a = kVar;
            this.f11143b = t9;
        }

        @Override // Th.g
        public final void clear() {
            lazySet(3);
        }

        @Override // Ah.b
        public final void dispose() {
            set(3);
        }

        @Override // Ah.b
        public final boolean e() {
            return get() == 3;
        }

        @Override // Th.c
        public final int g(int i10) {
            lazySet(1);
            return 1;
        }

        @Override // Th.g
        public final boolean isEmpty() {
            return get() != 1;
        }

        @Override // Th.g
        public final boolean offer(T t9) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // Th.g
        public final T poll() {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.f11143b;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                p522zh.k<? super T> kVar = this.f11142a;
                kVar.c(this.f11143b);
                if (get() == 2) {
                    lazySet(3);
                    kVar.b();
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, R> extends p522zh.i<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f11144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends p522zh.j<? extends R>> f11145b;

        public b(T t9, Dh.g<? super T, ? extends p522zh.j<? extends R>> gVar) {
            this.f11144a = t9;
            this.f11145b = gVar;
        }

        @Override // p522zh.i
        public final void k(p522zh.k<? super R> kVar) {
            try {
                p522zh.j<? extends R> jVarMo3apply = this.f11145b.mo3apply(this.f11144a);
                Objects.requireNonNull(jVarMo3apply, "The mapper returned a null ObservableSource");
                p522zh.j<? extends R> jVar = jVarMo3apply;
                if (!(jVar instanceof Dh.i)) {
                    jVar.d(kVar);
                    return;
                }
                try {
                    Object obj = ((Dh.i) jVar).get();
                    if (obj == null) {
                        kVar.a(Eh.c.INSTANCE);
                        kVar.b();
                    } else {
                        a aVar = new a(kVar, obj);
                        kVar.a(aVar);
                        aVar.run();
                    }
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    kVar.a(Eh.c.INSTANCE);
                    kVar.onError(th2);
                }
            } catch (Throwable th3) {
                Bh.b.j(th3);
                kVar.a(Eh.c.INSTANCE);
                kVar.onError(th3);
            }
        }
    }

    public static <T, R> boolean a(p522zh.j<T> jVar, p522zh.k<? super R> kVar, Dh.g<? super T, ? extends p522zh.j<? extends R>> gVar) {
        if (!(jVar instanceof Dh.i)) {
            return false;
        }
        try {
            A.d.c cVar = (Object) ((Dh.i) jVar).get();
            if (cVar == null) {
                kVar.a(Eh.c.INSTANCE);
                kVar.b();
                return true;
            }
            try {
                p522zh.j<? extends R> jVarMo3apply = gVar.mo3apply(cVar);
                Objects.requireNonNull(jVarMo3apply, "The mapper returned a null ObservableSource");
                p522zh.j<? extends R> jVar2 = jVarMo3apply;
                if (!(jVar2 instanceof Dh.i)) {
                    jVar2.d(kVar);
                    return true;
                }
                try {
                    Object obj = ((Dh.i) jVar2).get();
                    if (obj == null) {
                        kVar.a(Eh.c.INSTANCE);
                        kVar.b();
                        return true;
                    }
                    a aVar = new a(kVar, obj);
                    kVar.a(aVar);
                    aVar.run();
                    return true;
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    kVar.a(Eh.c.INSTANCE);
                    kVar.onError(th2);
                    return true;
                }
            } catch (Throwable th3) {
                Bh.b.j(th3);
                kVar.a(Eh.c.INSTANCE);
                kVar.onError(th3);
            }
        } catch (Throwable th4) {
            Bh.b.j(th4);
            kVar.a(Eh.c.INSTANCE);
            kVar.onError(th4);
        }
    }
}
