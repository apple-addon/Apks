package p369Rc;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.concurrent.locks.Lock;
import p245Lc.C3494c;
import p245Lc.InterfaceC3493b;

/* JADX INFO: renamed from: Rc.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5100o {

    /* JADX INFO: renamed from: a */
    public static final a f17356a = new a();

    /* JADX INFO: renamed from: a */
    public static C5090e m7398a(InterfaceC3493b interfaceC3493b, Drawable drawable, int i10, int i11) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z10 = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmap = null;
        } else {
            if (i10 != Integer.MIN_VALUE || current.getIntrinsicWidth() > 0) {
                if (i11 != Integer.MIN_VALUE || current.getIntrinsicHeight() > 0) {
                    if (current.getIntrinsicWidth() > 0) {
                        i10 = current.getIntrinsicWidth();
                    }
                    if (current.getIntrinsicHeight() > 0) {
                        i11 = current.getIntrinsicHeight();
                    }
                    Lock lock = C5082B.f17305d;
                    lock.lock();
                    Bitmap bitmapMo5418e = interfaceC3493b.mo5418e(i10, i11, Bitmap.Config.ARGB_8888);
                    try {
                        Canvas canvas = new Canvas(bitmapMo5418e);
                        current.setBounds(0, 0, i10, i11);
                        current.draw(canvas);
                        canvas.setBitmap(null);
                        lock.unlock();
                        bitmap = bitmapMo5418e;
                    } catch (Throwable th2) {
                        lock.unlock();
                        throw th2;
                    }
                } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                    current.toString();
                }
                z10 = true;
            } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                current.toString();
            }
            bitmap = null;
            z10 = true;
        }
        if (!z10) {
            interfaceC3493b = f17356a;
        }
        return C5090e.m7378d(interfaceC3493b, bitmap);
    }

    /* JADX INFO: renamed from: Rc.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C3494c {
        @Override // p245Lc.C3494c, p245Lc.InterfaceC3493b
        /* JADX INFO: renamed from: c */
        public final void mo5416c(Bitmap bitmap) {
        }
    }
}
