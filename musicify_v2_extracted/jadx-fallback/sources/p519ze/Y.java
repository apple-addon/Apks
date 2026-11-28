package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r15) {
            r14 = this;
            int r14 = p304oe.b.v(r15)
            r0 = 0
            r2 = r0
            r3 = r2
            r4 = r3
            r5 = r4
            r6 = r5
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
        L11:
            int r0 = r15.dataPosition()
            if (r0 >= r14) goto L9c
            int r0 = r15.readInt()
            char r1 = (char) r0
            switch(r1) {
                case 2: goto L91;
                case 3: goto L87;
                case 4: goto L7d;
                case 5: goto L73;
                case 6: goto L69;
                case 7: goto L5f;
                case 8: goto L55;
                case 9: goto L4b;
                case 10: goto L41;
                case 11: goto L37;
                case 12: goto L2d;
                case 13: goto L23;
                default: goto L1f;
            }
        L1f:
            p304oe.b.u(r15, r0)
            goto L11
        L23:
            android.os.Parcelable$Creator<ze.E> r1 = p519ze.E.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r15, r0, r1)
            r13 = r0
            ze.E r13 = (p519ze.E) r13
            goto L11
        L2d:
            android.os.Parcelable$Creator<ze.P> r1 = p519ze.P.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r15, r0, r1)
            r12 = r0
            ze.P r12 = (p519ze.P) r12
            goto L11
        L37:
            android.os.Parcelable$Creator<ze.G> r1 = p519ze.G.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r15, r0, r1)
            r11 = r0
            ze.G r11 = (p519ze.G) r11
            goto L11
        L41:
            android.os.Parcelable$Creator<ze.i> r1 = p519ze.C7093i.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r15, r0, r1)
            r10 = r0
            ze.i r10 = (p519ze.C7093i) r10
            goto L11
        L4b:
            android.os.Parcelable$Creator<ze.C> r1 = p519ze.C.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r15, r0, r1)
            r9 = r0
            ze.C r9 = (p519ze.C) r9
            goto L11
        L55:
            android.os.Parcelable$Creator<ze.f0> r1 = p519ze.f0.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r15, r0, r1)
            r8 = r0
            ze.f0 r8 = (p519ze.f0) r8
            goto L11
        L5f:
            android.os.Parcelable$Creator<ze.z> r1 = p519ze.C7109z.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r15, r0, r1)
            r7 = r0
            ze.z r7 = (p519ze.C7109z) r7
            goto L11
        L69:
            android.os.Parcelable$Creator<ze.x> r1 = p519ze.C7107x.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r15, r0, r1)
            r6 = r0
            ze.x r6 = (p519ze.C7107x) r6
            goto L11
        L73:
            android.os.Parcelable$Creator<ze.i0> r1 = p519ze.i0.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r15, r0, r1)
            r5 = r0
            ze.i0 r5 = (p519ze.i0) r5
            goto L11
        L7d:
            android.os.Parcelable$Creator<ze.t> r1 = p519ze.C7103t.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r15, r0, r1)
            r4 = r0
            ze.t r4 = (p519ze.C7103t) r4
            goto L11
        L87:
            android.os.Parcelable$Creator<ze.d0> r1 = p519ze.d0.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r15, r0, r1)
            r3 = r0
            ze.d0 r3 = (p519ze.d0) r3
            goto L11
        L91:
            android.os.Parcelable$Creator<ze.h> r1 = p519ze.C7092h.CREATOR
            android.os.Parcelable r0 = p304oe.b.f(r15, r0, r1)
            r2 = r0
            ze.h r2 = (p519ze.C7092h) r2
            goto L11
        L9c:
            p304oe.b.k(r15, r14)
            ze.d r1 = new ze.d
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r1
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ze.d[] r0 = new p519ze.C7088d[r1]
            return r0
    }
}
