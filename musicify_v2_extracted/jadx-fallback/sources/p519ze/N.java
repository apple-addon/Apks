package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r8) {
            r7 = this;
            int r7 = p304oe.b.v(r8)
            r0 = 0
            r1 = r0
            r2 = r1
            r3 = r2
        L8:
            int r4 = r8.dataPosition()
            if (r4 >= r7) goto L37
            int r4 = r8.readInt()
            char r5 = (char) r4
            r6 = 2
            if (r5 == r6) goto L32
            r6 = 3
            if (r5 == r6) goto L2d
            r6 = 4
            if (r5 == r6) goto L28
            r6 = 5
            if (r5 == r6) goto L23
            p304oe.b.u(r8, r4)
            goto L8
        L23:
            java.lang.String r3 = p304oe.b.g(r8, r4)
            goto L8
        L28:
            java.lang.String r2 = p304oe.b.g(r8, r4)
            goto L8
        L2d:
            java.lang.String r1 = p304oe.b.g(r8, r4)
            goto L8
        L32:
            byte[] r0 = p304oe.b.b(r8, r4)
            goto L8
        L37:
            p304oe.b.k(r8, r7)
            ze.o r7 = new ze.o
            r7.<init>(r1, r2, r3, r0)
            return r7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ze.o[] r0 = new p519ze.C7099o[r1]
            return r0
    }
}
