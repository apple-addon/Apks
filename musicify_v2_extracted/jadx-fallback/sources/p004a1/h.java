package p004a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends p004a1.l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p004a1.j f28660i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final V0.C2543i f28661j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public V0.C2556w f28662k;

    public h(p004a1.j r1, V0.U r2) {
            r0 = this;
            r0.<init>(r2)
            r0.f28660i = r1
            V0.i r1 = V0.C2544j.a()
            r0.f28661j = r1
            return
    }

    @Override // p004a1.l
    public final void a(X0.e r35, long r36, long r38, V0.C2545k r40) {
            r34 = this;
            r0 = r34
            r1 = r35
            r2 = r40
            a1.j r3 = r0.f28660i
            float r4 = r3.f28666a
            float r4 = r1.A1(r4)
            float r5 = r3.f28667b
            float r5 = r1.A1(r5)
            long r6 = r3.f28668c
            r3 = 32
            long r8 = r6 >> r3
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            float r8 = r1.A1(r8)
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r9
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r1 = r1.A1(r6)
            r7 = 1
            r13 = 0
            V0.i r14 = r0.f28661j
            r15 = 0
            if (r2 == 0) goto L15f
            r16 = r9
            long r9 = r36 >> r3
            int r9 = (int) r9
            float r9 = java.lang.Float.intBitsToFloat(r9)
            double r9 = (double) r9
            double r9 = java.lang.Math.ceil(r9)
            float r9 = (float) r9
            int r9 = (int) r9
            r18 = r3
            r10 = r4
            long r3 = r36 & r16
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            double r3 = (double) r3
            double r3 = java.lang.Math.ceil(r3)
            float r3 = (float) r3
            int r3 = (int) r3
            int r4 = (r5 > r15 ? 1 : (r5 == r15 ? 0 : -1))
            if (r4 <= 0) goto Laa
            U0.d r4 = r2.a()
            r35 = r15
            float r15 = r4.f21745a
            float r6 = r4.f21747c
            float r6 = r6 - r15
            float r15 = r4.f21748d
            float r4 = r4.f21746b
            float r15 = r15 - r4
            double r11 = (double) r6
            double r11 = java.lang.Math.ceil(r11)
            float r11 = (float) r11
            int r11 = (int) r11
            r12 = r5
            double r4 = (double) r15
            double r4 = java.lang.Math.ceil(r4)
            float r4 = (float) r4
            int r4 = (int) r4
            V0.g r5 = com.apple.android.music.library3.librarypin.o.b(r11, r4, r7)
            V0.b r4 = p242la.C5335f0.b(r5)
            r4.o(r2, r14)
            r25 = 1
            r21 = 0
            r22 = 0
            r20 = r4
            r23 = r6
            r24 = r15
            r20.f(r21, r22, r23, r24, r25)
            r6 = r20
            r4 = 5
            r11 = 0
            p004a1.b.a(r14, r11, r13, r4)
            r11 = 1073741824(0x40000000, float:2.0)
            float r11 = r11 * r12
            r14.p(r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            r6.o(r2, r14)
            goto Lad
        Laa:
            r35 = r15
            r5 = r13
        Lad:
            double r11 = (double) r10
            double r11 = java.lang.Math.ceil(r11)
            float r6 = (float) r11
            int r6 = (int) r6
            int r6 = r6 * 2
            int r9 = r9 + r6
            int r3 = r3 + r6
            V0.g r3 = com.apple.android.music.library3.librarypin.o.b(r9, r3, r7)
            V0.b r6 = p242la.C5335f0.b(r3)
            android.graphics.Bitmap r7 = r3.f23254a
            if (r5 == 0) goto L113
            int r2 = r7.getWidth()
            float r2 = (float) r2
            int r7 = r7.getHeight()
            float r7 = (float) r7
            r9 = 15
            r4 = 0
            p004a1.b.a(r14, r4, r13, r9)
            android.graphics.Canvas r4 = r6.f23214a
            android.graphics.Paint r9 = r14.f23273a
            r20 = 0
            r21 = 0
            r22 = r2
            r19 = r4
            r23 = r7
            r24 = r9
            r19.drawRect(r20, r21, r22, r23, r24)
            int r2 = java.lang.Float.floatToRawIntBits(r8)
            long r7 = (long) r2
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r1 = (long) r1
            long r7 = r7 << r18
            long r1 = r1 & r16
            long r1 = r1 | r7
            int r4 = (r10 > r35 ? 1 : (r10 == r35 ? 0 : -1))
            if (r4 <= 0) goto Lfe
            android.graphics.BlurMaskFilter r13 = p004a1.c.a(r10)
        Lfe:
            r4 = 9
            r7 = 11
            p004a1.b.a(r14, r7, r13, r4)
            r6.h(r5, r1, r14)
            android.graphics.BitmapShader r1 = Qd.b.c(r3)
            V0.w r2 = new V0.w
            r2.<init>(r1)
            goto L203
        L113:
            r6.save()
            r6.a(r8, r1)
            int r1 = (r10 > r35 ? 1 : (r10 == r35 ? 0 : -1))
            if (r1 <= 0) goto L125
            android.graphics.BlurMaskFilter r1 = p004a1.c.a(r10)
        L121:
            r4 = 0
            r5 = 11
            goto L127
        L125:
            r1 = r13
            goto L121
        L127:
            p004a1.b.a(r14, r4, r1, r5)
            r6.o(r2, r14)
            r6.g()
            int r1 = r7.getWidth()
            float r1 = (float) r1
            int r2 = r7.getHeight()
            float r2 = (float) r2
            r4 = 13
            p004a1.b.a(r14, r5, r13, r4)
            android.graphics.Canvas r4 = r6.f23214a
            android.graphics.Paint r5 = r14.f23273a
            r6 = 0
            r7 = 0
            r38 = r1
            r39 = r2
            r35 = r4
            r40 = r5
            r36 = r6
            r37 = r7
            r35.drawRect(r36, r37, r38, r39, r40)
            android.graphics.BitmapShader r1 = Qd.b.c(r3)
            V0.w r2 = new V0.w
            r2.<init>(r1)
            goto L203
        L15f:
            r18 = r3
            r12 = r5
            r16 = r9
            r35 = r15
            r10 = r4
            long r2 = r36 >> r18
            int r2 = (int) r2
            float r3 = java.lang.Float.intBitsToFloat(r2)
            double r5 = (double) r3
            double r5 = java.lang.Math.ceil(r5)
            float r3 = (float) r5
            int r3 = (int) r3
            long r5 = r36 & r16
            int r5 = (int) r5
            float r6 = java.lang.Float.intBitsToFloat(r5)
            r9 = r5
            double r4 = (double) r6
            double r4 = java.lang.Math.ceil(r4)
            float r4 = (float) r4
            int r4 = (int) r4
            V0.g r3 = com.apple.android.music.library3.librarypin.o.b(r3, r4, r7)
            V0.b r4 = p242la.C5335f0.b(r3)
            float r5 = r8 + r12
            float r6 = r1 + r12
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r2 = r2 + r8
            float r2 = r2 - r12
            float r29 = java.lang.Math.max(r5, r2)
            float r2 = java.lang.Float.intBitsToFloat(r9)
            float r2 = r2 + r1
            float r2 = r2 - r12
            float r30 = java.lang.Math.max(r6, r2)
            long r1 = r38 >> r18
            int r1 = (int) r1
            float r31 = java.lang.Float.intBitsToFloat(r1)
            long r1 = r38 & r16
            int r1 = (int) r1
            float r32 = java.lang.Float.intBitsToFloat(r1)
            int r1 = (r10 > r35 ? 1 : (r10 == r35 ? 0 : -1))
            if (r1 <= 0) goto L1be
            android.graphics.BlurMaskFilter r1 = p004a1.c.a(r10)
        L1ba:
            r7 = 11
            r11 = 0
            goto L1c0
        L1be:
            r1 = r13
            goto L1ba
        L1c0:
            p004a1.b.a(r14, r11, r1, r7)
            android.graphics.Canvas r1 = r4.f23214a
            android.graphics.Paint r2 = r14.f23273a
            r26 = r1
            r33 = r2
            r27 = r5
            r28 = r6
            r26.drawRoundRect(r27, r28, r29, r30, r31, r32, r33)
            android.graphics.Bitmap r1 = r3.f23254a
            int r2 = r1.getWidth()
            float r2 = (float) r2
            int r1 = r1.getHeight()
            float r1 = (float) r1
            r5 = 13
            r7 = 11
            p004a1.b.a(r14, r7, r13, r5)
            android.graphics.Canvas r4 = r4.f23214a
            android.graphics.Paint r5 = r14.f23273a
            r6 = 0
            r7 = 0
            r39 = r1
            r38 = r2
            r35 = r4
            r40 = r5
            r36 = r6
            r37 = r7
            r35.drawRect(r36, r37, r38, r39, r40)
            android.graphics.BitmapShader r1 = Qd.b.c(r3)
            V0.w r2 = new V0.w
            r2.<init>(r1)
        L203:
            r0.f28662k = r2
            return
    }

    @Override // p004a1.l
    public final void c(X0.e r14, long r15, V0.C2545k r17, float r18, V0.C2559z r19, int r20) {
            r13 = this;
            V0.w r1 = r13.f28662k
            if (r1 == 0) goto L48
            a1.j r13 = r13.f28660i
            r13.getClass()
            if (r17 == 0) goto L1c
            r7 = 8
            r4 = 0
            r0 = r14
            r3 = r18
            r5 = r19
            r6 = r20
            r2 = r1
            r1 = r17
            X0.e.A(r0, r1, r2, r3, r4, r5, r6, r7)
            return
        L1c:
            r2 = 0
            r6 = r15
            boolean r0 = U0.a.a(r6, r2)
            if (r0 == 0) goto L37
            r4 = 0
            r7 = 0
            r2 = 0
            r10 = 22
            r0 = r14
            r6 = r18
            r8 = r19
            r9 = r20
            X0.e.J1(r0, r1, r2, r4, r6, r7, r8, r9, r10)
            return
        L37:
            r4 = 0
            r9 = 0
            r2 = 0
            int r11 = r13.f28669d
            r12 = 38
            r0 = r14
            r8 = r18
            r10 = r19
            X0.e.O1(r0, r1, r2, r4, r6, r8, r9, r10, r11, r12)
        L48:
            return
    }
}
