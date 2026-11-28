package com.apple.android.music.utils;

import android.graphics.Bitmap;
import com.google.android.renderscript.Toolkit;
import java.security.MessageDigest;
import kotlin.jvm.internal.C19981l;
import p183Ic.InterfaceC2361f;
import p245Lc.InterfaceC3493b;
import p369Rc.AbstractC5091f;
import p622ed.C18279l;

/* JADX INFO: renamed from: com.apple.android.music.utils.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15570k0 extends AbstractC5091f {

    /* JADX INFO: renamed from: b */
    public final boolean f52710b;

    /* JADX INFO: renamed from: c */
    public final String f52711c;

    /* JADX INFO: renamed from: d */
    public final byte[] f52712d;

    public C15570k0(boolean z10) {
        String strConcat = "com.apple.android.music.utils.ImageBlurTransformation.".concat(z10 ? "Dark" : "Light");
        this.f52711c = strConcat;
        this.f52710b = z10;
        this.f52712d = strConcat.getBytes(InterfaceC2361f.f7667a);
    }

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        messageDigest.update(this.f52712d);
    }

    @Override // p369Rc.AbstractC5091f
    /* JADX INFO: renamed from: c */
    public final Bitmap mo7379c(InterfaceC3493b interfaceC3493b, Bitmap bitmap, int i10, int i11) {
        float f10 = i10;
        float f11 = i11;
        Bitmap inputBitmap = C15572l0.m19464d(bitmap, f10 / 14.0f, f11 / 14.0f);
        boolean z10 = this.f52710b;
        C15572l0.m19461a(inputBitmap, z10 ? -16777216 : -1, z10 ? 0.5f : 0.25f);
        C15572l0.m19462b(inputBitmap, 3.0f);
        Toolkit toolkit = Toolkit.f56847a;
        C19981l.m26525g(inputBitmap, "inputBitmap");
        Bitmap bitmapM22596a = Toolkit.m22596a(toolkit, inputBitmap, 20);
        Bitmap bitmapM19464d = C15572l0.m19464d(bitmapM22596a, f10, f11);
        inputBitmap.recycle();
        bitmapM22596a.recycle();
        return bitmapM19464d;
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        return obj instanceof C15570k0;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        return C18279l.m24294g(this.f52711c.hashCode(), 17);
    }
}
