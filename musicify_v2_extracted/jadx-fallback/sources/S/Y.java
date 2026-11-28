package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface Y extends S.W0 {
    @Override // S.W0
    default int a(p252m1.y0 r1) {
            r0 = this;
            boolean r0 = r0.i()
            if (r0 == 0) goto Lb
            int r0 = r1.Q()
            return r0
        Lb:
            int r0 = r1.T()
            return r0
    }

    @Override // S.W0
    default void b(int r8, int[] r9, int[] r10, p252m1.InterfaceC5440d0 r11) {
            r7 = this;
            boolean r0 = r7.i()
            if (r0 == 0) goto L16
            S.e$e r1 = r7.m()
            O1.n r5 = r11.getLayoutDirection()
            r3 = r8
            r4 = r9
            r6 = r10
            r2 = r11
            r1.c(r2, r3, r4, r5, r6)
            return
        L16:
            r3 = r8
            r4 = r9
            r6 = r10
            r2 = r11
            S.e$m r7 = r7.n()
            r7.b(r2, r3, r4, r6)
            return
    }

    @Override // S.W0
    default long c(int r2, int r3, int r4, boolean r5) {
            r1 = this;
            boolean r1 = r1.i()
            r0 = 0
            if (r1 == 0) goto L15
            S.a1 r1 = S.Y0.f18704a
            if (r5 != 0) goto L10
            long r1 = O1.b.a(r2, r3, r0, r4)
            return r1
        L10:
            long r1 = O1.a.C0145a.b(r2, r3, r0, r4)
            return r1
        L15:
            S.z r1 = S.C2099x.f18888a
            if (r5 != 0) goto L1e
            long r1 = O1.b.a(r0, r4, r2, r3)
            return r1
        L1e:
            long r1 = O1.a.C0145a.a(r0, r4, r2, r3)
            return r1
    }

    @Override // S.W0
    default int d(p252m1.y0 r1) {
            r0 = this;
            boolean r0 = r0.i()
            if (r0 == 0) goto Lb
            int r0 = r1.T()
            return r0
        Lb:
            int r0 = r1.Q()
            return r0
    }

    @Override // S.W0
    default p252m1.InterfaceC5436b0 e(p252m1.y0[] r15, p252m1.InterfaceC5440d0 r16, int r17, int[] r18, int r19, int r20, int[] r21, int r22, int r23, int r24) {
            r14 = this;
            boolean r0 = r14.i()
            if (r0 == 0) goto Lb
            r0 = r19
            r1 = r20
            goto Lf
        Lb:
            r1 = r19
            r0 = r20
        Lf:
            boolean r2 = r14.i()
            if (r2 == 0) goto L19
            O1.n r2 = O1.n.Ltr
        L17:
            r11 = r2
            goto L1e
        L19:
            O1.n r2 = r16.getLayoutDirection()
            goto L17
        L1e:
            S.X r3 = new S.X
            r9 = r14
            r8 = r15
            r12 = r17
            r13 = r18
            r10 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r24
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            bi.y r14 = p042bi.y.f36259a
            r15 = r16
            m1.b0 r14 = r15.G0(r0, r1, r14, r3)
            return r14
    }

    S.F f();

    boolean i();

    S.C2057e.InterfaceC0196e m();

    S.C2057e.m n();
}
