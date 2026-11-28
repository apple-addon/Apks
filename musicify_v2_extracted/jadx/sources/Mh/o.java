package Mh;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p522zh.l f12573b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<Ah.b> implements p522zh.o<T>, Ah.b, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Eh.e f12575b = new Eh.e();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p522zh.m f12576c;

        public a(p522zh.o oVar, p522zh.m mVar) {
            this.f12574a = oVar;
            this.f12576c = mVar;
        }

        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            Eh.b.o(this, bVar);
        }

        @Override // Ah.b
        public final void dispose() {
            Eh.b.a(this);
            Eh.e eVar = this.f12575b;
            eVar.getClass();
            Eh.b.a(eVar);
        }

        @Override // Ah.b
        public final boolean e() {
            return Eh.b.g(get());
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
            this.f12574a.onError(th2);
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T t9) {
            this.f12574a.onSuccess(t9);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f12576c.b(this);
        }
    }

    public o(p522zh.m mVar, p522zh.l lVar) {
        this.f12572a = mVar;
        this.f12573b = lVar;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        a aVar = new a(oVar, this.f12572a);
        oVar.a(aVar);
        Ah.b bVarC = this.f12573b.c(aVar);
        Eh.e eVar = aVar.f12575b;
        eVar.getClass();
        Eh.b.n(eVar, bVarC);
    }
}
