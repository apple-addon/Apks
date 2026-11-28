package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.h<? super T> f11081b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Hh.a<T, T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Dh.h<? super T> f11082e;

        public a(p522zh.k<? super T> kVar, Dh.h<? super T> hVar) {
            super(kVar);
            this.f11082e = hVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p522zh.k
        public final void c(T t9) {
            p522zh.k<? super R> kVar = this.f6310a;
            try {
                if (this.f11082e.test(t9)) {
                    kVar.c((Object) t9);
                }
            } catch (Throwable th2) {
                Bh.b.j(th2);
                this.f6311b.dispose();
                onError(th2);
            }
        }

        @Override // Th.c
        public final int g(int i10) {
            return 0;
        }

        @Override // Th.g
        public final T poll() throws Throwable {
            T tPoll;
            do {
                tPoll = this.f6312c.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.f11082e.test(tPoll));
            return tPoll;
        }
    }

    public j(p522zh.i iVar, Dh.h hVar) {
        super(iVar);
        this.f11081b = hVar;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        this.f11025a.d(new a(kVar, this.f11081b));
    }
}
