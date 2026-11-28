package Re;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC4665p0;

/* JADX INFO: renamed from: Re.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1920g3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f17844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4665p0 f17846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K2 f17847d;

    public RunnableC1920g3(K2 k10, G g10, String str, InterfaceC4665p0 interfaceC4665p0) {
        this.f17844a = g10;
        this.f17845b = str;
        this.f17846c = interfaceC4665p0;
        this.f17847d = k10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC4665p0 interfaceC4665p0 = this.f17846c;
        K2 k10 = this.f17847d;
        try {
            try {
                U u9 = k10.f17447d;
                if (u9 == null) {
                    k10.j().f17991f.b("Discarding data. Failed to send event to service to bundle");
                    k10.e().K(interfaceC4665p0, null);
                } else {
                    byte[] bArrM3 = u9.m3(this.f17844a, this.f17845b);
                    k10.A();
                    k10.e().K(interfaceC4665p0, bArrM3);
                }
            } catch (RemoteException e10) {
                k10.j().f17991f.a(e10, "Failed to send event to the service to bundle");
                k10.e().K(interfaceC4665p0, null);
            }
        } catch (Throwable th2) {
            k10.e().K(interfaceC4665p0, null);
            throw th2;
        }
    }
}
