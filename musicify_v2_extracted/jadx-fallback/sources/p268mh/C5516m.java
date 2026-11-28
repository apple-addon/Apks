package p268mh;

/* JADX INFO: renamed from: mh.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5516m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object f65592a = null;

    static {
            L0.m r0 = new L0.m
            r1 = 6
            r0.<init>(r1)
            ai.m r1 = p020ai.m.NONE
            ai.k r0 = p020ai.l.a(r1, r0)
            p268mh.C5516m.f65592a = r0
            return
    }

    public static float a(p268mh.C5514k r3) {
            float r0 = f(r3)
            java.lang.String r1 = "$this$calculateInputScaleFactor"
            kotlin.jvm.internal.l.g(r3, r1)
            mh.p r1 = r3.f65567T
            mh.p$c r2 = p268mh.InterfaceC5519p.c.f65595a
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 == 0) goto L14
            goto L2d
        L14:
            boolean r2 = r1 instanceof p268mh.InterfaceC5519p.b
            if (r2 == 0) goto L1d
            mh.p$b r1 = (p268mh.InterfaceC5519p.b) r1
            float r3 = r1.f65594a
            return r3
        L1d:
            mh.p$a r2 = p268mh.InterfaceC5519p.a.f65593a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L3b
            r1 = 7
            float r1 = (float) r1
            int r0 = O1.f.a(r0, r1)
            if (r0 >= 0) goto L30
        L2d:
            r3 = 1065353216(0x3f800000, float:1.0)
            return r3
        L30:
            mh.q$a r3 = r3.f65582i0
            if (r3 == 0) goto L37
            r3 = 1056964608(0x3f000000, float:0.5)
            return r3
        L37:
            r3 = 1051374440(0x3eaab368, float:0.3334)
            return r3
        L3b:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
    }

    public static final V0.b0 b(p268mh.C5514k r23, p268mh.G r24) {
            r0 = r23
            r1 = r24
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.Object r2 = p268mh.C5516m.f65592a
            java.lang.Object r3 = r2.getValue()
            mh.W r3 = (p268mh.W) r3
            java.util.LinkedHashMap r3 = r3.f65544b
            java.lang.Object r3 = r3.get(r1)
            mh.e r3 = (p268mh.C5508e) r3
            if (r3 == 0) goto L24
            long r5 = java.lang.System.currentTimeMillis()
            r3.f65553b = r5
            V r3 = r3.f65552a
            goto L25
        L24:
            r3 = 0
        L25:
            V0.b0 r3 = (V0.b0) r3
            if (r3 == 0) goto L2a
            return r3
        L2a:
            java.lang.Object r3 = p268mh.J.f65493a
            int r3 = android.os.Build.VERSION.SDK_INT
            r5 = 31
            if (r3 >= r5) goto L36
            r0 = 0
            r11 = 0
            goto L252
        L36:
            float r5 = r1.f65483a
            float r6 = r1.f65485c
            float r5 = r5 * r6
            r7 = 0
            float r7 = (float) r7
            int r8 = O1.f.a(r5, r7)
            if (r8 < 0) goto L272
            long r8 = r1.f65486d
            long r8 = U0.f.f(r8, r6)
            r10 = 32
            long r11 = r8 >> r10
            int r11 = (int) r11
            float r11 = java.lang.Float.intBitsToFloat(r11)
            double r11 = (double) r11
            double r11 = java.lang.Math.ceil(r11)
            float r11 = (float) r11
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r12
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            double r8 = (double) r8
            double r8 = java.lang.Math.ceil(r8)
            float r8 = (float) r8
            int r9 = java.lang.Float.floatToRawIntBits(r11)
            long r14 = (long) r9
            int r8 = java.lang.Float.floatToRawIntBits(r8)
            long r8 = (long) r8
            long r14 = r14 << r10
            long r8 = r8 & r12
            long r8 = r8 | r14
            long r14 = r1.f65487e
            long r14 = U0.c.g(r14, r6)
            r6 = r10
            long r10 = r14 >> r6
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            int r10 = p347qi.a.b(r10)
            float r10 = (float) r10
            long r14 = r14 & r12
            int r11 = (int) r14
            float r11 = java.lang.Float.intBitsToFloat(r11)
            int r11 = p347qi.a.b(r11)
            float r11 = (float) r11
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r14 = (long) r10
            int r10 = java.lang.Float.floatToRawIntBits(r11)
            long r10 = (long) r10
            long r14 = r14 << r6
            long r10 = r10 & r12
            long r17 = r14 | r10
            mh.q r6 = r1.f65491i
            if (r6 == 0) goto Lbb
            V0.v r6 = p268mh.C5509f.a(r6)
            if (r6 == 0) goto Lbb
            boolean r10 = r6 instanceof V0.d0
            if (r10 == 0) goto Lb7
            V0.d0 r6 = (V0.d0) r6
            android.graphics.Shader r6 = r6.b(r8)
            goto Lb8
        Lb7:
            r6 = 0
        Lb8:
            r21 = r6
            goto Lbd
        Lbb:
            r21 = 0
        Lbd:
            int r6 = O1.f.a(r5, r7)
            if (r6 > 0) goto Lcb
            android.graphics.RenderEffect r3 = J3.C1357p0.a()
            r6 = r8
            r8 = r17
            goto L112
        Lcb:
            r6 = 33
            if (r3 < r6) goto Lf9
            if (r21 == 0) goto Lf9
            z0.E1 r3 = p312p1.C5675o0.f67966h
            java.lang.Object r3 = p291o1.C5567i.a(r0, r3)
            O1.c r3 = (O1.c) r3
            float r16 = r3.A1(r5)
            r22 = 0
            r19 = r8
            android.graphics.RenderEffect r3 = p268mh.J.b(r16, r17, r19, r21, r22)
            r22 = 1
            android.graphics.RenderEffect r5 = p268mh.J.b(r16, r17, r19, r21, r22)
            r8 = r17
            r6 = r19
            android.graphics.RenderEffect r3 = A1.k.b(r5, r3)
            java.lang.String r5 = "createChainEffect(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            goto L112
        Lf9:
            r6 = r8
            r8 = r17
            z0.E1 r3 = p312p1.C5675o0.f67966h     // Catch: java.lang.IllegalArgumentException -> L25f
            java.lang.Object r3 = p291o1.C5567i.a(r0, r3)     // Catch: java.lang.IllegalArgumentException -> L25f
            O1.c r3 = (O1.c) r3     // Catch: java.lang.IllegalArgumentException -> L25f
            float r3 = r3.A1(r5)     // Catch: java.lang.IllegalArgumentException -> L25f
            int r10 = r1.f65492j     // Catch: java.lang.IllegalArgumentException -> L25f
            android.graphics.Shader$TileMode r10 = V0.C2550p.a(r10)     // Catch: java.lang.IllegalArgumentException -> L25f
            android.graphics.RenderEffect r3 = J3.C1359q0.a(r3, r3, r10)     // Catch: java.lang.IllegalArgumentException -> L25f
        L112:
            kotlin.jvm.internal.l.d(r3)
            z0.E1 r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = p291o1.C5567i.a(r0, r5)
            android.content.Context r0 = (android.content.Context) r0
            float r5 = r1.f65484b
            r10 = 1000593162(0x3ba3d70a, float:0.005)
            int r11 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r11 < 0) goto L152
            android.graphics.BitmapShader r11 = new android.graphics.BitmapShader
            android.graphics.Bitmap r0 = p268mh.J.c(r5, r0)
            android.graphics.Shader$TileMode r5 = android.graphics.Shader.TileMode.REPEAT
            r11.<init>(r0, r5, r5)
            if (r21 == 0) goto L142
            android.graphics.RenderEffect r0 = J3.C1345j0.a(r21)
            android.graphics.RenderEffect r5 = C3.W.a(r11)
            android.graphics.BlendMode r11 = android.graphics.BlendMode.SRC_IN
            android.graphics.RenderEffect r0 = A1.j.c(r0, r5)
            goto L146
        L142:
            android.graphics.RenderEffect r0 = C3.W.a(r11)
        L146:
            kotlin.jvm.internal.l.d(r0)
            android.graphics.BlendMode r5 = android.graphics.BlendMode.DST_ATOP
            android.graphics.RenderEffect r3 = J3.C1347k0.a(r0, r3)
            kotlin.jvm.internal.l.d(r3)
        L152:
            java.util.List<mh.z> r0 = r1.f65488f
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L15a:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L22a
            java.lang.Object r5 = r0.next()
            mh.z r5 = (p268mh.z) r5
            boolean r11 = r5.a()
            if (r11 != 0) goto L16f
            r23 = r10
            goto L1ca
        L16f:
            V0.v r11 = r5.f65623c
            if (r11 == 0) goto L17e
            boolean r12 = r11 instanceof V0.d0
            if (r12 == 0) goto L17e
            V0.d0 r11 = (V0.d0) r11
            android.graphics.Shader r11 = r11.b(r6)
            goto L17f
        L17e:
            r11 = 0
        L17f:
            float r12 = r1.f65489g
            r13 = 1065353216(0x3f800000, float:1.0)
            int r14 = r5.f65622b
            if (r11 == 0) goto L1d5
            int r5 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r5 < 0) goto L192
            android.graphics.RenderEffect r5 = J3.C1345j0.a(r11)
            r23 = r10
            goto L1ae
        L192:
            android.graphics.BlendModeColorFilter r5 = new android.graphics.BlendModeColorFilter
            r23 = r10
            r15 = r11
            long r10 = V0.C2558y.f23309g
            long r10 = V0.C2558y.b(r10, r12)
            int r10 = F3.m.L(r10)
            android.graphics.BlendMode r11 = android.graphics.BlendMode.SRC_IN
            r5.<init>(r10, r11)
            android.graphics.RenderEffect r10 = J3.C1345j0.a(r15)
            android.graphics.RenderEffect r5 = A1.i.a(r5, r10)
        L1ae:
            kotlin.jvm.internal.l.d(r5)
            if (r21 == 0) goto L1cc
            android.graphics.RenderEffect r10 = J3.C1345j0.a(r21)
            android.graphics.BlendMode r11 = android.graphics.BlendMode.SRC_IN
            android.graphics.RenderEffect r5 = A1.j.c(r10, r5)
            java.lang.String r10 = "createBlendModeEffect(...)"
            kotlin.jvm.internal.l.f(r5, r10)
            android.graphics.BlendMode r10 = Ei.N.i(r14)
            android.graphics.RenderEffect r3 = p268mh.J.a(r3, r5, r10, r8)
        L1ca:
            r11 = 0
            goto L226
        L1cc:
            android.graphics.BlendMode r10 = Ei.N.i(r14)
            android.graphics.RenderEffect r3 = p268mh.J.a(r3, r5, r10, r8)
            goto L1ca
        L1d5:
            r23 = r10
            int r10 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            r11 = 0
            long r4 = r5.f65621a
            if (r10 >= 0) goto L1e7
            float r10 = V0.C2558y.d(r4)
            float r10 = r10 * r12
            long r4 = V0.C2558y.b(r4, r10)
        L1e7:
            float r10 = V0.C2558y.d(r4)
            int r10 = (r10 > r23 ? 1 : (r10 == r23 ? 0 : -1))
            if (r10 < 0) goto L226
            if (r21 == 0) goto L212
            android.graphics.BlendModeColorFilter r10 = new android.graphics.BlendModeColorFilter
            int r4 = F3.m.L(r4)
            android.graphics.BlendMode r5 = android.graphics.BlendMode.SRC_IN
            r10.<init>(r4, r5)
            android.graphics.RenderEffect r4 = J3.C1345j0.a(r21)
            android.graphics.RenderEffect r4 = A1.i.a(r10, r4)
            java.lang.String r5 = "createColorFilterEffect(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            android.graphics.BlendMode r5 = Ei.N.i(r14)
            android.graphics.RenderEffect r3 = p268mh.J.a(r3, r4, r5, r8)
            goto L226
        L212:
            android.graphics.BlendModeColorFilter r10 = new android.graphics.BlendModeColorFilter
            int r4 = F3.m.L(r4)
            android.graphics.BlendMode r5 = Ei.N.i(r14)
            r10.<init>(r4, r5)
            android.graphics.RenderEffect r3 = A1.i.a(r10, r3)
            kotlin.jvm.internal.l.d(r3)
        L226:
            r10 = r23
            goto L15a
        L22a:
            r11 = 0
            android.graphics.BlendMode r0 = android.graphics.BlendMode.DST_IN
            V0.v r4 = r1.f65490h
            if (r4 == 0) goto L24d
            boolean r5 = r4 instanceof V0.d0
            if (r5 == 0) goto L23c
            V0.d0 r4 = (V0.d0) r4
            android.graphics.Shader r4 = r4.b(r6)
            goto L23d
        L23c:
            r4 = r11
        L23d:
            if (r4 != 0) goto L240
            goto L24d
        L240:
            android.graphics.RenderEffect r4 = J3.C1345j0.a(r4)
            java.lang.String r5 = "createShaderEffect(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            android.graphics.RenderEffect r3 = p268mh.J.a(r3, r4, r0, r8)
        L24d:
            V0.n r0 = new V0.n
            r0.<init>(r3)
        L252:
            if (r0 == 0) goto L25e
            java.lang.Object r2 = r2.getValue()
            mh.W r2 = (p268mh.W) r2
            r2.a(r1, r0)
            return r0
        L25e:
            return r11
        L25f:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = O1.f.g(r5)
            java.lang.String r3 = "Error whilst calling RenderEffect.createBlurEffect. This is likely because this device does not support a blur radius of "
            java.lang.String r4 = "dp"
            java.lang.String r2 = F9.j.c(r3, r2, r4)
            r1.<init>(r2, r0)
            throw r1
        L272:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "blurRadius needs to be equal or greater than 0.dp"
            r0.<init>(r1)
            throw r0
    }

    public static V0.b0 c(p268mh.C5514k r16, float r17, V0.AbstractC2555v r18, p268mh.InterfaceC5520q.a r19, int r20) {
            r0 = r16
            r1 = r20
            float r4 = a(r0)
            r2 = r1 & 2
            r3 = 0
            if (r2 == 0) goto L1a
            float r2 = f(r0)
            boolean r5 = java.lang.Float.isNaN(r2)
            if (r5 != 0) goto L18
            goto L1c
        L18:
            float r2 = (float) r3
            goto L1c
        L1a:
            r2 = r17
        L1c:
            r5 = r1 & 4
            r6 = 0
            if (r5 == 0) goto L26
            float r5 = g(r0)
            goto L27
        L26:
            r5 = r6
        L27:
            r7 = r1 & 8
            r8 = 0
            if (r7 == 0) goto L32
            java.util.List r7 = h(r0)
            r9 = r7
            goto L33
        L32:
            r9 = r8
        L33:
            r7 = r1 & 16
            if (r7 == 0) goto L39
            r6 = 1065353216(0x3f800000, float:1.0)
        L39:
            r7 = r3
            r3 = r5
            r10 = r6
            long r5 = r0.f65573Z
            long r11 = r0.f65575b0
            r13 = r1 & 128(0x80, float:1.8E-43)
            if (r13 == 0) goto L49
            r0.getClass()
            r13 = r8
            goto L4b
        L49:
            r13 = r18
        L4b:
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L51
            r1 = r8
            goto L53
        L51:
            r1 = r19
        L53:
            V0.a0$a r14 = r0.f65587n0
            boolean r8 = kotlin.jvm.internal.l.c(r14, r8)
            if (r8 == 0) goto L5c
            r7 = 3
        L5c:
            java.lang.String r8 = "$this$getOrCreateRenderEffect"
            kotlin.jvm.internal.l.g(r0, r8)
            java.lang.String r8 = "tints"
            kotlin.jvm.internal.l.g(r9, r8)
            java.lang.String r8 = "HazeEffectNode-getOrCreateRenderEffect"
            p415u5.a.b(r8)
            r15 = r13
            r13 = r7
            r7 = r11
            r11 = r15
            r12 = r1
            mh.G r1 = new mh.G     // Catch: java.lang.Throwable -> L7d
            r1.<init>(r2, r3, r4, r5, r7, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L7d
            V0.b0 r0 = b(r0, r1)     // Catch: java.lang.Throwable -> L7d
            android.os.Trace.endSection()
            return r0
        L7d:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
    }

    public static final long d(p268mh.C5514k r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            long r0 = r5.f65578e0
            r2 = 16
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Le
            goto L12
        Le:
            mh.x r0 = r5.f65569V
            long r0 = r0.f65613a
        L12:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L17
            return r0
        L17:
            mh.x r5 = r5.f65568U
            long r0 = r5.f65613a
            return r0
    }

    public static final boolean e(p268mh.C5514k r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            mh.w r3 = r3.f65564L
            r0 = 1
            r1 = 0
            if (r3 == 0) goto L1b
            z0.C0 r3 = r3.f65611b
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != r0) goto L1a
            return r0
        L1a:
            return r1
        L1b:
            float r3 = p268mh.C5512i.f65561a
            int r3 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r3 < r2) goto L24
            return r0
        L24:
            return r1
    }

    public static final float f(p268mh.C5514k r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            float r0 = r2.f65576c0
            boolean r1 = java.lang.Float.isNaN(r0)
            if (r1 != 0) goto Le
            goto L12
        Le:
            mh.x r0 = r2.f65569V
            float r0 = r0.f65615c
        L12:
            boolean r1 = java.lang.Float.isNaN(r0)
            if (r1 != 0) goto L19
            return r0
        L19:
            mh.x r2 = r2.f65568U
            float r2 = r2.f65615c
            return r2
    }

    public static final float g(p268mh.C5514k r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            float r0 = r4.f65577d0
            r1 = 0
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r2 > 0) goto L13
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 > 0) goto L13
            goto L17
        L13:
            mh.x r0 = r4.f65569V
            float r0 = r0.f65616d
        L17:
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 > 0) goto L20
            int r1 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r1 > 0) goto L20
            return r0
        L20:
            mh.x r4 = r4.f65568U
            float r4 = r4.f65616d
            return r4
    }

    public static final java.util.List<p268mh.z> h(p268mh.C5514k r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.List<mh.z> r0 = r3.f65579f0
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r2 = 0
            if (r1 != 0) goto L12
            goto L13
        L12:
            r0 = r2
        L13:
            if (r0 != 0) goto L3a
            mh.x r0 = r3.f65569V
            java.util.List<mh.z> r0 = r0.f65614b
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L23
            goto L24
        L23:
            r0 = r2
        L24:
            if (r0 != 0) goto L3a
            mh.x r3 = r3.f65568U
            java.util.List<mh.z> r3 = r3.f65614b
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L34
            r2 = r3
        L34:
            if (r2 != 0) goto L39
            bi.x r3 = p042bi.x.f36258a
            return r3
        L39:
            return r2
        L3a:
            return r0
    }

    public static final boolean i(p268mh.C5514k r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            V0.a0$a r1 = r1.f65587n0
            if (r1 == 0) goto Lb
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }
}
