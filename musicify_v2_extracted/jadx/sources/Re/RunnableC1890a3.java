package Re;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC4665p0;

/* JADX INFO: renamed from: Re.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1890a3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f17700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4665p0 f17701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K2 f17702c;

    public RunnableC1890a3(K2 k10, k4 k4Var, InterfaceC4665p0 interfaceC4665p0) {
        this.f17700a = k4Var;
        this.f17701b = interfaceC4665p0;
        this.f17702c = k10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k4 k4Var = this.f17700a;
        InterfaceC4665p0 interfaceC4665p0 = this.f17701b;
        K2 k10 = this.f17702c;
        try {
            try {
                if (!k10.d().s().i(C2007y1.a.ANALYTICS_STORAGE)) {
                    k10.j().l.b("Analytics storage consent denied; will not get app instance id");
                    k10.h().J(null);
                    k10.d().f18202h.b(null);
                    k10.e().M(null, interfaceC4665p0);
                    return;
                }
                U u9 = k10.f17447d;
                if (u9 == null) {
                    k10.j().f17991f.b("Failed to get app instance id");
                    k10.e().M(null, interfaceC4665p0);
                    return;
                }
                String strX0 = u9.x0(k4Var);
                if (strX0 != null) {
                    k10.h().J(strX0);
                    k10.d().f18202h.b(strX0);
                }
                k10.A();
                k10.e().M(strX0, interfaceC4665p0);
            } catch (RemoteException e10) {
                k10.j().f17991f.a(e10, "Failed to get app instance id");
                k10.e().M(null, interfaceC4665p0);
            }
        } catch (Throwable th2) {
            k10.e().M(null, interfaceC4665p0);
            throw th2;
        }
    }
}
