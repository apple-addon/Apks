package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object f65493a = null;

    static {
            O.H r0 = new O.H
            r1 = 6
            r0.<init>(r1)
            ai.m r1 = p020ai.m.NONE
            ai.k r0 = p020ai.l.a(r1, r0)
            p268mh.J.f65493a = r0
            return
    }

    public static final android.graphics.RenderEffect a(android.graphics.RenderEffect r4, android.graphics.RenderEffect r5, android.graphics.BlendMode r6, long r7) {
            r0 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r0 = r0 & r7
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L10
            goto L36
        L10:
            r0 = 0
            boolean r0 = U0.c.b(r7, r0)
            if (r0 == 0) goto L19
            goto L36
        L19:
            r0 = 32
            long r0 = r7 >> r0
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r1
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            android.graphics.RenderEffect r5 = J3.C1339g0.a(r0, r7, r5)
            java.lang.String r7 = "createOffsetEffect(...)"
            kotlin.jvm.internal.l.f(r5, r7)
        L36:
            android.graphics.RenderEffect r4 = J3.C1341h0.a(r4, r5, r6)
            java.lang.String r5 = "createBlendModeEffect(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    public static final android.graphics.RenderEffect b(float r6, long r7, long r9, android.graphics.Shader r11, boolean r12) {
            A1.g.b()
            if (r12 == 0) goto Le
            java.lang.Object r12 = p268mh.r.f65597a
            java.lang.Object r12 = r12.getValue()
            java.lang.String r12 = (java.lang.String) r12
            goto L16
        Le:
            java.lang.Object r12 = p268mh.r.f65598b
            java.lang.Object r12 = r12.getValue()
            java.lang.String r12 = (java.lang.String) r12
        L16:
            android.graphics.RuntimeShader r12 = p212k.m.a(r12)
            p268mh.H.a(r12, r6)
            r6 = 32
            long r0 = r7 >> r6
            int r0 = (int) r0
            float r1 = java.lang.Float.intBitsToFloat(r0)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r2
            int r7 = (int) r7
            float r8 = java.lang.Float.intBitsToFloat(r7)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            long r4 = r9 >> r6
            int r6 = (int) r4
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r6 = r6 + r0
            float r7 = java.lang.Float.intBitsToFloat(r7)
            long r9 = r9 & r2
            int r9 = (int) r9
            float r9 = java.lang.Float.intBitsToFloat(r9)
            float r9 = r9 + r7
            p268mh.I.a(r12, r1, r8, r6, r9)
            p212k.n.b(r12, r11)
            android.graphics.RenderEffect r6 = p212k.o.a(r12)
            java.lang.String r7 = "createRuntimeShaderEffect(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            return r6
    }

    public static android.graphics.Bitmap c(float r9, android.content.Context r10) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r10, r0)
            int r0 = java.lang.Float.floatToRawIntBits(r9)
            long r0 = (long) r0
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = java.lang.Float.floatToRawIntBits(r2)
            long r3 = (long) r3
            r5 = 32
            long r0 = r0 << r5
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            long r0 = r0 | r3
            java.lang.Object r3 = p268mh.J.f65493a
            java.lang.Object r4 = r3.getValue()
            mh.W r4 = (p268mh.W) r4
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            java.util.LinkedHashMap r4 = r4.f65544b
            java.lang.Object r4 = r4.get(r5)
            mh.e r4 = (p268mh.C5508e) r4
            if (r4 == 0) goto L3a
            long r5 = java.lang.System.currentTimeMillis()
            r4.f65553b = r5
            V r4 = r4.f65552a
            goto L3b
        L3a:
            r4 = 0
        L3b:
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
            if (r4 == 0) goto L46
            boolean r5 = r4.isRecycled()
            if (r5 != 0) goto L46
            return r4
        L46:
            android.content.res.Resources r10 = r10.getResources()
            r4 = 2131231933(0x7f0804bd, float:1.807996E38)
            android.graphics.Bitmap r10 = android.graphics.BitmapFactory.decodeResource(r10, r4)
            java.lang.String r4 = "decodeResource(...)"
            kotlin.jvm.internal.l.f(r10, r4)
            E5.b r4 = p268mh.C.f65476a
            V0.W r5 = p268mh.C.a(r4)
            r5.r(r9)     // Catch: java.lang.Throwable -> La9
            r5.h()     // Catch: java.lang.Throwable -> La9
            r9 = 3
            r5.b(r9)     // Catch: java.lang.Throwable -> La9
            int r9 = r10.getWidth()     // Catch: java.lang.Throwable -> La9
            float r9 = (float) r9     // Catch: java.lang.Throwable -> La9
            float r9 = r9 * r2
            int r9 = (int) r9     // Catch: java.lang.Throwable -> La9
            int r6 = r10.getHeight()     // Catch: java.lang.Throwable -> La9
            float r6 = (float) r6     // Catch: java.lang.Throwable -> La9
            float r6 = r6 * r2
            int r6 = (int) r6     // Catch: java.lang.Throwable -> La9
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Throwable -> La9
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r9, r6, r7)     // Catch: java.lang.Throwable -> La9
            android.graphics.Canvas r6 = new android.graphics.Canvas     // Catch: java.lang.Throwable -> La9
            r6.<init>(r9)     // Catch: java.lang.Throwable -> La9
            int r7 = r6.save()     // Catch: java.lang.Throwable -> La9
            r8 = 0
            r6.scale(r2, r2, r8, r8)     // Catch: java.lang.Throwable -> La9
            android.graphics.Paint r2 = r5.d()     // Catch: java.lang.Throwable -> Lab
            r6.drawBitmap(r10, r8, r8, r2)     // Catch: java.lang.Throwable -> Lab
            r6.restoreToCount(r7)     // Catch: java.lang.Throwable -> La9
            android.graphics.Paint r10 = r5.d()
            r10.reset()
            r4.a(r5)
            java.lang.Object r10 = r3.getValue()
            mh.W r10 = (p268mh.W) r10
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r10.a(r0, r9)
            return r9
        La9:
            r9 = move-exception
            goto Lb0
        Lab:
            r9 = move-exception
            r6.restoreToCount(r7)     // Catch: java.lang.Throwable -> La9
            throw r9     // Catch: java.lang.Throwable -> La9
        Lb0:
            android.graphics.Paint r10 = r5.d()
            r10.reset()
            r4.a(r5)
            throw r9
    }
}
