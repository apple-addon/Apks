package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r8) {
            r7 = this;
            int r7 = p304oe.b.v(r8)
            r0 = 0
            r1 = 0
            r2 = r1
            r3 = r2
            r1 = r0
        L9:
            int r4 = r8.dataPosition()
            if (r4 >= r7) goto L38
            int r4 = r8.readInt()
            char r5 = (char) r4
            r6 = 1
            if (r5 == r6) goto L33
            r6 = 2
            if (r5 == r6) goto L2e
            r6 = 3
            if (r5 == r6) goto L29
            r6 = 4
            if (r5 == r6) goto L24
            p304oe.b.u(r8, r4)
            goto L9
        L24:
            boolean r1 = p304oe.b.l(r8, r4)
            goto L9
        L29:
            boolean r0 = p304oe.b.l(r8, r4)
            goto L9
        L2e:
            android.os.IBinder r3 = p304oe.b.p(r8, r4)
            goto L9
        L33:
            java.lang.String r2 = p304oe.b.g(r8, r4)
            goto L9
        L38:
            p304oe.b.k(r8, r7)
            je.E r7 = new je.E
            r7.<init>(r2, r3, r0, r1)
            return r7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            je.E[] r0 = new p206je.E[r1]
            return r0
    }
}
