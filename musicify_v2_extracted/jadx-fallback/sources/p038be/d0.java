package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r18) {
            r17 = this;
            r0 = r18
            int r1 = p304oe.b.v(r0)
            r2 = 0
            r3 = 0
            r4 = 0
            r10 = r2
            r11 = r10
            r12 = r11
            r13 = r12
            r15 = r13
            r9 = r3
            r14 = r9
            r7 = r4
        L12:
            int r3 = r0.dataPosition()
            if (r3 >= r1) goto L59
            int r3 = r0.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 2: goto L53;
                case 3: goto L4d;
                case 4: goto L47;
                case 5: goto L41;
                case 6: goto L3b;
                case 7: goto L35;
                case 8: goto L2f;
                case 9: goto L29;
                case 10: goto L24;
                default: goto L20;
            }
        L20:
            p304oe.b.u(r0, r3)
            goto L12
        L24:
            java.lang.String r2 = p304oe.b.g(r0, r3)
            goto L12
        L29:
            java.util.ArrayList r3 = p304oe.b.h(r0, r3)
            r15 = r3
            goto L12
        L2f:
            int r3 = p304oe.b.q(r0, r3)
            r14 = r3
            goto L12
        L35:
            java.lang.String r3 = p304oe.b.g(r0, r3)
            r13 = r3
            goto L12
        L3b:
            java.lang.String r3 = p304oe.b.g(r0, r3)
            r12 = r3
            goto L12
        L41:
            java.lang.String r3 = p304oe.b.g(r0, r3)
            r11 = r3
            goto L12
        L47:
            java.lang.String r3 = p304oe.b.g(r0, r3)
            r10 = r3
            goto L12
        L4d:
            int r3 = p304oe.b.q(r0, r3)
            r9 = r3
            goto L12
        L53:
            long r3 = p304oe.b.s(r0, r3)
            r7 = r3
            goto L12
        L59:
            p304oe.b.k(r0, r1)
            com.google.android.gms.cast.MediaTrack r6 = new com.google.android.gms.cast.MediaTrack
            org.json.JSONObject r16 = p146ge.C4992a.a(r2)
            r6.<init>(r7, r9, r10, r11, r12, r13, r14, r15, r16)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.cast.MediaTrack[] r0 = new com.google.android.gms.cast.MediaTrack[r1]
            return r0
    }
}
