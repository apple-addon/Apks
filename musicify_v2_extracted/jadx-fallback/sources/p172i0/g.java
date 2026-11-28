package p172i0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final void a(O0.i r6, p506z0.T r7, H0.h r8, p506z0.InterfaceC6988n r9, int r10) {
            H0.h r0 = p132g0.k.f58419a
            r1 = -714464401(0xffffffffd56a236f, float:-1.6089869E13)
            z0.q r9 = r9.i(r1)
            r1 = r10 & 6
            if (r1 != 0) goto L18
            boolean r1 = r9.O(r6)
            if (r1 == 0) goto L15
            r1 = 4
            goto L16
        L15:
            r1 = 2
        L16:
            r1 = r1 | r10
            goto L19
        L18:
            r1 = r10
        L19:
            r2 = r10 & 48
            if (r2 != 0) goto L29
            boolean r2 = r9.O(r7)
            if (r2 == 0) goto L26
            r2 = 32
            goto L28
        L26:
            r2 = 16
        L28:
            r1 = r1 | r2
        L29:
            r2 = r10 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L39
            boolean r2 = r9.C(r0)
            if (r2 == 0) goto L36
            r2 = 256(0x100, float:3.59E-43)
            goto L38
        L36:
            r2 = 128(0x80, float:1.8E-43)
        L38:
            r1 = r1 | r2
        L39:
            r2 = r10 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L49
            boolean r2 = r9.C(r8)
            if (r2 == 0) goto L46
            r2 = 2048(0x800, float:2.87E-42)
            goto L48
        L46:
            r2 = 1024(0x400, float:1.435E-42)
        L48:
            r1 = r1 | r2
        L49:
            r2 = r1 & 1171(0x493, float:1.641E-42)
            r3 = 1170(0x492, float:1.64E-42)
            r4 = 1
            if (r2 == r3) goto L52
            r2 = r4
            goto L53
        L52:
            r2 = 0
        L53:
            r3 = r1 & 1
            boolean r2 = r9.s(r3, r2)
            if (r2 == 0) goto L8f
            java.lang.Object r2 = r9.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L6f
            z0.v0 r2 = p506z0.C7004v0.f86196a
            z0.C0 r3 = new z0.C0
            r5 = 0
            r3.<init>(r5, r2)
            r9.t(r3)
            r2 = r3
        L6f:
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            int r1 = r1 >> 6
            r1 = r1 & 14
            i0.c r0 = b(r0, r9, r1)
            z0.P0 r1 = r7.b(r0)
            i0.e r3 = new i0.e
            r3.<init>(r6, r2, r8, r0)
            r0 = 274270255(0x1059082f, float:4.280201E-29)
            H0.h r0 = H0.i.c(r0, r4, r3, r9)
            r2 = 56
            p506z0.F.a(r1, r0, r9, r2)
            goto L92
        L8f:
            r9.I()
        L92:
            z0.S0 r9 = r9.a0()
            if (r9 == 0) goto L9f
            com.apple.android.music.collection.mediaapi.fragment.N0 r0 = new com.apple.android.music.collection.mediaapi.fragment.N0
            r0.<init>(r6, r7, r8, r10)
            r9.f85921d = r0
        L9f:
            return
    }

    public static final p172i0.c b(H0.h r2, p506z0.InterfaceC6988n r3, int r4) {
            r0 = r4 & 14
            r0 = r0 ^ 6
            r1 = 4
            if (r0 <= r1) goto Ld
            boolean r0 = r3.O(r2)
            if (r0 != 0) goto L11
        Ld:
            r4 = r4 & 6
            if (r4 != r1) goto L13
        L11:
            r4 = 1
            goto L14
        L13:
            r4 = 0
        L14:
            java.lang.Object r0 = r3.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != 0) goto L1e
            if (r0 != r1) goto L26
        L1e:
            i0.c r0 = new i0.c
            r0.<init>(r2)
            r3.t(r0)
        L26:
            i0.c r0 = (p172i0.c) r0
            boolean r2 = r3.O(r0)
            java.lang.Object r4 = r3.A()
            if (r2 != 0) goto L34
            if (r4 != r1) goto L3e
        L34:
            W.n r4 = new W.n
            r2 = 11
            r4.<init>(r0, r2)
            r3.t(r4)
        L3e:
            oi.l r4 = (p308oi.l) r4
            p506z0.V.c(r0, r4, r3)
            return r0
    }
}
