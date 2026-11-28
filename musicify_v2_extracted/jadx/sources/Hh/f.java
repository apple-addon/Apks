package Hh;

import java.util.concurrent.atomic.AtomicReference;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f<T> extends AtomicReference<Ah.b> implements o<T>, Ah.b {
    private static final long serialVersionUID = -7012088219455310787L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dh.e<? super T> f6319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.e<? super Throwable> f6320b;

    public f(Dh.e<? super T> eVar, Dh.e<? super Throwable> eVar2) {
        this.f6319a = eVar;
        this.f6320b = eVar2;
    }

    @Override // p522zh.o
    public final void a(Ah.b bVar) {
        Eh.b.o(this, bVar);
    }

    @Override // Ah.b
    public final void dispose() {
        Eh.b.a(this);
    }

    @Override // Ah.b
    public final boolean e() {
        return get() == Eh.b.DISPOSED;
    }

    @Override // p522zh.o
    public final void onError(Throwable th2) {
        lazySet(Eh.b.DISPOSED);
        try {
            this.f6320b.accept(th2);
        } catch (Throwable th3) {
            Bh.b.j(th3);
            Vh.a.a(new Bh.a(th2, th3));
        }
    }

    @Override // p522zh.o, Ve.g
    public final void onSuccess(T t9) {
        lazySet(Eh.b.DISPOSED);
        try {
            this.f6319a.accept(t9);
        } catch (Throwable th2) {
            Bh.b.j(th2);
            Vh.a.a(th2);
        }
    }
}
