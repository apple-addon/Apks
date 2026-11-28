package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r7) {
            r6 = this;
            int r6 = p304oe.b.v(r7)
            r0 = 0
            r1 = r0
            r2 = r1
        L7:
            int r3 = r7.dataPosition()
            if (r3 >= r6) goto L30
            int r3 = r7.readInt()
            char r4 = (char) r3
            r5 = 2
            if (r4 == r5) goto L2b
            r5 = 3
            if (r4 == r5) goto L26
            r5 = 4
            if (r4 == r5) goto L1f
            p304oe.b.u(r7, r3)
            goto L7
        L1f:
            android.os.Parcelable$Creator<com.google.android.gms.fido.common.Transport> r2 = com.google.android.gms.fido.common.Transport.CREATOR
            java.util.ArrayList r2 = p304oe.b.j(r7, r3, r2)
            goto L7
        L26:
            byte[] r1 = p304oe.b.b(r7, r3)
            goto L7
        L2b:
            java.lang.String r0 = p304oe.b.g(r7, r3)
            goto L7
        L30:
            p304oe.b.k(r7, r6)
            ze.k r6 = new ze.k
            r6.<init>(r0, r1, r2)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ze.k[] r0 = new p519ze.C7095k[r1]
            return r0
    }
}
