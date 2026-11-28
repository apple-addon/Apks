package p292Nj;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: Nj.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4071P0 extends AbstractC4134w0 {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13750g = AtomicIntegerFieldUpdater.newUpdater(C4071P0.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* JADX INFO: renamed from: e */
    public final Thread f13751e = Thread.currentThread();

    /* JADX INFO: renamed from: f */
    public InterfaceC4090a0 f13752f;

    /* JADX INFO: renamed from: l */
    public static void m6174l(int i10) {
        throw new IllegalStateException(("Illegal state " + i10).toString());
    }

    @Override // p292Nj.AbstractC4134w0
    /* JADX INFO: renamed from: i */
    public final boolean mo6140i() {
        return true;
    }

    @Override // p292Nj.AbstractC4134w0
    /* JADX INFO: renamed from: j */
    public final void mo6141j(Throwable th2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        do {
            atomicIntegerFieldUpdater = f13750g;
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1 || i10 == 2 || i10 == 3) {
                    return;
                }
                m6174l(i10);
                throw null;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 2));
        this.f13751e.interrupt();
        atomicIntegerFieldUpdater.set(this, 3);
    }

    /* JADX INFO: renamed from: k */
    public final void m6175k() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f13750g;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        m6174l(i10);
                        throw null;
                    }
                }
            } else if (atomicIntegerFieldUpdater.compareAndSet(this, i10, 1)) {
                InterfaceC4090a0 interfaceC4090a0 = this.f13752f;
                if (interfaceC4090a0 != null) {
                    interfaceC4090a0.dispose();
                    return;
                }
                return;
            }
        }
    }
}
