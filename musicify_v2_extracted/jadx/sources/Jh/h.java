package Jh;

import java.util.concurrent.atomic.AtomicReference;
import p522zh.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<T> extends Jh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f9401b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<Ah.b> implements p522zh.h<T>, Ah.b, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f9402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l f9403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f9404c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Throwable f9405d;

        public a(p522zh.h<? super T> hVar, l lVar) {
            this.f9402a = hVar;
            this.f9403b = lVar;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, zh.h] */
        @Override // p522zh.h
        public final void a(Ah.b bVar) {
            if (Eh.b.o(this, bVar)) {
                this.f9402a.a(this);
            }
        }

        @Override // p522zh.h
        public final void b() {
            Eh.b.n(this, this.f9403b.c(this));
        }

        @Override // Ah.b
        public final void dispose() {
            Eh.b.a(this);
        }

        @Override // Ah.b
        public final boolean e() {
            return Eh.b.g(get());
        }

        @Override // p522zh.h
        public final void onError(Throwable th2) {
            this.f9405d = th2;
            Eh.b.n(this, this.f9403b.c(this));
        }

        @Override // p522zh.h
        public final void onSuccess(T t9) {
            this.f9404c = t9;
            Eh.b.n(this, this.f9403b.c(this));
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, zh.h] */
        @Override // java.lang.Runnable
        public final void run() {
            Throwable th2 = this.f9405d;
            ?? r10 = this.f9402a;
            if (th2 != null) {
                this.f9405d = null;
                r10.onError(th2);
                return;
            }
            T t9 = this.f9404c;
            if (t9 == null) {
                r10.b();
            } else {
                this.f9404c = null;
                r10.onSuccess(t9);
            }
        }
    }

    public h(p522zh.g gVar, l lVar) {
        super(gVar);
        this.f9401b = lVar;
    }

    @Override // p522zh.g
    public final void c(p522zh.h<? super T> hVar) {
        this.f9383a.b(new a(hVar, this.f9401b));
    }
}
