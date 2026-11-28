package p179i7;

import Ic.f;
import Ic.m;
import Kc.v;
import L8.a;
import Lc.b;
import Rc.C1885e;
import Rc.r;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.apple.android.music.R;
import java.security.MessageDigest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements m<Bitmap> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f59686d = "com.apple.android.music.cache.FitCenterCropToViewTransformation".getBytes(f.f7587a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59688c;

    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    @Override // Ic.m
    public final v<Bitmap> a(Context context, v<Bitmap> vVar, int i10, int i11) {
        Bitmap bitmapE;
        int i12;
        b bVar = com.bumptech.glide.c.a(context).f52344a;
        Bitmap bitmap = vVar.get();
        float f10 = i11;
        float f11 = i10 / f10;
        if (bitmap.getWidth() / bitmap.getHeight() <= 1.0f && f11 > 1.0f) {
            r rVar = new r();
            Resources resources = context.getResources();
            int i13 = a.f11626q;
            return rVar.a(context, vVar, i10, (int) (f10 - resources.getDimension(R.dimen.image_border_stroke_width)));
        }
        if (i10 == Integer.MIN_VALUE) {
            bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            bitmap.getHeight();
        }
        context.getApplicationContext();
        int i14 = this.f59687b;
        if (i14 == 0 || (i12 = this.f59688c) == 0) {
            bitmapE = bitmap;
        } else {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (i14 == width && height == i12) {
                bitmapE = bitmap;
            } else {
                float fAbs = Math.abs(i14 - width);
                float fAbs2 = Math.abs(i12 - height);
                float f12 = i14;
                float f13 = fAbs / f12;
                float f14 = i12;
                float f15 = fAbs2 / f14;
                if (fAbs >= 10.0f || fAbs2 >= 10.0f || f13 >= 0.05f || f15 >= 0.05f) {
                    bitmapE = bVar.e(i14, i12, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
                    bitmapE.setHasAlpha(true);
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
                    new Canvas(bitmapE).drawBitmap(bitmap, new Rect(iMax, iMax2, width + iMax, height + iMax2), new Rect(0, 0, i14, i12), (Paint) null);
                } else {
                    bitmapE = bitmap;
                }
            }
        }
        return bitmap.equals(bitmapE) ? vVar : C1885e.d(bVar, bitmapE);
    }

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f59686d);
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f59687b == cVar.f59687b && this.f59688c == cVar.f59688c;
    }

    @Override // Ic.f
    public final int hashCode() {
        return 0;
    }
}
