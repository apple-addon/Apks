package Re;

import J3.C1344j;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC4665p0;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17209c;

    public /* synthetic */ C1(Object obj, int i10, Object obj2) {
        this.f17207a = i10;
        this.f17208b = obj2;
        this.f17209c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f17207a) {
            case 0:
                K2 k2D = C1344j.d(((AppMeasurementDynamiteService) this.f17209c).f54212f);
                k2D.t(new RunnableC1890a3(k2D, k2D.B(false), (InterfaceC4665p0) this.f17208b));
                break;
            default:
                k4 k4Var = (k4) this.f17208b;
                K2 k10 = (K2) this.f17209c;
                U u9 = k10.f17447d;
                if (u9 == null) {
                    k10.j().f17991f.b("Discarding data. Failed to send app launch");
                } else {
                    try {
                        u9.Q(k4Var);
                        k10.f18141a.p().s();
                        k10.q(u9, null, k4Var);
                        k10.A();
                    } catch (RemoteException e10) {
                        k10.j().f17991f.a(e10, "Failed to send app launch to the service");
                    }
                }
                break;
        }
    }
}
