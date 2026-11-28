package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N3 implements android.os.Parcelable.Creator<Re.O3> {
    @Override // android.os.Parcelable.Creator
    public final Re.O3 createFromParcel(android.os.Parcel r8) {
            r7 = this;
            int r7 = p304oe.b.v(r8)
            r0 = 0
            r1 = 0
            r3 = 0
        L8:
            int r4 = r8.dataPosition()
            if (r4 >= r7) goto L2f
            int r4 = r8.readInt()
            char r5 = (char) r4
            r6 = 1
            if (r5 == r6) goto L2a
            r6 = 2
            if (r5 == r6) goto L25
            r6 = 3
            if (r5 == r6) goto L20
            p304oe.b.u(r8, r4)
            goto L8
        L20:
            int r3 = p304oe.b.q(r8, r4)
            goto L8
        L25:
            long r1 = p304oe.b.s(r8, r4)
            goto L8
        L2a:
            java.lang.String r0 = p304oe.b.g(r8, r4)
            goto L8
        L2f:
            p304oe.b.k(r8, r7)
            Re.O3 r7 = new Re.O3
            r7.<init>(r3, r1, r0)
            return r7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Re.O3[] newArray(int r1) {
            r0 = this;
            Re.O3[] r0 = new Re.O3[r1]
            return r0
    }
}
