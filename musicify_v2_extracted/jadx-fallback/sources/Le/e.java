package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends Le.p implements Le.f {
    public e() {
            r1 = this;
            java.lang.String r0 = "com.google.android.gms.location.internal.IFusedLocationProviderCallback"
            r1.<init>(r0)
            return
    }

    @Override // Le.p
    public final boolean s(android.os.Parcel r2, int r3) throws android.os.RemoteException {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto Lc
            r2 = 2
            if (r3 == r2) goto L8
            r1 = 0
            return r1
        L8:
            r1.c()
            return r0
        Lc:
            android.os.Parcelable$Creator<Le.b> r3 = Le.b.CREATOR
            android.os.Parcelable r2 = Le.u.a(r2, r3)
            Le.b r2 = (Le.b) r2
            r1.N0(r2)
            return r0
    }
}
