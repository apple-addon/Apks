package Rc;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f17113b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(Ic.f.f7587a);

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f17113b);
    }

    @Override // Rc.f
    public final Bitmap c(Lc.b bVar, Bitmap bitmap, int i10, int i11) {
        Paint paint = B.f17084a;
        int iMin = Math.min(i10, i11);
        float f10 = iMin;
        float f11 = f10 / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f10 / width, f10 / height);
        float f12 = width * fMax;
        float f13 = fMax * height;
        float f14 = (f10 - f12) / 2.0f;
        float f15 = (f10 - f13) / 2.0f;
        RectF rectF = new RectF(f14, f15, f12 + f14, f13 + f15);
        Bitmap bitmapC = B.c(bVar, bitmap);
        Bitmap.Config config = Bitmap.Config.RGBA_F16;
        if (!config.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapE = bVar.e(iMin, iMin, config);
        bitmapE.setHasAlpha(true);
        Lock lock = B.f17087d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapE);
            canvas.drawCircle(f11, f11, f11, B.f17085b);
            canvas.drawBitmap(bitmapC, (Rect) null, rectF, B.f17086c);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmapC.equals(bitmap)) {
                bVar.c(bitmapC);
            }
            return bitmapE;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        return obj instanceof k;
    }

    @Override // Ic.f
    public final int hashCode() {
        return 1101716364;
    }
}
