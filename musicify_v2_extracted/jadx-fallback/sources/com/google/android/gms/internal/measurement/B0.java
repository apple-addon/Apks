package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B0 implements android.os.Parcelable.Creator<com.google.android.gms.internal.measurement.C4720x0> {
    @Override // android.os.Parcelable.Creator
    public final com.google.android.gms.internal.measurement.C4720x0 createFromParcel(android.os.Parcel r18) {
            r17 = this;
            r0 = r18
            int r1 = p304oe.b.v(r0)
            r2 = 0
            r4 = 0
            r5 = 0
            r7 = r2
            r9 = r7
            r11 = r4
            r12 = r5
            r13 = r12
            r14 = r13
            r15 = r14
            r16 = r15
        L13:
            int r2 = r0.dataPosition()
            if (r2 >= r1) goto L4d
            int r2 = r0.readInt()
            char r3 = (char) r2
            switch(r3) {
                case 1: goto L48;
                case 2: goto L43;
                case 3: goto L3e;
                case 4: goto L39;
                case 5: goto L34;
                case 6: goto L2f;
                case 7: goto L2a;
                case 8: goto L25;
                default: goto L21;
            }
        L21:
            p304oe.b.u(r0, r2)
            goto L13
        L25:
            java.lang.String r16 = p304oe.b.g(r0, r2)
            goto L13
        L2a:
            android.os.Bundle r15 = p304oe.b.a(r0, r2)
            goto L13
        L2f:
            java.lang.String r14 = p304oe.b.g(r0, r2)
            goto L13
        L34:
            java.lang.String r13 = p304oe.b.g(r0, r2)
            goto L13
        L39:
            java.lang.String r12 = p304oe.b.g(r0, r2)
            goto L13
        L3e:
            boolean r11 = p304oe.b.l(r0, r2)
            goto L13
        L43:
            long r9 = p304oe.b.s(r0, r2)
            goto L13
        L48:
            long r7 = p304oe.b.s(r0, r2)
            goto L13
        L4d:
            p304oe.b.k(r0, r1)
            com.google.android.gms.internal.measurement.x0 r6 = new com.google.android.gms.internal.measurement.x0
            r6.<init>(r7, r9, r11, r12, r13, r14, r15, r16)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ com.google.android.gms.internal.measurement.C4720x0[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.internal.measurement.x0[] r0 = new com.google.android.gms.internal.measurement.C4720x0[r1]
            return r0
    }
}
