package Kh;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<T, U> extends Kh.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super T, ? extends U> f11113b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U> extends Hh.a<T, U> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Dh.g<? super T, ? extends U> f11114e;

        public a(p522zh.k<? super U> kVar, Dh.g<? super T, ? extends U> gVar) {
            super(kVar);
            this.f11114e = gVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p522zh.k
        public final void c(T t9) {
            if (this.f6313d) {
                return;
            }
            p522zh.k<? super R> kVar = this.f6310a;
            try {
                U uMo3apply = this.f11114e.mo3apply(t9);
                Objects.requireNonNull(uMo3apply, "The mapper function returned a null value.");
                kVar.c((Object) uMo3apply);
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
        public final U poll() throws Throwable {
            T tPoll = this.f6312c.poll();
            if (tPoll == null) {
                return null;
            }
            U uMo3apply = this.f11114e.mo3apply(tPoll);
            Objects.requireNonNull(uMo3apply, "The mapper function returned a null value.");
            return uMo3apply;
        }
    }

    public o(p522zh.i iVar, Dh.g gVar) {
        super(iVar);
        this.f11113b = gVar;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super U> kVar) {
        this.f11025a.d(new a(kVar, this.f11113b));
    }
}
