package com.apple.android.music.utils;

import android.graphics.Bitmap;
import com.apple.android.music.AppleMusicApplication;
import com.google.android.renderscript.Toolkit;
import java.security.MessageDigest;
import p020ai.InterfaceC2824d;

/* JADX INFO: renamed from: com.apple.android.music.utils.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
public final class C4173s0 extends Rc.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f51428d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f51429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f51430c;

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        f51428d = AppleMusicApplication.a.a().getResources().getConfiguration().densityDpi >= 420 ? 32.0f : 12.0f;
    }

    public C4173s0(boolean z10) {
        StringBuilder sbE = A.e.e("com.apple.android.music.utils.s0", ".");
        sbE.append(z10 ? "Dark" : "Light");
        String string = sbE.toString();
        this.f51429b = string;
        this.f51430c = string.getBytes(Ic.f.f7587a);
    }

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(this.f51430c);
    }

    @Override // Rc.f
    public final Bitmap c(Lc.b bVar, Bitmap bitmap, int i10, int i11) {
        float f10 = i10;
        float f11 = f51428d;
        float f12 = i11;
        Bitmap inputBitmap = C4160l0.d(bitmap, f10 / f11, f12 / f11);
        C4160l0.a(inputBitmap, -1, 0.9f);
        C4160l0.b(inputBitmap, 3.0f);
        Toolkit toolkit = Toolkit.f55374a;
        kotlin.jvm.internal.l.g(inputBitmap, "inputBitmap");
        Bitmap bitmapA = Toolkit.a(toolkit, inputBitmap, 25);
        Bitmap bitmapD = C4160l0.d(bitmapA, f10, f12);
        inputBitmap.recycle();
        bitmapA.recycle();
        return bitmapD;
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        return obj instanceof C4173s0;
    }

    @Override // Ic.f
    public final int hashCode() {
        return p103ed.l.g(this.f51429b.hashCode(), 17);
    }
}
