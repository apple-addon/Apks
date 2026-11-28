package Ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends p283ne.AbstractC5532g {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.os.Bundle f3386f0;

    public t(android.content.Context r8, android.os.Looper r9, p283ne.C5529d r10, ke.g.a r11, ke.g.b r12) {
            r7 = this;
            r3 = 223(0xdf, float:3.12E-43)
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            r0.f3386f0 = r7
            return
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String A() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String B() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.auth.api.identity.service.credentialsaving.START"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final boolean C() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final boolean F() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
            r0 = this;
            r0 = 17895000(0x1110e58, float:2.6642585E-38)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.IInterface s(android.os.IBinder r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.String r2 = "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService"
            android.os.IInterface r0 = r3.queryLocalInterface(r2)
            boolean r1 = r0 instanceof Ee.v
            if (r1 == 0) goto L11
            Ee.v r0 = (Ee.v) r0
            return r0
        L11:
            Ee.v r0 = new Ee.v
            r0.<init>(r3, r2)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final p206je.C5157d[] u() {
            r0 = this;
            je.d[] r0 = Ee.n.f3382d
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.Bundle x() {
            r0 = this;
            android.os.Bundle r0 = r0.f3386f0
            return r0
    }
}
