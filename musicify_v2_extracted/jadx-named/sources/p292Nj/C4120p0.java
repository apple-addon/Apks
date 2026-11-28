package p292Nj;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: Nj.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4120p0 extends AbstractC4134w0 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13823f = AtomicIntegerFieldUpdater.newUpdater(C4120p0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: e */
    public final C4132v0 f13824e;

    public C4120p0(C4132v0 c4132v0) {
        this.f13824e = c4132v0;
    }

    @Override // p292Nj.AbstractC4134w0
    /* JADX INFO: renamed from: i */
    public final boolean mo6140i() {
        return true;
    }

    @Override // p292Nj.AbstractC4134w0
    /* JADX INFO: renamed from: j */
    public final void mo6141j(Throwable th2) {
        if (f13823f.compareAndSet(this, 0, 1)) {
            this.f13824e.invoke(th2);
        }
    }
}
