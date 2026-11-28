package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r8) {
            r7 = this;
            int r7 = p304oe.b.v(r8)
            r0 = 0
        L5:
            r1 = r0
        L6:
            int r2 = r8.dataPosition()
            if (r2 >= r7) goto L3b
            int r2 = r8.readInt()
            char r3 = (char) r2
            r4 = 1
            if (r3 == r4) goto L18
            p304oe.b.u(r8, r2)
            goto L6
        L18:
            int r1 = p304oe.b.t(r8, r2)
            int r2 = r8.dataPosition()
            if (r1 != 0) goto L23
            goto L5
        L23:
            int r3 = r8.readInt()
            byte[][] r4 = new byte[r3][]
            r5 = 0
        L2a:
            if (r5 >= r3) goto L35
            byte[] r6 = r8.createByteArray()
            r4[r5] = r6
            int r5 = r5 + 1
            goto L2a
        L35:
            int r2 = r2 + r1
            r8.setDataPosition(r2)
            r1 = r4
            goto L6
        L3b:
            p304oe.b.k(r8, r7)
            ze.G r7 = new ze.G
            r7.<init>(r1)
            return r7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ze.G[] r0 = new p519ze.G[r1]
            return r0
    }
}
