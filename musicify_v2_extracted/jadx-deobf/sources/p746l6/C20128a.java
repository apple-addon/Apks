package p746l6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import p708j6.C19321g;

/* JADX INFO: renamed from: l6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20128a implements InterfaceC20130c {

    /* JADX INFO: renamed from: a */
    public final String f65054a = C20128a.class.getName();

    @Override // p746l6.InterfaceC20130c
    /* JADX INFO: renamed from: a */
    public final String mo8649a() {
        return this.f65054a;
    }

    @Override // p746l6.InterfaceC20130c
    /* JADX INFO: renamed from: b */
    public final Bitmap mo8650b(Bitmap bitmap, C19321g c19321g) {
        Paint paint = new Paint(3);
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        float f10 = iMin / 2.0f;
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawCircle(f10, f10, f10, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, f10 - (bitmap.getWidth() / 2.0f), f10 - (bitmap.getHeight() / 2.0f), paint);
        return bitmapCreateBitmap;
    }

    public final boolean equals(Object obj) {
        return obj instanceof C20128a;
    }

    public final int hashCode() {
        return C20128a.class.hashCode();
    }
}
