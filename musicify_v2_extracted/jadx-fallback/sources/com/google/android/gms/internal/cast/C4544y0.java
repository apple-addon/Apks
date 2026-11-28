package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4544y0 implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r6) {
            r5 = this;
            int r5 = p304oe.b.v(r6)
            r0 = 0
            r1 = r0
        L6:
            int r2 = r6.dataPosition()
            if (r2 >= r5) goto L25
            int r2 = r6.readInt()
            char r3 = (char) r2
            r4 = 2
            if (r3 == r4) goto L20
            r4 = 3
            if (r3 == r4) goto L1b
            p304oe.b.u(r6, r2)
            goto L6
        L1b:
            int r1 = p304oe.b.q(r6, r2)
            goto L6
        L20:
            boolean r0 = p304oe.b.l(r6, r2)
            goto L6
        L25:
            p304oe.b.k(r6, r5)
            com.google.android.gms.internal.cast.x0 r5 = new com.google.android.gms.internal.cast.x0
            r5.<init>(r0, r1)
            return r5
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.internal.cast.x0[] r0 = new com.google.android.gms.internal.cast.C4536x0[r1]
            return r0
    }
}
