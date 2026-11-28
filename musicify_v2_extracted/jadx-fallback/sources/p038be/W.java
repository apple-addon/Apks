package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r24) {
            r23 = this;
            r0 = r24
            int r1 = p304oe.b.v(r0)
            r2 = 0
            r4 = 0
            r5 = 0
            r11 = r2
            r21 = r11
            r8 = r4
            r9 = r8
            r10 = r9
            r15 = r10
            r17 = r15
            r18 = r17
            r19 = r18
            r20 = r19
            r13 = r5
        L1b:
            int r2 = r0.dataPosition()
            if (r2 >= r1) goto L82
            int r2 = r0.readInt()
            char r3 = (char) r2
            switch(r3) {
                case 2: goto L78;
                case 3: goto L6e;
                case 4: goto L68;
                case 5: goto L62;
                case 6: goto L5c;
                case 7: goto L56;
                case 8: goto L50;
                case 9: goto L49;
                case 10: goto L42;
                case 11: goto L3b;
                case 12: goto L34;
                case 13: goto L2d;
                default: goto L29;
            }
        L29:
            p304oe.b.u(r0, r2)
            goto L1b
        L2d:
            long r2 = p304oe.b.s(r0, r2)
            r21 = r2
            goto L1b
        L34:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r20 = r2
            goto L1b
        L3b:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r19 = r2
            goto L1b
        L42:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r18 = r2
            goto L1b
        L49:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r17 = r2
            goto L1b
        L50:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r4 = r2
            goto L1b
        L56:
            long[] r2 = p304oe.b.e(r0, r2)
            r15 = r2
            goto L1b
        L5c:
            double r2 = p304oe.b.n(r0, r2)
            r13 = r2
            goto L1b
        L62:
            long r2 = p304oe.b.s(r0, r2)
            r11 = r2
            goto L1b
        L68:
            java.lang.Boolean r2 = p304oe.b.m(r0, r2)
            r10 = r2
            goto L1b
        L6e:
            android.os.Parcelable$Creator<be.m> r3 = p038be.C3124m.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            be.m r2 = (p038be.C3124m) r2
            r9 = r2
            goto L1b
        L78:
            android.os.Parcelable$Creator<com.google.android.gms.cast.MediaInfo> r3 = com.google.android.gms.cast.MediaInfo.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            com.google.android.gms.cast.MediaInfo r2 = (com.google.android.gms.cast.MediaInfo) r2
            r8 = r2
            goto L1b
        L82:
            p304oe.b.k(r0, r1)
            be.j r7 = new be.j
            org.json.JSONObject r16 = p146ge.C4992a.a(r4)
            r7.<init>(r8, r9, r10, r11, r13, r15, r16, r17, r18, r19, r20, r21)
            return r7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            be.j[] r0 = new p038be.C3121j[r1]
            return r0
    }
}
