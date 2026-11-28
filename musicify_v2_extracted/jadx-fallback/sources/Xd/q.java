package Xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r7) {
            r6 = this;
            int r6 = p304oe.b.v(r7)
            r0 = 0
            r1 = 0
            r2 = r1
        L7:
            int r3 = r7.dataPosition()
            if (r3 >= r6) goto L32
            int r3 = r7.readInt()
            char r4 = (char) r3
            r5 = 1
            if (r4 == r5) goto L29
            r5 = 2
            if (r4 == r5) goto L24
            r5 = 3
            if (r4 == r5) goto L1f
            p304oe.b.u(r7, r3)
            goto L7
        L1f:
            int r0 = p304oe.b.q(r7, r3)
            goto L7
        L24:
            java.lang.String r2 = p304oe.b.g(r7, r3)
            goto L7
        L29:
            android.os.Parcelable$Creator<Xd.g> r1 = Xd.g.CREATOR
            android.os.Parcelable r1 = p304oe.b.f(r7, r3, r1)
            Xd.g r1 = (Xd.g) r1
            goto L7
        L32:
            p304oe.b.k(r7, r6)
            Xd.e r6 = new Xd.e
            r6.<init>(r1, r2, r0)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            Xd.e[] r0 = new Xd.e[r1]
            return r0
    }
}
