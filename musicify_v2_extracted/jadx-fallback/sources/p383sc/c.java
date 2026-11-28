package p383sc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final void a(int r14, O0.i.a r15, java.lang.String r16, java.lang.String r17, java.util.List r18, p506z0.InterfaceC6988n r19) {
            r5 = r18
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 1733707340(0x6756464c, float:1.0118832E24)
            r1 = r19
            z0.q r11 = r1.i(r0)
            r3 = r16
            boolean r0 = r11.O(r3)
            if (r0 == 0) goto L1a
            r0 = 4
            goto L1b
        L1a:
            r0 = 2
        L1b:
            r0 = r0 | r14
            boolean r1 = r11.C(r5)
            if (r1 == 0) goto L25
            r1 = 32
            goto L27
        L25:
            r1 = 16
        L27:
            r0 = r0 | r1
            r4 = r17
            boolean r1 = r11.O(r4)
            if (r1 == 0) goto L33
            r1 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r1 = 128(0x80, float:1.8E-43)
        L35:
            r0 = r0 | r1
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r2 = 1170(0x492, float:1.64E-42)
            if (r1 != r2) goto L4a
            boolean r1 = r11.j()
            if (r1 != 0) goto L45
            goto L4a
        L45:
            r11.I()
        L48:
            r2 = r15
            goto L73
        L4a:
            O0.i$a r15 = O0.i.a.f14365a
            sc.b r1 = new sc.b
            r1.<init>(r5)
            r2 = -2034205396(0xffffffff86c07d2c, float:-7.2406296E-35)
            r6 = 1
            H0.h r10 = H0.i.c(r2, r6, r1, r11)
            int r1 = r0 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r2 = 196614(0x30006, float:2.75515E-40)
            r1 = r1 | r2
            int r0 = r0 << 6
            r2 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r2
            r12 = r1 | r0
            r7 = 0
            r8 = 0
            r13 = 12
            r6 = r3
            r9 = r4
            p383sc.y.b(r6, r7, r8, r9, r10, r11, r12, r13)
            goto L48
        L73:
            z0.S0 r15 = r11.a0()
            if (r15 == 0) goto L85
            sc.a r0 = new sc.a
            r1 = r14
            r3 = r16
            r4 = r17
            r0.<init>(r1, r2, r3, r4, r5)
            r15.f85921d = r0
        L85:
            return
    }
}
