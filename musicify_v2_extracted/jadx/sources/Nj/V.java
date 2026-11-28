package Nj;

import Uj.C2509h;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V<T> extends Uj.u<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13590e = AtomicIntegerFieldUpdater.newUpdater(V.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public V() {
        throw null;
    }

    @Override // Uj.u, Nj.C1733x0
    public final void K(Object obj) {
        M(obj);
    }

    @Override // Uj.u, Nj.C1733x0
    public final void M(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f13590e;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                C2509h.a(Eg.b.f(obj), com.apple.android.music.library3.W.c(this.f22960d));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
