package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r10) {
            r9 = this;
            int r9 = p304oe.b.v(r10)
            r0 = 0
            r2 = 0
            r3 = 0
            r4 = r2
            r5 = r3
            r3 = r4
        Lb:
            int r6 = r10.dataPosition()
            if (r6 >= r9) goto L46
            int r6 = r10.readInt()
            char r7 = (char) r6
            r8 = 2
            if (r7 == r8) goto L41
            r8 = 3
            if (r7 == r8) goto L3c
            r8 = 4
            if (r7 == r8) goto L35
            r8 = 5
            if (r7 == r8) goto L2e
            r8 = 6
            if (r7 == r8) goto L29
            p304oe.b.u(r10, r6)
            goto Lb
        L29:
            double r0 = p304oe.b.n(r10, r6)
            goto Lb
        L2e:
            android.os.Parcelable$Creator<me.a> r4 = p265me.a.CREATOR
            java.util.ArrayList r4 = p304oe.b.j(r10, r6, r4)
            goto Lb
        L35:
            android.os.Parcelable$Creator<be.k> r3 = p038be.C3122k.CREATOR
            java.util.ArrayList r3 = p304oe.b.j(r10, r6, r3)
            goto Lb
        L3c:
            java.lang.String r2 = p304oe.b.g(r10, r6)
            goto Lb
        L41:
            int r5 = p304oe.b.q(r10, r6)
            goto Lb
        L46:
            p304oe.b.k(r10, r9)
            be.l r9 = new be.l
            r9.<init>()
            r9.f36024a = r5
            r9.f36025b = r2
            r9.f36026c = r3
            r9.f36027d = r4
            r9.f36028e = r0
            return r9
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            be.l[] r0 = new p038be.C3123l[r1]
            return r0
    }
}
