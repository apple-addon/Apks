package Te;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r7) {
            r6 = this;
            int r6 = p304oe.b.v(r7)
            r0 = 0
            r1 = 0
            r2 = r1
            r1 = r0
        L8:
            int r3 = r7.dataPosition()
            if (r3 >= r6) goto L37
            int r3 = r7.readInt()
            char r4 = (char) r3
            r5 = 1
            if (r4 == r5) goto L32
            r5 = 2
            if (r4 == r5) goto L29
            r5 = 3
            if (r4 == r5) goto L20
            p304oe.b.u(r7, r3)
            goto L8
        L20:
            android.os.Parcelable$Creator<ne.F> r1 = p283ne.F.CREATOR
            android.os.Parcelable r1 = p304oe.b.f(r7, r3, r1)
            ne.F r1 = (p283ne.F) r1
            goto L8
        L29:
            android.os.Parcelable$Creator<je.b> r0 = p206je.C5155b.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r7, r3, r0)
            je.b r0 = (p206je.C5155b) r0
            goto L8
        L32:
            int r2 = p304oe.b.q(r7, r3)
            goto L8
        L37:
            p304oe.b.k(r7, r6)
            Te.k r6 = new Te.k
            r6.<init>(r2, r0, r1)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            Te.k[] r0 = new Te.k[r1]
            return r0
    }
}
