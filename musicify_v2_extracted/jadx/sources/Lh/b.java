package Lh;

import O7.f;
import Qh.d;
import Qh.g;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f11779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fh.a.e f11780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fh.a.e f11781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fh.a.e f11782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f11783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Fh.a.d f11784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Fh.a.e f11785h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Fh.a.f f11786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Fh.a.d f11787k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.f<T>, zk.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final zk.b<? super T> f11788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b<T> f11789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public zk.c f11790c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f11791d;

        public a(zk.b<? super T> bVar, b<T> bVar2) {
            this.f11788a = bVar;
            this.f11789b = bVar2;
        }

        @Override // zk.b
        public final void b() {
            zk.b<? super T> bVar = this.f11788a;
            b<T> bVar2 = this.f11789b;
            if (this.f11791d) {
                return;
            }
            this.f11791d = true;
            try {
                bVar2.f11783f.run();
                bVar.b();
                try {
                    bVar2.f11784g.getClass();
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    Vh.a.a(th2);
                }
            } catch (Throwable th3) {
                Bh.b.j(th3);
                bVar.onError(th3);
            }
        }

        @Override // zk.b
        public final void c(T t9) {
            b<T> bVar = this.f11789b;
            if (this.f11791d) {
                return;
            }
            try {
                bVar.f11780c.getClass();
                this.f11788a.c(t9);
                try {
                    bVar.f11781d.getClass();
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    onError(th2);
                }
            } catch (Throwable th3) {
                Bh.b.j(th3);
                onError(th3);
            }
        }

        @Override // zk.c
        public final void cancel() {
            try {
                this.f11789b.f11787k.getClass();
            } catch (Throwable th2) {
                Bh.b.j(th2);
                Vh.a.a(th2);
            }
            this.f11790c.cancel();
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            zk.b<? super T> bVar = this.f11788a;
            if (g.n(this.f11790c, cVar)) {
                this.f11790c = cVar;
                try {
                    this.f11789b.f11785h.getClass();
                    bVar.d(this);
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    cVar.cancel();
                    bVar.d(d.INSTANCE);
                    onError(th2);
                }
            }
        }

        @Override // zk.b
        public final void onError(Throwable th2) {
            b<T> bVar = this.f11789b;
            if (this.f11791d) {
                Vh.a.a(th2);
                return;
            }
            this.f11791d = true;
            try {
                bVar.f11782e.getClass();
            } catch (Throwable th3) {
                Bh.b.j(th3);
                th2 = new Bh.a(th2, th3);
            }
            this.f11788a.onError(th2);
            try {
                bVar.f11784g.getClass();
            } catch (Throwable th4) {
                Bh.b.j(th4);
                Vh.a.a(th4);
            }
        }

        @Override // zk.c
        public final void s(long j10) {
            try {
                this.f11789b.f11786j.getClass();
            } catch (Throwable th2) {
                Bh.b.j(th2);
                Vh.a.a(th2);
            }
            this.f11790c.s(j10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, f fVar) {
        super(6);
        Fh.a.e eVar = Fh.a.f4431d;
        Fh.a.d dVar = Fh.a.f4430c;
        Fh.a.f fVar2 = Fh.a.f4433f;
        this.f11779b = cVar;
        this.f11780c = eVar;
        this.f11781d = eVar;
        this.f11782e = eVar;
        this.f11783f = fVar;
        this.f11784g = dVar;
        this.f11785h = eVar;
        this.f11786j = fVar2;
        this.f11787k = dVar;
    }

    @Override // p082de.AbstractC4927f
    public final int a1() {
        return this.f11779b.f11792b.f11761c;
    }
}
