package Sh;

import java.util.concurrent.atomic.AtomicReference;
import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T> implements k<T>, Ah.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<Ah.b> f20646a = new AtomicReference<>();

    @Override // p522zh.k
    public final void a(Ah.b bVar) {
        p229kg.b.d(this.f20646a, bVar, getClass());
    }

    @Override // Ah.b
    public final void dispose() {
        Eh.b.a(this.f20646a);
    }

    @Override // Ah.b
    public final boolean e() {
        return this.f20646a.get() == Eh.b.DISPOSED;
    }
}
