package Rc;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class f implements Ic.m<Bitmap> {
    @Override // Ic.m
    public final Kc.v<Bitmap> a(Context context, Kc.v<Bitmap> vVar, int i10, int i11) {
        if (!p103ed.l.i(i10, i11)) {
            throw new IllegalArgumentException(B3.b.a("Cannot apply transformation on width: ", i10, " or height: ", i11, " less than or equal to zero and not Target.SIZE_ORIGINAL"));
        }
        Lc.b bVar = com.bumptech.glide.c.a(context).f52344a;
        Bitmap bitmap = vVar.get();
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(bVar, bitmap, i10, i11);
        return bitmap.equals(bitmapC) ? vVar : C1885e.d(bVar, bitmapC);
    }

    public abstract Bitmap c(Lc.b bVar, Bitmap bitmap, int i10, int i11);
}
