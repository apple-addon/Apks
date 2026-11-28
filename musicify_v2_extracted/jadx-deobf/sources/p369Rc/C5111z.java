package p369Rc;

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
import p183Ic.InterfaceC2361f;
import p245Lc.InterfaceC3493b;
import p315P0.C4569o;
import p622ed.C18279l;

/* JADX INFO: renamed from: Rc.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5111z extends AbstractC5091f {

    /* JADX INFO: renamed from: c */
    public static final byte[] f17386c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(InterfaceC2361f.f7667a);

    /* JADX INFO: renamed from: b */
    public final int f17387b;

    public C5111z(int i10) {
        C4569o.m6865f("roundingRadius must be greater than 0.", i10 > 0);
        this.f17387b = i10;
    }

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        messageDigest.update(f17386c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f17387b).array());
    }

    @Override // p369Rc.AbstractC5091f
    /* JADX INFO: renamed from: c */
    public final Bitmap mo7379c(InterfaceC3493b interfaceC3493b, Bitmap bitmap, int i10, int i11) {
        Paint paint = C5082B.f17302a;
        int i12 = this.f17387b;
        C4569o.m6865f("roundingRadius must be greater than 0.", i12 > 0);
        Bitmap.Config config = Bitmap.Config.RGBA_F16;
        if (!config.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapM7373c = C5082B.m7373c(interfaceC3493b, bitmap);
        Bitmap bitmapMo5418e = interfaceC3493b.mo5418e(bitmapM7373c.getWidth(), bitmapM7373c.getHeight(), config);
        bitmapMo5418e.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapM7373c, tileMode, tileMode);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapMo5418e.getWidth(), bitmapMo5418e.getHeight());
        Lock lock = C5082B.f17305d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo5418e);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f10 = i12;
            canvas.drawRoundRect(rectF, f10, f10, paint2);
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
        return (obj instanceof C5111z) && this.f17387b == ((C5111z) obj).f17387b;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        return C18279l.m24294g(-569625254, C18279l.m24294g(this.f17387b, 17));
    }
}
