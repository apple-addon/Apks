package Tc;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T extends android.graphics.drawable.Drawable> implements Kc.v<T>, Kc.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f21451a;

    public c(T r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.f21451a = r2
            return
    }

    @Override // Kc.r
    public void a() {
            r1 = this;
            T extends android.graphics.drawable.Drawable r1 = r1.f21451a
            boolean r0 = r1 instanceof android.graphics.drawable.BitmapDrawable
            if (r0 == 0) goto L10
            android.graphics.drawable.BitmapDrawable r1 = (android.graphics.drawable.BitmapDrawable) r1
            android.graphics.Bitmap r1 = r1.getBitmap()
            r1.prepareToDraw()
            return
        L10:
            boolean r0 = r1 instanceof Vc.c
            if (r0 == 0) goto L1f
            Vc.c r1 = (Vc.c) r1
            Vc.c$a r1 = r1.f24119a
            Vc.f r1 = r1.f24129a
            android.graphics.Bitmap r1 = r1.l
            r1.prepareToDraw()
        L1f:
            return
    }

    @Override // Kc.v
    public final java.lang.Object get() {
            r1 = this;
            T extends android.graphics.drawable.Drawable r1 = r1.f21451a
            android.graphics.drawable.Drawable$ConstantState r0 = r1.getConstantState()
            if (r0 != 0) goto L9
            return r1
        L9:
            android.graphics.drawable.Drawable r1 = r0.newDrawable()
            return r1
    }
}
