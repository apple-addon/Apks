package Re;

/* JADX INFO: renamed from: Re.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1979s3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC4665p0 f18104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f18105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f18106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.measurement.internal.AppMeasurementDynamiteService f18107d;

    public RunnableC1979s3(com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r1, com.google.android.gms.internal.measurement.InterfaceC4665p0 r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f18104a = r2
            r0.f18105b = r3
            r0.f18106c = r4
            r0.f18107d = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r0 = r7.f18107d
            Re.R0 r0 = r0.f54212f
            Re.K2 r2 = J3.C1344j.d(r0)
            r0 = 0
            Re.k4 r5 = r2.B(r0)
            Re.l3 r1 = new Re.l3
            java.lang.String r4 = r7.f18106c
            com.google.android.gms.internal.measurement.p0 r6 = r7.f18104a
            java.lang.String r3 = r7.f18105b
            r1.<init>(r2, r3, r4, r5, r6)
            r2.t(r1)
            return
    }
}
