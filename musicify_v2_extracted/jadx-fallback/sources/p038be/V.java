package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r11) {
            r10 = this;
            int r10 = p304oe.b.v(r11)
            r0 = 0
            r1 = 0
            r8 = r0
            r9 = r8
            r4 = r1
            r6 = r4
        Lb:
            int r0 = r11.dataPosition()
            if (r0 >= r10) goto L3e
            int r0 = r11.readInt()
            char r1 = (char) r0
            r2 = 2
            if (r1 == r2) goto L38
            r2 = 3
            if (r1 == r2) goto L32
            r2 = 4
            if (r1 == r2) goto L2c
            r2 = 5
            if (r1 == r2) goto L26
            p304oe.b.u(r11, r0)
            goto Lb
        L26:
            boolean r0 = p304oe.b.l(r11, r0)
            r9 = r0
            goto Lb
        L2c:
            boolean r0 = p304oe.b.l(r11, r0)
            r8 = r0
            goto Lb
        L32:
            long r0 = p304oe.b.s(r11, r0)
            r6 = r0
            goto Lb
        L38:
            long r0 = p304oe.b.s(r11, r0)
            r4 = r0
            goto Lb
        L3e:
            p304oe.b.k(r11, r10)
            be.i r3 = new be.i
            r3.<init>(r4, r6, r8, r9)
            return r3
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            be.i[] r0 = new p038be.C3120i[r1]
            return r0
    }
}
