package p082de;

/* JADX INFO: renamed from: de.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4930i implements android.os.Parcelable.Creator {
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
            if (r0 >= r9) goto L41
            int r0 = r10.readInt()
            char r1 = (char) r0
            switch(r1) {
                case 2: goto L3c;
                case 3: goto L37;
                case 4: goto L32;
                case 5: goto L28;
                case 6: goto L23;
                case 7: goto L1e;
                default: goto L1a;
            }
        L1a:
            p304oe.b.u(r10, r0)
            goto Lc
        L1e:
            boolean r8 = p304oe.b.l(r10, r0)
            goto Lc
        L23:
            boolean r7 = p304oe.b.l(r10, r0)
            goto Lc
        L28:
            android.os.Parcelable$Creator<de.g> r1 = p082de.C4928g.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r10, r0, r1)
            r6 = r0
            de.g r6 = (p082de.C4928g) r6
            goto Lc
        L32:
            android.os.IBinder r5 = p304oe.b.p(r10, r0)
            goto Lc
        L37:
            java.lang.String r4 = p304oe.b.g(r10, r0)
            goto Lc
        L3c:
            java.lang.String r3 = p304oe.b.g(r10, r0)
            goto Lc
        L41:
            p304oe.b.k(r10, r9)
            de.a r2 = new de.a
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            de.a[] r0 = new p082de.C4922a[r1]
            return r0
    }
}
