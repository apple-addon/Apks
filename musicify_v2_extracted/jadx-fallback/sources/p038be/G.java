package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r15) {
            r14 = this;
            int r14 = p304oe.b.v(r15)
            r0 = 0
            r1 = 0
            r2 = 0
            r10 = r0
            r12 = r10
            r13 = r12
            r7 = r1
            r11 = r7
            r5 = r2
            r8 = r5
        Lf:
            int r0 = r15.dataPosition()
            if (r0 >= r14) goto L5a
            int r0 = r15.readInt()
            char r2 = (char) r0
            switch(r2) {
                case 2: goto L54;
                case 3: goto L4f;
                case 4: goto L49;
                case 5: goto L43;
                case 6: goto L2d;
                case 7: goto L27;
                case 8: goto L21;
                default: goto L1d;
            }
        L1d:
            p304oe.b.u(r15, r0)
            goto Lf
        L21:
            boolean r0 = p304oe.b.l(r15, r0)
            r13 = r0
            goto Lf
        L27:
            boolean r0 = p304oe.b.l(r15, r0)
            r12 = r0
            goto Lf
        L2d:
            int r0 = p304oe.b.t(r15, r0)
            int r2 = r15.dataPosition()
            if (r0 != 0) goto L39
            r11 = r1
            goto Lf
        L39:
            java.lang.String[] r3 = r15.createStringArray()
            int r2 = r2 + r0
            r15.setDataPosition(r2)
            r11 = r3
            goto Lf
        L43:
            boolean r0 = p304oe.b.l(r15, r0)
            r10 = r0
            goto Lf
        L49:
            long r2 = p304oe.b.s(r15, r0)
            r8 = r2
            goto Lf
        L4f:
            java.lang.String r7 = p304oe.b.g(r15, r0)
            goto Lf
        L54:
            long r2 = p304oe.b.s(r15, r0)
            r5 = r2
            goto Lf
        L5a:
            p304oe.b.k(r15, r14)
            be.b r4 = new be.b
            r4.<init>(r5, r7, r8, r10, r11, r12, r13)
            return r4
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            be.b[] r0 = new p038be.C3113b[r1]
            return r0
    }
}
