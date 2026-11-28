package Pe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements android.os.Parcelable.Creator<com.google.android.gms.location.LocationResult> {
    @Override // android.os.Parcelable.Creator
    public final com.google.android.gms.location.LocationResult createFromParcel(android.os.Parcel r5) {
            r4 = this;
            int r4 = p304oe.b.v(r5)
            java.util.List<android.location.Location> r0 = com.google.android.gms.location.LocationResult.f54202b
        L6:
            int r1 = r5.dataPosition()
            if (r1 >= r4) goto L1f
            int r1 = r5.readInt()
            char r2 = (char) r1
            r3 = 1
            if (r2 == r3) goto L18
            p304oe.b.u(r5, r1)
            goto L6
        L18:
            android.os.Parcelable$Creator r0 = android.location.Location.CREATOR
            java.util.ArrayList r0 = p304oe.b.j(r5, r1, r0)
            goto L6
        L1f:
            p304oe.b.k(r5, r4)
            com.google.android.gms.location.LocationResult r4 = new com.google.android.gms.location.LocationResult
            r4.<init>(r0)
            return r4
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ com.google.android.gms.location.LocationResult[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.location.LocationResult[] r0 = new com.google.android.gms.location.LocationResult[r1]
            return r0
    }
}
