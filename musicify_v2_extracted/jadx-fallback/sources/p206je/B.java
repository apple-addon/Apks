package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r11) {
            r10 = this;
            int r10 = p304oe.b.v(r11)
            r0 = 0
            r1 = 0
            r4 = r0
            r5 = r4
            r7 = r5
            r8 = r7
            r9 = r8
            r3 = r1
            r6 = r3
        Ld:
            int r0 = r11.dataPosition()
            if (r0 >= r10) goto L42
            int r0 = r11.readInt()
            char r1 = (char) r0
            switch(r1) {
                case 1: goto L3d;
                case 2: goto L38;
                case 3: goto L33;
                case 4: goto L2e;
                case 5: goto L29;
                case 6: goto L24;
                case 7: goto L1b;
                case 8: goto L1f;
                default: goto L1b;
            }
        L1b:
            p304oe.b.u(r11, r0)
            goto Ld
        L1f:
            boolean r9 = p304oe.b.l(r11, r0)
            goto Ld
        L24:
            boolean r8 = p304oe.b.l(r11, r0)
            goto Ld
        L29:
            boolean r7 = p304oe.b.l(r11, r0)
            goto Ld
        L2e:
            android.os.IBinder r6 = p304oe.b.p(r11, r0)
            goto Ld
        L33:
            boolean r5 = p304oe.b.l(r11, r0)
            goto Ld
        L38:
            boolean r4 = p304oe.b.l(r11, r0)
            goto Ld
        L3d:
            java.lang.String r3 = p304oe.b.g(r11, r0)
            goto Ld
        L42:
            p304oe.b.k(r11, r10)
            je.A r2 = new je.A
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r2
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            je.A[] r0 = new p206je.A[r1]
            return r0
    }
}
