package p371Re;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.V2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC5220V2 extends AbstractBinderC5232Y {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AtomicReference f17887f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC5220V2(AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
        this.f17887f = atomicReference;
    }

    @Override // p371Re.InterfaceC5217V
    /* JADX INFO: renamed from: H2 */
    public final void mo7631H2(List<C5187O3> list) {
        synchronized (this.f17887f) {
            this.f17887f.set(list);
            this.f17887f.notifyAll();
        }
    }
}
