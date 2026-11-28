package Rc;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f17111b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(Ic.f.f7587a);

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f17111b);
    }

    @Override // Rc.f
    public final Bitmap c(Lc.b bVar, Bitmap bitmap, int i10, int i11) {
        float width;
        float height;
        Paint paint = B.f17084a;
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i11 > bitmap.getHeight() * i10) {
            width = i11 / bitmap.getHeight();
            width2 = (i10 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i10 / bitmap.getWidth();
            height = (i11 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapE = bVar.e(i10, i11, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapE.setHasAlpha(bitmap.hasAlpha());
        B.a(bitmap, bitmapE, matrix);
        return bitmapE;
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        return obj instanceof i;
    }

    @Override // Ic.f
    public final int hashCode() {
        return -599754482;
    }
}
