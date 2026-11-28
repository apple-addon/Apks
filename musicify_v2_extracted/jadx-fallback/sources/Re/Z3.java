package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z3 implements android.os.Parcelable.Creator<Re.W3> {
    @Override // android.os.Parcelable.Creator
    public final Re.W3 createFromParcel(android.os.Parcel r5) {
            r4 = this;
            int r4 = p304oe.b.v(r5)
            r0 = 0
        L5:
            int r1 = r5.dataPosition()
            if (r1 >= r4) goto L1e
            int r1 = r5.readInt()
            char r2 = (char) r1
            r3 = 1
            if (r2 == r3) goto L17
            p304oe.b.u(r5, r1)
            goto L5
        L17:
            android.os.Parcelable$Creator<Re.R3> r0 = Re.R3.CREATOR
            java.util.ArrayList r0 = p304oe.b.j(r5, r1, r0)
            goto L5
        L1e:
            p304oe.b.k(r5, r4)
            Re.W3 r4 = new Re.W3
            r4.<init>(r0)
            return r4
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Re.W3[] newArray(int r1) {
            r0 = this;
            Re.W3[] r0 = new Re.W3[r1]
            return r0
    }
}
