package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r9) {
            r8 = this;
            int r8 = p304oe.b.v(r9)
            r0 = 0
            r1 = 0
            r3 = r0
            r6 = r3
            r7 = r6
            r4 = r1
            r5 = r4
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
            boolean r7 = p304oe.b.l(r9, r0)
            goto Lb
        L2e:
            boolean r6 = p304oe.b.l(r9, r0)
            goto Lb
        L33:
            android.os.Parcelable$Creator<je.b> r1 = p206je.C5155b.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r9, r0, r1)
            r5 = r0
            je.b r5 = (p206je.C5155b) r5
            goto Lb
        L3d:
            android.os.IBinder r4 = p304oe.b.p(r9, r0)
            goto Lb
        L42:
            int r3 = p304oe.b.q(r9, r0)
            goto Lb
        L47:
            p304oe.b.k(r9, r8)
            ne.F r2 = new ne.F
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ne.F[] r0 = new p283ne.F[r1]
            return r0
    }
}
