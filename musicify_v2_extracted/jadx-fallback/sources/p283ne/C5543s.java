package p283ne;

/* JADX INFO: renamed from: ne.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5543s implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r6) {
            r5 = this;
            int r5 = p304oe.b.v(r6)
            r0 = 0
            r1 = 0
        L6:
            int r2 = r6.dataPosition()
            if (r2 >= r5) goto L27
            int r2 = r6.readInt()
            char r3 = (char) r2
            r4 = 1
            if (r3 == r4) goto L22
            r4 = 2
            if (r3 == r4) goto L1b
            p304oe.b.u(r6, r2)
            goto L6
        L1b:
            android.os.Parcelable$Creator<ne.k> r0 = p283ne.C5536k.CREATOR
            java.util.ArrayList r0 = p304oe.b.j(r6, r2, r0)
            goto L6
        L22:
            int r1 = p304oe.b.q(r6, r2)
            goto L6
        L27:
            p304oe.b.k(r6, r5)
            ne.p r5 = new ne.p
            r5.<init>(r1, r0)
            return r5
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ne.p[] r0 = new p283ne.C5541p[r1]
            return r0
    }
}
