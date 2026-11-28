package Lc;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c implements b {
    @Override // Lc.b
    public final Bitmap b(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // Lc.b
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // Lc.b
    public final Bitmap e(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // Lc.b
    public final void d() {
    }

    @Override // Lc.b
    public final void a(int i10) {
    }
}
