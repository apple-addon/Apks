package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V3 implements android.os.Parcelable.Creator<Re.R3> {
    @Override // android.os.Parcelable.Creator
    public final Re.R3 createFromParcel(android.os.Parcel r15) {
            r14 = this;
            int r14 = p304oe.b.v(r15)
            r0 = 0
            r2 = 0
            r3 = 0
            r5 = r0
            r11 = r5
            r7 = r2
            r8 = r7
            r9 = r8
            r13 = r9
            r10 = r3
        Lf:
            int r0 = r15.dataPosition()
            if (r0 >= r14) goto L44
            int r0 = r15.readInt()
            char r1 = (char) r0
            switch(r1) {
                case 1: goto L3f;
                case 2: goto L3a;
                case 3: goto L35;
                case 4: goto L30;
                case 5: goto L2b;
                case 6: goto L26;
                case 7: goto L21;
                default: goto L1d;
            }
        L1d:
            p304oe.b.u(r15, r0)
            goto Lf
        L21:
            java.lang.String r13 = p304oe.b.g(r15, r0)
            goto Lf
        L26:
            long r11 = p304oe.b.s(r15, r0)
            goto Lf
        L2b:
            int r10 = p304oe.b.q(r15, r0)
            goto Lf
        L30:
            android.os.Bundle r9 = p304oe.b.a(r15, r0)
            goto Lf
        L35:
            java.lang.String r8 = p304oe.b.g(r15, r0)
            goto Lf
        L3a:
            byte[] r7 = p304oe.b.b(r15, r0)
            goto Lf
        L3f:
            long r5 = p304oe.b.s(r15, r0)
            goto Lf
        L44:
            p304oe.b.k(r15, r14)
            Re.R3 r4 = new Re.R3
            r4.<init>(r5, r7, r8, r9, r10, r11, r13)
            return r4
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Re.R3[] newArray(int r1) {
            r0 = this;
            Re.R3[] r0 = new Re.R3[r1]
            return r0
    }
}
