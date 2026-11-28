package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r19) {
            r18 = this;
            r0 = r19
            int r1 = p304oe.b.v(r0)
            r2 = 0
            r3 = 0
            r4 = 0
            r14 = r2
            r17 = r14
            r7 = r3
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r15 = r13
            r16 = r15
            r6 = r4
        L17:
            int r2 = r0.dataPosition()
            if (r2 >= r1) goto L65
            int r2 = r0.readInt()
            char r3 = (char) r2
            switch(r3) {
                case 2: goto L60;
                case 3: goto L5b;
                case 4: goto L56;
                case 5: goto L51;
                case 6: goto L4c;
                case 7: goto L47;
                case 8: goto L42;
                case 9: goto L3d;
                case 10: goto L38;
                case 11: goto L33;
                case 12: goto L2e;
                case 13: goto L29;
                default: goto L25;
            }
        L25:
            p304oe.b.u(r0, r2)
            goto L17
        L29:
            java.lang.String r17 = p304oe.b.g(r0, r2)
            goto L17
        L2e:
            int r16 = p304oe.b.q(r0, r2)
            goto L17
        L33:
            int r15 = p304oe.b.q(r0, r2)
            goto L17
        L38:
            java.lang.String r14 = p304oe.b.g(r0, r2)
            goto L17
        L3d:
            int r13 = p304oe.b.q(r0, r2)
            goto L17
        L42:
            int r12 = p304oe.b.q(r0, r2)
            goto L17
        L47:
            int r11 = p304oe.b.q(r0, r2)
            goto L17
        L4c:
            int r10 = p304oe.b.q(r0, r2)
            goto L17
        L51:
            int r9 = p304oe.b.q(r0, r2)
            goto L17
        L56:
            int r8 = p304oe.b.q(r0, r2)
            goto L17
        L5b:
            int r7 = p304oe.b.q(r0, r2)
            goto L17
        L60:
            float r6 = p304oe.b.o(r0, r2)
            goto L17
        L65:
            p304oe.b.k(r0, r1)
            be.r r5 = new be.r
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r5
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            be.r[] r0 = new p038be.r[r1]
            return r0
    }
}
