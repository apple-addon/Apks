package Rc;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f17167c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(Ic.f.f7587a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17168b;

    public z(int i10) {
        P0.o.f("roundingRadius must be greater than 0.", i10 > 0);
        this.f17168b = i10;
    }

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f17167c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f17168b).array());
    }

    @Override // Rc.f
    public final Bitmap c(Lc.b bVar, Bitmap bitmap, int i10, int i11) {
        Paint paint = B.f17084a;
        int i12 = this.f17168b;
        P0.o.f("roundingRadius must be greater than 0.", i12 > 0);
        Bitmap.Config config = Bitmap.Config.RGBA_F16;
        if (!config.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapC = B.c(bVar, bitmap);
        Bitmap bitmapE = bVar.e(bitmapC.getWidth(), bitmapC.getHeight(), config);
        bitmapE.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapC, tileMode, tileMode);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapE.getWidth(), bitmapE.getHeight());
        Lock lock = B.f17087d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapE);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f10 = i12;
            canvas.drawRoundRect(rectF, f10, f10, paint2);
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
        return (obj instanceof z) && this.f17168b == ((z) obj).f17168b;
    }

    @Override // Ic.f
    public final int hashCode() {
        return p103ed.l.g(-569625254, p103ed.l.g(this.f17168b, 17));
    }
}
