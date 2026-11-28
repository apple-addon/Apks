package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r20) {
            r19 = this;
            r0 = r20
            int r1 = p304oe.b.v(r0)
            r2 = -1
            r3 = 0
            r4 = 0
            r5 = 0
            r18 = r2
            r8 = r3
            r9 = r8
            r10 = r9
            r17 = r10
            r15 = r4
            r16 = r15
            r11 = r5
            r13 = r11
        L17:
            int r2 = r0.dataPosition()
            if (r2 >= r1) goto L62
            int r2 = r0.readInt()
            char r3 = (char) r2
            switch(r3) {
                case 1: goto L5c;
                case 2: goto L56;
                case 3: goto L50;
                case 4: goto L4a;
                case 5: goto L44;
                case 6: goto L3e;
                case 7: goto L37;
                case 8: goto L30;
                case 9: goto L29;
                default: goto L25;
            }
        L25:
            p304oe.b.u(r0, r2)
            goto L17
        L29:
            int r2 = p304oe.b.q(r0, r2)
            r18 = r2
            goto L17
        L30:
            int r2 = p304oe.b.q(r0, r2)
            r17 = r2
            goto L17
        L37:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r16 = r2
            goto L17
        L3e:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r15 = r2
            goto L17
        L44:
            long r2 = p304oe.b.s(r0, r2)
            r13 = r2
            goto L17
        L4a:
            long r2 = p304oe.b.s(r0, r2)
            r11 = r2
            goto L17
        L50:
            int r2 = p304oe.b.q(r0, r2)
            r10 = r2
            goto L17
        L56:
            int r2 = p304oe.b.q(r0, r2)
            r9 = r2
            goto L17
        L5c:
            int r2 = p304oe.b.q(r0, r2)
            r8 = r2
            goto L17
        L62:
            p304oe.b.k(r0, r1)
            ne.k r7 = new ne.k
            r7.<init>(r8, r9, r10, r11, r13, r15, r16, r17, r18)
            return r7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ne.k[] r0 = new p283ne.C5536k[r1]
            return r0
    }
}
