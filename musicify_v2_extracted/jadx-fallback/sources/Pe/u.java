package Pe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements android.os.Parcelable.Creator<com.google.android.gms.location.LocationAvailability> {
    @Override // android.os.Parcelable.Creator
    public final com.google.android.gms.location.LocationAvailability createFromParcel(android.os.Parcel r11) {
            r10 = this;
            int r10 = p304oe.b.v(r11)
            r0 = 1000(0x3e8, float:1.401E-42)
            r1 = 1
            r2 = 0
            r4 = 0
            r5 = r1
            r6 = r5
        Lc:
            int r7 = r11.dataPosition()
            if (r7 >= r10) goto L46
            int r7 = r11.readInt()
            char r8 = (char) r7
            if (r8 == r1) goto L41
            r9 = 2
            if (r8 == r9) goto L3c
            r9 = 3
            if (r8 == r9) goto L37
            r9 = 4
            if (r8 == r9) goto L32
            r9 = 5
            if (r8 == r9) goto L29
            p304oe.b.u(r11, r7)
            goto Lc
        L29:
            android.os.Parcelable$Creator<Pe.y> r4 = Pe.y.CREATOR
            java.lang.Object[] r4 = p304oe.b.i(r11, r7, r4)
            Pe.y[] r4 = (Pe.y[]) r4
            goto Lc
        L32:
            int r0 = p304oe.b.q(r11, r7)
            goto Lc
        L37:
            long r2 = p304oe.b.s(r11, r7)
            goto Lc
        L3c:
            int r6 = p304oe.b.q(r11, r7)
            goto Lc
        L41:
            int r5 = p304oe.b.q(r11, r7)
            goto Lc
        L46:
            p304oe.b.k(r11, r10)
            com.google.android.gms.location.LocationAvailability r10 = new com.google.android.gms.location.LocationAvailability
            r10.<init>()
            r10.f54191d = r0
            r10.f54188a = r5
            r10.f54189b = r6
            r10.f54190c = r2
            r10.f54192e = r4
            return r10
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ com.google.android.gms.location.LocationAvailability[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.location.LocationAvailability[] r0 = new com.google.android.gms.location.LocationAvailability[r1]
            return r0
    }
}
