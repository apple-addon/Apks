package Je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V extends p283ne.AbstractC5532g {
    @Override // p283ne.AbstractC5527b
    public final java.lang.String A() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String B() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.fido.fido2.regular.START"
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
            r0 = 13000000(0xc65d40, float:1.821688E-38)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.IInterface s(android.os.IBinder r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.String r2 = "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService"
            android.os.IInterface r0 = r3.queryLocalInterface(r2)
            boolean r1 = r0 instanceof Je.X
            if (r1 == 0) goto L11
            Je.X r0 = (Je.X) r0
            return r0
        L11:
            Je.X r0 = new Je.X
            r0.<init>(r3, r2)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final p206je.C5157d[] u() {
            r1 = this;
            je.d r1 = p479xe.b.f83824b
            je.d r0 = p479xe.b.f83823a
            je.d[] r1 = new p206je.C5157d[]{r1, r0}
            return r1
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.Bundle x() {
            r1 = this;
            java.lang.String r1 = "FIDO2_ACTION_START_SERVICE"
            java.lang.String r0 = "com.google.android.gms.fido.fido2.regular.START"
            android.os.Bundle r1 = F9.g.d(r1, r0)
            return r1
    }
}
