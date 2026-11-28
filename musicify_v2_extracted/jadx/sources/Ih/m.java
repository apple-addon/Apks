package Ih;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m<T, U> extends Ih.b<T, U> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.g<? super T, ? extends U> f7754c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U> extends Ph.a<T, U> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Dh.g<? super T, ? extends U> f7755f;

        public a(Th.a<? super U> aVar, Dh.g<? super T, ? extends U> gVar) {
            super(aVar);
            this.f7755f = gVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // zk.b
        public final void c(T t9) {
            if (this.f15462d) {
                return;
            }
            int i10 = this.f15463e;
            Th.a<? super R> aVar = this.f15459a;
            if (i10 != 0) {
                aVar.c(null);
                return;
            }
            try {
                U uMo3apply = this.f7755f.mo3apply(t9);
                Objects.requireNonNull(uMo3apply, "The mapper function returned a null value.");
                aVar.c((Object) uMo3apply);
            } catch (Throwable th2) {
                Bh.b.j(th2);
                this.f15460b.cancel();
                onError(th2);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Th.a
        public final boolean f(T t9) {
            if (!this.f15462d) {
                int i10 = this.f15463e;
                Th.a<? super R> aVar = this.f15459a;
                if (i10 != 0) {
                    aVar.f(null);
                    return true;
                }
                try {
                    U uMo3apply = this.f7755f.mo3apply(t9);
                    Objects.requireNonNull(uMo3apply, "The mapper function returned a null value.");
                    return aVar.f((Object) uMo3apply);
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    this.f15460b.cancel();
                    onError(th2);
                }
            }
            return true;
        }

        @Override // Th.g
        public final U poll() throws Throwable {
            T tPoll = this.f15461c.poll();
            if (tPoll == null) {
                return null;
            }
            U uMo3apply = this.f7755f.mo3apply(tPoll);
            Objects.requireNonNull(uMo3apply, "The mapper function returned a null value.");
            return uMo3apply;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, U> extends Ph.b<T, U> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Dh.g<? super T, ? extends U> f7756f;

        public b(p522zh.f fVar, Dh.g gVar) {
            super(fVar);
            this.f7756f = gVar;
        }

        @Override // zk.b
        public final void c(T t9) {
            if (this.f15467d) {
                return;
            }
            int i10 = this.f15468e;
            p522zh.f fVar = this.f15464a;
            if (i10 != 0) {
                fVar.c(null);
                return;
            }
            try {
                U uMo3apply = this.f7756f.mo3apply(t9);
                Objects.requireNonNull(uMo3apply, "The mapper function returned a null value.");
                fVar.c(uMo3apply);
            } catch (Throwable th2) {
                Bh.b.j(th2);
                this.f15465b.cancel();
                onError(th2);
            }
        }

        @Override // Th.g
        public final U poll() throws Throwable {
            T tPoll = this.f15466c.poll();
            if (tPoll == null) {
                return null;
            }
            U uMo3apply = this.f7756f.mo3apply(tPoll);
            Objects.requireNonNull(uMo3apply, "The mapper function returned a null value.");
            return uMo3apply;
        }
    }

    public m(p522zh.c<T> cVar, Dh.g<? super T, ? extends U> gVar) {
        super(cVar);
        this.f7754c = gVar;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        boolean z10 = fVar instanceof Th.a;
        Dh.g<? super T, ? extends U> gVar = this.f7754c;
        p522zh.c<T> cVar = this.f7640b;
        if (z10) {
            cVar.g(new a((Th.a) fVar, gVar));
        } else {
            cVar.g(new b(fVar, gVar));
        }
    }
}
