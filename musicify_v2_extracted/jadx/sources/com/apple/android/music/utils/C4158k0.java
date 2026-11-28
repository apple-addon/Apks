package com.apple.android.music.utils;

import android.graphics.Bitmap;
import com.google.android.renderscript.Toolkit;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.apple.android.music.utils.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4158k0 extends Rc.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f51328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f51330d;

    public C4158k0(boolean z10) {
        String strConcat = "com.apple.android.music.utils.ImageBlurTransformation.".concat(z10 ? "Dark" : "Light");
        this.f51329c = strConcat;
        this.f51328b = z10;
        this.f51330d = strConcat.getBytes(Ic.f.f7587a);
    }

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(this.f51330d);
    }

    @Override // Rc.f
    public final Bitmap c(Lc.b bVar, Bitmap bitmap, int i10, int i11) {
        float f10 = i10;
        float f11 = i11;
        Bitmap inputBitmap = C4160l0.d(bitmap, f10 / 14.0f, f11 / 14.0f);
        boolean z10 = this.f51328b;
        C4160l0.a(inputBitmap, z10 ? -16777216 : -1, z10 ? 0.5f : 0.25f);
        C4160l0.b(inputBitmap, 3.0f);
        Toolkit toolkit = Toolkit.f55374a;
        kotlin.jvm.internal.l.g(inputBitmap, "inputBitmap");
        Bitmap bitmapA = Toolkit.a(toolkit, inputBitmap, 20);
        Bitmap bitmapD = C4160l0.d(bitmapA, f10, f11);
        inputBitmap.recycle();
        bitmapA.recycle();
        return bitmapD;
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        return obj instanceof C4158k0;
    }

    @Override // Ic.f
    public final int hashCode() {
        return p103ed.l.g(this.f51329c.hashCode(), 17);
    }
}
