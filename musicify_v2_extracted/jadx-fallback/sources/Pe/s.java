package Pe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class s extends Le.p implements Pe.t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f15427f = 0;

    @Override // Le.p
    public final boolean s(android.os.Parcel r2, int r3) throws android.os.RemoteException {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L5
            r1 = 0
            return r1
        L5:
            android.os.Parcelable$Creator r3 = android.location.Location.CREATOR
            android.os.Parcelable r2 = Le.u.a(r2, r3)
            android.location.Location r2 = (android.location.Location) r2
            Le.m r1 = (Le.m) r1
            monitor-enter(r1)
            r2 = 0
            throw r2     // Catch: java.lang.Throwable -> L12
        L12:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r2
    }
}
