package Xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r10) {
            r9 = this;
            int r9 = p304oe.b.v(r10)
            r0 = 0
            r1 = 0
            r7 = r0
            r8 = r7
            r3 = r1
            r4 = r3
            r5 = r4
            r6 = r5
        Lc:
            int r0 = r10.dataPosition()
            if (r0 >= r9) goto L3c
            int r0 = r10.readInt()
            char r1 = (char) r0
            switch(r1) {
                case 1: goto L37;
                case 2: goto L32;
                case 3: goto L2d;
                case 4: goto L28;
                case 5: goto L23;
                case 6: goto L1e;
                default: goto L1a;
            }
        L1a:
            p304oe.b.u(r10, r0)
            goto Lc
        L1e:
            int r8 = p304oe.b.q(r10, r0)
            goto Lc
        L23:
            boolean r7 = p304oe.b.l(r10, r0)
            goto Lc
        L28:
            java.lang.String r6 = p304oe.b.g(r10, r0)
            goto Lc
        L2d:
            java.lang.String r5 = p304oe.b.g(r10, r0)
            goto Lc
        L32:
            java.lang.String r4 = p304oe.b.g(r10, r0)
            goto Lc
        L37:
            java.lang.String r3 = p304oe.b.g(r10, r0)
            goto Lc
        L3c:
            p304oe.b.k(r10, r9)
            Xd.d r2 = new Xd.d
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            Xd.d[] r0 = new Xd.d[r1]
            return r0
    }
}
