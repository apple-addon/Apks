package p371Re;

import com.google.android.gms.internal.measurement.InterfaceC17223p0;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import p195J3.C2505j;

/* JADX INFO: renamed from: Re.v2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5371v2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC17223p0 f18397a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18398b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18399c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f18400d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AppMeasurementDynamiteService f18401e;

    public RunnableC5371v2(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC17223p0 interfaceC17223p0, String str, String str2, boolean z10) {
        this.f18397a = interfaceC17223p0;
        this.f18398b = str;
        this.f18399c = str2;
        this.f18400d = z10;
        this.f18401e = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5166K2 c5166k2M3998d = C2505j.m3998d(this.f18401e.f55657f);
        c5166k2M3998d.m7494t(new RunnableC5205S2(c5166k2M3998d, this.f18398b, this.f18399c, c5166k2M3998d.m7489B(false), this.f18400d, this.f18397a));
    }
}
