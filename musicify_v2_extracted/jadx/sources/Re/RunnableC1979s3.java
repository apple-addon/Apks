package Re;

import J3.C1344j;
import com.google.android.gms.internal.measurement.InterfaceC4665p0;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: renamed from: Re.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1979s3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4665p0 f18104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f18106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f18107d;

    public RunnableC1979s3(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC4665p0 interfaceC4665p0, String str, String str2) {
        this.f18104a = interfaceC4665p0;
        this.f18105b = str;
        this.f18106c = str2;
        this.f18107d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K2 k2D = C1344j.d(this.f18107d.f54212f);
        k4 k4VarB = k2D.B(false);
        k2D.t(new RunnableC1945l3(k2D, this.f18105b, this.f18106c, k4VarB, this.f18104a));
    }
}
