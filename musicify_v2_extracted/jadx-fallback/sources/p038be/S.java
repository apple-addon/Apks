package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r8) {
            r7 = this;
            int r7 = p304oe.b.v(r8)
            r0 = 0
            r1 = 0
            r2 = r1
            r3 = r2
            r1 = r0
        L9:
            int r4 = r8.dataPosition()
            if (r4 >= r7) goto L3c
            int r4 = r8.readInt()
            char r5 = (char) r4
            r6 = 2
            if (r5 == r6) goto L37
            r6 = 3
            if (r5 == r6) goto L32
            r6 = 4
            if (r5 == r6) goto L2d
            r6 = 5
            if (r5 == r6) goto L24
            p304oe.b.u(r8, r4)
            goto L9
        L24:
            android.os.Parcelable$Creator<be.g> r1 = p038be.C3118g.CREATOR
            android.os.Parcelable r1 = p304oe.b.f(r8, r4, r1)
            be.g r1 = (p038be.C3118g) r1
            goto L9
        L2d:
            boolean r3 = p304oe.b.l(r8, r4)
            goto L9
        L32:
            java.lang.String r0 = p304oe.b.g(r8, r4)
            goto L9
        L37:
            boolean r2 = p304oe.b.l(r8, r4)
            goto L9
        L3c:
            p304oe.b.k(r8, r7)
            be.h r7 = new be.h
            r7.<init>(r2, r0, r3, r1)
            return r7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            be.h[] r0 = new p038be.C3119h[r1]
            return r0
    }
}
