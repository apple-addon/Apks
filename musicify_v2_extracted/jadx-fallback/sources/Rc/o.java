package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rc.o.a f17137a = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Lc.c {
        @Override // Lc.c, Lc.b
        public final void c(android.graphics.Bitmap r1) {
                r0 = this;
                return
        }
    }

    static {
            Rc.o$a r0 = new Rc.o$a
            r0.<init>()
            Rc.o.f17137a = r0
            return
    }

    public static Rc.C1885e a(Lc.b r6, android.graphics.drawable.Drawable r7, int r8, int r9) {
            android.graphics.drawable.Drawable r7 = r7.getCurrent()
            boolean r0 = r7 instanceof android.graphics.drawable.BitmapDrawable
            r1 = 0
            if (r0 == 0) goto L11
            android.graphics.drawable.BitmapDrawable r7 = (android.graphics.drawable.BitmapDrawable) r7
            android.graphics.Bitmap r7 = r7.getBitmap()
            goto L79
        L11:
            boolean r0 = r7 instanceof android.graphics.drawable.Animatable
            r2 = 0
            if (r0 != 0) goto L78
            r0 = 5
            java.lang.String r3 = "DrawableToBitmap"
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r8 != r4) goto L2e
            int r5 = r7.getIntrinsicWidth()
            if (r5 > 0) goto L2e
            boolean r8 = android.util.Log.isLoggable(r3, r0)
            if (r8 == 0) goto L2c
            r7.toString()
        L2c:
            r7 = r2
            goto L71
        L2e:
            if (r9 != r4) goto L40
            int r4 = r7.getIntrinsicHeight()
            if (r4 > 0) goto L40
            boolean r8 = android.util.Log.isLoggable(r3, r0)
            if (r8 == 0) goto L2c
            r7.toString()
            goto L2c
        L40:
            int r0 = r7.getIntrinsicWidth()
            if (r0 <= 0) goto L4a
            int r8 = r7.getIntrinsicWidth()
        L4a:
            int r0 = r7.getIntrinsicHeight()
            if (r0 <= 0) goto L54
            int r9 = r7.getIntrinsicHeight()
        L54:
            java.util.concurrent.locks.Lock r0 = Rc.B.f17087d
            r0.lock()
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r3 = r6.e(r8, r9, r3)
            android.graphics.Canvas r4 = new android.graphics.Canvas     // Catch: java.lang.Throwable -> L73
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L73
            r7.setBounds(r1, r1, r8, r9)     // Catch: java.lang.Throwable -> L73
            r7.draw(r4)     // Catch: java.lang.Throwable -> L73
            r4.setBitmap(r2)     // Catch: java.lang.Throwable -> L73
            r0.unlock()
            r7 = r3
        L71:
            r1 = 1
            goto L79
        L73:
            r6 = move-exception
            r0.unlock()
            throw r6
        L78:
            r7 = r2
        L79:
            if (r1 == 0) goto L7c
            goto L7e
        L7c:
            Rc.o$a r6 = Rc.o.f17137a
        L7e:
            Rc.e r6 = Rc.C1885e.d(r6, r7)
            return r6
    }
}
