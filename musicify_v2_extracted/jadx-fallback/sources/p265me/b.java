package p265me;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r8) {
            r7 = this;
            int r7 = p304oe.b.v(r8)
            r0 = 0
            r1 = 0
            r2 = r0
            r3 = r1
            r1 = r2
        L9:
            int r4 = r8.dataPosition()
            if (r4 >= r7) goto L3c
            int r4 = r8.readInt()
            char r5 = (char) r4
            r6 = 1
            if (r5 == r6) goto L37
            r6 = 2
            if (r5 == r6) goto L2e
            r6 = 3
            if (r5 == r6) goto L29
            r6 = 4
            if (r5 == r6) goto L24
            p304oe.b.u(r8, r4)
            goto L9
        L24:
            int r2 = p304oe.b.q(r8, r4)
            goto L9
        L29:
            int r1 = p304oe.b.q(r8, r4)
            goto L9
        L2e:
            android.os.Parcelable$Creator r3 = android.net.Uri.CREATOR
            android.os.Parcelable r3 = p304oe.b.f(r8, r4, r3)
            android.net.Uri r3 = (android.net.Uri) r3
            goto L9
        L37:
            int r0 = p304oe.b.q(r8, r4)
            goto L9
        L3c:
            p304oe.b.k(r8, r7)
            me.a r7 = new me.a
            r7.<init>(r0, r3, r1, r2)
            return r7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            me.a[] r0 = new p265me.a[r1]
            return r0
    }
}
