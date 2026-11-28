package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r9) {
            r8 = this;
            int r8 = p304oe.b.v(r9)
            r0 = 0
            r1 = 0
            r2 = r1
            r3 = r2
            r4 = r3
        L9:
            int r5 = r9.dataPosition()
            if (r5 >= r8) goto L38
            int r5 = r9.readInt()
            char r6 = (char) r5
            r7 = 1
            if (r6 == r7) goto L33
            r7 = 2
            if (r6 == r7) goto L2e
            r7 = 3
            if (r6 == r7) goto L29
            r7 = 4
            if (r6 == r7) goto L24
            p304oe.b.u(r9, r5)
            goto L9
        L24:
            int r0 = p304oe.b.q(r9, r5)
            goto L9
        L29:
            byte[] r4 = p304oe.b.b(r9, r5)
            goto L9
        L2e:
            byte[] r3 = p304oe.b.b(r9, r5)
            goto L9
        L33:
            byte[] r2 = p304oe.b.b(r9, r5)
            goto L9
        L38:
            p304oe.b.k(r9, r8)
            ze.E r8 = new ze.E
            if (r2 != 0) goto L41
            r9 = r1
            goto L46
        L41:
            int r9 = r2.length
            Je.J r9 = Je.K.s(r9, r2)
        L46:
            if (r3 != 0) goto L4a
            r2 = r1
            goto L4f
        L4a:
            int r2 = r3.length
            Je.J r2 = Je.K.s(r2, r3)
        L4f:
            if (r4 != 0) goto L52
            goto L57
        L52:
            int r1 = r4.length
            Je.J r1 = Je.K.s(r1, r4)
        L57:
            r8.<init>(r9, r2, r1, r0)
            return r8
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ze.E[] r0 = new p519ze.E[r1]
            return r0
    }
}
