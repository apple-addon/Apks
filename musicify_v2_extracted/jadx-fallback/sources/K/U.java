package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {
    public static final O0.i a(O0.i r9, Q.k r10, K.B0 r11, boolean r12, p447w1.C6557l r13, p308oi.a r14) {
            boolean r0 = r11 instanceof K.I0
            r6 = 0
            if (r0 == 0) goto L13
            r3 = r11
            K.I0 r3 = (K.I0) r3
            K.O r1 = new K.O
            r4 = 0
            r2 = r10
            r5 = r12
            r7 = r13
            r8 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            goto L40
        L13:
            r2 = r10
            r5 = r12
            r7 = r13
            r8 = r14
            if (r11 != 0) goto L21
            K.O r1 = new K.O
            r4 = 0
            r3 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            goto L40
        L21:
            O0.i$a r10 = O0.i.a.f14365a
            if (r2 == 0) goto L35
            O0.i r10 = K.E0.a(r10, r2, r11)
            K.O r1 = new K.O
            r4 = 0
            r3 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            O0.i r1 = r10.d1(r1)
            goto L40
        L35:
            K.S r12 = new K.S
            r12.<init>(r11, r5, r7, r8)
            p1.G0$a r11 = p312p1.G0.f67799a
            O0.i r1 = O0.h.a(r10, r11, r12)
        L40:
            O0.i r9 = r9.d1(r1)
            return r9
    }

    public static /* synthetic */ O0.i b(O0.i r6, Q.k r7, K.I0 r8, boolean r9, p447w1.C6557l r10, p308oi.a r11, int r12) {
            r0 = r12 & 4
            if (r0 == 0) goto L5
            r9 = 1
        L5:
            r3 = r9
            r9 = r12 & 16
            if (r9 == 0) goto Lb
            r10 = 0
        Lb:
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r10
            r5 = r11
            O0.i r6 = a(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static O0.i c(O0.i r8, boolean r9, java.lang.String r10, p447w1.C6557l r11, p308oi.a r12, int r13) {
            r0 = r13 & 1
            if (r0 == 0) goto L5
            r9 = 1
        L5:
            r4 = r9
            r9 = r13 & 2
            r0 = 0
            if (r9 == 0) goto Ld
            r5 = r0
            goto Le
        Ld:
            r5 = r10
        Le:
            r9 = r13 & 4
            if (r9 == 0) goto L14
            r6 = r0
            goto L15
        L14:
            r6 = r11
        L15:
            K.O r0 = new K.O
            r2 = 0
            r3 = 1
            r1 = 0
            r7 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            O0.i r8 = r8.d1(r0)
            return r8
    }

    public static O0.i d(O0.i r7, Q.k r8, p446w0.D3 r9, boolean r10, p308oi.a r11, p308oi.a r12, int r13) {
            r0 = r13 & 4
            if (r0 == 0) goto L5
            r10 = 1
        L5:
            r4 = r10
            r10 = r13 & 64
            if (r10 == 0) goto Lb
            r11 = 0
        Lb:
            r6 = r11
            if (r9 == 0) goto L18
            K.Y r0 = new K.Y
            r3 = 0
            r1 = r8
            r2 = r9
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            goto L44
        L18:
            r1 = r8
            r2 = r9
            r5 = r12
            if (r2 != 0) goto L25
            K.Y r0 = new K.Y
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            goto L44
        L25:
            O0.i$a r8 = O0.i.a.f14365a
            if (r1 == 0) goto L39
            O0.i r8 = K.E0.a(r8, r1, r2)
            K.Y r0 = new K.Y
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            O0.i r0 = r8.d1(r0)
            goto L44
        L39:
            K.T r9 = new K.T
            r9.<init>(r2, r4, r5, r6)
            p1.G0$a r10 = p312p1.G0.f67799a
            O0.i r0 = O0.h.a(r8, r10, r9)
        L44:
            O0.i r7 = r7.d1(r0)
            return r7
    }

    public static O0.i e(O0.i r7, p308oi.a r8, p308oi.a r9) {
            K.Y r0 = new K.Y
            r2 = 0
            r3 = 1
            r1 = 0
            r4 = 1
            r6 = r8
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            O0.i r7 = r7.d1(r0)
            return r7
    }

    public static final boolean f(android.view.KeyEvent r4) {
            long r0 = p133g1.c.i(r4)
            int r4 = p133g1.a.f58460F
            long r2 = p133g1.a.f58468h
            boolean r4 = p133g1.a.a(r0, r2)
            if (r4 != 0) goto L29
            long r2 = p133g1.a.f58477r
            boolean r4 = p133g1.a.a(r0, r2)
            if (r4 != 0) goto L29
            long r2 = p133g1.a.f58459E
            boolean r4 = p133g1.a.a(r0, r2)
            if (r4 != 0) goto L29
            long r2 = p133g1.a.f58476q
            boolean r4 = p133g1.a.a(r0, r2)
            if (r4 == 0) goto L27
            goto L29
        L27:
            r4 = 0
            return r4
        L29:
            r4 = 1
            return r4
    }
}
