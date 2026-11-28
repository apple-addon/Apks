package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class R3 {
    public static void a(U.E r16, O0.i r17, O0.i r18, java.lang.String r19, java.util.List r20, java.lang.String r21, Rb.A r22, int r23, float r24, p308oi.a r25, p308oi.q r26, p308oi.p r27, int r28) {
            r0 = r16
            r1 = r19
            r4 = r20
            r5 = r21
            r2 = r28
            r3 = r2 & 1
            O0.i$a r6 = O0.i.a.f14365a
            if (r3 == 0) goto L12
            r3 = r6
            goto L14
        L12:
            r3 = r17
        L14:
            r7 = r2 & 2
            if (r7 == 0) goto L19
            goto L1b
        L19:
            r6 = r18
        L1b:
            r7 = r2 & 64
            r8 = 3
            r9 = 0
            if (r7 == 0) goto L27
            Rb.A r7 = new Rb.A
            r7.<init>(r9, r8)
            goto L29
        L27:
            r7 = r22
        L29:
            r10 = r2 & 128(0x80, float:1.8E-43)
            r11 = 1
            if (r10 == 0) goto L30
            r10 = r11
            goto L32
        L30:
            r10 = r23
        L32:
            r12 = r2 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L39
            r12 = 0
            float r12 = (float) r12
            goto L3b
        L39:
            r12 = r24
        L3b:
            r2 = r2 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L41
            r2 = r9
            goto L43
        L41:
            r2 = r25
        L43:
            java.lang.String r13 = "$this$stackedListShelf"
            kotlin.jvm.internal.l.g(r0, r13)
            java.lang.String r13 = "headerModifier"
            kotlin.jvm.internal.l.g(r3, r13)
            java.lang.String r13 = "itemModifier"
            kotlin.jvm.internal.l.g(r6, r13)
            java.lang.String r13 = "entities"
            kotlin.jvm.internal.l.g(r4, r13)
            if (r1 == 0) goto L69
            Sb.M3 r13 = new Sb.M3
            r13.<init>(r3, r1, r2)
            H0.h r1 = new H0.h
            r2 = 704113101(0x29f7e9cd, float:1.10095615E-13)
            r1.<init>(r2, r13, r11)
            U.E.f(r0, r9, r1, r8)
        L69:
            r13 = 4
            if (r10 != r11) goto L8d
            int r8 = r4.size()
            Ba.g r9 = new Ba.g
            r1 = 1
            r9.<init>(r5, r1, r4)
            Sb.O3 r1 = new Sb.O3
            r3 = r6
            r2 = r7
            r6 = r26
            r7 = r27
            r1.<init>(r2, r3, r4, r5, r6, r7)
            H0.h r2 = new H0.h
            r3 = 255457549(0xf39f90d, float:9.16917E-30)
            r2.<init>(r3, r1, r11)
            U.E.d(r0, r8, r9, r2, r13)
            return
        L8d:
            r3 = r6
            r2 = r7
            int r1 = r4.size()
            int r1 = r1 + r10
            int r1 = r1 - r11
            int r14 = r1 / r10
            Sb.L3 r15 = new Sb.L3
            r15.<init>(r10, r5, r4)
            Sb.Q3 r1 = new Sb.Q3
            r8 = r26
            r9 = r27
            r6 = r4
            r7 = r5
            r5 = r10
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            H0.h r2 = new H0.h
            r3 = 561903958(0x217df956, float:8.604973E-19)
            r2.<init>(r3, r1, r11)
            U.E.d(r0, r14, r15, r2, r13)
            return
    }
}
