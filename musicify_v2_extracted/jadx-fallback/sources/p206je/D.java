package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r12) {
            r11 = this;
            int r11 = p304oe.b.v(r12)
            r0 = -1
            r2 = 0
            r3 = 0
            r9 = r0
            r5 = r2
            r7 = r5
            r8 = r7
            r6 = r3
        Ld:
            int r0 = r12.dataPosition()
            if (r0 >= r11) goto L49
            int r0 = r12.readInt()
            char r1 = (char) r0
            r2 = 1
            if (r1 == r2) goto L43
            r2 = 2
            if (r1 == r2) goto L3d
            r2 = 3
            if (r1 == r2) goto L37
            r2 = 4
            if (r1 == r2) goto L31
            r2 = 5
            if (r1 == r2) goto L2b
            p304oe.b.u(r12, r0)
            goto Ld
        L2b:
            long r0 = p304oe.b.s(r12, r0)
            r9 = r0
            goto Ld
        L31:
            int r0 = p304oe.b.q(r12, r0)
            r8 = r0
            goto Ld
        L37:
            int r0 = p304oe.b.q(r12, r0)
            r7 = r0
            goto Ld
        L3d:
            java.lang.String r0 = p304oe.b.g(r12, r0)
            r6 = r0
            goto Ld
        L43:
            boolean r0 = p304oe.b.l(r12, r0)
            r5 = r0
            goto Ld
        L49:
            p304oe.b.k(r12, r11)
            je.C r4 = new je.C
            r4.<init>(r5, r6, r7, r8, r9)
            return r4
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            je.C[] r0 = new p206je.C[r1]
            return r0
    }
}
