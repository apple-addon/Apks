package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r9) {
            r8 = this;
            int r8 = p304oe.b.v(r9)
            r0 = 0
            r2 = r0
            r3 = r2
            r4 = r3
            r5 = r4
            r6 = r5
        La:
            int r0 = r9.dataPosition()
            if (r0 >= r8) goto L41
            int r0 = r9.readInt()
            char r1 = (char) r0
            r7 = 1
            if (r1 == r7) goto L3c
            r7 = 2
            if (r1 == r7) goto L37
            r7 = 3
            if (r1 == r7) goto L32
            r7 = 4
            if (r1 == r7) goto L2d
            r7 = 5
            if (r1 == r7) goto L28
            p304oe.b.u(r9, r0)
            goto La
        L28:
            int r4 = p304oe.b.q(r9, r0)
            goto La
        L2d:
            int r3 = p304oe.b.q(r9, r0)
            goto La
        L32:
            boolean r6 = p304oe.b.l(r9, r0)
            goto La
        L37:
            boolean r5 = p304oe.b.l(r9, r0)
            goto La
        L3c:
            int r2 = p304oe.b.q(r9, r0)
            goto La
        L41:
            p304oe.b.k(r9, r8)
            ne.o r1 = new ne.o
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ne.o[] r0 = new p283ne.C5540o[r1]
            return r0
    }
}
