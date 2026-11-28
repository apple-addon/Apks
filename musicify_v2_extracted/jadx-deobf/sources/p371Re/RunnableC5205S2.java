package p371Re;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC17223p0;

/* JADX INFO: renamed from: Re.S2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5205S2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f17858a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f17859b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5307k4 f17860c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f17861d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC17223p0 f17862e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C5166K2 f17863f;

    public RunnableC5205S2(C5166K2 c5166k2, String str, String str2, C5307k4 c5307k4, boolean z10, InterfaceC17223p0 interfaceC17223p0) {
        this.f17858a = str;
        this.f17859b = str2;
        this.f17860c = c5307k4;
        this.f17861d = z10;
        this.f17862e = interfaceC17223p0;
        this.f17863f = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5307k4 c5307k4 = this.f17860c;
        String str = this.f17858a;
        InterfaceC17223p0 interfaceC17223p0 = this.f17862e;
        C5166K2 c5166k2 = this.f17863f;
        Bundle bundle = new Bundle();
        try {
            try {
                InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
                String str2 = this.f17859b;
                if (interfaceC5212U == null) {
                    c5166k2.mo7589j().f18224f.m7869c("Failed to get user properties; not connected to service", str, str2);
                    c5166k2.m7965e().m7897H(interfaceC17223p0, bundle);
                } else {
                    Bundle bundleM7889v = C5331o4.m7889v(interfaceC5212U.mo7612E3(str, str2, this.f17861d, c5307k4));
                    c5166k2.m7488A();
                    c5166k2.m7965e().m7897H(interfaceC17223p0, bundleM7889v);
                }
            } catch (RemoteException e10) {
                c5166k2.mo7589j().f18224f.m7869c("Failed to get user properties; remote exception", str, e10);
                c5166k2.m7965e().m7897H(interfaceC17223p0, bundle);
            }
        } catch (Throwable th2) {
            c5166k2.m7965e().m7897H(interfaceC17223p0, bundle);
            throw th2;
        }
    }
}
