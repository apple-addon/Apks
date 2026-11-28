package p324pe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends p283ne.AbstractC5532g {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final p283ne.C5542q f68551f0;

    public d(android.content.Context r8, android.os.Looper r9, p283ne.C5529d r10, p283ne.C5542q r11, ke.g.a r12, ke.g.b r13) {
            r7 = this;
            r3 = 270(0x10e, float:3.78E-43)
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r10
            r5 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0.f68551f0 = r11
            return
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String A() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.common.internal.service.IClientTelemetryService"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String B() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.common.telemetry.service.START"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final boolean C() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
            r0 = this;
            r0 = 203400000(0xc1fa340, float:1.2298041E-31)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.IInterface s(android.os.IBinder r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.String r2 = "com.google.android.gms.common.internal.service.IClientTelemetryService"
            android.os.IInterface r0 = r3.queryLocalInterface(r2)
            boolean r1 = r0 instanceof p324pe.a
            if (r1 == 0) goto L11
            pe.a r0 = (p324pe.a) r0
            return r0
        L11:
            pe.a r0 = new pe.a
            r0.<init>(r3, r2)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final p206je.C5157d[] u() {
            r0 = this;
            je.d[] r0 = Ge.d.f5400b
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.Bundle x() {
            r2 = this;
            ne.q r2 = r2.f68551f0
            r2.getClass()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r2 = r2.f66045a
            if (r2 == 0) goto L13
            java.lang.String r1 = "api"
            r0.putString(r1, r2)
        L13:
            return r0
    }
}
