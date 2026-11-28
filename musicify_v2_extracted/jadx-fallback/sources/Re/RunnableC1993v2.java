package Re;

/* JADX INFO: renamed from: Re.v2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1993v2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC4665p0 f18162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f18163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f18164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f18165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.measurement.internal.AppMeasurementDynamiteService f18166e;

    public RunnableC1993v2(com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r1, com.google.android.gms.internal.measurement.InterfaceC4665p0 r2, java.lang.String r3, java.lang.String r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f18162a = r2
            r0.f18163b = r3
            r0.f18164c = r4
            r0.f18165d = r5
            r0.f18166e = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r8 = this;
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r0 = r8.f18166e
            Re.R0 r0 = r0.f54212f
            Re.K2 r2 = J3.C1344j.d(r0)
            r0 = 0
            Re.k4 r5 = r2.B(r0)
            Re.S2 r1 = new Re.S2
            boolean r6 = r8.f18165d
            com.google.android.gms.internal.measurement.p0 r7 = r8.f18162a
            java.lang.String r3 = r8.f18163b
            java.lang.String r4 = r8.f18164c
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r2.t(r1)
            return
    }
}
