package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r14) {
            r13 = this;
            int r13 = p304oe.b.v(r14)
            r0 = 0
            r1 = 0
            r3 = 0
            r4 = r1
            r6 = r3
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r1 = r0
            r2 = r1
            r3 = r2
        L11:
            int r11 = r14.dataPosition()
            if (r11 >= r13) goto L5b
            int r11 = r14.readInt()
            char r12 = (char) r11
            switch(r12) {
                case 2: goto L56;
                case 3: goto L51;
                case 4: goto L4c;
                case 5: goto L47;
                case 6: goto L3e;
                case 7: goto L39;
                case 8: goto L32;
                case 9: goto L2d;
                case 10: goto L28;
                case 11: goto L23;
                default: goto L1f;
            }
        L1f:
            p304oe.b.u(r14, r11)
            goto L11
        L23:
            boolean r3 = p304oe.b.l(r14, r11)
            goto L11
        L28:
            long r4 = p304oe.b.s(r14, r11)
            goto L11
        L2d:
            int r2 = p304oe.b.q(r14, r11)
            goto L11
        L32:
            android.os.Parcelable$Creator<be.n> r10 = p038be.C3125n.CREATOR
            java.util.ArrayList r10 = p304oe.b.j(r14, r11, r10)
            goto L11
        L39:
            int r1 = p304oe.b.q(r14, r11)
            goto L11
        L3e:
            android.os.Parcelable$Creator<be.l> r9 = p038be.C3123l.CREATOR
            android.os.Parcelable r9 = p304oe.b.f(r14, r11, r9)
            be.l r9 = (p038be.C3123l) r9
            goto L11
        L47:
            java.lang.String r8 = p304oe.b.g(r14, r11)
            goto L11
        L4c:
            int r0 = p304oe.b.q(r14, r11)
            goto L11
        L51:
            java.lang.String r7 = p304oe.b.g(r14, r11)
            goto L11
        L56:
            java.lang.String r6 = p304oe.b.g(r14, r11)
            goto L11
        L5b:
            p304oe.b.k(r14, r13)
            be.m r13 = new be.m
            r13.<init>()
            r13.f36029a = r6
            r13.f36030b = r7
            r13.f36031c = r0
            r13.f36032d = r8
            r13.f36033e = r9
            r13.f36034f = r1
            r13.f36035g = r10
            r13.f36036h = r2
            r13.f36037j = r4
            r13.f36038k = r3
            return r13
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            be.m[] r0 = new p038be.C3124m[r1]
            return r0
    }
}
