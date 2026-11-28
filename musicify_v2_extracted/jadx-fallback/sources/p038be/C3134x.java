package p038be;

/* JADX INFO: renamed from: be.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3134x implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r7) {
            r6 = this;
            int r6 = p304oe.b.v(r7)
            r0 = 0
            r1 = r0
            r2 = r1
        L7:
            int r3 = r7.dataPosition()
            if (r3 >= r6) goto L2e
            int r3 = r7.readInt()
            char r4 = (char) r3
            r5 = 2
            if (r4 == r5) goto L29
            r5 = 3
            if (r4 == r5) goto L24
            r5 = 4
            if (r4 == r5) goto L1f
            p304oe.b.u(r7, r3)
            goto L7
        L1f:
            float r2 = p304oe.b.o(r7, r3)
            goto L7
        L24:
            float r1 = p304oe.b.o(r7, r3)
            goto L7
        L29:
            float r0 = p304oe.b.o(r7, r3)
            goto L7
        L2e:
            p304oe.b.k(r7, r6)
            be.w r6 = new be.w
            r6.<init>(r0, r1, r2)
            return r6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            be.w[] r0 = new p038be.C3133w[r1]
            return r0
    }
}
