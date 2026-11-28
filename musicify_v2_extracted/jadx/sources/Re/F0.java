package Re;

import com.google.android.gms.internal.measurement.C4656n5;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class F0 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ G0 f17242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ String f17243b;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        L0 l10 = new L0(this.f17242a, this.f17243b);
        com.google.android.gms.internal.measurement.Y3 y10 = new com.google.android.gms.internal.measurement.Y3("internal.remoteConfig");
        y10.f53815b.put("getValue", new C4656n5(l10));
        return y10;
    }
}
