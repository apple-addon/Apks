package Re;

import android.content.ComponentName;

/* JADX INFO: renamed from: Re.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1970q3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ServiceConnectionC1955n3 f18073a;

    public RunnableC1970q3(ServiceConnectionC1955n3 serviceConnectionC1955n3) {
        this.f18073a = serviceConnectionC1955n3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ServiceConnectionC1955n3 serviceConnectionC1955n3 = this.f18073a;
        K2 k10 = serviceConnectionC1955n3.f18016c;
        ComponentName componentName = new ComponentName(serviceConnectionC1955n3.f18016c.f18141a.f17583a, "com.google.android.gms.measurement.AppMeasurementService");
        k10.g();
        if (k10.f17447d != null) {
            k10.f17447d = null;
            k10.j().f17987H.a(componentName, "Disconnected from device MeasurementService");
            k10.g();
            k10.u();
        }
    }
}
