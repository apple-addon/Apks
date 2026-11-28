package Te;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r6) {
            r5 = this;
            int r5 = p304oe.b.v(r6)
            r0 = 0
            r1 = 0
        L6:
            int r2 = r6.dataPosition()
            if (r2 >= r5) goto L29
            int r2 = r6.readInt()
            char r3 = (char) r2
            r4 = 1
            if (r3 == r4) goto L24
            r4 = 2
            if (r3 == r4) goto L1b
            p304oe.b.u(r6, r2)
            goto L6
        L1b:
            android.os.Parcelable$Creator<ne.D> r0 = p283ne.D.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r6, r2, r0)
            ne.D r0 = (p283ne.D) r0
            goto L6
        L24:
            int r1 = p304oe.b.q(r6, r2)
            goto L6
        L29:
            p304oe.b.k(r6, r5)
            Te.i r5 = new Te.i
            r5.<init>(r1, r0)
            return r5
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            Te.i[] r0 = new Te.i[r1]
            return r0
    }
}
