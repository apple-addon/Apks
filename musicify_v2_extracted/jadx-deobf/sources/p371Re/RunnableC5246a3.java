package p371Re;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC17223p0;

/* JADX INFO: renamed from: Re.a3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5246a3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5307k4 f17929a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC17223p0 f17930b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5166K2 f17931c;

    public RunnableC5246a3(C5166K2 c5166k2, C5307k4 c5307k4, InterfaceC17223p0 interfaceC17223p0) {
        this.f17929a = c5307k4;
        this.f17930b = interfaceC17223p0;
        this.f17931c = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5307k4 c5307k4 = this.f17929a;
        InterfaceC17223p0 interfaceC17223p0 = this.f17930b;
        C5166K2 c5166k2 = this.f17931c;
        try {
            try {
                if (!c5166k2.m7964d().m7991s().m8009i(C5387y1.a.ANALYTICS_STORAGE)) {
                    c5166k2.mo7589j().f18229l.m7868b("Analytics storage consent denied; will not get app instance id");
                    c5166k2.m7518h().m7468J(null);
                    c5166k2.m7964d().f18437h.m7414b(null);
                    c5166k2.m7965e().m7902M(null, interfaceC17223p0);
                    return;
                }
                InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
                if (interfaceC5212U == null) {
                    c5166k2.mo7589j().f18224f.m7868b("Failed to get app instance id");
                    c5166k2.m7965e().m7902M(null, interfaceC17223p0);
                    return;
                }
                String strMo7628x0 = interfaceC5212U.mo7628x0(c5307k4);
                if (strMo7628x0 != null) {
                    c5166k2.m7518h().m7468J(strMo7628x0);
                    c5166k2.m7964d().f18437h.m7414b(strMo7628x0);
                }
                c5166k2.m7488A();
                c5166k2.m7965e().m7902M(strMo7628x0, interfaceC17223p0);
            } catch (RemoteException e10) {
                c5166k2.mo7589j().f18224f.m7867a(e10, "Failed to get app instance id");
                c5166k2.m7965e().m7902M(null, interfaceC17223p0);
            }
        } catch (Throwable th2) {
            c5166k2.m7965e().m7902M(null, interfaceC17223p0);
            throw th2;
        }
    }
}
