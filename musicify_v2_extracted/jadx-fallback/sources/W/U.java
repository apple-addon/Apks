package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {
    public static final void a(p445vi.m r6, O0.i r7, W.C2640f0 r8, W.V r9, p506z0.InterfaceC6988n r10, int r11) {
            r0 = 1055276397(0x3ee63d6d, float:0.4496874)
            z0.q r10 = r10.i(r0)
            boolean r0 = r10.C(r6)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r11
            boolean r1 = r10.O(r7)
            if (r1 == 0) goto L1a
            r1 = 32
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r0 = r0 | r1
            boolean r1 = r10.O(r8)
            if (r1 == 0) goto L26
            r1 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r1 = 128(0x80, float:1.8E-43)
        L28:
            r0 = r0 | r1
            boolean r1 = r10.O(r9)
            if (r1 == 0) goto L32
            r1 = 2048(0x800, float:2.87E-42)
            goto L34
        L32:
            r1 = 1024(0x400, float:1.435E-42)
        L34:
            r0 = r0 | r1
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r2 = 1170(0x492, float:1.64E-42)
            r3 = 1
            if (r1 == r2) goto L3e
            r1 = r3
            goto L3f
        L3e:
            r1 = 0
        L3f:
            r0 = r0 & r3
            boolean r0 = r10.s(r0, r1)
            if (r0 == 0) goto L5b
            z0.t0 r0 = C4.f.j(r6, r10)
            W.O r1 = new W.O
            r1.<init>(r8, r7, r9, r0)
            r0 = -933153643(0xffffffffc8613495, float:-230610.33)
            H0.h r0 = H0.i.c(r0, r3, r1, r10)
            r1 = 6
            C3.C0984b.c(r0, r10, r1)
            goto L5e
        L5b:
            r10.I()
        L5e:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto L70
            W.P r0 = new W.P
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r10.f85921d = r0
        L70:
            return
    }
}
