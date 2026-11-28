package p930wa;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.apple.android.music.common.coil.ImageUtilKt;
import com.google.android.renderscript.Toolkit;
import p112F3.C1255m;

/* JADX INFO: renamed from: wa.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24575L {
    /* JADX INFO: renamed from: a */
    public static final Bitmap m30659a(long j10, long j11) {
        int i10 = (int) (j11 >> 32);
        int i11 = (int) (j11 & 4294967295L);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Float.intBitsToFloat(i10), (int) Float.intBitsToFloat(i11), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColor(C1255m.m2187L(j10));
        paint.setAlpha((int) (1.0f * 255));
        paint.setStyle(Paint.Style.FILL);
        canvas.drawOval(new RectF(0.0f, 0.0f, Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), paint);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public static final Bitmap m30660b(Context context, int i10) {
        if (Build.VERSION.SDK_INT >= 31) {
            Drawable drawable = context.getDrawable(i10);
            if (drawable == null) {
                return null;
            }
            return ImageUtilKt.m16010c(context, drawable);
        }
        Drawable drawable2 = context.getDrawable(i10);
        if (drawable2 == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable2.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable2.draw(canvas);
        float f10 = 4;
        Bitmap bitmapM22596a = Toolkit.m22596a(Toolkit.f56847a, Bitmap.createScaledBitmap(bitmapCreateBitmap, (int) (bitmapCreateBitmap.getWidth() / f10), (int) (bitmapCreateBitmap.getHeight() / f10), true), 25);
        return Bitmap.createScaledBitmap(bitmapM22596a, bitmapM22596a.getWidth() * 4, bitmapM22596a.getHeight() * 4, true);
    }
}
