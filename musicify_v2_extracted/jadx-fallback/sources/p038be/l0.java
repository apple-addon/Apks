package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
            r26 = this;
            r0 = r27
            int r1 = p304oe.b.v(r0)
            r2 = 0
            r3 = 0
            r4 = -1
            r6 = r2
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r12 = r10
            r15 = r12
            r16 = r15
            r18 = r16
            r19 = r18
            r20 = r19
            r22 = r20
            r23 = r22
            r24 = r23
            r25 = r24
            r11 = r3
            r13 = r11
            r17 = r13
            r21 = r17
            r14 = r4
        L27:
            int r2 = r0.dataPosition()
            if (r2 >= r1) goto Lac
            int r2 = r0.readInt()
            char r3 = (char) r2
            switch(r3) {
                case 2: goto La6;
                case 3: goto La1;
                case 4: goto L9c;
                case 5: goto L97;
                case 6: goto L92;
                case 7: goto L8d;
                case 8: goto L86;
                case 9: goto L81;
                case 10: goto L7c;
                case 11: goto L77;
                case 12: goto L72;
                case 13: goto L6d;
                case 14: goto L68;
                case 15: goto L63;
                case 16: goto L5e;
                case 17: goto L59;
                case 18: goto L4e;
                case 19: goto L49;
                case 20: goto L44;
                case 21: goto L39;
                default: goto L35;
            }
        L35:
            p304oe.b.u(r0, r2)
            goto L27
        L39:
            android.os.Parcelable$Creator r3 = android.net.Network.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            r25 = r2
            android.net.Network r25 = (android.net.Network) r25
            goto L27
        L44:
            java.lang.Boolean r24 = p304oe.b.m(r0, r2)
            goto L27
        L49:
            java.lang.Integer r23 = p304oe.b.r(r0, r2)
            goto L27
        L4e:
            android.os.Parcelable$Creator<ge.d> r3 = p146ge.C4995d.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            r22 = r2
            ge.d r22 = (p146ge.C4995d) r22
            goto L27
        L59:
            boolean r21 = p304oe.b.l(r0, r2)
            goto L27
        L5e:
            java.lang.String r20 = p304oe.b.g(r0, r2)
            goto L27
        L63:
            byte[] r19 = p304oe.b.b(r0, r2)
            goto L27
        L68:
            java.lang.String r18 = p304oe.b.g(r0, r2)
            goto L27
        L6d:
            int r17 = p304oe.b.q(r0, r2)
            goto L27
        L72:
            java.lang.String r16 = p304oe.b.g(r0, r2)
            goto L27
        L77:
            java.lang.String r15 = p304oe.b.g(r0, r2)
            goto L27
        L7c:
            int r14 = p304oe.b.q(r0, r2)
            goto L27
        L81:
            int r13 = p304oe.b.q(r0, r2)
            goto L27
        L86:
            android.os.Parcelable$Creator<me.a> r3 = p265me.a.CREATOR
            java.util.ArrayList r12 = p304oe.b.j(r0, r2, r3)
            goto L27
        L8d:
            int r11 = p304oe.b.q(r0, r2)
            goto L27
        L92:
            java.lang.String r10 = p304oe.b.g(r0, r2)
            goto L27
        L97:
            java.lang.String r9 = p304oe.b.g(r0, r2)
            goto L27
        L9c:
            java.lang.String r8 = p304oe.b.g(r0, r2)
            goto L27
        La1:
            java.lang.String r7 = p304oe.b.g(r0, r2)
            goto L27
        La6:
            java.lang.String r6 = p304oe.b.g(r0, r2)
            goto L27
        Lac:
            p304oe.b.k(r0, r1)
            com.google.android.gms.cast.CastDevice r5 = new com.google.android.gms.cast.CastDevice
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return r5
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.cast.CastDevice[] r0 = new com.google.android.gms.cast.CastDevice[r1]
            return r0
    }
}
