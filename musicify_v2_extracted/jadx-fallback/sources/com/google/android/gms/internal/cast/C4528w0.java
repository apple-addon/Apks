package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4528w0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r7) {
            r6 = this;
            int r6 = p304oe.b.v(r7)
            r0 = 0
            r1 = 0
            r2 = r1
            r1 = r0
        L8:
            int r3 = r7.dataPosition()
            if (r3 >= r6) goto L31
            int r3 = r7.readInt()
            char r4 = (char) r3
            r5 = 1
            if (r4 == r5) goto L2a
            r5 = 2
            if (r4 == r5) goto L25
            r5 = 3
            if (r4 == r5) goto L20
            p304oe.b.u(r7, r3)
            goto L8
        L20:
            boolean r1 = p304oe.b.l(r7, r3)
            goto L8
        L25:
            boolean r0 = p304oe.b.l(r7, r3)
            goto L8
        L2a:
            android.os.Parcelable$Creator<com.google.android.gms.internal.cast.u0> r2 = com.google.android.gms.internal.cast.C4512u0.CREATOR
            java.util.ArrayList r2 = p304oe.b.j(r7, r3, r2)
            goto L8
        L31:
            p304oe.b.k(r7, r6)
            com.google.android.gms.internal.cast.v0 r6 = new com.google.android.gms.internal.cast.v0
            r6.<init>(r2, r0, r1)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.internal.cast.v0[] r0 = new com.google.android.gms.internal.cast.C4520v0[r1]
            return r0
    }
}
