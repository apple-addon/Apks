package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r36) {
            r35 = this;
            r0 = r36
            int r1 = p304oe.b.v(r0)
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r9 = r2
            r24 = r9
            r27 = r24
            r29 = r27
            r31 = r29
            r32 = r31
            r33 = r32
            r34 = r33
            r12 = r3
            r15 = r12
            r16 = r15
            r23 = r16
            r25 = r23
            r26 = r25
            r28 = r26
            r30 = r28
            r13 = r4
            r21 = r13
            r10 = r6
            r17 = r10
            r19 = r17
        L31:
            int r2 = r0.dataPosition()
            if (r2 >= r1) goto Lef
            int r2 = r0.readInt()
            char r3 = (char) r2
            switch(r3) {
                case 2: goto Le4;
                case 3: goto Ldd;
                case 4: goto Ld6;
                case 5: goto Lcf;
                case 6: goto Lc8;
                case 7: goto Lc0;
                case 8: goto Lb8;
                case 9: goto Lb0;
                case 10: goto La9;
                case 11: goto La2;
                case 12: goto L9b;
                case 13: goto L94;
                case 14: goto L8d;
                case 15: goto L86;
                case 16: goto L7f;
                case 17: goto L76;
                case 18: goto L6f;
                case 19: goto L64;
                case 20: goto L59;
                case 21: goto L4e;
                case 22: goto L43;
                default: goto L3f;
            }
        L3f:
            p304oe.b.u(r0, r2)
            goto L31
        L43:
            android.os.Parcelable$Creator<be.m> r3 = p038be.C3124m.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            be.m r2 = (p038be.C3124m) r2
            r34 = r2
            goto L31
        L4e:
            android.os.Parcelable$Creator<be.i> r3 = p038be.C3120i.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            be.i r2 = (p038be.C3120i) r2
            r33 = r2
            goto L31
        L59:
            android.os.Parcelable$Creator<be.t> r3 = p038be.C3130t.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            be.t r2 = (p038be.C3130t) r2
            r32 = r2
            goto L31
        L64:
            android.os.Parcelable$Creator<be.c> r3 = p038be.C3114c.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            be.c r2 = (p038be.C3114c) r2
            r31 = r2
            goto L31
        L6f:
            boolean r2 = p304oe.b.l(r0, r2)
            r30 = r2
            goto L31
        L76:
            android.os.Parcelable$Creator<be.n> r3 = p038be.C3125n.CREATOR
            java.util.ArrayList r2 = p304oe.b.j(r0, r2, r3)
            r29 = r2
            goto L31
        L7f:
            int r2 = p304oe.b.q(r0, r2)
            r28 = r2
            goto L31
        L86:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r27 = r2
            goto L31
        L8d:
            int r2 = p304oe.b.q(r0, r2)
            r26 = r2
            goto L31
        L94:
            int r2 = p304oe.b.q(r0, r2)
            r25 = r2
            goto L31
        L9b:
            long[] r2 = p304oe.b.e(r0, r2)
            r24 = r2
            goto L31
        La2:
            boolean r2 = p304oe.b.l(r0, r2)
            r23 = r2
            goto L31
        La9:
            double r2 = p304oe.b.n(r0, r2)
            r21 = r2
            goto L31
        Lb0:
            long r2 = p304oe.b.s(r0, r2)
            r19 = r2
            goto L31
        Lb8:
            long r2 = p304oe.b.s(r0, r2)
            r17 = r2
            goto L31
        Lc0:
            int r2 = p304oe.b.q(r0, r2)
            r16 = r2
            goto L31
        Lc8:
            int r2 = p304oe.b.q(r0, r2)
            r15 = r2
            goto L31
        Lcf:
            double r2 = p304oe.b.n(r0, r2)
            r13 = r2
            goto L31
        Ld6:
            int r2 = p304oe.b.q(r0, r2)
            r12 = r2
            goto L31
        Ldd:
            long r2 = p304oe.b.s(r0, r2)
            r10 = r2
            goto L31
        Le4:
            android.os.Parcelable$Creator<com.google.android.gms.cast.MediaInfo> r3 = com.google.android.gms.cast.MediaInfo.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            com.google.android.gms.cast.MediaInfo r2 = (com.google.android.gms.cast.MediaInfo) r2
            r9 = r2
            goto L31
        Lef:
            p304oe.b.k(r0, r1)
            be.p r8 = new be.p
            r8.<init>(r9, r10, r12, r13, r15, r16, r17, r19, r21, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return r8
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            be.p[] r0 = new p038be.C3127p[r1]
            return r0
    }
}
