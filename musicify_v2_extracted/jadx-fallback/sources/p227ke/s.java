package p227ke;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r8) {
            r7 = this;
            int r7 = p304oe.b.v(r8)
            r0 = 0
            r1 = 0
            r2 = r0
            r3 = r1
            r1 = r2
        L9:
            int r4 = r8.dataPosition()
            if (r4 >= r7) goto L40
            int r4 = r8.readInt()
            char r5 = (char) r4
            r6 = 1
            if (r5 == r6) goto L3b
            r6 = 2
            if (r5 == r6) goto L36
            r6 = 3
            if (r5 == r6) goto L2d
            r6 = 4
            if (r5 == r6) goto L24
            p304oe.b.u(r8, r4)
            goto L9
        L24:
            android.os.Parcelable$Creator<je.b> r2 = p206je.C5155b.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r8, r4, r2)
            je.b r2 = (p206je.C5155b) r2
            goto L9
        L2d:
            android.os.Parcelable$Creator r1 = android.app.PendingIntent.CREATOR
            android.os.Parcelable r1 = p304oe.b.f(r8, r4, r1)
            android.app.PendingIntent r1 = (android.app.PendingIntent) r1
            goto L9
        L36:
            java.lang.String r0 = p304oe.b.g(r8, r4)
            goto L9
        L3b:
            int r3 = p304oe.b.q(r8, r4)
            goto L9
        L40:
            p304oe.b.k(r8, r7)
            com.google.android.gms.common.api.Status r7 = new com.google.android.gms.common.api.Status
            r7.<init>(r3, r0, r1, r2)
            return r7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.common.api.Status[] r0 = new com.google.android.gms.common.api.Status[r1]
            return r0
    }
}
