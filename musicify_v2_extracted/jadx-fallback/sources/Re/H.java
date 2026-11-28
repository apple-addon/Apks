package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H implements android.os.Parcelable.Creator<Re.F> {
    @Override // android.os.Parcelable.Creator
    public final Re.F createFromParcel(android.os.Parcel r5) {
            r4 = this;
            int r4 = p304oe.b.v(r5)
            r0 = 0
        L5:
            int r1 = r5.dataPosition()
            if (r1 >= r4) goto L1c
            int r1 = r5.readInt()
            char r2 = (char) r1
            r3 = 2
            if (r2 == r3) goto L17
            p304oe.b.u(r5, r1)
            goto L5
        L17:
            android.os.Bundle r0 = p304oe.b.a(r5, r1)
            goto L5
        L1c:
            p304oe.b.k(r5, r4)
            Re.F r4 = new Re.F
            r4.<init>(r0)
            return r4
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Re.F[] newArray(int r1) {
            r0 = this;
            Re.F[] r0 = new Re.F[r1]
            return r0
    }
}
