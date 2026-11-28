package De;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p283ne.AbstractC5532g {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.os.Bundle f2853f0;

    public a(android.content.Context r8, android.os.Looper r9, p283ne.C5529d r10, Wd.c r11, ke.g.a r12, ke.g.b r13) {
            r7 = this;
            r3 = 16
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r10
            r5 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            if (r11 != 0) goto L15
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            r0.f2853f0 = r7
            return
        L15:
            android.os.Bundle r7 = new android.os.Bundle
            r7 = 0
            throw r7
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String A() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.auth.api.internal.IAuthService"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String B() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.auth.service.START"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final boolean F() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final boolean g() {
            r3 = this;
            ne.d r3 = r3.f66014c0
            android.accounts.Account r0 = r3.f65967a
            r1 = 0
            if (r0 == 0) goto La
            java.lang.String r0 = r0.name
            goto Lb
        La:
            r0 = r1
        Lb:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L28
            ke.a<Wd.c> r0 = Wd.b.f24999a
            java.util.Map r2 = r3.f65970d
            java.lang.Object r0 = r2.get(r0)
            ne.t r0 = (p283ne.C5544t) r0
            if (r0 != 0) goto L27
            java.util.Set r3 = r3.f65968b
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L28
            r3 = 1
            return r3
        L27:
            throw r1
        L28:
            r3 = 0
            return r3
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
            java.lang.String r1 = "com.google.android.gms.auth.api.internal.IAuthService"
            android.os.IInterface r1 = r2.queryLocalInterface(r1)
            boolean r0 = r1 instanceof De.b
            if (r0 == 0) goto L11
            De.b r1 = (De.b) r1
            return r1
        L11:
            De.b r1 = new De.b
            r1.<init>(r2)
            return r1
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.Bundle x() {
            r0 = this;
            android.os.Bundle r0 = r0.f2853f0
            return r0
    }
}
