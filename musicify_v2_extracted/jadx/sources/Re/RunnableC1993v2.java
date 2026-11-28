package Re;

import J3.C1344j;
import com.google.android.gms.internal.measurement.InterfaceC4665p0;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: renamed from: Re.v2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1993v2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4665p0 f18162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f18164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f18165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f18166e;

    public RunnableC1993v2(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC4665p0 interfaceC4665p0, String str, String str2, boolean z10) {
        this.f18162a = interfaceC4665p0;
        this.f18163b = str;
        this.f18164c = str2;
        this.f18165d = z10;
        this.f18166e = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K2 k2D = C1344j.d(this.f18166e.f54212f);
        k2D.t(new S2(k2D, this.f18163b, this.f18164c, k2D.B(false), this.f18165d, this.f18162a));
    }
}
