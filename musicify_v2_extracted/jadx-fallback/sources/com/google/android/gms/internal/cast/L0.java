package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r10) {
            r9 = this;
            int r9 = p304oe.b.v(r10)
            r0 = 0
            r1 = 0
            r3 = r0
            r4 = r3
            r6 = r4
            r8 = r6
            r5 = r1
            r7 = r5
        Lc:
            int r0 = r10.dataPosition()
            if (r0 >= r9) goto L3c
            int r0 = r10.readInt()
            char r1 = (char) r0
            switch(r1) {
                case 2: goto L37;
                case 3: goto L32;
                case 4: goto L2d;
                case 5: goto L28;
                case 6: goto L23;
                case 7: goto L1e;
                default: goto L1a;
            }
        L1a:
            p304oe.b.u(r10, r0)
            goto Lc
        L1e:
            boolean r8 = p304oe.b.l(r10, r0)
            goto Lc
        L23:
            java.lang.String r7 = p304oe.b.g(r10, r0)
            goto Lc
        L28:
            int r6 = p304oe.b.q(r10, r0)
            goto Lc
        L2d:
            java.util.ArrayList r5 = p304oe.b.h(r10, r0)
            goto Lc
        L32:
            boolean r4 = p304oe.b.l(r10, r0)
            goto Lc
        L37:
            int r3 = p304oe.b.q(r10, r0)
            goto Lc
        L3c:
            p304oe.b.k(r10, r9)
            com.google.android.gms.internal.cast.K0 r2 = new com.google.android.gms.internal.cast.K0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.internal.cast.K0[] r0 = new com.google.android.gms.internal.cast.K0[r1]
            return r0
    }
}
