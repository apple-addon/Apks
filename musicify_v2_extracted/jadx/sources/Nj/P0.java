package Nj;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P0 extends AbstractC1731w0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13576g = AtomicIntegerFieldUpdater.newUpdater(P0.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Thread f13577e = Thread.currentThread();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC1688a0 f13578f;

    public static void l(int i10) {
        throw new IllegalStateException(("Illegal state " + i10).toString());
    }

    @Override // Nj.AbstractC1731w0
    public final boolean i() {
        return true;
    }

    @Override // Nj.AbstractC1731w0
    public final void j(Throwable th2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        do {
            atomicIntegerFieldUpdater = f13576g;
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1 || i10 == 2 || i10 == 3) {
                    return;
                }
                l(i10);
                throw null;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 2));
        this.f13577e.interrupt();
        atomicIntegerFieldUpdater.set(this, 3);
    }

    public final void k() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f13576g;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        l(i10);
                        throw null;
                    }
                }
            } else if (atomicIntegerFieldUpdater.compareAndSet(this, i10, 1)) {
                InterfaceC1688a0 interfaceC1688a0 = this.f13578f;
                if (interfaceC1688a0 != null) {
                    interfaceC1688a0.dispose();
                    return;
                }
                return;
            }
        }
    }
}
