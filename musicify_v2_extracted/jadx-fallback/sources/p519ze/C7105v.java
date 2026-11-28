package p519ze;

/* JADX INFO: renamed from: ze.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7105v implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel r1) {
            r0 = this;
            java.lang.String r0 = r1.readString()
            ze.b r0 = p519ze.EnumC7086b.a(r0)     // Catch: p519ze.EnumC7086b.a -> L9
            return r0
        L9:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ze.b[] r0 = new p519ze.EnumC7086b[r1]
            return r0
    }
}
