package Hh;

import java.util.concurrent.atomic.AtomicReference;
import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i<T> extends AtomicReference<Ah.b> implements k<T>, Ah.b {
    private static final long serialVersionUID = -7251123623727029452L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dh.e<? super T> f6327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.e<? super Throwable> f6328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fh.a.d f6329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fh.a.e f6330d;

    public i(Dh.e eVar, Dh.e eVar2) {
        Fh.a.d dVar = Fh.a.f4430c;
        Fh.a.e eVar3 = Fh.a.f4431d;
        this.f6327a = eVar;
        this.f6328b = eVar2;
        this.f6329c = dVar;
        this.f6330d = eVar3;
    }

    @Override // p522zh.k
    public final void a(Ah.b bVar) {
        if (Eh.b.o(this, bVar)) {
            try {
                this.f6330d.getClass();
            } catch (Throwable th2) {
                Bh.b.j(th2);
                bVar.dispose();
                onError(th2);
            }
        }
    }

    @Override // p522zh.k
    public final void b() {
        if (e()) {
            return;
        }
        lazySet(Eh.b.DISPOSED);
        try {
            this.f6329c.getClass();
        } catch (Throwable th2) {
            Bh.b.j(th2);
            Vh.a.a(th2);
        }
    }

    @Override // p522zh.k
    public final void c(T t9) {
        if (e()) {
            return;
        }
        try {
            this.f6327a.accept(t9);
        } catch (Throwable th2) {
            Bh.b.j(th2);
            get().dispose();
            onError(th2);
        }
    }

    @Override // Ah.b
    public final void dispose() {
        Eh.b.a(this);
    }

    @Override // Ah.b
    public final boolean e() {
        return get() == Eh.b.DISPOSED;
    }

    @Override // p522zh.k
    public final void onError(Throwable th2) {
        if (e()) {
            Vh.a.a(th2);
            return;
        }
        lazySet(Eh.b.DISPOSED);
        try {
            this.f6328b.accept(th2);
        } catch (Throwable th3) {
            Bh.b.j(th3);
            Vh.a.a(new Bh.a(th2, th3));
        }
    }
}
