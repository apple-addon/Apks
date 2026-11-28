package p371Re;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC17223p0;
import java.util.ArrayList;

/* JADX INFO: renamed from: Re.l3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5312l3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f18209a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18210b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5307k4 f18211c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC17223p0 f18212d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5166K2 f18213e;

    public RunnableC5312l3(C5166K2 c5166k2, String str, String str2, C5307k4 c5307k4, InterfaceC17223p0 interfaceC17223p0) {
        this.f18209a = str;
        this.f18210b = str2;
        this.f18211c = c5307k4;
        this.f18212d = interfaceC17223p0;
        this.f18213e = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5307k4 c5307k4 = this.f18211c;
        String str = this.f18210b;
        String str2 = this.f18209a;
        InterfaceC17223p0 interfaceC17223p0 = this.f18212d;
        C5166K2 c5166k2 = this.f18213e;
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            try {
                InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
                if (interfaceC5212U == null) {
                    c5166k2.mo7589j().f18224f.m7869c("Failed to get conditional properties; not connected to service", str2, str);
                    c5166k2.m7965e().m7898I(interfaceC17223p0, arrayList);
                } else {
                    ArrayList<Bundle> arrayListM7879c0 = C5331o4.m7879c0(interfaceC5212U.mo7615J3(str2, str, c5307k4));
                    c5166k2.m7488A();
                    c5166k2.m7965e().m7898I(interfaceC17223p0, arrayListM7879c0);
                }
            } catch (RemoteException e10) {
                c5166k2.mo7589j().f18224f.m7870d("Failed to get conditional properties; remote exception", str2, str, e10);
                c5166k2.m7965e().m7898I(interfaceC17223p0, arrayList);
            }
        } catch (Throwable th2) {
            c5166k2.m7965e().m7898I(interfaceC17223p0, arrayList);
            throw th2;
        }
    }
}
