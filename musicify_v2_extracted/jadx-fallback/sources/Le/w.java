package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class w extends p283ne.AbstractC5532g<Le.h> {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final java.lang.String f11722f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Le.v f11723g0;

    public w(android.content.Context r8, android.os.Looper r9, p245le.C5419y r10, p245le.C5419y r11, p283ne.C5529d r12) {
            r7 = this;
            r3 = 23
            r0 = r7
            r1 = r8
            r2 = r9
            r5 = r10
            r6 = r11
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            Le.v r7 = new Le.v
            r7.<init>(r0)
            r0.f11723g0 = r7
            java.lang.String r7 = "locationServices"
            r0.f11722f0 = r7
            return
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String A() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.location.internal.IGoogleLocationManagerService"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String B() {
            r0 = this;
            java.lang.String r0 = "com.google.android.location.internal.GoogleLocationManagerService.START"
            return r0
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
            r0 = this;
            r0 = 11717000(0xb2c988, float:1.6419014E-38)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.IInterface s(android.os.IBinder r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.String r2 = "com.google.android.gms.location.internal.IGoogleLocationManagerService"
            android.os.IInterface r0 = r3.queryLocalInterface(r2)
            boolean r1 = r0 instanceof Le.h
            if (r1 == 0) goto L11
            Le.h r0 = (Le.h) r0
            return r0
        L11:
            Le.g r0 = new Le.g
            r0.<init>(r3, r2)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final p206je.C5157d[] u() {
            r0 = this;
            je.d[] r0 = Pe.C.f15402c
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.Bundle x() {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "client_name"
            java.lang.String r2 = r2.f11722f0
            r0.putString(r1, r2)
            return r0
    }
}
