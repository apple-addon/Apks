package Hh;

import G8.x;
import java.util.concurrent.atomic.AtomicReference;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<T> extends AtomicReference<Ah.b> implements o<T>, Ah.b {
    private static final long serialVersionUID = 4943102778943297569L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x.d f6314a;

    public d(x.d dVar) {
        this.f6314a = dVar;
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
        try {
            lazySet(Eh.b.DISPOSED);
            this.f6314a.a(th2, null);
        } catch (Throwable th3) {
            Bh.b.j(th3);
            Vh.a.a(new Bh.a(th2, th3));
        }
    }

    @Override // p522zh.o, Ve.g
    public final void onSuccess(T t9) {
        try {
            lazySet(Eh.b.DISPOSED);
            this.f6314a.a(null, t9);
        } catch (Throwable th2) {
            Bh.b.j(th2);
            Vh.a.a(th2);
        }
    }
}
