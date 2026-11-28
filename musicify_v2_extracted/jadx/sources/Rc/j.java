package Rc;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f17112b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(Ic.f.f7587a);

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f17112b);
    }

    @Override // Rc.f
    public final Bitmap c(Lc.b bVar, Bitmap bitmap, int i10, int i11) {
        Paint paint = B.f17084a;
        if (bitmap.getWidth() > i10 || bitmap.getHeight() > i11) {
            Log.isLoggable("TransformationUtils", 2);
            return B.b(bVar, bitmap, i10, i11);
        }
        Log.isLoggable("TransformationUtils", 2);
        return bitmap;
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        return obj instanceof j;
    }

    @Override // Ic.f
    public final int hashCode() {
        return -670243078;
    }
}
