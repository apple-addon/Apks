package xk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f84139a = null;

    static {
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            java.lang.String r1 = "0123456789abcdef"
            byte[] r0 = r1.getBytes(r0)
            java.lang.String r1 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            xk.a.f84139a = r0
            return
    }

    public static final java.lang.String a(wk.C6716f r6, long r7) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r1 = 1
            if (r0 <= 0) goto L23
            long r3 = r7 - r1
            byte r0 = r6.i(r3)
            r5 = 13
            if (r0 != r5) goto L23
            java.nio.charset.Charset r7 = Gj.C1150b.f5517b
            java.lang.String r7 = r6.x(r3, r7)
            r0 = 2
            r6.C(r0)
            return r7
        L23:
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            java.lang.String r7 = r6.x(r7, r0)
            r6.C(r1)
            return r7
    }

    public static final int b(wk.C6716f r17, wk.x r18, boolean r19) {
            r0 = r17
            r1 = r18
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "options"
            kotlin.jvm.internal.l.g(r1, r2)
            wk.D r0 = r0.f82413a
            r2 = -1
            if (r0 != 0) goto L17
            if (r19 == 0) goto L16
            goto L63
        L16:
            return r2
        L17:
            int r3 = r0.f82381b
            int r4 = r0.f82382c
            r5 = 0
            byte[] r6 = r0.f82380a
            r8 = r0
            r9 = r2
            r7 = r5
        L21:
            int r10 = r7 + 1
            int[] r11 = r1.f82452b
            r12 = r11[r7]
            int r7 = r7 + 2
            r10 = r11[r10]
            if (r10 == r2) goto L2e
            r9 = r10
        L2e:
            if (r8 != 0) goto L31
            goto L61
        L31:
            r10 = 0
            if (r12 >= 0) goto L82
            int r12 = r12 * (-1)
            int r13 = r12 + r7
        L38:
            int r12 = r3 + 1
            r3 = r6[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r14 = r7 + 1
            r7 = r11[r7]
            if (r3 == r7) goto L45
            goto L8c
        L45:
            if (r14 != r13) goto L49
            r3 = 1
            goto L4a
        L49:
            r3 = r5
        L4a:
            if (r12 != r4) goto L6b
            kotlin.jvm.internal.l.d(r8)
            wk.D r4 = r8.f82385f
            kotlin.jvm.internal.l.d(r4)
            int r6 = r4.f82381b
            int r7 = r4.f82382c
            byte[] r8 = r4.f82380a
            if (r4 != r0) goto L65
            if (r3 == 0) goto L61
            r4 = r7
            r7 = r10
            goto L6e
        L61:
            if (r19 == 0) goto L8c
        L63:
            r0 = -2
            return r0
        L65:
            r16 = r7
            r7 = r4
            r4 = r16
            goto L6e
        L6b:
            r7 = r8
            r8 = r6
            r6 = r12
        L6e:
            if (r3 == 0) goto L7d
            r3 = r11[r14]
            r16 = r6
            r6 = r4
            r4 = r16
            r16 = r8
            r8 = r7
            r7 = r16
            goto La8
        L7d:
            r3 = r6
            r6 = r8
            r8 = r7
            r7 = r14
            goto L38
        L82:
            int r13 = r3 + 1
            r3 = r6[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r14 = r7 + r12
        L8a:
            if (r7 != r14) goto L8d
        L8c:
            return r9
        L8d:
            r15 = r11[r7]
            if (r3 != r15) goto Lb5
            int r7 = r7 + r12
            r3 = r11[r7]
            if (r13 != r4) goto La5
            wk.D r8 = r8.f82385f
            kotlin.jvm.internal.l.d(r8)
            int r4 = r8.f82381b
            int r6 = r8.f82382c
            byte[] r7 = r8.f82380a
            if (r8 != r0) goto La8
            r8 = r10
            goto La8
        La5:
            r7 = r6
            r6 = r4
            r4 = r13
        La8:
            if (r3 < 0) goto Lab
            return r3
        Lab:
            int r3 = -r3
            r16 = r7
            r7 = r3
            r3 = r4
            r4 = r6
            r6 = r16
            goto L21
        Lb5:
            int r7 = r7 + 1
            goto L8a
    }
}
