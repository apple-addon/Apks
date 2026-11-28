package Pe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p extends Le.p implements Pe.q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f15426f = 0;

    @Override // Le.p
    public final boolean s(android.os.Parcel r4, int r5) throws android.os.RemoteException {
            r3 = this;
            r0 = 1
            if (r5 == r0) goto L29
            r1 = 2
            if (r5 == r1) goto L8
            r3 = 0
            return r3
        L8:
            android.os.Parcelable$Creator<com.google.android.gms.location.LocationAvailability> r5 = com.google.android.gms.location.LocationAvailability.CREATOR
            android.os.Parcelable r4 = Le.u.a(r4, r5)
            com.google.android.gms.location.LocationAvailability r4 = (com.google.android.gms.location.LocationAvailability) r4
            Le.k r3 = (Le.k) r3
            Le.j r4 = new Le.j
            r4.<init>()
            le.h<Pe.b> r3 = r3.f11697g
            r3.getClass()
            O5.a r5 = new O5.a
            r1 = 4
            r2 = 0
            r5.<init>(r1, r3, r4, r2)
            te.a r3 = r3.f64423a
            r3.execute(r5)
            return r0
        L29:
            android.os.Parcelable$Creator<com.google.android.gms.location.LocationResult> r5 = com.google.android.gms.location.LocationResult.CREATOR
            android.os.Parcelable r4 = Le.u.a(r4, r5)
            com.google.android.gms.location.LocationResult r4 = (com.google.android.gms.location.LocationResult) r4
            Le.k r3 = (Le.k) r3
            Le.i r5 = new Le.i
            r5.<init>(r4)
            le.h<Pe.b> r3 = r3.f11697g
            r3.getClass()
            O5.a r4 = new O5.a
            r1 = 4
            r2 = 0
            r4.<init>(r1, r3, r5, r2)
            te.a r3 = r3.f64423a
            r3.execute(r4)
            return r0
    }
}
