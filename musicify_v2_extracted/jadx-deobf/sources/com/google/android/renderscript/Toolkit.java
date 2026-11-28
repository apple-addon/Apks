package com.google.android.renderscript;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p195J3.C2519q;
import p392Sf.C6200a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0003\u0010\u0004J:\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0082 ¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0082 ¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m26487d2 = {"Lcom/google/android/renderscript/Toolkit;", "", "", "createNative", "()J", "nativeHandle", "Landroid/graphics/Bitmap;", "inputBitmap", "outputBitmap", "", "radius", "Lcom/google/android/renderscript/Range2d;", "restriction", "", "nativeBlurBitmap", "(JLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;ILcom/google/android/renderscript/Range2d;)V", "nativeResizeBitmap", "(JLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/google/android/renderscript/Range2d;)V", "renderscript-toolkit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Toolkit {

    /* JADX INFO: renamed from: a */
    public static final Toolkit f56847a;

    /* JADX INFO: renamed from: b */
    public static final long f56848b;

    static {
        Toolkit toolkit = new Toolkit();
        f56847a = toolkit;
        System.loadLibrary("renderscript-toolkit");
        f56848b = toolkit.createNative();
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m22596a(Toolkit toolkit, Bitmap inputBitmap, int i10) {
        toolkit.getClass();
        C19981l.m26525g(inputBitmap, "inputBitmap");
        C6200a.m8464a("blur", inputBitmap);
        if (1 > i10 || i10 >= 26) {
            throw new IllegalArgumentException(C2519q.m4021d(i10, "RenderScript Toolkit blur. The radius should be between 1 and 25. ", " provided.").toString());
        }
        inputBitmap.getWidth();
        inputBitmap.getHeight();
        int width = inputBitmap.getWidth();
        int height = inputBitmap.getHeight();
        Bitmap.Config config = inputBitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        toolkit.nativeBlurBitmap(f56848b, inputBitmap, bitmapCreateBitmap, i10, null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m22597b(Bitmap inputBitmap, int i10, int i11) {
        Toolkit toolkit = f56847a;
        C19981l.m26525g(inputBitmap, "inputBitmap");
        C6200a.m8464a("resize", inputBitmap);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        C19981l.m26524f(bitmapCreateBitmap, "createBitmap(...)");
        toolkit.nativeResizeBitmap(f56848b, inputBitmap, bitmapCreateBitmap, null);
        return bitmapCreateBitmap;
    }

    private final native long createNative();

    private final native void nativeBlurBitmap(long nativeHandle, Bitmap inputBitmap, Bitmap outputBitmap, int radius, Range2d restriction);

    private final native void nativeResizeBitmap(long nativeHandle, Bitmap inputBitmap, Bitmap outputBitmap, Range2d restriction);
}
