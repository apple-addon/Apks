package Je;

/* JADX INFO: renamed from: Je.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1500c extends p283ne.AbstractC5532g {
    @Override // p283ne.AbstractC5527b
    public final java.lang.String A() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.fido.u2f.internal.zeroparty.IU2fZeroPartyService"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String B() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.fido.u2f.zeroparty.START"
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
            java.lang.String r2 = "com.google.android.gms.fido.u2f.internal.zeroparty.IU2fZeroPartyService"
            android.os.IInterface r0 = r3.queryLocalInterface(r2)
            boolean r1 = r0 instanceof Je.Y
            if (r1 == 0) goto L11
            Je.Y r0 = (Je.Y) r0
            return r0
        L11:
            Je.Y r0 = new Je.Y
            r0.<init>(r3, r2)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.Bundle x() {
            r1 = this;
            java.lang.String r1 = "ACTION_START_SERVICE"
            java.lang.String r0 = "com.google.android.gms.fido.u2f.zeroparty.START"
            android.os.Bundle r1 = F9.g.d(r1, r0)
            return r1
    }
}
