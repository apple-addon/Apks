package com.google.android.renderscript;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0003\u0010\u0004J:\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0082 ¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0082 ¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/google/android/renderscript/Toolkit;", "", "", "createNative", "()J", "nativeHandle", "Landroid/graphics/Bitmap;", "inputBitmap", "outputBitmap", "", "radius", "Lcom/google/android/renderscript/Range2d;", "restriction", "", "nativeBlurBitmap", "(JLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;ILcom/google/android/renderscript/Range2d;)V", "nativeResizeBitmap", "(JLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/google/android/renderscript/Range2d;)V", "renderscript-toolkit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Toolkit {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.renderscript.Toolkit f55374a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f55375b = 0;

    static {
            com.google.android.renderscript.Toolkit r0 = new com.google.android.renderscript.Toolkit
            r0.<init>()
            com.google.android.renderscript.Toolkit.f55374a = r0
            java.lang.String r1 = "renderscript-toolkit"
            java.lang.System.loadLibrary(r1)
            long r0 = r0.createNative()
            com.google.android.renderscript.Toolkit.f55375b = r0
            return
    }

    public static android.graphics.Bitmap a(com.google.android.renderscript.Toolkit r10, android.graphics.Bitmap r11, int r12) {
            r10.getClass()
            java.lang.String r0 = "inputBitmap"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "blur"
            Sf.a.a(r0, r11)
            r0 = 1
            if (r0 > r12) goto L38
            r0 = 26
            if (r12 >= r0) goto L38
            r11.getWidth()
            r11.getHeight()
            int r0 = r11.getWidth()
            int r1 = r11.getHeight()
            android.graphics.Bitmap$Config r2 = r11.getConfig()
            if (r2 != 0) goto L2a
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
        L2a:
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r0, r1, r2)
            long r4 = com.google.android.renderscript.Toolkit.f55375b
            r9 = 0
            r3 = r10
            r6 = r11
            r8 = r12
            r3.nativeBlurBitmap(r4, r6, r7, r8, r9)
            return r7
        L38:
            r8 = r12
            java.lang.String r10 = "RenderScript Toolkit blur. The radius should be between 1 and 25. "
            java.lang.String r11 = " provided."
            java.lang.String r10 = J3.C1358q.d(r8, r10, r11)
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
    }

    public static android.graphics.Bitmap b(android.graphics.Bitmap r6, int r7, int r8) {
            com.google.android.renderscript.Toolkit r0 = com.google.android.renderscript.Toolkit.f55374a
            java.lang.String r1 = "inputBitmap"
            kotlin.jvm.internal.l.g(r6, r1)
            java.lang.String r1 = "resize"
            Sf.a.a(r1, r6)
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r7, r8, r1)
            java.lang.String r7 = "createBitmap(...)"
            kotlin.jvm.internal.l.f(r4, r7)
            long r1 = com.google.android.renderscript.Toolkit.f55375b
            r5 = 0
            r3 = r6
            r0.nativeResizeBitmap(r1, r3, r4, r5)
            return r4
    }

    private final native long createNative();

    private final native void nativeBlurBitmap(long r1, android.graphics.Bitmap r3, android.graphics.Bitmap r4, int r5, com.google.android.renderscript.Range2d r6);

    private final native void nativeResizeBitmap(long r1, android.graphics.Bitmap r3, android.graphics.Bitmap r4, com.google.android.renderscript.Range2d r5);
}
