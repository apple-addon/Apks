package Jh;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T, R> extends Jh.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super T, ? extends R> f9397b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> implements p522zh.h<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f9398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends R> f9399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ah.b f9400c;

        public a(p522zh.h<? super R> hVar, Dh.g<? super T, ? extends R> gVar) {
            this.f9398a = hVar;
            this.f9399b = gVar;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, zh.h] */
        @Override // p522zh.h
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f9400c, bVar)) {
                this.f9400c = bVar;
                this.f9398a.a(this);
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, zh.h] */
        @Override // p522zh.h
        public final void b() {
            this.f9398a.b();
        }

        @Override // Ah.b
        public final void dispose() {
            Ah.b bVar = this.f9400c;
            this.f9400c = Eh.b.DISPOSED;
            bVar.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f9400c.e();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, zh.h] */
        @Override // p522zh.h
        public final void onError(Throwable th2) {
            this.f9398a.onError(th2);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, zh.h] */
        @Override // p522zh.h
        public final void onSuccess(T t9) {
            ?? r10 = this.f9398a;
            try {
                R rMo3apply = this.f9399b.mo3apply(t9);
                Objects.requireNonNull(rMo3apply, "The mapper returned a null item");
                r10.onSuccess(rMo3apply);
            } catch (Throwable th2) {
                Bh.b.j(th2);
                r10.onError(th2);
            }
        }
    }

    public g(p522zh.g gVar, Dh.g gVar2) {
        super(gVar);
        this.f9397b = gVar2;
    }

    @Override // p522zh.g
    public final void c(p522zh.h<? super R> hVar) {
        this.f9383a.b(new a(hVar, this.f9397b));
    }
}
