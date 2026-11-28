package Jh;

import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f<T> extends p522zh.g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Mh.a f9394a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements o<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f9395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Ah.b f9396b;

        public a(p522zh.h<? super T> hVar) {
            this.f9395a = hVar;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, zh.h] */
        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f9396b, bVar)) {
                this.f9396b = bVar;
                this.f9395a.a(this);
            }
        }

        @Override // Ah.b
        public final void dispose() {
            this.f9396b.dispose();
            this.f9396b = Eh.b.DISPOSED;
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f9396b.e();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, zh.h] */
        @Override // p522zh.o
        public final void onError(Throwable th2) {
            this.f9396b = Eh.b.DISPOSED;
            this.f9395a.onError(th2);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, zh.h] */
        @Override // p522zh.o, Ve.g
        public final void onSuccess(T t9) {
            this.f9396b = Eh.b.DISPOSED;
            this.f9395a.onSuccess(t9);
        }
    }

    public f(Mh.a aVar) {
        this.f9394a = aVar;
    }

    @Override // p522zh.g
    public final void c(p522zh.h<? super T> hVar) {
        this.f9394a.b(new a(hVar));
    }
}
