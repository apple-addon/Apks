package Z5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements p308oi.a<Z5.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z5.b f28166a;

    public d(Z5.b r1) {
            r0 = this;
            r0.f28166a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final Z5.g invoke() {
            r23 = this;
            r0 = 1
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options
            r1.<init>()
            Z5.b$a r2 = new Z5.b$a
            r3 = r23
            Z5.b r3 = r3.f28166a
            Z5.p r4 = r3.f28154a
            wk.h r5 = r4.b()
            r2.<init>(r5)
            wk.C r5 = wk.v.b(r2)
            r1.inJustDecodeBounds = r0
            wk.A r6 = new wk.A
            r6.<init>(r5)
            wk.C r6 = wk.v.b(r6)
            wk.C$a r7 = new wk.C$a
            r7.<init>(r6)
            r6 = 0
            android.graphics.BitmapFactory.decodeStream(r7, r6, r1)
            java.lang.Exception r7 = r2.f28158b
            if (r7 != 0) goto L2c1
            r7 = 0
            r1.inJustDecodeBounds = r7
            android.graphics.Paint r8 = Z5.m.f28175a
            java.lang.String r8 = r1.outMimeType
            java.util.Set<java.lang.String> r9 = Z5.n.f28176a
            int[] r9 = Z5.n.a.f28177a
            Z5.l r10 = r3.f28157d
            int r10 = r10.ordinal()
            r9 = r9[r10]
            r10 = 270(0x10e, float:3.78E-43)
            r11 = 90
            r12 = 2
            if (r9 == r0) goto L57
            if (r9 == r12) goto La0
            r8 = 3
            if (r9 != r8) goto L51
            goto L61
        L51:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L57:
            if (r8 == 0) goto La0
            java.util.Set<java.lang.String> r9 = Z5.n.f28176a
            boolean r8 = r9.contains(r8)
            if (r8 == 0) goto La0
        L61:
            U2.a r8 = new U2.a
            Z5.k r9 = new Z5.k
            wk.A r13 = new wk.A
            r13.<init>(r5)
            wk.C r13 = wk.v.b(r13)
            wk.C$a r14 = new wk.C$a
            r14.<init>(r13)
            r9.<init>(r14)
            r8.<init>(r9)
            Z5.j r9 = new Z5.j
            int r13 = r8.c()
            if (r13 == r12) goto L8c
            r14 = 7
            if (r13 == r14) goto L8c
            r14 = 4
            if (r13 == r14) goto L8c
            r14 = 5
            if (r13 == r14) goto L8c
            r13 = r7
            goto L8d
        L8c:
            r13 = r0
        L8d:
            int r8 = r8.c()
            switch(r8) {
                case 3: goto L9a;
                case 4: goto L9a;
                case 5: goto L98;
                case 6: goto L96;
                case 7: goto L96;
                case 8: goto L98;
                default: goto L94;
            }
        L94:
            r8 = r7
            goto L9c
        L96:
            r8 = r11
            goto L9c
        L98:
            r8 = r10
            goto L9c
        L9a:
            r8 = 180(0xb4, float:2.52E-43)
        L9c:
            r9.<init>(r13, r8)
            goto La2
        La0:
            Z5.j r9 = Z5.j.f28170c
        La2:
            java.lang.Exception r8 = r2.f28158b
            if (r8 != 0) goto L2c0
            r1.inMutable = r7
            i6.k r3 = r3.f28155b
            android.graphics.ColorSpace r8 = r3.f59638c
            if (r8 == 0) goto Lb0
            r1.inPreferredColorSpace = r8
        Lb0:
            boolean r8 = r3.f59643h
            r1.inPremultiplied = r8
            int r8 = r9.f28172b
            android.graphics.Bitmap$Config r13 = r3.f59637b
            boolean r9 = r9.f28171a
            if (r9 != 0) goto Lbe
            if (r8 <= 0) goto Lc6
        Lbe:
            if (r13 == 0) goto Lc4
            android.graphics.Bitmap$Config r14 = android.graphics.Bitmap.Config.HARDWARE
            if (r13 != r14) goto Lc6
        Lc4:
            android.graphics.Bitmap$Config r13 = android.graphics.Bitmap.Config.ARGB_8888
        Lc6:
            boolean r14 = r3.f59642g
            if (r14 == 0) goto Lda
            android.graphics.Bitmap$Config r14 = android.graphics.Bitmap.Config.ARGB_8888
            if (r13 != r14) goto Lda
            java.lang.String r14 = r1.outMimeType
            java.lang.String r15 = "image/jpeg"
            boolean r14 = kotlin.jvm.internal.l.c(r14, r15)
            if (r14 == 0) goto Lda
            android.graphics.Bitmap$Config r13 = android.graphics.Bitmap.Config.RGB_565
        Lda:
            android.graphics.Bitmap$Config r14 = r1.outConfig
            android.graphics.Bitmap$Config r15 = android.graphics.Bitmap.Config.RGBA_F16
            if (r14 != r15) goto Le5
            android.graphics.Bitmap$Config r14 = android.graphics.Bitmap.Config.HARDWARE
            if (r13 == r14) goto Le5
            r13 = r15
        Le5:
            r1.inPreferredConfig = r13
            Z5.p$a r4 = r4.a()
            boolean r13 = r4 instanceof Z5.s
            android.content.Context r14 = r3.f59636a
            j6.g r15 = r3.f59639d
            if (r13 == 0) goto L114
            j6.g r13 = p198j6.g.f60224c
            boolean r13 = kotlin.jvm.internal.l.c(r15, r13)
            if (r13 == 0) goto L114
            r1.inSampleSize = r0
            r1.inScaled = r0
            Z5.s r4 = (Z5.s) r4
            int r3 = r4.f28186a
            r1.inDensity = r3
            android.content.res.Resources r3 = r14.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r3 = r3.densityDpi
            r1.inTargetDensity = r3
            r0 = r7
            goto L1e8
        L114:
            int r4 = r1.outWidth
            if (r4 <= 0) goto L11c
            int r13 = r1.outHeight
            if (r13 > 0) goto L11f
        L11c:
            r4 = r0
            goto L1e3
        L11f:
            if (r8 == r11) goto L126
            if (r8 != r10) goto L124
            goto L126
        L124:
            r6 = r4
            goto L127
        L126:
            r6 = r13
        L127:
            if (r8 == r11) goto L12d
            if (r8 != r10) goto L12c
            goto L12d
        L12c:
            r4 = r13
        L12d:
            j6.g r13 = p198j6.g.f60224c
            boolean r16 = kotlin.jvm.internal.l.c(r15, r13)
            j6.f r10 = r3.f59640e
            if (r16 == 0) goto L139
            r11 = r6
            goto L13f
        L139:
            j6.a r11 = r15.f60225a
            int r11 = p276n6.g.e(r11, r10)
        L13f:
            boolean r13 = kotlin.jvm.internal.l.c(r15, r13)
            if (r13 == 0) goto L147
            r13 = r4
            goto L14d
        L147:
            j6.a r13 = r15.f60226b
            int r13 = p276n6.g.e(r13, r10)
        L14d:
            int r15 = r6 / r11
            int r15 = java.lang.Integer.highestOneBit(r15)
            int r17 = r4 / r13
            int r7 = java.lang.Integer.highestOneBit(r17)
            int[] r17 = Z5.h.a.f28169a
            int r18 = r10.ordinal()
            r12 = r17[r18]
            if (r12 == r0) goto L172
            r0 = 2
            if (r12 != r0) goto L16c
            int r0 = java.lang.Math.max(r15, r7)
        L16a:
            r7 = 1
            goto L177
        L16c:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L172:
            int r0 = java.lang.Math.min(r15, r7)
            goto L16a
        L177:
            if (r0 >= r7) goto L17a
            r0 = 1
        L17a:
            r1.inSampleSize = r0
            double r6 = (double) r6
            r19 = r6
            double r6 = (double) r0
            double r19 = r19 / r6
            r21 = r6
            double r6 = (double) r4
            double r6 = r6 / r21
            double r11 = (double) r11
            r21 = r6
            double r6 = (double) r13
            double r11 = r11 / r19
            double r6 = r6 / r21
            int r0 = r10.ordinal()
            r0 = r17[r0]
            r4 = 1
            if (r0 == r4) goto L1a6
            r4 = 2
            if (r0 != r4) goto L1a0
            double r6 = java.lang.Math.min(r11, r6)
            goto L1aa
        L1a0:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L1a6:
            double r6 = java.lang.Math.max(r11, r6)
        L1aa:
            boolean r0 = r3.f59641f
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r0 == 0) goto L1b5
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 <= 0) goto L1b5
            r6 = r3
        L1b5:
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 != 0) goto L1bd
            r0 = 1
        L1ba:
            r18 = 1
            goto L1bf
        L1bd:
            r0 = 0
            goto L1ba
        L1bf:
            r10 = r0 ^ 1
            r1.inScaled = r10
            if (r0 != 0) goto L1d6
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r0 <= 0) goto L1d8
            double r10 = (double) r3
            double r10 = r10 / r6
            int r0 = p347qi.a.a(r10)
            r1.inDensity = r0
            r1.inTargetDensity = r3
        L1d6:
            r0 = 0
            goto L1e8
        L1d8:
            r1.inDensity = r3
            double r3 = (double) r3
            double r3 = r3 * r6
            int r0 = p347qi.a.a(r3)
            r1.inTargetDensity = r0
            goto L1d6
        L1e3:
            r1.inSampleSize = r4
            r0 = 0
            r1.inScaled = r0
        L1e8:
            wk.C$a r3 = new wk.C$a     // Catch: java.lang.Throwable -> L2b8
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L2b8
            r4 = 0
            android.graphics.Bitmap r3 = android.graphics.BitmapFactory.decodeStream(r3, r4, r1)     // Catch: java.lang.Throwable -> L2b8
            r5.close()
            java.lang.Exception r2 = r2.f28158b
            if (r2 != 0) goto L2b7
            if (r3 == 0) goto L2af
            android.content.res.Resources r2 = r14.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r2 = r2.densityDpi
            r3.setDensity(r2)
            if (r9 != 0) goto L20c
            if (r8 <= 0) goto L296
        L20c:
            android.graphics.Matrix r2 = new android.graphics.Matrix
            r2.<init>()
            int r4 = r3.getWidth()
            float r4 = (float) r4
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            int r6 = r3.getHeight()
            float r6 = (float) r6
            float r6 = r6 / r5
            if (r9 == 0) goto L228
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r7 = 1065353216(0x3f800000, float:1.0)
            r2.postScale(r5, r7, r4, r6)
        L228:
            if (r8 <= 0) goto L22e
            float r5 = (float) r8
            r2.postRotate(r5, r4, r6)
        L22e:
            android.graphics.RectF r4 = new android.graphics.RectF
            int r5 = r3.getWidth()
            float r5 = (float) r5
            int r6 = r3.getHeight()
            float r6 = (float) r6
            r7 = 0
            r4.<init>(r7, r7, r5, r6)
            r2.mapRect(r4)
            float r5 = r4.left
            int r6 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r6 != 0) goto L250
            float r6 = r4.top
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L250
        L24d:
            r4 = 90
            goto L258
        L250:
            float r5 = -r5
            float r4 = r4.top
            float r4 = -r4
            r2.postTranslate(r5, r4)
            goto L24d
        L258:
            if (r8 == r4) goto L274
            r4 = 270(0x10e, float:3.78E-43)
            if (r8 != r4) goto L25f
            goto L274
        L25f:
            int r4 = r3.getWidth()
            int r5 = r3.getHeight()
            android.graphics.Bitmap$Config r6 = r3.getConfig()
            if (r6 != 0) goto L26f
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888
        L26f:
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r4, r5, r6)
            goto L288
        L274:
            int r4 = r3.getHeight()
            int r5 = r3.getWidth()
            android.graphics.Bitmap$Config r6 = r3.getConfig()
            if (r6 != 0) goto L284
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888
        L284:
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r4, r5, r6)
        L288:
            android.graphics.Canvas r5 = new android.graphics.Canvas
            r5.<init>(r4)
            android.graphics.Paint r6 = Z5.m.f28175a
            r5.drawBitmap(r3, r2, r6)
            r3.recycle()
            r3 = r4
        L296:
            Z5.g r2 = new Z5.g
            android.content.res.Resources r4 = r14.getResources()
            android.graphics.drawable.BitmapDrawable r5 = new android.graphics.drawable.BitmapDrawable
            r5.<init>(r4, r3)
            int r3 = r1.inSampleSize
            r4 = 1
            if (r3 > r4) goto L2aa
            boolean r1 = r1.inScaled
            if (r1 == 0) goto L2ab
        L2aa:
            r0 = r4
        L2ab:
            r2.<init>(r5, r0)
            return r2
        L2af:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format."
            r0.<init>(r1)
            throw r0
        L2b7:
            throw r2
        L2b8:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch: java.lang.Throwable -> L2bb
        L2bb:
            r0 = move-exception
            Bd.c.g(r5, r1)
            throw r0
        L2c0:
            throw r8
        L2c1:
            throw r7
    }
}
