package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements android.os.Parcelable.Creator<Le.z> {
    @Override // android.os.Parcelable.Creator
    public final Le.z createFromParcel(android.os.Parcel r9) {
            r8 = this;
            int r8 = p304oe.b.v(r9)
            r0 = 1
            r1 = 0
            r4 = r0
            r2 = r1
            r3 = r2
        L9:
            int r5 = r9.dataPosition()
            if (r5 >= r8) goto L3b
            int r5 = r9.readInt()
            char r6 = (char) r5
            if (r6 == r0) goto L36
            r7 = 2
            if (r6 == r7) goto L2d
            r7 = 3
            if (r6 == r7) goto L28
            r7 = 4
            if (r6 == r7) goto L23
            p304oe.b.u(r9, r5)
            goto L9
        L23:
            android.os.IBinder r3 = p304oe.b.p(r9, r5)
            goto L9
        L28:
            android.os.IBinder r2 = p304oe.b.p(r9, r5)
            goto L9
        L2d:
            android.os.Parcelable$Creator<Le.x> r1 = Le.x.CREATOR
            android.os.Parcelable r1 = p304oe.b.f(r9, r5, r1)
            Le.x r1 = (Le.x) r1
            goto L9
        L36:
            int r4 = p304oe.b.q(r9, r5)
            goto L9
        L3b:
            p304oe.b.k(r9, r8)
            Le.z r8 = new Le.z
            r8.<init>(r4, r1, r2, r3)
            return r8
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Le.z[] newArray(int r1) {
            r0 = this;
            Le.z[] r0 = new Le.z[r1]
            return r0
    }
}
