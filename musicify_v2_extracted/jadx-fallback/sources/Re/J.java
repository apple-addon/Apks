package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements android.os.Parcelable.Creator<Re.G> {
    @Override // android.os.Parcelable.Creator
    public final Re.G createFromParcel(android.os.Parcel r10) {
            r9 = this;
            int r9 = p304oe.b.v(r10)
            r0 = 0
            r1 = 0
            r4 = r0
            r5 = r4
            r6 = r5
            r7 = r1
        Lb:
            int r0 = r10.dataPosition()
            if (r0 >= r9) goto L3f
            int r0 = r10.readInt()
            char r1 = (char) r0
            r2 = 2
            if (r1 == r2) goto L3a
            r2 = 3
            if (r1 == r2) goto L30
            r2 = 4
            if (r1 == r2) goto L2b
            r2 = 5
            if (r1 == r2) goto L26
            p304oe.b.u(r10, r0)
            goto Lb
        L26:
            long r7 = p304oe.b.s(r10, r0)
            goto Lb
        L2b:
            java.lang.String r6 = p304oe.b.g(r10, r0)
            goto Lb
        L30:
            android.os.Parcelable$Creator<Re.F> r1 = Re.F.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r10, r0, r1)
            r5 = r0
            Re.F r5 = (Re.F) r5
            goto Lb
        L3a:
            java.lang.String r4 = p304oe.b.g(r10, r0)
            goto Lb
        L3f:
            p304oe.b.k(r10, r9)
            Re.G r3 = new Re.G
            r3.<init>(r4, r5, r6, r7)
            return r3
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Re.G[] newArray(int r1) {
            r0 = this;
            Re.G[] r0 = new Re.G[r1]
            return r0
    }
}
