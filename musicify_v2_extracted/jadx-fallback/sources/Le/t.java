package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements android.os.Parcelable.Creator<Le.s> {
    @Override // android.os.Parcelable.Creator
    public final Le.s createFromParcel(android.os.Parcel r10) {
            r9 = this;
            int r9 = p304oe.b.v(r10)
            r0 = 1
            r1 = 0
            r3 = r0
            r4 = r1
            r5 = r4
            r6 = r5
            r7 = r6
            r8 = r7
        Lc:
            int r0 = r10.dataPosition()
            if (r0 >= r9) goto L4a
            int r0 = r10.readInt()
            char r1 = (char) r0
            switch(r1) {
                case 1: goto L44;
                case 2: goto L3a;
                case 3: goto L34;
                case 4: goto L2a;
                case 5: goto L24;
                case 6: goto L1e;
                default: goto L1a;
            }
        L1a:
            p304oe.b.u(r10, r0)
            goto Lc
        L1e:
            android.os.IBinder r0 = p304oe.b.p(r10, r0)
            r8 = r0
            goto Lc
        L24:
            android.os.IBinder r0 = p304oe.b.p(r10, r0)
            r7 = r0
            goto Lc
        L2a:
            android.os.Parcelable$Creator r1 = android.app.PendingIntent.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r10, r0, r1)
            android.app.PendingIntent r0 = (android.app.PendingIntent) r0
            r6 = r0
            goto Lc
        L34:
            android.os.IBinder r0 = p304oe.b.p(r10, r0)
            r5 = r0
            goto Lc
        L3a:
            android.os.Parcelable$Creator<Le.q> r1 = Le.q.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r10, r0, r1)
            Le.q r0 = (Le.q) r0
            r4 = r0
            goto Lc
        L44:
            int r0 = p304oe.b.q(r10, r0)
            r3 = r0
            goto Lc
        L4a:
            p304oe.b.k(r10, r9)
            Le.s r2 = new Le.s
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Le.s[] newArray(int r1) {
            r0 = this;
            Le.s[] r0 = new Le.s[r1]
            return r0
    }
}
