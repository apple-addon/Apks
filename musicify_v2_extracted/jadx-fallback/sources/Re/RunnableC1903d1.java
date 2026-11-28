package Re;

/* JADX INFO: renamed from: Re.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1903d1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC4665p0 f17797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.G f17798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.measurement.internal.AppMeasurementDynamiteService f17800d;

    public RunnableC1903d1(com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r1, com.google.android.gms.internal.measurement.InterfaceC4665p0 r2, Re.G r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f17797a = r2
            r0.f17798b = r3
            r0.f17799c = r4
            r0.f17800d = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r0 = r4.f17800d
            Re.R0 r0 = r0.f54212f
            Re.K2 r0 = J3.C1344j.d(r0)
            Re.o4 r1 = r0.e()
            je.f r2 = p206je.C5159f.f61155b
            Re.R0 r1 = r1.f18141a
            android.content.Context r1 = r1.f17583a
            r3 = 12451000(0xbdfcb8, float:1.7447567E-38)
            int r1 = r2.b(r1, r3)
            com.google.android.gms.internal.measurement.p0 r2 = r4.f17797a
            if (r1 == 0) goto L33
            Re.m0 r4 = r0.j()
            java.lang.String r1 = "Not bundling data. Service unavailable or out of date"
            Re.o0 r4 = r4.f17994j
            r4.b(r1)
            Re.o4 r4 = r0.e()
            r0 = 0
            byte[] r0 = new byte[r0]
            r4.K(r2, r0)
            return
        L33:
            Re.g3 r1 = new Re.g3
            Re.G r3 = r4.f17798b
            java.lang.String r4 = r4.f17799c
            r1.<init>(r0, r3, r4, r2)
            r0.t(r1)
            return
    }
}
