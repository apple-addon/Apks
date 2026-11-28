package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z implements android.os.Parcelable.Creator {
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
            if (r5 == r6) goto L32
            r6 = 3
            if (r5 == r6) goto L2d
            r6 = 4
            if (r5 == r6) goto L24
            p304oe.b.u(r8, r4)
            goto L9
        L24:
            android.os.Parcelable$Creator<ne.e> r2 = p283ne.C5530e.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r8, r4, r2)
            ne.e r2 = (p283ne.C5530e) r2
            goto L9
        L2d:
            int r3 = p304oe.b.q(r8, r4)
            goto L9
        L32:
            android.os.Parcelable$Creator<je.d> r1 = p206je.C5157d.CREATOR
            java.lang.Object[] r1 = p304oe.b.i(r8, r4, r1)
            je.d[] r1 = (p206je.C5157d[]) r1
            goto L9
        L3b:
            android.os.Bundle r0 = p304oe.b.a(r8, r4)
            goto L9
        L40:
            p304oe.b.k(r8, r7)
            ne.Y r7 = new ne.Y
            r7.<init>()
            r7.f65931a = r0
            r7.f65932b = r1
            r7.f65933c = r3
            r7.f65934d = r2
            return r7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ne.Y[] r0 = new p283ne.Y[r1]
            return r0
    }
}
