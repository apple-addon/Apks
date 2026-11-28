package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D0 implements android.os.Parcelable.Creator<com.google.android.gms.internal.measurement.A0> {
    @Override // android.os.Parcelable.Creator
    public final com.google.android.gms.internal.measurement.A0 createFromParcel(android.os.Parcel r7) {
            r6 = this;
            int r6 = p304oe.b.v(r7)
            r0 = 0
            r1 = 0
            r2 = r1
        L7:
            int r3 = r7.dataPosition()
            if (r3 >= r6) goto L32
            int r3 = r7.readInt()
            char r4 = (char) r3
            r5 = 1
            if (r4 == r5) goto L2d
            r5 = 2
            if (r4 == r5) goto L28
            r5 = 3
            if (r4 == r5) goto L1f
            p304oe.b.u(r7, r3)
            goto L7
        L1f:
            android.os.Parcelable$Creator r2 = android.content.Intent.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r7, r3, r2)
            android.content.Intent r2 = (android.content.Intent) r2
            goto L7
        L28:
            java.lang.String r1 = p304oe.b.g(r7, r3)
            goto L7
        L2d:
            int r0 = p304oe.b.q(r7, r3)
            goto L7
        L32:
            p304oe.b.k(r7, r6)
            com.google.android.gms.internal.measurement.A0 r6 = new com.google.android.gms.internal.measurement.A0
            r6.<init>(r0, r1, r2)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ com.google.android.gms.internal.measurement.A0[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.internal.measurement.A0[] r0 = new com.google.android.gms.internal.measurement.A0[r1]
            return r0
    }
}
