package Ih;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w<T, U extends Collection<? super T>> extends p522zh.m<U> implements Gh.a<U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f7821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rh.b f7822b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U extends Collection<? super T>> implements p522zh.f<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super U> f7823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public zk.c f7824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public U f7825c;

        public a(p522zh.o<? super U> oVar, U u9) {
            this.f7823a = oVar;
            this.f7825c = u9;
        }

        @Override // zk.b
        public final void b() {
            this.f7824b = Qh.g.CANCELLED;
            this.f7823a.onSuccess(this.f7825c);
        }

        @Override // zk.b
        public final void c(T t9) {
            this.f7825c.add(t9);
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            if (Qh.g.n(this.f7824b, cVar)) {
                this.f7824b = cVar;
                this.f7823a.a(this);
                cVar.s(Long.MAX_VALUE);
            }
        }

        @Override // Ah.b
        public final void dispose() {
            this.f7824b.cancel();
            this.f7824b = Qh.g.CANCELLED;
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f7824b == Qh.g.CANCELLED;
        }

        @Override // zk.b
        public final void onError(Throwable th2) {
            this.f7825c = null;
            this.f7824b = Qh.g.CANCELLED;
            this.f7823a.onError(th2);
        }
    }

    public w(d dVar) {
        Rh.b bVar = Rh.b.INSTANCE;
        this.f7821a = dVar;
        this.f7822b = bVar;
    }

    @Override // Gh.a
    public final v c() {
        return new v(this.f7821a, this.f7822b);
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super U> oVar) {
        try {
            this.f7822b.getClass();
            ArrayList arrayList = new ArrayList();
            Rh.f.a aVar = Rh.f.f18301a;
            this.f7821a.g(new a(oVar, arrayList));
        } catch (Throwable th2) {
            Bh.b.j(th2);
            oVar.a(Eh.c.INSTANCE);
            oVar.onError(th2);
        }
    }
}
