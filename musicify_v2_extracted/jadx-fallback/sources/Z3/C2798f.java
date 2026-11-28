package Z3;

/* JADX INFO: renamed from: Z3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2798f {
    public static void a(long r10, C3.K r12, Z3.M[] r13) {
        L0:
            int r0 = r12.a()
            r1 = 1
            if (r0 <= r1) goto L86
            r0 = 0
            r2 = r0
        L9:
            int r3 = r12.a()
            r4 = 255(0xff, float:3.57E-43)
            r5 = -1
            if (r3 != 0) goto L14
            r3 = r5
            goto L1c
        L14:
            int r3 = r12.A()
            int r2 = r2 + r3
            if (r3 == r4) goto L9
            r3 = r2
        L1c:
            r2 = r0
        L1d:
            int r6 = r12.a()
            if (r6 != 0) goto L25
            r2 = r5
            goto L2c
        L25:
            int r6 = r12.A()
            int r2 = r2 + r6
            if (r6 == r4) goto L1d
        L2c:
            int r4 = r12.f1639b
            int r4 = r4 + r2
            if (r2 == r5) goto L7a
            int r5 = r12.a()
            if (r2 <= r5) goto L38
            goto L7a
        L38:
            r5 = 4
            if (r3 != r5) goto L81
            r3 = 8
            if (r2 < r3) goto L81
            int r2 = r12.A()
            int r3 = r12.H()
            r5 = 49
            if (r3 != r5) goto L50
            int r6 = r12.m()
            goto L51
        L50:
            r6 = r0
        L51:
            int r7 = r12.A()
            r8 = 47
            if (r3 != r8) goto L5c
            r12.O(r1)
        L5c:
            r9 = 181(0xb5, float:2.54E-43)
            if (r2 != r9) goto L69
            if (r3 == r5) goto L64
            if (r3 != r8) goto L69
        L64:
            r2 = 3
            if (r7 != r2) goto L69
            r2 = r1
            goto L6a
        L69:
            r2 = r0
        L6a:
            if (r3 != r5) goto L74
            r3 = 1195456820(0x47413934, float:49465.203)
            if (r6 != r3) goto L72
            goto L73
        L72:
            r1 = r0
        L73:
            r2 = r2 & r1
        L74:
            if (r2 == 0) goto L81
            b(r10, r12, r13)
            goto L81
        L7a:
            java.lang.String r0 = "Skipping remainder of malformed SEI NAL unit."
            C3.C1005x.g(r0)
            int r4 = r12.f1640c
        L81:
            r12.N(r4)
            goto L0
        L86:
            return
    }

    public static void b(long r12, C3.K r14, Z3.M[] r15) {
            int r0 = r14.A()
            r1 = r0 & 64
            if (r1 == 0) goto L38
            r0 = r0 & 31
            r1 = 1
            r14.O(r1)
            int r6 = r0 * 3
            int r0 = r14.f1639b
            int r9 = r15.length
            r10 = 0
            r11 = r10
        L15:
            if (r11 >= r9) goto L38
            r2 = r15[r11]
            r14.N(r0)
            r2.b(r6, r14)
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 == 0) goto L2a
            r3 = r1
            goto L2b
        L2a:
            r3 = r10
        L2b:
            F3.m.y(r3)
            r8 = 0
            r5 = 1
            r7 = 0
            r3 = r12
            r2.e(r3, r5, r6, r7, r8)
            int r11 = r11 + 1
            goto L15
        L38:
            return
    }
}
