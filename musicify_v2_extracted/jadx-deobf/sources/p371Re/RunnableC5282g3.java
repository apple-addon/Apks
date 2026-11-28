package p371Re;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC17223p0;

/* JADX INFO: renamed from: Re.g3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5282g3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5143G f18075a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18076b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC17223p0 f18077c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5166K2 f18078d;

    public RunnableC5282g3(C5166K2 c5166k2, C5143G c5143g, String str, InterfaceC17223p0 interfaceC17223p0) {
        this.f18075a = c5143g;
        this.f18076b = str;
        this.f18077c = interfaceC17223p0;
        this.f18078d = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC17223p0 interfaceC17223p0 = this.f18077c;
        C5166K2 c5166k2 = this.f18078d;
        try {
            try {
                InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
                if (interfaceC5212U == null) {
                    c5166k2.mo7589j().f18224f.m7868b("Discarding data. Failed to send event to service to bundle");
                    c5166k2.m7965e().m7900K(interfaceC17223p0, null);
                } else {
                    byte[] bArrMo7625m3 = interfaceC5212U.mo7625m3(this.f18075a, this.f18076b);
                    c5166k2.m7488A();
                    c5166k2.m7965e().m7900K(interfaceC17223p0, bArrMo7625m3);
                }
            } catch (RemoteException e10) {
                c5166k2.mo7589j().f18224f.m7867a(e10, "Failed to send event to the service to bundle");
                c5166k2.m7965e().m7900K(interfaceC17223p0, null);
            }
        } catch (Throwable th2) {
            c5166k2.m7965e().m7900K(interfaceC17223p0, null);
            throw th2;
        }
    }
}
