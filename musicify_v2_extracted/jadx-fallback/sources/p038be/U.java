package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
            r26 = this;
            r0 = r27
            int r1 = p304oe.b.v(r0)
            r2 = 0
            r3 = 0
            r5 = 0
            r7 = r2
            r9 = r7
            r10 = r9
            r13 = r10
            r14 = r13
            r15 = r14
            r16 = r15
            r17 = r16
            r18 = r17
            r19 = r18
            r22 = r19
            r23 = r22
            r24 = r23
            r25 = r24
            r11 = r3
            r20 = r11
            r8 = r5
        L24:
            int r2 = r0.dataPosition()
            if (r2 >= r1) goto Lbb
            int r2 = r0.readInt()
            char r3 = (char) r2
            switch(r3) {
                case 2: goto Lb4;
                case 3: goto Lad;
                case 4: goto La6;
                case 5: goto L9b;
                case 6: goto L95;
                case 7: goto L8d;
                case 8: goto L83;
                case 9: goto L7d;
                case 10: goto L74;
                case 11: goto L6b;
                case 12: goto L64;
                case 13: goto L59;
                case 14: goto L52;
                case 15: goto L4b;
                case 16: goto L44;
                case 17: goto L3d;
                case 18: goto L36;
                default: goto L32;
            }
        L32:
            p304oe.b.u(r0, r2)
            goto L24
        L36:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r25 = r2
            goto L24
        L3d:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r24 = r2
            goto L24
        L44:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r23 = r2
            goto L24
        L4b:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r22 = r2
            goto L24
        L52:
            long r2 = p304oe.b.s(r0, r2)
            r20 = r2
            goto L24
        L59:
            android.os.Parcelable$Creator<be.s> r3 = p038be.C3129s.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            be.s r2 = (p038be.C3129s) r2
            r19 = r2
            goto L24
        L64:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r18 = r2
            goto L24
        L6b:
            android.os.Parcelable$Creator<be.a> r3 = p038be.C3112a.CREATOR
            java.util.ArrayList r2 = p304oe.b.j(r0, r2, r3)
            r17 = r2
            goto L24
        L74:
            android.os.Parcelable$Creator<be.b> r3 = p038be.C3113b.CREATOR
            java.util.ArrayList r2 = p304oe.b.j(r0, r2, r3)
            r16 = r2
            goto L24
        L7d:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r15 = r2
            goto L24
        L83:
            android.os.Parcelable$Creator<be.r> r3 = p038be.r.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            be.r r2 = (p038be.r) r2
            r14 = r2
            goto L24
        L8d:
            android.os.Parcelable$Creator<com.google.android.gms.cast.MediaTrack> r3 = com.google.android.gms.cast.MediaTrack.CREATOR
            java.util.ArrayList r2 = p304oe.b.j(r0, r2, r3)
            r13 = r2
            goto L24
        L95:
            long r2 = p304oe.b.s(r0, r2)
            r11 = r2
            goto L24
        L9b:
            android.os.Parcelable$Creator<be.k> r3 = p038be.C3122k.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            be.k r2 = (p038be.C3122k) r2
            r10 = r2
            goto L24
        La6:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r9 = r2
            goto L24
        Lad:
            int r2 = p304oe.b.q(r0, r2)
            r8 = r2
            goto L24
        Lb4:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r7 = r2
            goto L24
        Lbb:
            p304oe.b.k(r0, r1)
            com.google.android.gms.cast.MediaInfo r6 = new com.google.android.gms.cast.MediaInfo
            r6.<init>(r7, r8, r9, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20, r22, r23, r24, r25)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.cast.MediaInfo[] r0 = new com.google.android.gms.cast.MediaInfo[r1]
            return r0
    }
}
