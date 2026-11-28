package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {
    public static p446w0.N a(long r20, long r22, p506z0.InterfaceC6988n r24, int r25, int r26) {
            r0 = r20
            r2 = r24
            r3 = r26 & 2
            if (r3 == 0) goto Ld
            long r3 = p446w0.C6478q0.b(r0, r2)
            goto Lf
        Ld:
            r3 = r22
        Lf:
            long r5 = V0.C2558y.f23311i
            r7 = 1052938076(0x3ec28f5c, float:0.38)
            long r7 = V0.C2558y.b(r3, r7)
            z0.E1 r9 = p446w0.C6478q0.f79637a
            java.lang.Object r2 = r2.y(r9)
            w0.o0 r2 = (p446w0.C6464o0) r2
            w0.N r2 = c(r2)
            r9 = 16
            int r11 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r11 == 0) goto L2c
        L2a:
            r12 = r0
            goto L2f
        L2c:
            long r0 = r2.f78419a
            goto L2a
        L2f:
            int r0 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r0 == 0) goto L35
        L33:
            r14 = r3
            goto L38
        L35:
            long r3 = r2.f78420b
            goto L33
        L38:
            int r0 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r0 == 0) goto L3f
        L3c:
            r16 = r5
            goto L42
        L3f:
            long r5 = r2.f78421c
            goto L3c
        L42:
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 == 0) goto L49
        L46:
            r18 = r7
            goto L4c
        L49:
            long r7 = r2.f78422d
            goto L46
        L4c:
            w0.N r11 = new w0.N
            r11.<init>(r12, r14, r16, r18)
            return r11
    }

    public static p446w0.P b(float r7, int r8) {
            r8 = r8 & 1
            if (r8 == 0) goto L6
            float r7 = p486y0.C6898s.f84695b
        L6:
            r1 = r7
            float r2 = p486y0.C6898s.f84703j
            float r3 = p486y0.C6898s.f84701h
            float r4 = p486y0.C6898s.f84702i
            float r5 = p486y0.C6898s.f84700g
            float r6 = p486y0.C6898s.f84698e
            w0.P r0 = new w0.P
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static p446w0.N c(p446w0.C6464o0 r10) {
            w0.N r0 = r10.f79512a0
            if (r0 != 0) goto L3d
            w0.N r1 = new w0.N
            y0.m r0 = p486y0.C6898s.f84694a
            long r2 = p446w0.C6478q0.d(r10, r0)
            long r4 = p446w0.C6478q0.d(r10, r0)
            long r4 = p446w0.C6478q0.a(r10, r4)
            y0.m r6 = p486y0.C6898s.f84697d
            long r6 = p446w0.C6478q0.d(r10, r6)
            float r8 = p486y0.C6898s.f84699f
            long r6 = V0.C2558y.b(r6, r8)
            long r8 = p446w0.C6478q0.d(r10, r0)
            long r6 = F3.m.A(r6, r8)
            long r8 = p446w0.C6478q0.d(r10, r0)
            long r8 = p446w0.C6478q0.a(r10, r8)
            r0 = 1052938076(0x3ec28f5c, float:0.38)
            long r8 = V0.C2558y.b(r8, r0)
            r1.<init>(r2, r4, r6, r8)
            r10.f79512a0 = r1
            return r1
        L3d:
            return r0
    }
}
