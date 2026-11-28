package p519ze;

/* JADX INFO: renamed from: ze.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7108y implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r6) {
            r5 = this;
            int r5 = p304oe.b.v(r6)
            r0 = 0
        L6:
            int r2 = r6.dataPosition()
            if (r2 >= r5) goto L1d
            int r2 = r6.readInt()
            char r3 = (char) r2
            r4 = 1
            if (r3 == r4) goto L18
            p304oe.b.u(r6, r2)
            goto L6
        L18:
            long r0 = p304oe.b.s(r6, r2)
            goto L6
        L1d:
            p304oe.b.k(r6, r5)
            ze.x r5 = new ze.x
            r5.<init>(r0)
            return r5
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ze.x[] r0 = new p519ze.C7107x[r1]
            return r0
    }
}
