package Rc;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: Rc.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1885e implements Kc.v<Bitmap>, Kc.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f17107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lc.b f17108b;

    public C1885e(Lc.b bVar, Bitmap bitmap) {
        P0.o.h(bitmap, "Bitmap must not be null");
        this.f17107a = bitmap;
        P0.o.h(bVar, "BitmapPool must not be null");
        this.f17108b = bVar;
    }

    public static C1885e d(Lc.b bVar, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new C1885e(bVar, bitmap);
    }

    @Override // Kc.r
    public final void a() {
        this.f17107a.prepareToDraw();
    }

    @Override // Kc.v
    public final void b() {
        this.f17108b.c(this.f17107a);
    }

    @Override // Kc.v
    public final Class<Bitmap> c() {
        return Bitmap.class;
    }

    @Override // Kc.v
    public final Bitmap get() {
        return this.f17107a;
    }

    @Override // Kc.v
    public final int getSize() {
        return p103ed.l.c(this.f17107a);
    }
}
