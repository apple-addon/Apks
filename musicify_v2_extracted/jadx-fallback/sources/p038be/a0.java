package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r19) {
            r18 = this;
            r0 = r19
            int r1 = p304oe.b.v(r0)
            r2 = 0
            r3 = 0
            r5 = 0
            r7 = r2
            r16 = r7
            r17 = r16
            r10 = r3
            r12 = r10
            r14 = r12
            r8 = r5
            r9 = r8
        L14:
            int r2 = r0.dataPosition()
            if (r2 >= r1) goto L5c
            int r2 = r0.readInt()
            char r3 = (char) r2
            switch(r3) {
                case 2: goto L52;
                case 3: goto L4c;
                case 4: goto L46;
                case 5: goto L40;
                case 6: goto L3a;
                case 7: goto L34;
                case 8: goto L2d;
                case 9: goto L26;
                default: goto L22;
            }
        L22:
            p304oe.b.u(r0, r2)
            goto L14
        L26:
            java.lang.String r2 = p304oe.b.g(r0, r2)
            r17 = r2
            goto L14
        L2d:
            long[] r2 = p304oe.b.e(r0, r2)
            r16 = r2
            goto L14
        L34:
            double r2 = p304oe.b.n(r0, r2)
            r14 = r2
            goto L14
        L3a:
            double r2 = p304oe.b.n(r0, r2)
            r12 = r2
            goto L14
        L40:
            double r2 = p304oe.b.n(r0, r2)
            r10 = r2
            goto L14
        L46:
            boolean r2 = p304oe.b.l(r0, r2)
            r9 = r2
            goto L14
        L4c:
            int r2 = p304oe.b.q(r0, r2)
            r8 = r2
            goto L14
        L52:
            android.os.Parcelable$Creator<com.google.android.gms.cast.MediaInfo> r3 = com.google.android.gms.cast.MediaInfo.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            com.google.android.gms.cast.MediaInfo r2 = (com.google.android.gms.cast.MediaInfo) r2
            r7 = r2
            goto L14
        L5c:
            p304oe.b.k(r0, r1)
            be.n r6 = new be.n
            r6.<init>(r7, r8, r9, r10, r12, r14, r16, r17)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            be.n[] r0 = new p038be.C3125n[r1]
            return r0
    }
}
