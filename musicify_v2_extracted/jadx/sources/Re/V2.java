package Re;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V2 extends Y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f17658f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V2(AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
        this.f17658f = atomicReference;
    }

    @Override // Re.V
    public final void H2(List<O3> list) {
        synchronized (this.f17658f) {
            this.f17658f.set(list);
            this.f17658f.notifyAll();
        }
    }
}
