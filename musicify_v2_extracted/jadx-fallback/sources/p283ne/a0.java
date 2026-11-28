package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r10) {
            r9 = this;
            int r9 = p304oe.b.v(r10)
            r0 = 0
            r1 = 0
            r3 = r0
            r6 = r3
            r8 = r6
            r4 = r1
            r5 = r4
            r7 = r5
        Lc:
            int r0 = r10.dataPosition()
            if (r0 >= r9) goto L41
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
            int[] r8 = p304oe.b.c(r10, r0)
            goto Lc
        L23:
            int r7 = p304oe.b.q(r10, r0)
            goto Lc
        L28:
            int[] r6 = p304oe.b.c(r10, r0)
            goto Lc
        L2d:
            boolean r5 = p304oe.b.l(r10, r0)
            goto Lc
        L32:
            boolean r4 = p304oe.b.l(r10, r0)
            goto Lc
        L37:
            android.os.Parcelable$Creator<ne.o> r1 = p283ne.C5540o.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r10, r0, r1)
            r3 = r0
            ne.o r3 = (p283ne.C5540o) r3
            goto Lc
        L41:
            p304oe.b.k(r10, r9)
            ne.e r2 = new ne.e
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ne.e[] r0 = new p283ne.C5530e[r1]
            return r0
    }
}
