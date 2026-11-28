package p689i7;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.apple.android.music.R;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import java.security.MessageDigest;
import p183Ic.InterfaceC2361f;
import p183Ic.InterfaceC2368m;
import p225Kc.InterfaceC3281v;
import p241L8.C3480a;
import p245Lc.InterfaceC3493b;
import p369Rc.C5090e;
import p369Rc.C5103r;

/* JADX INFO: renamed from: i7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19118c implements InterfaceC2368m<Bitmap> {

    /* JADX INFO: renamed from: d */
    public static final byte[] f61254d = "com.apple.android.music.cache.FitCenterCropToViewTransformation".getBytes(InterfaceC2361f.f7667a);

    /* JADX INFO: renamed from: b */
    public int f61255b;

    /* JADX INFO: renamed from: c */
    public int f61256c;

    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    @Override // p183Ic.InterfaceC2368m
    /* JADX INFO: renamed from: a */
    public final InterfaceC3281v<Bitmap> mo3730a(Context context, InterfaceC3281v<Bitmap> interfaceC3281v, int i10, int i11) {
        Bitmap bitmapMo5418e;
        int i12;
        InterfaceC3493b interfaceC3493b = ComponentCallbacks2C16267c.m20091a(context).f53758a;
        Bitmap bitmap = interfaceC3281v.get();
        float f10 = i11;
        float f11 = i10 / f10;
        if (bitmap.getWidth() / bitmap.getHeight() <= 1.0f && f11 > 1.0f) {
            C5103r c5103r = new C5103r();
            Resources resources = context.getResources();
            int i13 = C3480a.f11760q;
            return c5103r.mo3730a(context, interfaceC3281v, i10, (int) (f10 - resources.getDimension(R.dimen.image_border_stroke_width)));
        }
        if (i10 == Integer.MIN_VALUE) {
            bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            bitmap.getHeight();
        }
        context.getApplicationContext();
        int i14 = this.f61255b;
        if (i14 == 0 || (i12 = this.f61256c) == 0) {
            bitmapMo5418e = bitmap;
        } else {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (i14 == width && height == i12) {
                bitmapMo5418e = bitmap;
            } else {
                float fAbs = Math.abs(i14 - width);
                float fAbs2 = Math.abs(i12 - height);
                float f12 = i14;
                float f13 = fAbs / f12;
                float f14 = i12;
                float f15 = fAbs2 / f14;
                if (fAbs >= 10.0f || fAbs2 >= 10.0f || f13 >= 0.05f || f15 >= 0.05f) {
                    bitmapMo5418e = interfaceC3493b.mo5418e(i14, i12, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
                    bitmapMo5418e.setHasAlpha(true);
                    int iMax = Math.max(0, (width - i14) / 2);
                    int iMax2 = Math.max(0, (height - i12) / 2);
                    int iMin = Math.min(i14, width);
                    int iMin2 = Math.min(i12, height);
                    if (width <= i14 || height <= i12) {
                        width = iMin;
                        height = iMin2;
                    } else {
                        float f16 = width / f12;
                        float f17 = height / f14;
                        if (f16 < f17) {
                            int i15 = (int) (f14 * f16);
                            iMax2 = (height - i15) / 2;
                            height = i15;
                            iMax = 0;
                        } else {
                            int i16 = (int) (f12 * f17);
                            iMax = (width - i16) / 2;
                            width = i16;
                            iMax2 = 0;
                        }
                    }
                    new Canvas(bitmapMo5418e).drawBitmap(bitmap, new Rect(iMax, iMax2, width + iMax, height + iMax2), new Rect(0, 0, i14, i12), (Paint) null);
                } else {
                    bitmapMo5418e = bitmap;
                }
            }
        }
        return bitmap.equals(bitmapMo5418e) ? interfaceC3281v : C5090e.m7378d(interfaceC3493b, bitmapMo5418e);
    }

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        messageDigest.update(f61254d);
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        if (!(obj instanceof C19118c)) {
            return false;
        }
        C19118c c19118c = (C19118c) obj;
        return this.f61255b == c19118c.f61255b && this.f61256c == c19118c.f61256c;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        return 0;
    }
}
