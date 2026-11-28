package p371Re;

import android.content.ComponentName;

/* JADX INFO: renamed from: Re.q3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5342q3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ServiceConnectionC5324n3 f18308a;

    public RunnableC5342q3(ServiceConnectionC5324n3 serviceConnectionC5324n3) {
        this.f18308a = serviceConnectionC5324n3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ServiceConnectionC5324n3 serviceConnectionC5324n3 = this.f18308a;
        C5166K2 c5166k2 = serviceConnectionC5324n3.f18250c;
        ComponentName componentName = new ComponentName(serviceConnectionC5324n3.f18250c.f18376a.f17811a, "com.google.android.gms.measurement.AppMeasurementService");
        c5166k2.mo7517g();
        if (c5166k2.f17671d != null) {
            c5166k2.f17671d = null;
            c5166k2.mo7589j().f18220H.m7867a(componentName, "Disconnected from device MeasurementService");
            c5166k2.mo7517g();
            c5166k2.m7495u();
        }
    }
}
