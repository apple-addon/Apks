package p146ge;

/* JADX INFO: renamed from: ge.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4998g implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r15) {
            r14 = this;
            int r14 = p304oe.b.v(r15)
            r0 = 0
            r2 = 0
            r3 = 0
            r5 = r0
            r12 = r5
            r9 = r2
            r11 = r9
            r7 = r3
            r8 = r7
            r10 = r8
        Lf:
            int r0 = r15.dataPosition()
            if (r0 >= r14) goto L53
            int r0 = r15.readInt()
            char r1 = (char) r0
            switch(r1) {
                case 2: goto L4d;
                case 3: goto L47;
                case 4: goto L41;
                case 5: goto L37;
                case 6: goto L31;
                case 7: goto L27;
                case 8: goto L21;
                default: goto L1d;
            }
        L1d:
            p304oe.b.u(r15, r0)
            goto Lf
        L21:
            double r0 = p304oe.b.n(r15, r0)
            r12 = r0
            goto Lf
        L27:
            android.os.Parcelable$Creator<be.y> r1 = p038be.C3135y.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r15, r0, r1)
            be.y r0 = (p038be.C3135y) r0
            r11 = r0
            goto Lf
        L31:
            int r0 = p304oe.b.q(r15, r0)
            r10 = r0
            goto Lf
        L37:
            android.os.Parcelable$Creator<be.d> r1 = p038be.C3115d.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r15, r0, r1)
            be.d r0 = (p038be.C3115d) r0
            r9 = r0
            goto Lf
        L41:
            int r0 = p304oe.b.q(r15, r0)
            r8 = r0
            goto Lf
        L47:
            boolean r0 = p304oe.b.l(r15, r0)
            r7 = r0
            goto Lf
        L4d:
            double r0 = p304oe.b.n(r15, r0)
            r5 = r0
            goto Lf
        L53:
            p304oe.b.k(r15, r14)
            ge.f r4 = new ge.f
            r4.<init>(r5, r7, r8, r9, r10, r11, r12)
            return r4
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ge.f[] r0 = new p146ge.C4997f[r1]
            return r0
    }
}
