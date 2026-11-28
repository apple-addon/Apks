package T7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import p198j6.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements p238l6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21161b;

    public b(int i10) {
        this.f21160a = i10;
        this.f21161b = b.class.getName() + "-" + i10;
    }

    @Override // p238l6.c
    public final String a() {
        return this.f21161b;
    }

    @Override // p238l6.c
    public final Bitmap b(Bitmap bitmap, g gVar) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColorFilter(new PorterDuffColorFilter(this.f21160a, PorterDuff.Mode.SRC_ATOP));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }
}
