package p371Re;

import com.google.android.gms.internal.measurement.C17142d6;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Re.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class CallableC5154I0 implements Callable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5144G0 f17636a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ String f17637b;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        CallableC5164K0 callableC5164K0 = new CallableC5164K0();
        callableC5164K0.f17668a = this.f17636a;
        callableC5164K0.f17669b = this.f17637b;
        return new C17142d6(callableC5164K0);
    }
}
