package p016ae;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends p016ae.l {
    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ p227ke.k d(com.google.android.gms.common.api.Status r1) {
            r0 = this;
            return r1
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final void l(ke.a.b r4) throws android.os.RemoteException {
            r3 = this;
            ae.g r4 = (p016ae.g) r4
            android.os.IInterface r0 = r4.z()
            ae.r r0 = (p016ae.r) r0
            ae.h r1 = new ae.h
            r1.<init>(r3)
            android.os.Parcel r3 = r0.s()
            int r2 = Ee.q.f3384a
            r3.writeStrongBinder(r1)
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r4 = r4.f29065f0
            Ee.q.c(r3, r4)
            r4 = 102(0x66, float:1.43E-43)
            r0.A(r3, r4)
            return
    }
}
