package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a0 {
    public static final void a(p308oi.a r8, Ta.AbstractC2383h r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            java.lang.String r0 = "alphaValue"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = -942279111(0xffffffffc7d5f639, float:-109548.445)
            z0.q r11 = r11.i(r0)
            boolean r0 = r11.O(r9)
            r1 = 32
            if (r0 == 0) goto L16
            r0 = r1
            goto L18
        L16:
            r0 = 16
        L18:
            r0 = r0 | r12
            boolean r2 = r11.e(r10)
            r3 = 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L23
            r2 = r3
            goto L25
        L23:
            r2 = 128(0x80, float:1.8E-43)
        L25:
            r0 = r0 | r2
            r2 = r0 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r2 != r4) goto L38
            boolean r2 = r11.j()
            if (r2 != 0) goto L33
            goto L38
        L33:
            r11.I()
            goto Lb3
        L38:
            r11.z0()
            r2 = r12 & 1
            if (r2 == 0) goto L49
            boolean r2 = r11.g0()
            if (r2 == 0) goto L46
            goto L49
        L46:
            r11.I()
        L49:
            r11.Z()
            O0.i$a r2 = O0.i.a.f14365a
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.d(r2, r4)
            r4 = 178020096(0xa9c5f00, float:1.5057989E-32)
            r11.P(r4)
            java.lang.Object r4 = r11.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r5) goto L6b
            Sb.j0 r4 = new Sb.j0
            r6 = 1
            r4.<init>(r8, r6)
            r11.t(r4)
        L6b:
            oi.l r4 = (p308oi.l) r4
            r6 = 0
            r11.Y(r6)
            O0.i r2 = V0.L.a(r2, r4)
            r4 = 178024523(0xa9c704b, float:1.5064493E-32)
            r11.P(r4)
            r4 = r0 & 112(0x70, float:1.57E-43)
            r7 = 1
            if (r4 != r1) goto L82
            r1 = r7
            goto L83
        L82:
            r1 = r6
        L83:
            r4 = r0 & 896(0x380, float:1.256E-42)
            r4 = r4 ^ 384(0x180, float:5.38E-43)
            if (r4 <= r3) goto L8f
            boolean r4 = r11.e(r10)
            if (r4 != 0) goto L95
        L8f:
            r0 = r0 & 384(0x180, float:5.38E-43)
            if (r0 != r3) goto L94
            goto L95
        L94:
            r7 = r6
        L95:
            r0 = r1 | r7
            java.lang.Object r1 = r11.A()
            if (r0 != 0) goto L9f
            if (r1 != r5) goto La7
        L9f:
            Ta.U r1 = new Ta.U
            r1.<init>(r9, r10)
            r11.t(r1)
        La7:
            oi.l r1 = (p308oi.l) r1
            r11.Y(r6)
            O0.i r0 = S0.l.b(r2, r1)
            S.C2076l.a(r0, r11, r6)
        Lb3:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto Lc0
            Ta.V r0 = new Ta.V
            r0.<init>(r8, r9, r10, r12)
            r11.f85921d = r0
        Lc0:
            return
    }

    public static void b(X0.c r18, long r19, float r21, long r22, boolean r24, X0.f r25, p308oi.l r26, U0.f r27, int r28) {
            r0 = r28
            r1 = r0 & 4
            if (r1 == 0) goto La
            r1 = 1135869952(0x43b40000, float:360.0)
            r6 = r1
            goto Lc
        La:
            r6 = r21
        Lc:
            r1 = r0 & 8
            if (r1 == 0) goto L14
            r1 = 0
            r8 = r1
            goto L16
        L14:
            r8 = r22
        L16:
            r1 = r0 & 32
            if (r1 == 0) goto L1e
            X0.i r1 = X0.i.f25382a
            r13 = r1
            goto L20
        L1e:
            r13 = r25
        L20:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L26
            r0 = 0
            goto L28
        L26:
            r0 = r27
        L28:
            java.lang.String r1 = "$this$colorBlob"
            r2 = r18
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "style"
            kotlin.jvm.internal.l.g(r13, r1)
            X0.a$b r1 = r2.E1()
            long r3 = r1.d()
            V0.x r5 = r1.a()
            r5.save()
            X0.b r5 = r1.f25374a     // Catch: java.lang.Throwable -> L7c
            r7 = r26
            r7.invoke(r5)     // Catch: java.lang.Throwable -> L7c
            r5 = 0
            r14 = 3
            if (r0 == 0) goto L67
            long r10 = r0.f21757a     // Catch: java.lang.Throwable -> L63
            r12 = 0
            r15 = 64
            r7 = r24
            r16 = r3
            r3 = r19
            X0.e.w1(r2, r3, r5, r6, r7, r8, r10, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L5f
        L5c:
            r2 = r16
            goto L78
        L5f:
            r0 = move-exception
        L60:
            r2 = r16
            goto L7e
        L63:
            r0 = move-exception
            r16 = r3
            goto L60
        L67:
            r16 = r3
            r12 = 0
            r15 = 96
            r10 = 0
            r2 = r18
            r3 = r19
            r7 = r24
            X0.e.w1(r2, r3, r5, r6, r7, r8, r10, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L5f
            goto L5c
        L78:
            H.C1151a.i(r1, r2)
            return
        L7c:
            r0 = move-exception
            r2 = r3
        L7e:
            H.C1151a.i(r1, r2)
            throw r0
    }

    public static final V0.C2548n c(float r2, android.graphics.Shader.TileMode r3) {
            java.lang.String r0 = "edgeTreatment"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = java.lang.Math.max(r0, r2)
            float r2 = java.lang.Math.max(r0, r2)
            android.graphics.RenderEffect r2 = J3.C1359q0.a(r1, r2, r3)
            java.lang.String r3 = "createBlurEffect(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            V0.n r3 = new V0.n
            r3.<init>(r2)
            return r3
    }

    public static final boolean d(com.apple.android.music.collection.mediaapi.viewmodel.j r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING
            if (r1 == r0) goto L14
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED
            if (r1 == r0) goto L14
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING
            if (r1 != r0) goto L12
            goto L14
        L12:
            r1 = 0
            return r1
        L14:
            r1 = 1
            return r1
    }

    public static final boolean e(com.apple.android.music.collection.mediaapi.viewmodel.j r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.IDLE
            if (r1 == r0) goto L1c
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.PRE_INPUT
            if (r1 == r0) goto L1c
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.LOADED
            if (r1 == r0) goto L1c
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING
            if (r1 == r0) goto L1c
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.ERROR
            if (r1 != r0) goto L1a
            goto L1c
        L1a:
            r1 = 0
            return r1
        L1c:
            r1 = 1
            return r1
    }

    public static final V0.b0 f(p308oi.a r4, O1.c r5, p506z0.InterfaceC6988n r6) {
            android.graphics.Shader$TileMode r0 = android.graphics.Shader.TileMode.CLAMP
            java.lang.String r1 = "blurDp"
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "density"
            kotlin.jvm.internal.l.g(r5, r1)
            r1 = 1880133564(0x70108fbc, float:1.7895842E29)
            r6.P(r1)
            z0.t0 r4 = C4.f.j(r4, r6)
            r1 = 1520051212(0x5a9a240c, float:2.169339E16)
            r6.P(r1)
            boolean r1 = r6.O(r5)
            r2 = 1084227584(0x40a00000, float:5.0)
            boolean r2 = r6.d(r2)
            r1 = r1 | r2
            java.lang.Object r2 = r6.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != 0) goto L31
            if (r2 != r3) goto L3e
        L31:
            Ta.Y r1 = new Ta.Y
            r2 = 0
            r1.<init>(r5, r2, r4)
            z0.M r2 = C4.f.f(r1)
            r6.t(r2)
        L3e:
            z0.D1 r2 = (p506z0.D1) r2
            r6.J()
            java.lang.Object r4 = r2.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            r5 = 1520059389(0x5a9a43fd, float:2.171095E16)
            r6.P(r5)
            boolean r4 = r6.d(r4)
            java.lang.Object r5 = r6.A()
            if (r4 != 0) goto L5f
            if (r5 != r3) goto L70
        L5f:
            java.lang.Object r4 = r2.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            V0.n r5 = c(r4, r0)
            r6.t(r5)
        L70:
            V0.b0 r5 = (V0.b0) r5
            r6.J()
            r6.J()
            return r5
    }
}
