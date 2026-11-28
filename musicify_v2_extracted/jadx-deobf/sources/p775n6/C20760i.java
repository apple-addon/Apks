package p775n6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.C19981l;
import p523Z5.C8221h;
import p708j6.C19321g;
import p708j6.EnumC19320f;
import p837qi.C22829a;

/* JADX INFO: renamed from: n6.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20760i {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (p523Z5.C8221h.m10761a(r9, r1, kotlin.jvm.internal.C19981l.m26521c(r7, r2) ? r0.getWidth() : p775n6.C20758g.m27353e(r7.f61796a, r8), kotlin.jvm.internal.C19981l.m26521c(r7, r2) ? r0.getHeight() : p775n6.C20758g.m27353e(r7.f61797b, r8), r8) == 1.0d) goto L24;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m27354a(Drawable drawable, Bitmap.Config config, C19321g c19321g, EnumC19320f enumC19320f, boolean z10) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap3 = ((BitmapDrawable) drawable).getBitmap();
            if (bitmap3.getConfig() == ((config == null || config == Bitmap.Config.HARDWARE) ? Bitmap.Config.ARGB_8888 : config)) {
                if (!z10) {
                    int width = bitmap3.getWidth();
                    int height = bitmap3.getHeight();
                    C19321g c19321g2 = C19321g.f61795c;
                }
                return bitmap3;
            }
        }
        Drawable drawableMutate = drawable.mutate();
        Bitmap.Config[] configArr = C20758g.f67397a;
        boolean z11 = drawableMutate instanceof BitmapDrawable;
        BitmapDrawable bitmapDrawable = z11 ? (BitmapDrawable) drawableMutate : null;
        int intrinsicWidth = (bitmapDrawable == null || (bitmap2 = bitmapDrawable.getBitmap()) == null) ? drawableMutate.getIntrinsicWidth() : bitmap2.getWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 512;
        }
        BitmapDrawable bitmapDrawable2 = z11 ? (BitmapDrawable) drawableMutate : null;
        int intrinsicHeight = (bitmapDrawable2 == null || (bitmap = bitmapDrawable2.getBitmap()) == null) ? drawableMutate.getIntrinsicHeight() : bitmap.getHeight();
        int i10 = intrinsicHeight > 0 ? intrinsicHeight : 512;
        C19321g c19321g3 = C19321g.f61795c;
        double dM10761a = C8221h.m10761a(intrinsicWidth, i10, C19981l.m26521c(c19321g, c19321g3) ? intrinsicWidth : C20758g.m27353e(c19321g.f61796a, enumC19320f), C19981l.m26521c(c19321g, c19321g3) ? i10 : C20758g.m27353e(c19321g.f61797b, enumC19320f), enumC19320f);
        int iM29133a = C22829a.m29133a(((double) intrinsicWidth) * dM10761a);
        int iM29133a2 = C22829a.m29133a(dM10761a * ((double) i10));
        if (config == null || config == Bitmap.Config.HARDWARE) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM29133a, iM29133a2, config);
        Rect bounds = drawableMutate.getBounds();
        int i11 = bounds.left;
        int i12 = bounds.top;
        int i13 = bounds.right;
        int i14 = bounds.bottom;
        drawableMutate.setBounds(0, 0, iM29133a, iM29133a2);
        drawableMutate.draw(new Canvas(bitmapCreateBitmap));
        drawableMutate.setBounds(i11, i12, i13, i14);
        return bitmapCreateBitmap;
    }
}
