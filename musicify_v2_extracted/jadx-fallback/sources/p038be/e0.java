package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r14) {
            r13 = this;
            int r13 = p304oe.b.v(r14)
            r0 = 0
            r1 = 0
            r12 = r0
            r3 = r1
            r4 = r3
            r5 = r4
            r6 = r5
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
        L10:
            int r0 = r14.dataPosition()
            if (r0 >= r13) goto L5f
            int r0 = r14.readInt()
            char r1 = (char) r0
            switch(r1) {
                case 2: goto L5a;
                case 3: goto L55;
                case 4: goto L4f;
                case 5: goto L4a;
                case 6: goto L45;
                case 7: goto L3b;
                case 8: goto L36;
                case 9: goto L31;
                case 10: goto L2c;
                case 11: goto L27;
                case 12: goto L22;
                default: goto L1e;
            }
        L1e:
            p304oe.b.u(r14, r0)
            goto L10
        L22:
            int r12 = p304oe.b.q(r14, r0)
            goto L10
        L27:
            java.lang.Boolean r11 = p304oe.b.m(r14, r0)
            goto L10
        L2c:
            java.lang.Boolean r10 = p304oe.b.m(r14, r0)
            goto L10
        L31:
            java.lang.String r9 = p304oe.b.g(r14, r0)
            goto L10
        L36:
            java.lang.String r8 = p304oe.b.g(r14, r0)
            goto L10
        L3b:
            android.os.Parcelable$Creator r1 = android.net.Uri.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r14, r0, r1)
            r7 = r0
            android.net.Uri r7 = (android.net.Uri) r7
            goto L10
        L45:
            java.lang.String r6 = p304oe.b.g(r14, r0)
            goto L10
        L4a:
            java.util.ArrayList r5 = p304oe.b.h(r14, r0)
            goto L10
        L4f:
            android.os.Parcelable$Creator<me.a> r1 = p265me.a.CREATOR
            p304oe.b.j(r14, r0, r1)
            goto L10
        L55:
            java.lang.String r4 = p304oe.b.g(r14, r0)
            goto L10
        L5a:
            java.lang.String r3 = p304oe.b.g(r14, r0)
            goto L10
        L5f:
            p304oe.b.k(r14, r13)
            be.d r2 = new be.d
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r2
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            be.d[] r0 = new p038be.C3115d[r1]
            return r0
    }
}
