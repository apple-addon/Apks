package p371Re;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC17223p0;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import p195J3.C2505j;

/* JADX INFO: renamed from: Re.C1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5125C1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17426a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17427b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f17428c;

    public /* synthetic */ RunnableC5125C1(Object obj, int i10, Object obj2) {
        this.f17426a = i10;
        this.f17427b = obj2;
        this.f17428c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f17426a) {
            case 0:
                C5166K2 c5166k2M3998d = C2505j.m3998d(((AppMeasurementDynamiteService) this.f17428c).f55657f);
                c5166k2M3998d.m7494t(new RunnableC5246a3(c5166k2M3998d, c5166k2M3998d.m7489B(false), (InterfaceC17223p0) this.f17427b));
                break;
            default:
                C5307k4 c5307k4 = (C5307k4) this.f17427b;
                C5166K2 c5166k2 = (C5166K2) this.f17428c;
                InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
                if (interfaceC5212U == null) {
                    c5166k2.mo7589j().f18224f.m7868b("Discarding data. Failed to send app launch");
                } else {
                    try {
                        interfaceC5212U.mo7620Q(c5307k4);
                        c5166k2.f18376a.m7595p().m7727s();
                        c5166k2.m7491q(interfaceC5212U, null, c5307k4);
                        c5166k2.m7488A();
                    } catch (RemoteException e10) {
                        c5166k2.mo7589j().f18224f.m7867a(e10, "Failed to send app launch to the service");
                    }
                }
                break;
        }
    }
}
