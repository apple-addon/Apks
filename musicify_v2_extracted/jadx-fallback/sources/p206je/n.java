package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r11) {
            r10 = this;
            int r10 = p304oe.b.v(r11)
            r0 = 0
            r1 = -1
            r3 = 0
            r6 = r0
            r9 = r6
            r7 = r1
            r5 = r3
        Lc:
            int r0 = r11.dataPosition()
            if (r0 >= r10) goto L3f
            int r0 = r11.readInt()
            char r1 = (char) r0
            r2 = 1
            if (r1 == r2) goto L39
            r2 = 2
            if (r1 == r2) goto L33
            r2 = 3
            if (r1 == r2) goto L2d
            r2 = 4
            if (r1 == r2) goto L27
            p304oe.b.u(r11, r0)
            goto Lc
        L27:
            boolean r0 = p304oe.b.l(r11, r0)
            r9 = r0
            goto Lc
        L2d:
            long r0 = p304oe.b.s(r11, r0)
            r7 = r0
            goto Lc
        L33:
            int r0 = p304oe.b.q(r11, r0)
            r6 = r0
            goto Lc
        L39:
            java.lang.String r0 = p304oe.b.g(r11, r0)
            r5 = r0
            goto Lc
        L3f:
            p304oe.b.k(r11, r10)
            je.d r4 = new je.d
            r4.<init>(r5, r6, r7, r9)
            return r4
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            je.d[] r0 = new p206je.C5157d[r1]
            return r0
    }
}
