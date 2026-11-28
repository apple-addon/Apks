package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements android.os.Parcelable.Creator<Le.x> {
    @Override // android.os.Parcelable.Creator
    public final Le.x createFromParcel(android.os.Parcel r7) {
            r6 = this;
            int r6 = p304oe.b.v(r7)
            Pe.A r0 = Le.x.f11725e
            java.util.List<ne.c> r1 = Le.x.f11724d
            r2 = 0
        L9:
            int r3 = r7.dataPosition()
            if (r3 >= r6) goto L36
            int r3 = r7.readInt()
            char r4 = (char) r3
            r5 = 1
            if (r4 == r5) goto L2d
            r5 = 2
            if (r4 == r5) goto L26
            r5 = 3
            if (r4 == r5) goto L21
            p304oe.b.u(r7, r3)
            goto L9
        L21:
            java.lang.String r2 = p304oe.b.g(r7, r3)
            goto L9
        L26:
            android.os.Parcelable$Creator<ne.c> r1 = p283ne.C5528c.CREATOR
            java.util.ArrayList r1 = p304oe.b.j(r7, r3, r1)
            goto L9
        L2d:
            android.os.Parcelable$Creator<Pe.A> r0 = Pe.A.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r7, r3, r0)
            Pe.A r0 = (Pe.A) r0
            goto L9
        L36:
            p304oe.b.k(r7, r6)
            Le.x r6 = new Le.x
            r6.<init>(r0, r1, r2)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Le.x[] newArray(int r1) {
            r0 = this;
            Le.x[] r0 = new Le.x[r1]
            return r0
    }
}
