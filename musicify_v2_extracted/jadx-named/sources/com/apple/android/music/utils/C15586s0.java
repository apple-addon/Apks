package com.apple.android.music.utils;

import ai.InterfaceC8527d;
import android.graphics.Bitmap;
import com.apple.android.music.AppleMusicApplication;
import com.google.android.renderscript.Toolkit;
import java.security.MessageDigest;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p183Ic.InterfaceC2361f;
import p245Lc.InterfaceC3493b;
import p369Rc.AbstractC5091f;
import p622ed.C18279l;

/* JADX INFO: renamed from: com.apple.android.music.utils.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8527d
public final class C15586s0 extends AbstractC5091f {

    /* JADX INFO: renamed from: d */
    public static final float f52811d;

    /* JADX INFO: renamed from: b */
    public final String f52812b;

    /* JADX INFO: renamed from: c */
    public final byte[] f52813c;

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        f52811d = AppleMusicApplication.C10541a.m15193a().getResources().getConfiguration().densityDpi >= 420 ? 32.0f : 12.0f;
    }

    public C15586s0(boolean z10) {
        StringBuilder sbM32e = C0004e.m32e("com.apple.android.music.utils.s0", ".");
        sbM32e.append(z10 ? "Dark" : "Light");
        String string = sbM32e.toString();
        this.f52812b = string;
        this.f52813c = string.getBytes(InterfaceC2361f.f7667a);
    }

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        messageDigest.update(this.f52813c);
    }

    @Override // p369Rc.AbstractC5091f
    /* JADX INFO: renamed from: c */
    public final Bitmap mo7379c(InterfaceC3493b interfaceC3493b, Bitmap bitmap, int i10, int i11) {
        float f10 = i10;
        float f11 = f52811d;
        float f12 = i11;
        Bitmap inputBitmap = C15572l0.m19464d(bitmap, f10 / f11, f12 / f11);
        C15572l0.m19461a(inputBitmap, -1, 0.9f);
        C15572l0.m19462b(inputBitmap, 3.0f);
        Toolkit toolkit = Toolkit.f56847a;
        C19981l.m26525g(inputBitmap, "inputBitmap");
        Bitmap bitmapM22596a = Toolkit.m22596a(toolkit, inputBitmap, 25);
        Bitmap bitmapM19464d = C15572l0.m19464d(bitmapM22596a, f10, f12);
        inputBitmap.recycle();
        bitmapM22596a.recycle();
        return bitmapM19464d;
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        return obj instanceof C15586s0;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        return C18279l.m24294g(this.f52812b.hashCode(), 17);
    }
}
