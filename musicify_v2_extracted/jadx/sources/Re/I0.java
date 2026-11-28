package Re;

import com.google.android.gms.internal.measurement.d6;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class I0 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ G0 f17413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ String f17414b;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        K0 k10 = new K0();
        k10.f17444a = this.f17413a;
        k10.f17445b = this.f17414b;
        return new d6(k10);
    }
}
