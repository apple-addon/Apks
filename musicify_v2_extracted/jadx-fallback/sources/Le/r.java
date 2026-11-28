package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements android.os.Parcelable.Creator<Le.q> {
    @Override // android.os.Parcelable.Creator
    public final Le.q createFromParcel(android.os.Parcel r21) {
            r20 = this;
            r0 = r21
            int r1 = p304oe.b.v(r0)
            java.util.List<ne.c> r2 = Le.q.f11703x
            r3 = 0
            r4 = 0
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r9 = r2
            r8 = r3
            r10 = r8
            r14 = r10
            r17 = r14
            r11 = r4
            r12 = r11
            r13 = r12
            r15 = r13
            r16 = r15
            r18 = r5
        L1d:
            int r2 = r0.dataPosition()
            if (r2 >= r1) goto L7d
            int r2 = r0.readInt()
            char r3 = (char) r2
            r4 = 1
            if (r3 == r4) goto L73
            switch(r3) {
                case 5: goto L6b;
                case 6: goto L65;
                case 7: goto L5f;
                case 8: goto L59;
                case 9: goto L53;
                case 10: goto L4d;
                case 11: goto L47;
                case 12: goto L40;
                case 13: goto L39;
                case 14: goto L32;
                default: goto L2e;
            }
        L2e:
            p304oe.b.u(r0, r2)
            goto L1d
        L32:
            long r2 = p304oe.b.s(r0, r2)
            r18 = r2
            goto L1d
        L39:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r17 = r2
            goto L1d
        L40:
            boolean r2 = p304oe.b.l(r0, r2)
            r16 = r2
            goto L1d
        L47:
            boolean r2 = p304oe.b.l(r0, r2)
            r15 = r2
            goto L1d
        L4d:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r14 = r2
            goto L1d
        L53:
            boolean r2 = p304oe.b.l(r0, r2)
            r13 = r2
            goto L1d
        L59:
            boolean r2 = p304oe.b.l(r0, r2)
            r12 = r2
            goto L1d
        L5f:
            boolean r2 = p304oe.b.l(r0, r2)
            r11 = r2
            goto L1d
        L65:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r10 = r2
            goto L1d
        L6b:
            android.os.Parcelable$Creator<ne.c> r3 = p283ne.C5528c.CREATOR
            java.util.ArrayList r2 = p304oe.b.j(r0, r2, r3)
            r9 = r2
            goto L1d
        L73:
            android.os.Parcelable$Creator<com.google.android.gms.location.LocationRequest> r3 = com.google.android.gms.location.LocationRequest.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            com.google.android.gms.location.LocationRequest r2 = (com.google.android.gms.location.LocationRequest) r2
            r8 = r2
            goto L1d
        L7d:
            p304oe.b.k(r0, r1)
            Le.q r7 = new Le.q
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r7
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Le.q[] newArray(int r1) {
            r0 = this;
            Le.q[] r0 = new Le.q[r1]
            return r0
    }
}
