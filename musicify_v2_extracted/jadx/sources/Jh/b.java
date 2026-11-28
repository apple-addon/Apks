package Jh;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> extends AtomicReference<Ah.b> implements p522zh.h<T>, Ah.b {
    private static final long serialVersionUID = -6076952298809384986L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dh.e<? super T> f9384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.e<? super Throwable> f9385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fh.a.d f9386c;

    public b(Dh.e eVar, Dh.e eVar2) {
        Fh.a.d dVar = Fh.a.f4430c;
        this.f9384a = eVar;
        this.f9385b = eVar2;
        this.f9386c = dVar;
    }

    @Override // p522zh.h
    public final void a(Ah.b bVar) {
        Eh.b.o(this, bVar);
    }

    @Override // p522zh.h
    public final void b() {
        lazySet(Eh.b.DISPOSED);
        try {
            this.f9386c.getClass();
        } catch (Throwable th2) {
            Bh.b.j(th2);
            Vh.a.a(th2);
        }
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
        lazySet(Eh.b.DISPOSED);
        try {
            this.f9385b.accept(th2);
        } catch (Throwable th3) {
            Bh.b.j(th3);
            Vh.a.a(new Bh.a(th2, th3));
        }
    }

    @Override // p522zh.h
    public final void onSuccess(T t9) {
        lazySet(Eh.b.DISPOSED);
        try {
            this.f9384a.accept(t9);
        } catch (Throwable th2) {
            Bh.b.j(th2);
            Vh.a.a(th2);
        }
    }
}
