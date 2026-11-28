package T7;

import C3.c0;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import p198j6.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements p238l6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f21166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21168d;

    public d(float f10, float f11, int i10) {
        this.f21165a = f10;
        this.f21166b = f11;
        this.f21167c = i10;
        String name = d.class.getName();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(name);
        sb2.append("-");
        sb2.append(f10);
        sb2.append("-");
        sb2.append(f11);
        this.f21168d = c0.a(i10, "-", sb2);
    }

    @Override // p238l6.c
    public final String a() {
        return this.f21168d;
    }

    @Override // p238l6.c
    public final Bitmap b(Bitmap bitmap, g gVar) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        float f10 = this.f21166b;
        paint.setStrokeWidth(f10);
        paint.setColor(this.f21167c);
        float f11 = f10 / 2.0f;
        RectF rectF = new RectF(f11, f11, bitmap.getWidth() - f11, bitmap.getHeight() - f11);
        float f12 = this.f21165a;
        if (f12 > 0.0f) {
            canvas.drawRoundRect(rectF, f12, f12, paint);
            return bitmapCreateBitmap;
        }
        canvas.drawRect(rectF, paint);
        return bitmapCreateBitmap;
    }
}
