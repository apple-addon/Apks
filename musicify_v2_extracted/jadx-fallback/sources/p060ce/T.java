package p060ce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
            r26 = this;
            r0 = r27
            int r1 = p304oe.b.v(r0)
            r2 = 0
            r3 = 0
            r4 = 0
            r9 = r2
            r11 = r9
            r13 = r11
            r16 = r13
            r17 = r16
            r18 = r17
            r20 = r18
            r21 = r20
            r24 = r21
            r25 = r24
            r7 = r3
            r8 = r7
            r10 = r8
            r12 = r10
            r19 = r12
            r22 = r19
            r23 = r22
            r14 = r4
        L26:
            int r2 = r0.dataPosition()
            if (r2 >= r1) goto Lc6
            int r2 = r0.readInt()
            char r3 = (char) r2
            switch(r3) {
                case 2: goto Lbf;
                case 3: goto Lb8;
                case 4: goto Lb1;
                case 5: goto La6;
                case 6: goto La0;
                case 7: goto L96;
                case 8: goto L90;
                case 9: goto L8a;
                case 10: goto L83;
                case 11: goto L7c;
                case 12: goto L75;
                case 13: goto L6e;
                case 14: goto L67;
                case 15: goto L63;
                case 16: goto L5c;
                case 17: goto L51;
                case 18: goto L46;
                case 19: goto L3f;
                case 20: goto L38;
                default: goto L34;
            }
        L34:
            p304oe.b.u(r0, r2)
            goto L26
        L38:
            boolean r2 = p304oe.b.l(r0, r2)
            r25 = r2
            goto L26
        L3f:
            boolean r2 = p304oe.b.l(r0, r2)
            r24 = r2
            goto L26
        L46:
            android.os.Parcelable$Creator<ce.Q> r3 = p060ce.Q.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            ce.Q r2 = (p060ce.Q) r2
            r23 = r2
            goto L26
        L51:
            android.os.Parcelable$Creator<ce.O> r3 = p060ce.O.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            ce.O r2 = (p060ce.O) r2
            r22 = r2
            goto L26
        L5c:
            boolean r2 = p304oe.b.l(r0, r2)
            r21 = r2
            goto L26
        L63:
            p304oe.b.q(r0, r2)
            goto L26
        L67:
            boolean r2 = p304oe.b.l(r0, r2)
            r20 = r2
            goto L26
        L6e:
            java.util.ArrayList r2 = p304oe.b.h(r0, r2)
            r19 = r2
            goto L26
        L75:
            boolean r2 = p304oe.b.l(r0, r2)
            r18 = r2
            goto L26
        L7c:
            boolean r2 = p304oe.b.l(r0, r2)
            r17 = r2
            goto L26
        L83:
            boolean r2 = p304oe.b.l(r0, r2)
            r16 = r2
            goto L26
        L8a:
            double r2 = p304oe.b.n(r0, r2)
            r14 = r2
            goto L26
        L90:
            boolean r2 = p304oe.b.l(r0, r2)
            r13 = r2
            goto L26
        L96:
            android.os.Parcelable$Creator<de.a> r3 = p082de.C4922a.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            de.a r2 = (p082de.C4922a) r2
            r12 = r2
            goto L26
        La0:
            boolean r2 = p304oe.b.l(r0, r2)
            r11 = r2
            goto L26
        La6:
            android.os.Parcelable$Creator<be.h> r3 = p038be.C3119h.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            be.h r2 = (p038be.C3119h) r2
            r10 = r2
            goto L26
        Lb1:
            boolean r2 = p304oe.b.l(r0, r2)
            r9 = r2
            goto L26
        Lb8:
            java.util.ArrayList r2 = p304oe.b.h(r0, r2)
            r8 = r2
            goto L26
        Lbf:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r7 = r2
            goto L26
        Lc6:
            p304oe.b.k(r0, r1)
            ce.c r6 = new ce.c
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ce.c[] r0 = new p060ce.C3203c[r1]
            return r0
    }
}
