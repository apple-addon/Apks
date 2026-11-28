package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r9) {
            r8 = this;
            int r8 = p304oe.b.v(r9)
            r0 = 0
            r1 = 0
            r5 = r0
            r6 = r5
            r7 = r6
            r3 = r1
            r4 = r3
        Lb:
            int r0 = r9.dataPosition()
            if (r0 >= r8) goto L47
            int r0 = r9.readInt()
            char r1 = (char) r0
            r2 = 1
            if (r1 == r2) goto L42
            r2 = 2
            if (r1 == r2) goto L3d
            r2 = 3
            if (r1 == r2) goto L33
            r2 = 4
            if (r1 == r2) goto L2e
            r2 = 5
            if (r1 == r2) goto L29
            p304oe.b.u(r9, r0)
            goto Lb
        L29:
            java.lang.Integer r7 = p304oe.b.r(r9, r0)
            goto Lb
        L2e:
            java.lang.String r6 = p304oe.b.g(r9, r0)
            goto Lb
        L33:
            android.os.Parcelable$Creator r1 = android.app.PendingIntent.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r9, r0, r1)
            r5 = r0
            android.app.PendingIntent r5 = (android.app.PendingIntent) r5
            goto Lb
        L3d:
            int r4 = p304oe.b.q(r9, r0)
            goto Lb
        L42:
            int r3 = p304oe.b.q(r9, r0)
            goto Lb
        L47:
            p304oe.b.k(r9, r8)
            je.b r2 = new je.b
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            je.b[] r0 = new p206je.C5155b[r1]
            return r0
    }
}
