package Jh;

import p522zh.m;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends p522zh.g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f9389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.h<? super T> f9390b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements o<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f9391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.h<? super T> f9392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ah.b f9393c;

        public a(p522zh.h<? super T> hVar, Dh.h<? super T> hVar2) {
            this.f9391a = hVar;
            this.f9392b = hVar2;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, zh.h] */
        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f9393c, bVar)) {
                this.f9393c = bVar;
                this.f9391a.a(this);
            }
        }

        @Override // Ah.b
        public final void dispose() {
            Ah.b bVar = this.f9393c;
            this.f9393c = Eh.b.DISPOSED;
            bVar.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f9393c.e();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, zh.h] */
        @Override // p522zh.o
        public final void onError(Throwable th2) {
            this.f9391a.onError(th2);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, zh.h] */
        @Override // p522zh.o, Ve.g
        public final void onSuccess(T t9) {
            ?? r10 = this.f9391a;
            try {
                if (this.f9392b.test(t9)) {
                    r10.onSuccess(t9);
                } else {
                    r10.b();
                }
            } catch (Throwable th2) {
                Bh.b.j(th2);
                r10.onError(th2);
            }
        }
    }

    public e(m mVar, Dh.h hVar) {
        this.f9389a = mVar;
        this.f9390b = hVar;
    }

    @Override // p522zh.g
    public final void c(p522zh.h<? super T> hVar) {
        this.f9389a.b(new a(hVar, this.f9390b));
    }
}
