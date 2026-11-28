package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements android.os.Parcelable.Creator<Le.b> {
    @Override // android.os.Parcelable.Creator
    public final Le.b createFromParcel(android.os.Parcel r5) {
            r4 = this;
            int r4 = p304oe.b.v(r5)
            r0 = 0
        L5:
            int r1 = r5.dataPosition()
            if (r1 >= r4) goto L20
            int r1 = r5.readInt()
            char r2 = (char) r1
            r3 = 1
            if (r2 == r3) goto L17
            p304oe.b.u(r5, r1)
            goto L5
        L17:
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Status> r0 = com.google.android.gms.common.api.Status.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r5, r1, r0)
            com.google.android.gms.common.api.Status r0 = (com.google.android.gms.common.api.Status) r0
            goto L5
        L20:
            p304oe.b.k(r5, r4)
            Le.b r4 = new Le.b
            r4.<init>(r0)
            return r4
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Le.b[] newArray(int r1) {
            r0 = this;
            Le.b[] r0 = new Le.b[r1]
            return r0
    }
}
