package p371Re;

import com.google.android.gms.internal.measurement.InterfaceC17223p0;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import p195J3.C2505j;

/* JADX INFO: renamed from: Re.s3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5354s3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC17223p0 f18339a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18340b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18341c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AppMeasurementDynamiteService f18342d;

    public RunnableC5354s3(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC17223p0 interfaceC17223p0, String str, String str2) {
        this.f18339a = interfaceC17223p0;
        this.f18340b = str;
        this.f18341c = str2;
        this.f18342d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5166K2 c5166k2M3998d = C2505j.m3998d(this.f18342d.f55657f);
        C5307k4 c5307k4M7489B = c5166k2M3998d.m7489B(false);
        c5166k2M3998d.m7494t(new RunnableC5312l3(c5166k2M3998d, this.f18340b, this.f18341c, c5307k4M7489B, this.f18339a));
    }
}
