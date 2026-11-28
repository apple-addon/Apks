package Pe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements android.os.Parcelable.Creator<Pe.A> {
    @Override // android.os.Parcelable.Creator
    public final Pe.A createFromParcel(android.os.Parcel r18) {
            r17 = this;
            r0 = r18
            int r1 = p304oe.b.v(r0)
            r2 = 1
            r3 = 50
            r5 = 0
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r8 = 2147483647(0x7fffffff, float:NaN)
            r10 = r2
            r11 = r3
            r13 = r5
            r14 = r6
            r16 = r8
        L18:
            int r3 = r0.dataPosition()
            if (r3 >= r1) goto L53
            int r3 = r0.readInt()
            char r4 = (char) r3
            if (r4 == r2) goto L4e
            r5 = 2
            if (r4 == r5) goto L48
            r5 = 3
            if (r4 == r5) goto L42
            r5 = 4
            if (r4 == r5) goto L3c
            r5 = 5
            if (r4 == r5) goto L35
            p304oe.b.u(r0, r3)
            goto L18
        L35:
            int r3 = p304oe.b.q(r0, r3)
            r16 = r3
            goto L18
        L3c:
            long r3 = p304oe.b.s(r0, r3)
            r14 = r3
            goto L18
        L42:
            float r3 = p304oe.b.o(r0, r3)
            r13 = r3
            goto L18
        L48:
            long r3 = p304oe.b.s(r0, r3)
            r11 = r3
            goto L18
        L4e:
            boolean r10 = p304oe.b.l(r0, r3)
            goto L18
        L53:
            p304oe.b.k(r0, r1)
            Pe.A r9 = new Pe.A
            r9.<init>(r10, r11, r13, r14, r16)
            return r9
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Pe.A[] newArray(int r1) {
            r0 = this;
            Pe.A[] r0 = new Pe.A[r1]
            return r0
    }
}
