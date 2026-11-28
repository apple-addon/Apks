package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G {
    public static final void a(android.view.inputmethod.EditorInfo r21, java.lang.CharSequence r22, long r23, E1.C1058q r25, java.lang.String[] r26) {
            r0 = r21
            r1 = r25
            r2 = r26
            r3 = 1
            int r4 = r1.f3152e
            r5 = 4
            r6 = 5
            r7 = 7
            r8 = 0
            r9 = 6
            r10 = 3
            r11 = 2
            boolean r12 = r1.f3148a
            if (r4 != r3) goto L1a
            if (r12 == 0) goto L18
        L16:
            r4 = r9
            goto L35
        L18:
            r4 = r8
            goto L35
        L1a:
            if (r4 != 0) goto L1e
            r4 = r3
            goto L35
        L1e:
            if (r4 != r11) goto L22
            r4 = r11
            goto L35
        L22:
            if (r4 != r9) goto L26
            r4 = r6
            goto L35
        L26:
            if (r4 != r6) goto L2a
            r4 = r7
            goto L35
        L2a:
            if (r4 != r10) goto L2e
            r4 = r10
            goto L35
        L2e:
            if (r4 != r5) goto L32
            r4 = r5
            goto L35
        L32:
            if (r4 != r7) goto L171
            goto L16
        L35:
            r0.imeOptions = r4
            G1.c r4 = G1.c.f4537c
            G1.c r13 = r1.f3153f
            boolean r4 = kotlin.jvm.internal.l.c(r13, r4)
            if (r4 == 0) goto L45
            r4 = 0
            r0.hintLocales = r4
            goto L7e
        L45:
            java.util.ArrayList r4 = new java.util.ArrayList
            r14 = 10
            int r14 = p042bi.p.A(r13, r14)
            r4.<init>(r14)
            java.util.List<G1.b> r13 = r13.f4538a
            java.util.Iterator r13 = r13.iterator()
        L56:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L68
            java.lang.Object r14 = r13.next()
            G1.b r14 = (G1.b) r14
            java.util.Locale r14 = r14.f4536a
            r4.add(r14)
            goto L56
        L68:
            java.util.Locale[] r13 = new java.util.Locale[r8]
            java.lang.Object[] r4 = r4.toArray(r13)
            java.util.Locale[] r4 = (java.util.Locale[]) r4
            int r13 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r13)
            java.util.Locale[] r4 = (java.util.Locale[]) r4
            android.os.LocaleList r13 = new android.os.LocaleList
            r13.<init>(r4)
            r0.hintLocales = r13
        L7e:
            r4 = 8
            int r13 = r1.f3151d
            if (r13 != r3) goto L86
        L84:
            r5 = r3
            goto Lb2
        L86:
            if (r13 != r11) goto L90
            int r5 = r0.imeOptions
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r5 | r6
            r0.imeOptions = r5
            goto L84
        L90:
            if (r13 != r10) goto L94
            r5 = r11
            goto Lb2
        L94:
            if (r13 != r5) goto L98
            r5 = r10
            goto Lb2
        L98:
            if (r13 != r6) goto L9d
            r5 = 17
            goto Lb2
        L9d:
            if (r13 != r9) goto La2
            r5 = 33
            goto Lb2
        La2:
            if (r13 != r7) goto La7
            r5 = 129(0x81, float:1.81E-43)
            goto Lb2
        La7:
            if (r13 != r4) goto Lac
            r5 = 18
            goto Lb2
        Lac:
            r5 = 9
            if (r13 != r5) goto L169
            r5 = 8194(0x2002, float:1.1482E-41)
        Lb2:
            r0.inputType = r5
            if (r12 != 0) goto Lca
            r6 = r5 & 1
            if (r6 != r3) goto Lca
            r6 = 131072(0x20000, float:1.83671E-40)
            r5 = r5 | r6
            r0.inputType = r5
            int r5 = r1.f3152e
            if (r5 != r3) goto Lca
            int r5 = r0.imeOptions
            r6 = 1073741824(0x40000000, float:2.0)
            r5 = r5 | r6
            r0.imeOptions = r5
        Lca:
            int r5 = r0.inputType
            r6 = r5 & 1
            if (r6 != r3) goto Lf2
            int r6 = r1.f3149b
            if (r6 != r3) goto Ld9
            r5 = r5 | 4096(0x1000, float:5.74E-42)
            r0.inputType = r5
            goto Le6
        Ld9:
            if (r6 != r11) goto Le0
            r5 = r5 | 8192(0x2000, float:1.148E-41)
            r0.inputType = r5
            goto Le6
        Le0:
            if (r6 != r10) goto Le6
            r5 = r5 | 16384(0x4000, float:2.2959E-41)
            r0.inputType = r5
        Le6:
            boolean r1 = r1.f3150c
            if (r1 == 0) goto Lf2
            int r1 = r0.inputType
            r5 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 | r5
            r0.inputType = r1
        Lf2:
            int r1 = p507z1.W.f86328c
            r1 = 32
            long r5 = r23 >> r1
            int r1 = (int) r5
            r0.initialSelStart = r1
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r23 & r5
            int r1 = (int) r5
            r0.initialSelEnd = r1
            r1 = r22
            r0.setInitialSurroundingSubText(r1, r8)
            if (r2 == 0) goto L10e
            r0.contentMimeTypes = r2
        L10e:
            int r1 = r0.imeOptions
            r2 = 33554432(0x2000000, float:9.403955E-38)
            r1 = r1 | r2
            r0.imeOptions = r1
            boolean r1 = p192j0.d.f59979a
            if (r1 == 0) goto L165
            if (r13 != r7) goto L11c
            goto L165
        L11c:
            if (r13 != r4) goto L11f
            goto L165
        L11f:
            p508z2.a.a(r0, r3)
            java.lang.Class r14 = p007a5.f.a()
            java.lang.Class r15 = p104ee.l.b()
            java.lang.Class r16 = p007a5.g.a()
            java.lang.Class r17 = p007a5.h.a()
            java.lang.Class r18 = p104ee.m.b()
            java.lang.Class r19 = p104ee.n.b()
            java.lang.Class r20 = p104ee.o.a()
            java.lang.Class[] r1 = new java.lang.Class[]{r14, r15, r16, r17, r18, r19, r20}
            java.util.List r1 = p042bi.o.t(r1)
            V0.F.b(r0, r1)
            java.lang.Class r1 = p007a5.f.a()
            java.lang.Class r2 = p104ee.l.b()
            java.lang.Class r3 = p007a5.g.a()
            java.lang.Class r4 = p007a5.h.a()
            java.lang.Class[] r1 = new java.lang.Class[]{r1, r2, r3, r4}
            java.util.Set r1 = p042bi.n.q0(r1)
            p233l0.F.a(r0, r1)
            return
        L165:
            p508z2.a.a(r0, r8)
            return
        L169:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Invalid Keyboard Type"
            r0.<init>(r1)
            throw r0
        L171:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "invalid ImeAction"
            r0.<init>(r1)
            throw r0
    }
}
