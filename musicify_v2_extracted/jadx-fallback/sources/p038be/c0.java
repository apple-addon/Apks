package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r13) {
            r12 = this;
            int r12 = p304oe.b.v(r13)
            r0 = 0
            r2 = 0
            r4 = r0
            r6 = r4
            r10 = r6
            r8 = r2
            r9 = r8
        Lc:
            int r0 = r13.dataPosition()
            if (r0 >= r12) goto L48
            int r0 = r13.readInt()
            char r1 = (char) r0
            r2 = 2
            if (r1 == r2) goto L42
            r2 = 3
            if (r1 == r2) goto L3c
            r2 = 4
            if (r1 == r2) goto L36
            r2 = 5
            if (r1 == r2) goto L30
            r2 = 6
            if (r1 == r2) goto L2a
            p304oe.b.u(r13, r0)
            goto Lc
        L2a:
            long r0 = p304oe.b.s(r13, r0)
            r10 = r0
            goto Lc
        L30:
            java.lang.String r0 = p304oe.b.g(r13, r0)
            r9 = r0
            goto Lc
        L36:
            java.lang.String r0 = p304oe.b.g(r13, r0)
            r8 = r0
            goto Lc
        L3c:
            long r0 = p304oe.b.s(r13, r0)
            r6 = r0
            goto Lc
        L42:
            long r0 = p304oe.b.s(r13, r0)
            r4 = r0
            goto Lc
        L48:
            p304oe.b.k(r13, r12)
            be.c r3 = new be.c
            r3.<init>(r4, r6, r8, r9, r10)
            return r3
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            be.c[] r0 = new p038be.C3114c[r1]
            return r0
    }
}
