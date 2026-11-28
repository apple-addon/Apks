package Ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends p283ne.AbstractC5532g {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Wd.g f3385f0;

    public r(android.content.Context r8, android.os.Looper r9, p283ne.C5529d r10, Wd.g r11, p245le.C5419y r12, p245le.C5419y r13) {
            r7 = this;
            r3 = 68
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r10
            r5 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            Wd.f r7 = new Wd.f
            if (r11 != 0) goto L11
            Wd.g r11 = Wd.g.f25002c
        L11:
            r7.<init>()
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.f25000a = r8
            Wd.g r8 = Wd.g.f25002c
            r11.getClass()
            boolean r8 = r11.f25003a
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            r7.f25000a = r8
            java.lang.String r8 = r11.f25004b
            r7.f25001b = r8
            java.lang.String r8 = Ee.o.a()
            r7.f25001b = r8
            Wd.g r8 = new Wd.g
            r8.<init>(r7)
            r0.f3385f0 = r8
            return
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String A() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.auth.api.credentials.internal.ICredentialsService"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String B() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.auth.api.credentials.service.START"
            return r0
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
            r0 = this;
            r0 = 12800000(0xc35000, float:1.793662E-38)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.IInterface s(android.os.IBinder r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.String r2 = "com.google.android.gms.auth.api.credentials.internal.ICredentialsService"
            android.os.IInterface r0 = r3.queryLocalInterface(r2)
            boolean r1 = r0 instanceof Ee.s
            if (r1 == 0) goto L11
            Ee.s r0 = (Ee.s) r0
            return r0
        L11:
            Ee.s r0 = new Ee.s
            r0.<init>(r3, r2)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.Bundle x() {
            r3 = this;
            Wd.g r3 = r3.f3385f0
            r3.getClass()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "consumer_package"
            r2 = 0
            r0.putString(r1, r2)
            java.lang.String r1 = "force_save_dialog"
            boolean r2 = r3.f25003a
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "log_session_id"
            java.lang.String r3 = r3.f25004b
            r0.putString(r1, r3)
            return r0
    }
}
