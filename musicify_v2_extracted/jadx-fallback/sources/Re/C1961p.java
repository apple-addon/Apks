package Re;

/* JADX INFO: renamed from: Re.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1961p implements android.os.Parcelable.Creator<Re.C1946m> {
    @Override // android.os.Parcelable.Creator
    public final Re.C1946m createFromParcel(android.os.Parcel r5) {
            r4 = this;
            int r4 = p304oe.b.v(r5)
            r0 = 0
        L5:
            int r1 = r5.dataPosition()
            if (r1 >= r4) goto L1c
            int r1 = r5.readInt()
            char r2 = (char) r1
            r3 = 1
            if (r2 == r3) goto L17
            p304oe.b.u(r5, r1)
            goto L5
        L17:
            android.os.Bundle r0 = p304oe.b.a(r5, r1)
            goto L5
        L1c:
            p304oe.b.k(r5, r4)
            Re.m r4 = new Re.m
            r4.<init>(r0)
            return r4
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Re.C1946m[] newArray(int r1) {
            r0 = this;
            Re.m[] r0 = new Re.C1946m[r1]
            return r0
    }
}
