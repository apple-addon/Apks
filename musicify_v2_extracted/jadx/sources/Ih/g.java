package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T> extends Ih.b<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.h<? super T> f7703c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Ph.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Dh.h<? super T> f7704f;

        public a(Th.a<? super T> aVar, Dh.h<? super T> hVar) {
            super(aVar);
            this.f7704f = hVar;
        }

        @Override // zk.b
        public final void c(T t9) {
            if (f(t9)) {
                return;
            }
            this.f15460b.s(1L);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Th.a
        public final boolean f(T t9) {
            if (this.f15462d) {
                return false;
            }
            int i10 = this.f15463e;
            Th.a<? super R> aVar = this.f15459a;
            if (i10 != 0) {
                return aVar.f(null);
            }
            try {
                return this.f7704f.test(t9) && aVar.f((Object) t9);
            } catch (Throwable th2) {
                Bh.b.j(th2);
                this.f15460b.cancel();
                onError(th2);
                return true;
            }
        }

        @Override // Th.g
        public final T poll() throws Throwable {
            Th.d<T> dVar = this.f15461c;
            while (true) {
                T tPoll = dVar.poll();
                if (tPoll == null) {
                    return null;
                }
                if (this.f7704f.test(tPoll)) {
                    return tPoll;
                }
                if (this.f15463e == 2) {
                    dVar.s(1L);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends Ph.b<T, T> implements Th.a<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Dh.h<? super T> f7705f;

        public b(p522zh.f fVar, Dh.h hVar) {
            super(fVar);
            this.f7705f = hVar;
        }

        @Override // zk.b
        public final void c(T t9) {
            if (f(t9)) {
                return;
            }
            this.f15465b.s(1L);
        }

        @Override // Th.a
        public final boolean f(T t9) {
            if (this.f15467d) {
                return false;
            }
            int i10 = this.f15468e;
            p522zh.f fVar = this.f15464a;
            if (i10 != 0) {
                fVar.c(null);
                return true;
            }
            try {
                boolean zTest = this.f7705f.test(t9);
                if (zTest) {
                    fVar.c(t9);
                }
                return zTest;
            } catch (Throwable th2) {
                Bh.b.j(th2);
                this.f15465b.cancel();
                onError(th2);
                return true;
            }
        }

        @Override // Th.g
        public final T poll() throws Throwable {
            Th.d<T> dVar = this.f15466c;
            while (true) {
                T tPoll = dVar.poll();
                if (tPoll == null) {
                    return null;
                }
                if (this.f7705f.test(tPoll)) {
                    return tPoll;
                }
                if (this.f15468e == 2) {
                    dVar.s(1L);
                }
            }
        }
    }

    public g(p522zh.c<T> cVar, Dh.h<? super T> hVar) {
        super(cVar);
        this.f7703c = hVar;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        boolean z10 = fVar instanceof Th.a;
        Dh.h<? super T> hVar = this.f7703c;
        p522zh.c<T> cVar = this.f7640b;
        if (z10) {
            cVar.g(new a((Th.a) fVar, hVar));
        } else {
            cVar.g(new b(fVar, hVar));
        }
    }
}
