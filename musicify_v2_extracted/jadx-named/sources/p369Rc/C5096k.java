package p369Rc;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;
import p183Ic.InterfaceC2361f;
import p245Lc.InterfaceC3493b;

/* JADX INFO: renamed from: Rc.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5096k extends AbstractC5091f {

    /* JADX INFO: renamed from: b */
    public static final byte[] f17331b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(InterfaceC2361f.f7667a);

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        messageDigest.update(f17331b);
    }

    @Override // p369Rc.AbstractC5091f
    /* JADX INFO: renamed from: c */
    public final Bitmap mo7379c(InterfaceC3493b interfaceC3493b, Bitmap bitmap, int i10, int i11) {
        Paint paint = C5082B.f17302a;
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
        Bitmap bitmapM7373c = C5082B.m7373c(interfaceC3493b, bitmap);
        Bitmap.Config config = Bitmap.Config.RGBA_F16;
        if (!config.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapMo5418e = interfaceC3493b.mo5418e(iMin, iMin, config);
        bitmapMo5418e.setHasAlpha(true);
        Lock lock = C5082B.f17305d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo5418e);
            canvas.drawCircle(f11, f11, f11, C5082B.f17303b);
            canvas.drawBitmap(bitmapM7373c, (Rect) null, rectF, C5082B.f17304c);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmapM7373c.equals(bitmap)) {
                interfaceC3493b.mo5416c(bitmapM7373c);
            }
            return bitmapMo5418e;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        return obj instanceof C5096k;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        return 1101716364;
    }
}
