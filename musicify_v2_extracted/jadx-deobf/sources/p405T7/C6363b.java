package p405T7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import p708j6.C19321g;
import p746l6.InterfaceC20130c;

/* JADX INFO: renamed from: T7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6363b implements InterfaceC20130c {

    /* JADX INFO: renamed from: a */
    public final int f21425a;

    /* JADX INFO: renamed from: b */
    public final String f21426b;

    public C6363b(int i10) {
        this.f21425a = i10;
        this.f21426b = C6363b.class.getName() + "-" + i10;
    }

    @Override // p746l6.InterfaceC20130c
    /* JADX INFO: renamed from: a */
    public final String mo8649a() {
        return this.f21426b;
    }

    @Override // p746l6.InterfaceC20130c
    /* JADX INFO: renamed from: b */
    public final Bitmap mo8650b(Bitmap bitmap, C19321g c19321g) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColorFilter(new PorterDuffColorFilter(this.f21425a, PorterDuff.Mode.SRC_ATOP));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }
}
