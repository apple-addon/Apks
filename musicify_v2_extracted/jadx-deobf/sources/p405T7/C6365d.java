package p405T7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import p047C3.C0517c0;
import p708j6.C19321g;
import p746l6.InterfaceC20130c;

/* JADX INFO: renamed from: T7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6365d implements InterfaceC20130c {

    /* JADX INFO: renamed from: a */
    public final float f21430a;

    /* JADX INFO: renamed from: b */
    public final float f21431b;

    /* JADX INFO: renamed from: c */
    public final int f21432c;

    /* JADX INFO: renamed from: d */
    public final String f21433d;

    public C6365d(float f10, float f11, int i10) {
        this.f21430a = f10;
        this.f21431b = f11;
        this.f21432c = i10;
        String name = C6365d.class.getName();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(name);
        sb2.append("-");
        sb2.append(f10);
        sb2.append("-");
        sb2.append(f11);
        this.f21433d = C0517c0.m955a(i10, "-", sb2);
    }

    @Override // p746l6.InterfaceC20130c
    /* JADX INFO: renamed from: a */
    public final String mo8649a() {
        return this.f21433d;
    }

    @Override // p746l6.InterfaceC20130c
    /* JADX INFO: renamed from: b */
    public final Bitmap mo8650b(Bitmap bitmap, C19321g c19321g) {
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
        float f10 = this.f21431b;
        paint.setStrokeWidth(f10);
        paint.setColor(this.f21432c);
        float f11 = f10 / 2.0f;
        RectF rectF = new RectF(f11, f11, bitmap.getWidth() - f11, bitmap.getHeight() - f11);
        float f12 = this.f21430a;
        if (f12 > 0.0f) {
            canvas.drawRoundRect(rectF, f12, f12, paint);
            return bitmapCreateBitmap;
        }
        canvas.drawRect(rectF, paint);
        return bitmapCreateBitmap;
    }
}
