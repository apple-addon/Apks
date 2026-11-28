package Re;

import J3.C1344j;
import com.google.android.gms.internal.measurement.InterfaceC4665p0;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import p206je.C5159f;

/* JADX INFO: renamed from: Re.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1903d1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4665p0 f17797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f17798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f17799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f17800d;

    public RunnableC1903d1(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC4665p0 interfaceC4665p0, G g10, String str) {
        this.f17797a = interfaceC4665p0;
        this.f17798b = g10;
        this.f17799c = str;
        this.f17800d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K2 k2D = C1344j.d(this.f17800d.f54212f);
        int iB = C5159f.f61155b.b(k2D.e().f18141a.f17583a, 12451000);
        InterfaceC4665p0 interfaceC4665p0 = this.f17797a;
        if (iB == 0) {
            k2D.t(new RunnableC1920g3(k2D, this.f17798b, this.f17799c, interfaceC4665p0));
        } else {
            k2D.j().f17994j.b("Not bundling data. Service unavailable or out of date");
            k2D.e().K(interfaceC4665p0, new byte[0]);
        }
    }
}
