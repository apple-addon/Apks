package Xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements android.os.Parcelable.Creator {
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
            if (r3 >= r6) goto L2f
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
            java.lang.String r1 = p304oe.b.g(r7, r3)
            goto L8
        L25:
            byte[] r0 = p304oe.b.b(r7, r3)
            goto L8
        L2a:
            boolean r2 = p304oe.b.l(r7, r3)
            goto L8
        L2f:
            p304oe.b.k(r7, r6)
            Xd.a$c r6 = new Xd.a$c
            r6.<init>(r2, r0, r1)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            Xd.a$c[] r0 = new Xd.a.c[r1]
            return r0
    }
}
