package p371Re;

import com.google.android.gms.internal.measurement.InterfaceC17223p0;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import je.C19516f;
import p195J3.C2505j;

/* JADX INFO: renamed from: Re.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5262d1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC17223p0 f18028a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5143G f18029b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18030c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AppMeasurementDynamiteService f18031d;

    public RunnableC5262d1(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC17223p0 interfaceC17223p0, C5143G c5143g, String str) {
        this.f18028a = interfaceC17223p0;
        this.f18029b = c5143g;
        this.f18030c = str;
        this.f18031d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5166K2 c5166k2M3998d = C2505j.m3998d(this.f18031d.f55657f);
        int iM25890b = C19516f.f62744b.m25890b(c5166k2M3998d.m7965e().f18376a.f17811a, 12451000);
        InterfaceC17223p0 interfaceC17223p0 = this.f18028a;
        if (iM25890b == 0) {
            c5166k2M3998d.m7494t(new RunnableC5282g3(c5166k2M3998d, this.f18029b, this.f18030c, interfaceC17223p0));
        } else {
            c5166k2M3998d.mo7589j().f18227j.m7868b("Not bundling data. Service unavailable or out of date");
            c5166k2M3998d.m7965e().m7900K(interfaceC17223p0, new byte[0]);
        }
    }
}
