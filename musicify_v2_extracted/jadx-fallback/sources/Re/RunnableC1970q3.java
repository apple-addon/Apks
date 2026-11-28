package Re;

/* JADX INFO: renamed from: Re.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1970q3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.ServiceConnectionC1955n3 f18073a;

    public RunnableC1970q3(Re.ServiceConnectionC1955n3 r1) {
            r0 = this;
            r0.<init>()
            r0.f18073a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            Re.n3 r3 = r3.f18073a
            Re.K2 r0 = r3.f18016c
            android.content.ComponentName r1 = new android.content.ComponentName
            Re.K2 r3 = r3.f18016c
            Re.R0 r3 = r3.f18141a
            android.content.Context r3 = r3.f17583a
            java.lang.String r2 = "com.google.android.gms.measurement.AppMeasurementService"
            r1.<init>(r3, r2)
            r0.g()
            Re.U r3 = r0.f17447d
            if (r3 == 0) goto L2c
            r3 = 0
            r0.f17447d = r3
            Re.m0 r3 = r0.j()
            java.lang.String r2 = "Disconnected from device MeasurementService"
            Re.o0 r3 = r3.f17987H
            r3.a(r1, r2)
            r0.g()
            r0.u()
        L2c:
            return
    }
}
