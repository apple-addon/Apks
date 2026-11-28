package p227ke;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r9) {
            r8 = this;
            int r8 = p304oe.b.v(r9)
            r0 = 1
            r1 = 0
            r4 = r0
            r2 = r1
            r3 = r2
        L9:
            int r5 = r9.dataPosition()
            if (r5 >= r8) goto L37
            int r5 = r9.readInt()
            char r6 = (char) r5
            if (r6 == r0) goto L32
            r7 = 2
            if (r6 == r7) goto L2d
            r7 = 3
            if (r6 == r7) goto L28
            r7 = 4
            if (r6 == r7) goto L23
            p304oe.b.u(r9, r5)
            goto L9
        L23:
            boolean r4 = p304oe.b.l(r9, r5)
            goto L9
        L28:
            int r3 = p304oe.b.q(r9, r5)
            goto L9
        L2d:
            int r2 = p304oe.b.q(r9, r5)
            goto L9
        L32:
            int r1 = p304oe.b.q(r9, r5)
            goto L9
        L37:
            p304oe.b.k(r9, r8)
            ke.e r8 = new ke.e
            r8.<init>(r1, r2, r3, r4)
            return r8
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ke.e[] r0 = new p227ke.e[r1]
            return r0
    }
}
