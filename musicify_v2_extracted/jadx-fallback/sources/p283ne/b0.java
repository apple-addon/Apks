package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements android.os.Parcelable.Creator {
    public static void a(p283ne.C5531f r4, android.os.Parcel r5, int r6) {
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            r1 = 1
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            int r1 = r4.f65996a
            r5.writeInt(r1)
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            int r1 = r4.f65997b
            r5.writeInt(r1)
            r1 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            int r1 = r4.f65998c
            r5.writeInt(r1)
            java.lang.String r1 = r4.f65999d
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r2, r1)
            r1 = 5
            android.os.IBinder r3 = r4.f66000e
            com.google.android.gms.internal.measurement.C4609h0.m(r5, r1, r3)
            r1 = 6
            com.google.android.gms.common.api.Scope[] r3 = r4.f66001f
            com.google.android.gms.internal.measurement.C4609h0.u(r5, r1, r3, r6)
            r1 = 7
            android.os.Bundle r3 = r4.f66002g
            com.google.android.gms.internal.measurement.C4609h0.k(r5, r1, r3)
            r1 = 8
            android.accounts.Account r3 = r4.f66003h
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r3, r6)
            r1 = 10
            je.d[] r3 = r4.f66004j
            com.google.android.gms.internal.measurement.C4609h0.u(r5, r1, r3, r6)
            r1 = 11
            je.d[] r3 = r4.f66005k
            com.google.android.gms.internal.measurement.C4609h0.u(r5, r1, r3, r6)
            r6 = 12
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r2)
            boolean r6 = r4.l
            r5.writeInt(r6)
            r6 = 13
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r2)
            int r6 = r4.f66006x
            r5.writeInt(r6)
            boolean r6 = r4.f66007y
            r1 = 14
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            r5.writeInt(r6)
            r6 = 15
            java.lang.String r4 = r4.f65995H
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r6, r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }

    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r23) {
            r22 = this;
            r0 = r23
            int r1 = p304oe.b.v(r0)
            com.google.android.gms.common.api.Scope[] r2 = p283ne.C5531f.f65993L
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            je.d[] r4 = p283ne.C5531f.f65994M
            r5 = 0
            r6 = 0
            r13 = r2
            r14 = r3
            r16 = r4
            r17 = r16
            r11 = r5
            r12 = r11
            r15 = r12
            r21 = r15
            r8 = r6
            r9 = r8
            r10 = r9
            r18 = r10
            r19 = r18
            r20 = r19
        L25:
            int r2 = r0.dataPosition()
            if (r2 >= r1) goto L93
            int r2 = r0.readInt()
            char r3 = (char) r2
            switch(r3) {
                case 1: goto L8e;
                case 2: goto L89;
                case 3: goto L84;
                case 4: goto L7f;
                case 5: goto L7a;
                case 6: goto L70;
                case 7: goto L6b;
                case 8: goto L61;
                case 9: goto L33;
                case 10: goto L56;
                case 11: goto L4b;
                case 12: goto L46;
                case 13: goto L41;
                case 14: goto L3c;
                case 15: goto L37;
                default: goto L33;
            }
        L33:
            p304oe.b.u(r0, r2)
            goto L25
        L37:
            java.lang.String r21 = p304oe.b.g(r0, r2)
            goto L25
        L3c:
            boolean r20 = p304oe.b.l(r0, r2)
            goto L25
        L41:
            int r19 = p304oe.b.q(r0, r2)
            goto L25
        L46:
            boolean r18 = p304oe.b.l(r0, r2)
            goto L25
        L4b:
            android.os.Parcelable$Creator<je.d> r3 = p206je.C5157d.CREATOR
            java.lang.Object[] r2 = p304oe.b.i(r0, r2, r3)
            r17 = r2
            je.d[] r17 = (p206je.C5157d[]) r17
            goto L25
        L56:
            android.os.Parcelable$Creator<je.d> r3 = p206je.C5157d.CREATOR
            java.lang.Object[] r2 = p304oe.b.i(r0, r2, r3)
            r16 = r2
            je.d[] r16 = (p206je.C5157d[]) r16
            goto L25
        L61:
            android.os.Parcelable$Creator r3 = android.accounts.Account.CREATOR
            android.os.Parcelable r2 = p304oe.b.f(r0, r2, r3)
            r15 = r2
            android.accounts.Account r15 = (android.accounts.Account) r15
            goto L25
        L6b:
            android.os.Bundle r14 = p304oe.b.a(r0, r2)
            goto L25
        L70:
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Scope> r3 = com.google.android.gms.common.api.Scope.CREATOR
            java.lang.Object[] r2 = p304oe.b.i(r0, r2, r3)
            r13 = r2
            com.google.android.gms.common.api.Scope[] r13 = (com.google.android.gms.common.api.Scope[]) r13
            goto L25
        L7a:
            android.os.IBinder r12 = p304oe.b.p(r0, r2)
            goto L25
        L7f:
            java.lang.String r11 = p304oe.b.g(r0, r2)
            goto L25
        L84:
            int r10 = p304oe.b.q(r0, r2)
            goto L25
        L89:
            int r9 = p304oe.b.q(r0, r2)
            goto L25
        L8e:
            int r8 = p304oe.b.q(r0, r2)
            goto L25
        L93:
            p304oe.b.k(r0, r1)
            ne.f r7 = new ne.f
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r7
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            ne.f[] r0 = new p283ne.C5531f[r1]
            return r0
    }
}
