package Nj;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: Nj.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1718p0 extends AbstractC1731w0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13649f = AtomicIntegerFieldUpdater.newUpdater(C1718p0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1729v0 f13650e;

    public C1718p0(C1729v0 c1729v0) {
        this.f13650e = c1729v0;
    }

    @Override // Nj.AbstractC1731w0
    public final boolean i() {
        return true;
    }

    @Override // Nj.AbstractC1731w0
    public final void j(Throwable th2) {
        if (f13649f.compareAndSet(this, 0, 1)) {
            this.f13650e.invoke(th2);
        }
    }
}
