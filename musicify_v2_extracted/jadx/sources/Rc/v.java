package Rc;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v implements Kc.v<BitmapDrawable>, Kc.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f17156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Kc.v<Bitmap> f17157b;

    public v(Resources resources, Kc.v<Bitmap> vVar) {
        P0.o.h(resources, "Argument must not be null");
        this.f17156a = resources;
        P0.o.h(vVar, "Argument must not be null");
        this.f17157b = vVar;
    }

    @Override // Kc.r
    public final void a() {
        Kc.v<Bitmap> vVar = this.f17157b;
        if (vVar instanceof Kc.r) {
            ((Kc.r) vVar).a();
        }
    }

    @Override // Kc.v
    public final void b() {
        this.f17157b.b();
    }

    @Override // Kc.v
    public final Class<BitmapDrawable> c() {
        return BitmapDrawable.class;
    }

    @Override // Kc.v
    public final BitmapDrawable get() {
        return new BitmapDrawable(this.f17156a, this.f17157b.get());
    }

    @Override // Kc.v
    public final int getSize() {
        return this.f17157b.getSize();
    }
}
