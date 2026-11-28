package Pe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements android.os.Parcelable.Creator<Pe.y> {
    @Override // android.os.Parcelable.Creator
    public final Pe.y createFromParcel(android.os.Parcel r11) {
            r10 = this;
            int r10 = p304oe.b.v(r11)
            r0 = 1
            r1 = -1
            r6 = r0
            r7 = r6
            r4 = r1
            r8 = r4
        Lb:
            int r1 = r11.dataPosition()
            if (r1 >= r10) goto L3b
            int r1 = r11.readInt()
            char r2 = (char) r1
            if (r2 == r0) goto L36
            r3 = 2
            if (r2 == r3) goto L31
            r3 = 3
            if (r2 == r3) goto L2b
            r3 = 4
            if (r2 == r3) goto L25
            p304oe.b.u(r11, r1)
            goto Lb
        L25:
            long r1 = p304oe.b.s(r11, r1)
            r8 = r1
            goto Lb
        L2b:
            long r1 = p304oe.b.s(r11, r1)
            r4 = r1
            goto Lb
        L31:
            int r7 = p304oe.b.q(r11, r1)
            goto Lb
        L36:
            int r6 = p304oe.b.q(r11, r1)
            goto Lb
        L3b:
            p304oe.b.k(r11, r10)
            Pe.y r3 = new Pe.y
            r3.<init>(r4, r6, r7, r8)
            return r3
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Pe.y[] newArray(int r1) {
            r0 = this;
            Pe.y[] r0 = new Pe.y[r1]
            return r0
    }
}
