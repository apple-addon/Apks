package Re;

/* JADX INFO: renamed from: Re.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1911f implements android.os.Parcelable.Creator<Re.C1916g> {
    @Override // android.os.Parcelable.Creator
    public final Re.C1916g createFromParcel(android.os.Parcel r10) {
            r9 = this;
            int r9 = p304oe.b.v(r10)
            r0 = 0
            r2 = 0
            r4 = r0
            r7 = r4
            r6 = r2
        La:
            int r0 = r10.dataPosition()
            if (r0 >= r9) goto L31
            int r0 = r10.readInt()
            char r1 = (char) r0
            r2 = 1
            if (r1 == r2) goto L2c
            r2 = 2
            if (r1 == r2) goto L27
            r2 = 3
            if (r1 == r2) goto L22
            p304oe.b.u(r10, r0)
            goto La
        L22:
            long r7 = p304oe.b.s(r10, r0)
            goto La
        L27:
            int r6 = p304oe.b.q(r10, r0)
            goto La
        L2c:
            long r4 = p304oe.b.s(r10, r0)
            goto La
        L31:
            p304oe.b.k(r10, r9)
            Re.g r3 = new Re.g
            r3.<init>(r4, r6, r7)
            return r3
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Re.C1916g[] newArray(int r1) {
            r0 = this;
            Re.g[] r0 = new Re.C1916g[r1]
            return r0
    }
}
