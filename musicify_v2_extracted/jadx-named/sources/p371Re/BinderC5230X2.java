package p371Re;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.X2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC5230X2 extends AbstractBinderC5237Z {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AtomicReference f17903f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C5166K2 f17904g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC5230X2(C5166K2 c5166k2, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
        this.f17903f = atomicReference;
        this.f17904g = c5166k2;
    }

    @Override // p371Re.InterfaceC5243a0
    /* JADX INFO: renamed from: r1 */
    public final void mo7638r1(C5226W3 c5226w3) {
        synchronized (this.f17903f) {
            this.f17904g.mo7589j().f18220H.m7867a(Integer.valueOf(c5226w3.f17898a.size()), "[sgtm] Got upload batches from service. count");
            this.f17903f.set(c5226w3);
            this.f17903f.notifyAll();
        }
    }
}
