package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r4) {
            r3 = this;
            int r3 = p304oe.b.v(r4)
        L4:
            int r0 = r4.dataPosition()
            if (r0 >= r3) goto L1a
            int r0 = r4.readInt()
            char r1 = (char) r0
            r2 = 1
            if (r1 == r2) goto L16
            p304oe.b.u(r4, r0)
            goto L4
        L16:
            p304oe.b.l(r4, r0)
            goto L4
        L1a:
            p304oe.b.k(r4, r3)
            ze.f0 r3 = new ze.f0
            r3.<init>()
            return r3
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ze.f0[] r0 = new p519ze.f0[r1]
            return r0
    }
}
