package p519ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r18) {
            r17 = this;
            r0 = r18
            int r1 = p304oe.b.v(r0)
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
        L14:
            int r3 = r0.dataPosition()
            if (r3 >= r1) goto L9d
            int r3 = r0.readInt()
            char r2 = (char) r3
            switch(r2) {
                case 2: goto L92;
                case 3: goto L88;
                case 4: goto L83;
                case 5: goto L7c;
                case 6: goto L65;
                case 7: goto L5e;
                case 8: goto L54;
                case 9: goto L4f;
                case 10: goto L45;
                case 11: goto L40;
                case 12: goto L36;
                case 13: goto L31;
                case 14: goto L26;
                default: goto L22;
            }
        L22:
            p304oe.b.u(r0, r3)
            goto L14
        L26:
            android.os.Parcelable$Creator r2 = android.os.ResultReceiver.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r3, r2)
            r16 = r2
            android.os.ResultReceiver r16 = (android.os.ResultReceiver) r16
            goto L14
        L31:
            java.lang.String r15 = p304oe.b.g(r0, r3)
            goto L14
        L36:
            android.os.Parcelable$Creator<ze.d> r2 = p519ze.C7088d.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r3, r2)
            r14 = r2
            ze.d r14 = (p519ze.C7088d) r14
            goto L14
        L40:
            java.lang.String r13 = p304oe.b.g(r0, r3)
            goto L14
        L45:
            android.os.Parcelable$Creator<ze.s> r2 = p519ze.C7102s.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r3, r2)
            r12 = r2
            ze.s r12 = (p519ze.C7102s) r12
            goto L14
        L4f:
            java.lang.Integer r11 = p304oe.b.r(r0, r3)
            goto L14
        L54:
            android.os.Parcelable$Creator<ze.e> r2 = p519ze.C7089e.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r3, r2)
            r10 = r2
            ze.e r10 = (p519ze.C7089e) r10
            goto L14
        L5e:
            android.os.Parcelable$Creator<ze.k> r2 = p519ze.C7095k.CREATOR
            java.util.ArrayList r9 = p304oe.b.j(r0, r3, r2)
            goto L14
        L65:
            int r2 = p304oe.b.t(r0, r3)
            if (r2 != 0) goto L6d
            r8 = 0
            goto L14
        L6d:
            r3 = 8
            p304oe.b.x(r0, r2, r3)
            double r2 = r0.readDouble()
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            r8 = r2
            goto L14
        L7c:
            android.os.Parcelable$Creator<ze.l> r2 = p519ze.C7096l.CREATOR
            java.util.ArrayList r7 = p304oe.b.j(r0, r3, r2)
            goto L14
        L83:
            byte[] r6 = p304oe.b.b(r0, r3)
            goto L14
        L88:
            android.os.Parcelable$Creator<ze.o> r2 = p519ze.C7099o.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r3, r2)
            r5 = r2
            ze.o r5 = (p519ze.C7099o) r5
            goto L14
        L92:
            android.os.Parcelable$Creator<ze.m> r2 = p519ze.C7097m.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r3, r2)
            r4 = r2
            ze.m r4 = (p519ze.C7097m) r4
            goto L14
        L9d:
            p304oe.b.k(r0, r1)
            ze.j r3 = new ze.j
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r3
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ze.j[] r0 = new p519ze.C7094j[r1]
            return r0
    }
}
