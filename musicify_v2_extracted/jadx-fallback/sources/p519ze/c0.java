package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r10) {
            r9 = this;
            int r9 = p304oe.b.v(r10)
            r0 = 0
            r1 = 0
            r6 = r0
            r7 = r6
            r8 = r7
            r4 = r1
        Lb:
            int r0 = r10.dataPosition()
            if (r0 >= r9) goto L3e
            int r0 = r10.readInt()
            char r1 = (char) r0
            r2 = 1
            if (r1 == r2) goto L38
            r2 = 2
            if (r1 == r2) goto L32
            r2 = 3
            if (r1 == r2) goto L2c
            r2 = 4
            if (r1 == r2) goto L26
            p304oe.b.u(r10, r0)
            goto Lb
        L26:
            byte[] r0 = p304oe.b.b(r10, r0)
            r8 = r0
            goto Lb
        L2c:
            byte[] r0 = p304oe.b.b(r10, r0)
            r7 = r0
            goto Lb
        L32:
            byte[] r0 = p304oe.b.b(r10, r0)
            r6 = r0
            goto Lb
        L38:
            long r0 = p304oe.b.s(r10, r0)
            r4 = r0
            goto Lb
        L3e:
            p304oe.b.k(r10, r9)
            ze.b0 r3 = new ze.b0
            r3.<init>(r4, r6, r7, r8)
            return r3
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ze.b0[] r0 = new p519ze.b0[r1]
            return r0
    }
}
