package p146ge;

/* JADX INFO: renamed from: ge.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4996e implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r14) {
            r13 = this;
            int r13 = p304oe.b.v(r14)
            r0 = 0
            r1 = 0
            r3 = r0
            r4 = r3
            r5 = r4
            r11 = r5
            r12 = r11
            r6 = r1
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
        L10:
            int r0 = r14.dataPosition()
            if (r0 >= r13) goto L54
            int r0 = r14.readInt()
            char r1 = (char) r0
            switch(r1) {
                case 2: goto L4f;
                case 3: goto L4a;
                case 4: goto L45;
                case 5: goto L40;
                case 6: goto L3b;
                case 7: goto L36;
                case 8: goto L31;
                case 9: goto L2c;
                case 10: goto L27;
                case 11: goto L22;
                default: goto L1e;
            }
        L1e:
            p304oe.b.u(r14, r0)
            goto L10
        L22:
            boolean r12 = p304oe.b.l(r14, r0)
            goto L10
        L27:
            boolean r11 = p304oe.b.l(r14, r0)
            goto L10
        L2c:
            java.lang.String r10 = p304oe.b.g(r14, r0)
            goto L10
        L31:
            java.lang.String r9 = p304oe.b.g(r14, r0)
            goto L10
        L36:
            java.lang.String r8 = p304oe.b.g(r14, r0)
            goto L10
        L3b:
            java.lang.String r7 = p304oe.b.g(r14, r0)
            goto L10
        L40:
            java.lang.String r6 = p304oe.b.g(r14, r0)
            goto L10
        L45:
            boolean r5 = p304oe.b.l(r14, r0)
            goto L10
        L4a:
            boolean r4 = p304oe.b.l(r14, r0)
            goto L10
        L4f:
            int r3 = p304oe.b.q(r14, r0)
            goto L10
        L54:
            p304oe.b.k(r14, r13)
            ge.d r2 = new ge.d
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r2
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ge.d[] r0 = new p146ge.C4995d[r1]
            return r0
    }
}
