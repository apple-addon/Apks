package Re;

/* JADX INFO: renamed from: Re.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1922h0 extends p283ne.AbstractC5527b<Re.U> {
    @Override // p283ne.AbstractC5527b
    public final java.lang.String A() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.measurement.internal.IMeasurementService"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String B() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.measurement.START"
            return r0
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
            r0 = this;
            r0 = 12451000(0xbdfcb8, float:1.7447567E-38)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final /* synthetic */ android.os.IInterface s(android.os.IBinder r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r1 = 0
            return r1
        L4:
            java.lang.String r1 = "com.google.android.gms.measurement.internal.IMeasurementService"
            android.os.IInterface r1 = r2.queryLocalInterface(r1)
            boolean r0 = r1 instanceof Re.U
            if (r0 == 0) goto L11
            Re.U r1 = (Re.U) r1
            return r1
        L11:
            Re.W r1 = new Re.W
            r1.<init>(r2)
            return r1
    }
}
