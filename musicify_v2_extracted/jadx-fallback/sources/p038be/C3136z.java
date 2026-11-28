package p038be;

/* JADX INFO: renamed from: be.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3136z implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r6) {
            r5 = this;
            int r5 = p304oe.b.v(r6)
            r0 = 0
            r1 = r0
        L6:
            int r2 = r6.dataPosition()
            if (r2 >= r5) goto L2d
            int r2 = r6.readInt()
            char r3 = (char) r2
            r4 = 2
            if (r3 == r4) goto L24
            r4 = 3
            if (r3 == r4) goto L1b
            p304oe.b.u(r6, r2)
            goto L6
        L1b:
            android.os.Parcelable$Creator<be.w> r1 = p038be.C3133w.CREATOR
            android.os.Parcelable r1 = p304oe.b.f(r6, r2, r1)
            be.w r1 = (p038be.C3133w) r1
            goto L6
        L24:
            android.os.Parcelable$Creator<be.w> r0 = p038be.C3133w.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r6, r2, r0)
            be.w r0 = (p038be.C3133w) r0
            goto L6
        L2d:
            p304oe.b.k(r6, r5)
            be.y r5 = new be.y
            r5.<init>(r0, r1)
            return r5
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            be.y[] r0 = new p038be.C3135y[r1]
            return r0
    }
}
