package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m4 implements android.os.Parcelable.Creator<Re.i4> {
    @Override // android.os.Parcelable.Creator
    public final Re.i4 createFromParcel(android.os.Parcel r15) {
            r14 = this;
            int r14 = p304oe.b.v(r15)
            r0 = 0
            r1 = 0
            r2 = 0
            r5 = r0
            r6 = r1
            r9 = r6
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r7 = r2
        L10:
            int r0 = r15.dataPosition()
            if (r0 >= r14) goto L7d
            int r0 = r15.readInt()
            char r2 = (char) r0
            r3 = 8
            switch(r2) {
                case 1: goto L78;
                case 2: goto L73;
                case 3: goto L6e;
                case 4: goto L59;
                case 5: goto L43;
                case 6: goto L3e;
                case 7: goto L39;
                case 8: goto L24;
                default: goto L20;
            }
        L20:
            p304oe.b.u(r15, r0)
            goto L10
        L24:
            int r0 = p304oe.b.t(r15, r0)
            if (r0 != 0) goto L2c
            r13 = r1
            goto L10
        L2c:
            p304oe.b.x(r15, r0, r3)
            double r2 = r15.readDouble()
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
            r13 = r0
            goto L10
        L39:
            java.lang.String r12 = p304oe.b.g(r15, r0)
            goto L10
        L3e:
            java.lang.String r11 = p304oe.b.g(r15, r0)
            goto L10
        L43:
            int r0 = p304oe.b.t(r15, r0)
            if (r0 != 0) goto L4b
            r10 = r1
            goto L10
        L4b:
            r2 = 4
            p304oe.b.x(r15, r0, r2)
            float r0 = r15.readFloat()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r10 = r0
            goto L10
        L59:
            int r0 = p304oe.b.t(r15, r0)
            if (r0 != 0) goto L61
            r9 = r1
            goto L10
        L61:
            p304oe.b.x(r15, r0, r3)
            long r2 = r15.readLong()
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r9 = r0
            goto L10
        L6e:
            long r7 = p304oe.b.s(r15, r0)
            goto L10
        L73:
            java.lang.String r6 = p304oe.b.g(r15, r0)
            goto L10
        L78:
            int r5 = p304oe.b.q(r15, r0)
            goto L10
        L7d:
            p304oe.b.k(r15, r14)
            Re.i4 r4 = new Re.i4
            r4.<init>(r5, r6, r7, r9, r10, r11, r12, r13)
            return r4
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Re.i4[] newArray(int r1) {
            r0 = this;
            Re.i4[] r0 = new Re.i4[r1]
            return r0
    }
}
