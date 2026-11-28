package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u1 extends p291o1.AbstractC5575m implements p291o1.r {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final K.C1542k f9809Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final K.C1535g0 f9810T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public android.graphics.RenderNode f9811U;

    public u1(p173i1.T r1, K.C1542k r2, K.C1535g0 r3) {
            r0 = this;
            r0.<init>()
            r0.f9809Q = r2
            r0.f9810T = r3
            r0.r2(r1)
            return
    }

    public static boolean u2(float r1, android.widget.EdgeEffect r2, android.graphics.RecordingCanvas r3) {
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto La
            boolean r1 = r2.draw(r3)
            return r1
        La:
            int r0 = r3.save()
            r3.rotate(r1)
            boolean r1 = r2.draw(r3)
            r3.restoreToCount(r0)
            return r1
    }

    @Override // p291o1.r
    public final void i(p291o1.H r23) {
            r22 = this;
            r0 = r22
            r1 = r23
            X0.a r2 = r1.f66522a
            long r3 = r2.c()
            K.k r5 = r0.f9809Q
            r5.l(r3)
            X0.a$b r3 = r2.f25367b
            V0.x r3 = r3.a()
            android.graphics.Canvas r3 = V0.C2537c.b(r3)
            z0.C0 r4 = r5.f9714d
            r4.getValue()
            long r6 = r2.c()
            boolean r4 = U0.f.e(r6)
            if (r4 == 0) goto L2c
            r1.Z1()
            return
        L2c:
            boolean r4 = r3.isHardwareAccelerated()
            K.g0 r6 = r0.f9810T
            if (r4 != 0) goto L70
            android.widget.EdgeEffect r0 = r6.f9680d
            if (r0 == 0) goto L3b
            r0.finish()
        L3b:
            android.widget.EdgeEffect r0 = r6.f9681e
            if (r0 == 0) goto L42
            r0.finish()
        L42:
            android.widget.EdgeEffect r0 = r6.f9682f
            if (r0 == 0) goto L49
            r0.finish()
        L49:
            android.widget.EdgeEffect r0 = r6.f9683g
            if (r0 == 0) goto L50
            r0.finish()
        L50:
            android.widget.EdgeEffect r0 = r6.f9684h
            if (r0 == 0) goto L57
            r0.finish()
        L57:
            android.widget.EdgeEffect r0 = r6.f9685i
            if (r0 == 0) goto L5e
            r0.finish()
        L5e:
            android.widget.EdgeEffect r0 = r6.f9686j
            if (r0 == 0) goto L65
            r0.finish()
        L65:
            android.widget.EdgeEffect r0 = r6.f9687k
            if (r0 == 0) goto L6c
            r0.finish()
        L6c:
            r1.Z1()
            return
        L70:
            float r4 = K.X.f9558a
            float r4 = r1.A1(r4)
            android.widget.EdgeEffect r7 = r6.f9680d
            boolean r7 = K.C1535g0.f(r7)
            r8 = 1
            r9 = 0
            if (r7 != 0) goto L9b
            android.widget.EdgeEffect r7 = r6.f9684h
            boolean r7 = K.C1535g0.g(r7)
            if (r7 != 0) goto L9b
            android.widget.EdgeEffect r7 = r6.f9681e
            boolean r7 = K.C1535g0.f(r7)
            if (r7 != 0) goto L9b
            android.widget.EdgeEffect r7 = r6.f9685i
            boolean r7 = K.C1535g0.g(r7)
            if (r7 == 0) goto L99
            goto L9b
        L99:
            r7 = r9
            goto L9c
        L9b:
            r7 = r8
        L9c:
            android.widget.EdgeEffect r10 = r6.f9682f
            boolean r10 = K.C1535g0.f(r10)
            if (r10 != 0) goto Lbf
            android.widget.EdgeEffect r10 = r6.f9686j
            boolean r10 = K.C1535g0.g(r10)
            if (r10 != 0) goto Lbf
            android.widget.EdgeEffect r10 = r6.f9683g
            boolean r10 = K.C1535g0.f(r10)
            if (r10 != 0) goto Lbf
            android.widget.EdgeEffect r10 = r6.f9687k
            boolean r10 = K.C1535g0.g(r10)
            if (r10 == 0) goto Lbd
            goto Lbf
        Lbd:
            r10 = r9
            goto Lc0
        Lbf:
            r10 = r8
        Lc0:
            if (r7 == 0) goto Ld4
            if (r10 == 0) goto Ld4
            android.graphics.RenderNode r11 = r0.v2()
            int r12 = r3.getWidth()
            int r13 = r3.getHeight()
            r11.setPosition(r9, r9, r12, r13)
            goto L105
        Ld4:
            if (r7 == 0) goto Led
            android.graphics.RenderNode r11 = r0.v2()
            int r12 = r3.getWidth()
            int r13 = p347qi.a.b(r4)
            int r13 = r13 * 2
            int r13 = r13 + r12
            int r12 = r3.getHeight()
            r11.setPosition(r9, r9, r13, r12)
            goto L105
        Led:
            if (r10 == 0) goto L372
            android.graphics.RenderNode r11 = r0.v2()
            int r12 = r3.getWidth()
            int r13 = r3.getHeight()
            int r14 = p347qi.a.b(r4)
            int r14 = r14 * 2
            int r14 = r14 + r13
            r11.setPosition(r9, r9, r12, r14)
        L105:
            android.graphics.RenderNode r11 = r0.v2()
            android.graphics.RecordingCanvas r11 = r11.beginRecording()
            android.widget.EdgeEffect r12 = r6.f9686j
            boolean r12 = K.C1535g0.g(r12)
            r13 = 1119092736(0x42b40000, float:90.0)
            if (r12 == 0) goto L129
            android.widget.EdgeEffect r12 = r6.f9686j
            if (r12 != 0) goto L123
            O.D0 r12 = O.D0.Horizontal
            android.widget.EdgeEffect r12 = r6.a(r12)
            r6.f9686j = r12
        L123:
            u2(r13, r12, r11)
            r12.finish()
        L129:
            android.widget.EdgeEffect r12 = r6.f9682f
            boolean r12 = K.C1535g0.f(r12)
            r14 = 1132920832(0x43870000, float:270.0)
            r16 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r9 = 31
            if (r12 == 0) goto L179
            android.widget.EdgeEffect r12 = r6.c()
            boolean r18 = u2(r14, r12, r11)
            android.widget.EdgeEffect r13 = r6.f9682f
            boolean r13 = K.C1535g0.g(r13)
            if (r13 == 0) goto L17b
            long r19 = r5.b()
            long r14 = r19 & r16
            int r14 = (int) r14
            float r14 = java.lang.Float.intBitsToFloat(r14)
            android.widget.EdgeEffect r15 = r6.f9686j
            if (r15 != 0) goto L161
            O.D0 r15 = O.D0.Horizontal
            android.widget.EdgeEffect r15 = r6.a(r15)
            r6.f9686j = r15
        L161:
            int r13 = android.os.Build.VERSION.SDK_INT
            if (r13 < r9) goto L16a
            float r12 = K.C1561u.b(r12)
            goto L16b
        L16a:
            r12 = 0
        L16b:
            float r9 = (float) r8
            float r9 = r9 - r14
            r14 = 31
            if (r13 < r14) goto L175
            K.C1561u.c(r15, r12, r9)
            goto L17b
        L175:
            r15.onPull(r12, r9)
            goto L17b
        L179:
            r18 = 0
        L17b:
            android.widget.EdgeEffect r9 = r6.f9684h
            boolean r9 = K.C1535g0.g(r9)
            r12 = 1127481344(0x43340000, float:180.0)
            if (r9 == 0) goto L197
            android.widget.EdgeEffect r9 = r6.f9684h
            if (r9 != 0) goto L191
            O.D0 r9 = O.D0.Vertical
            android.widget.EdgeEffect r9 = r6.a(r9)
            r6.f9684h = r9
        L191:
            u2(r12, r9, r11)
            r9.finish()
        L197:
            android.widget.EdgeEffect r9 = r6.f9680d
            boolean r9 = K.C1535g0.f(r9)
            r13 = 32
            if (r9 == 0) goto L1ea
            android.widget.EdgeEffect r9 = r6.e()
            r14 = 0
            boolean r15 = u2(r14, r9, r11)
            if (r15 != 0) goto L1b2
            if (r18 == 0) goto L1af
            goto L1b2
        L1af:
            r18 = 0
            goto L1b4
        L1b2:
            r18 = r8
        L1b4:
            android.widget.EdgeEffect r14 = r6.f9680d
            boolean r14 = K.C1535g0.g(r14)
            if (r14 == 0) goto L1ea
            long r14 = r5.b()
            long r14 = r14 >> r13
            int r14 = (int) r14
            float r14 = java.lang.Float.intBitsToFloat(r14)
            android.widget.EdgeEffect r15 = r6.f9684h
            if (r15 != 0) goto L1d2
            O.D0 r15 = O.D0.Vertical
            android.widget.EdgeEffect r15 = r6.a(r15)
            r6.f9684h = r15
        L1d2:
            r21 = r13
            int r13 = android.os.Build.VERSION.SDK_INT
            r8 = 31
            if (r13 < r8) goto L1df
            float r9 = K.C1561u.b(r9)
            goto L1e0
        L1df:
            r9 = 0
        L1e0:
            if (r13 < r8) goto L1e6
            K.C1561u.c(r15, r9, r14)
            goto L1ec
        L1e6:
            r15.onPull(r9, r14)
            goto L1ec
        L1ea:
            r21 = r13
        L1ec:
            android.widget.EdgeEffect r8 = r6.f9687k
            boolean r8 = K.C1535g0.g(r8)
            if (r8 == 0) goto L208
            android.widget.EdgeEffect r8 = r6.f9687k
            if (r8 != 0) goto L200
            O.D0 r8 = O.D0.Horizontal
            android.widget.EdgeEffect r8 = r6.a(r8)
            r6.f9687k = r8
        L200:
            r13 = 1132920832(0x43870000, float:270.0)
            u2(r13, r8, r11)
            r8.finish()
        L208:
            android.widget.EdgeEffect r8 = r6.f9683g
            boolean r8 = K.C1535g0.f(r8)
            if (r8 == 0) goto L258
            android.widget.EdgeEffect r8 = r6.d()
            r9 = 1119092736(0x42b40000, float:90.0)
            boolean r9 = u2(r9, r8, r11)
            if (r9 != 0) goto L222
            if (r18 == 0) goto L21f
            goto L222
        L21f:
            r18 = 0
            goto L224
        L222:
            r18 = 1
        L224:
            android.widget.EdgeEffect r9 = r6.f9683g
            boolean r9 = K.C1535g0.g(r9)
            if (r9 == 0) goto L258
            long r13 = r5.b()
            long r13 = r13 & r16
            int r9 = (int) r13
            float r9 = java.lang.Float.intBitsToFloat(r9)
            android.widget.EdgeEffect r13 = r6.f9687k
            if (r13 != 0) goto L243
            O.D0 r13 = O.D0.Horizontal
            android.widget.EdgeEffect r13 = r6.a(r13)
            r6.f9687k = r13
        L243:
            int r14 = android.os.Build.VERSION.SDK_INT
            r15 = 31
            if (r14 < r15) goto L24e
            float r8 = K.C1561u.b(r8)
            goto L24f
        L24e:
            r8 = 0
        L24f:
            if (r14 < r15) goto L255
            K.C1561u.c(r13, r8, r9)
            goto L258
        L255:
            r13.onPull(r8, r9)
        L258:
            android.widget.EdgeEffect r8 = r6.f9685i
            boolean r8 = K.C1535g0.g(r8)
            if (r8 == 0) goto L274
            android.widget.EdgeEffect r8 = r6.f9685i
            if (r8 != 0) goto L26c
            O.D0 r8 = O.D0.Vertical
            android.widget.EdgeEffect r8 = r6.a(r8)
            r6.f9685i = r8
        L26c:
            r14 = 0
            u2(r14, r8, r11)
            r8.finish()
            goto L275
        L274:
            r14 = 0
        L275:
            android.widget.EdgeEffect r8 = r6.f9681e
            boolean r8 = K.C1535g0.f(r8)
            if (r8 == 0) goto L2c7
            android.widget.EdgeEffect r8 = r6.b()
            boolean r9 = u2(r12, r8, r11)
            if (r9 != 0) goto L28c
            if (r18 == 0) goto L28a
            goto L28c
        L28a:
            r9 = 0
            goto L28d
        L28c:
            r9 = 1
        L28d:
            android.widget.EdgeEffect r12 = r6.f9681e
            boolean r12 = K.C1535g0.g(r12)
            if (r12 == 0) goto L2c5
            long r12 = r5.b()
            long r12 = r12 >> r21
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            android.widget.EdgeEffect r13 = r6.f9685i
            if (r13 != 0) goto L2ac
            O.D0 r13 = O.D0.Vertical
            android.widget.EdgeEffect r13 = r6.a(r13)
            r6.f9685i = r13
        L2ac:
            int r6 = android.os.Build.VERSION.SDK_INT
            r15 = 31
            if (r6 < r15) goto L2b8
            float r8 = K.C1561u.b(r8)
        L2b6:
            r14 = 1
            goto L2ba
        L2b8:
            r8 = r14
            goto L2b6
        L2ba:
            float r14 = (float) r14
            float r14 = r14 - r12
            if (r6 < r15) goto L2c2
            K.C1561u.c(r13, r8, r14)
            goto L2c5
        L2c2:
            r13.onPull(r8, r14)
        L2c5:
            r18 = r9
        L2c7:
            if (r18 == 0) goto L2cc
            r5.c()
        L2cc:
            if (r10 == 0) goto L2d0
            r14 = 0
            goto L2d1
        L2d0:
            r14 = r4
        L2d1:
            if (r7 == 0) goto L2d4
            r4 = 0
        L2d4:
            O1.n r5 = r1.getLayoutDirection()
            V0.b r6 = V0.C2537c.a(r11)
            long r7 = r2.c()
            X0.a$b r9 = r2.f25367b
            O1.c r9 = r9.b()
            X0.a$b r10 = r2.f25367b
            O1.n r10 = r10.c()
            X0.a$b r11 = r2.f25367b
            V0.x r11 = r11.a()
            X0.a$b r12 = r2.f25367b
            long r12 = r12.d()
            X0.a$b r15 = r2.f25367b
            r16 = r3
            Y0.e r3 = r15.f25375b
            r15.f(r1)
            r15.g(r5)
            r15.e(r6)
            r15.h(r7)
            r5 = 0
            r15.f25375b = r5
            r6.save()
            X0.a$b r5 = r2.f25367b     // Catch: java.lang.Throwable -> L351
            X0.b r5 = r5.f25374a     // Catch: java.lang.Throwable -> L351
            r5.a(r14, r4)     // Catch: java.lang.Throwable -> L351
            r1.Z1()     // Catch: java.lang.Throwable -> L353
            X0.a$b r1 = r2.f25367b     // Catch: java.lang.Throwable -> L351
            X0.b r1 = r1.f25374a     // Catch: java.lang.Throwable -> L351
            float r5 = -r14
            float r4 = -r4
            r1.a(r5, r4)     // Catch: java.lang.Throwable -> L351
            r6.g()
            X0.a$b r1 = r2.f25367b
            r1.f(r9)
            r1.g(r10)
            r1.e(r11)
            r1.h(r12)
            r1.f25375b = r3
            android.graphics.RenderNode r1 = r0.v2()
            r1.endRecording()
            int r1 = r16.save()
            r2 = r16
            r2.translate(r5, r4)
            android.graphics.RenderNode r0 = r0.v2()
            r2.drawRenderNode(r0)
            r2.restoreToCount(r1)
            return
        L351:
            r0 = move-exception
            goto L35e
        L353:
            r0 = move-exception
            X0.a$b r1 = r2.f25367b     // Catch: java.lang.Throwable -> L351
            X0.b r1 = r1.f25374a     // Catch: java.lang.Throwable -> L351
            float r5 = -r14
            float r4 = -r4
            r1.a(r5, r4)     // Catch: java.lang.Throwable -> L351
            throw r0     // Catch: java.lang.Throwable -> L351
        L35e:
            r6.g()
            X0.a$b r1 = r2.f25367b
            r1.f(r9)
            r1.g(r10)
            r1.e(r11)
            r1.h(r12)
            r1.f25375b = r3
            throw r0
        L372:
            r1.Z1()
            return
    }

    public final android.graphics.RenderNode v2() {
            r2 = this;
            android.graphics.RenderNode r0 = r2.f9811U
            if (r0 != 0) goto Ld
            android.graphics.RenderNode r0 = new android.graphics.RenderNode
            java.lang.String r1 = "AndroidEdgeEffectOverscrollEffect"
            r0.<init>(r1)
            r2.f9811U = r0
        Ld:
            return r0
    }
}
