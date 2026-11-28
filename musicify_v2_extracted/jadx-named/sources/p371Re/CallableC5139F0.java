package p371Re;

import com.google.android.gms.internal.measurement.C17101Y3;
import com.google.android.gms.internal.measurement.C17214n5;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CallableC5139F0 implements Callable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5144G0 f17461a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ String f17462b;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C5169L0 c5169l0 = new C5169L0(this.f17461a, this.f17462b);
        C17101Y3 c17101y3 = new C17101Y3("internal.remoteConfig");
        c17101y3.f55259b.put("getValue", new C17214n5(c5169l0));
        return c17101y3;
    }
}
