package p038be;

/* JADX INFO: renamed from: be.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3131u implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
            r20 = this;
            r0 = r21
            int r1 = p304oe.b.v(r0)
            r2 = 0
            r3 = 0
            r6 = r2
            r7 = r6
            r10 = r7
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r18 = r15
            r19 = r18
            r8 = r3
            r16 = r8
        L18:
            int r2 = r0.dataPosition()
            if (r2 >= r1) goto L79
            int r2 = r0.readInt()
            char r3 = (char) r2
            switch(r3) {
                case 2: goto L73;
                case 3: goto L6d;
                case 4: goto L67;
                case 5: goto L61;
                case 6: goto L5b;
                case 7: goto L55;
                case 8: goto L4f;
                case 9: goto L49;
                case 10: goto L43;
                case 11: goto L3c;
                case 12: goto L35;
                case 13: goto L2a;
                default: goto L26;
            }
        L26:
            p304oe.b.u(r0, r2)
            goto L18
        L2a:
            android.os.Parcelable$Creator<be.s> r3 = p038be.C3129s.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            be.s r2 = (p038be.C3129s) r2
            r19 = r2
            goto L18
        L35:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r18 = r2
            goto L18
        L3c:
            long r2 = p304oe.b.s(r0, r2)
            r16 = r2
            goto L18
        L43:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r15 = r2
            goto L18
        L49:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r14 = r2
            goto L18
        L4f:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r13 = r2
            goto L18
        L55:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r12 = r2
            goto L18
        L5b:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r11 = r2
            goto L18
        L61:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r10 = r2
            goto L18
        L67:
            long r2 = p304oe.b.s(r0, r2)
            r8 = r2
            goto L18
        L6d:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r7 = r2
            goto L18
        L73:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r6 = r2
            goto L18
        L79:
            p304oe.b.k(r0, r1)
            be.a r5 = new be.a
            r5.<init>(r6, r7, r8, r10, r11, r12, r13, r14, r15, r16, r18, r19)
            return r5
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            be.a[] r0 = new p038be.C3112a[r1]
            return r0
    }
}
