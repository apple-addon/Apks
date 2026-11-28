package Re;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X2 extends Z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f17674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ K2 f17675g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X2(K2 k10, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
        this.f17674f = atomicReference;
        this.f17675g = k10;
    }

    @Override // Re.InterfaceC1887a0
    public final void r1(W3 w10) {
        synchronized (this.f17674f) {
            this.f17675g.j().f17987H.a(Integer.valueOf(w10.f17669a.size()), "[sgtm] Got upload batches from service. count");
            this.f17674f.set(w10);
            this.f17674f.notifyAll();
        }
    }
}
