package Re;

/* JADX INFO: renamed from: Re.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1921h implements android.os.Parcelable.Creator<Re.C1926i> {
    @Override // android.os.Parcelable.Creator
    public final Re.C1926i createFromParcel(android.os.Parcel r22) {
            r21 = this;
            r0 = r22
            int r1 = p304oe.b.v(r0)
            r2 = 0
            r3 = 0
            r5 = 0
            r7 = r2
            r8 = r7
            r9 = r8
            r13 = r9
            r14 = r13
            r17 = r14
            r20 = r17
            r10 = r3
            r15 = r10
            r18 = r15
            r12 = r5
        L18:
            int r2 = r0.dataPosition()
            if (r2 >= r1) goto L77
            int r2 = r0.readInt()
            char r3 = (char) r2
            switch(r3) {
                case 2: goto L72;
                case 3: goto L6d;
                case 4: goto L63;
                case 5: goto L5e;
                case 6: goto L59;
                case 7: goto L54;
                case 8: goto L4a;
                case 9: goto L45;
                case 10: goto L3a;
                case 11: goto L35;
                case 12: goto L2a;
                default: goto L26;
            }
        L26:
            p304oe.b.u(r0, r2)
            goto L18
        L2a:
            android.os.Parcelable$Creator<Re.G> r3 = Re.G.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            r20 = r2
            Re.G r20 = (Re.G) r20
            goto L18
        L35:
            long r18 = p304oe.b.s(r0, r2)
            goto L18
        L3a:
            android.os.Parcelable$Creator<Re.G> r3 = Re.G.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            r17 = r2
            Re.G r17 = (Re.G) r17
            goto L18
        L45:
            long r15 = p304oe.b.s(r0, r2)
            goto L18
        L4a:
            android.os.Parcelable$Creator<Re.G> r3 = Re.G.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            r14 = r2
            Re.G r14 = (Re.G) r14
            goto L18
        L54:
            java.lang.String r13 = p304oe.b.g(r0, r2)
            goto L18
        L59:
            boolean r12 = p304oe.b.l(r0, r2)
            goto L18
        L5e:
            long r10 = p304oe.b.s(r0, r2)
            goto L18
        L63:
            android.os.Parcelable$Creator<Re.i4> r3 = Re.i4.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            r9 = r2
            Re.i4 r9 = (Re.i4) r9
            goto L18
        L6d:
            java.lang.String r8 = p304oe.b.g(r0, r2)
            goto L18
        L72:
            java.lang.String r7 = p304oe.b.g(r0, r2)
            goto L18
        L77:
            p304oe.b.k(r0, r1)
            Re.i r6 = new Re.i
            r6.<init>(r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r20)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Re.C1926i[] newArray(int r1) {
            r0 = this;
            Re.i[] r0 = new Re.C1926i[r1]
            return r0
    }
}
