package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v implements Kc.v<android.graphics.drawable.BitmapDrawable>, Kc.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.res.Resources f17156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Kc.v<android.graphics.Bitmap> f17157b;

    public v(android.content.res.Resources r2, Kc.v<android.graphics.Bitmap> r3) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.f17156a = r2
            P0.o.h(r3, r0)
            r1.f17157b = r3
            return
    }

    @Override // Kc.r
    public final void a() {
            r1 = this;
            Kc.v<android.graphics.Bitmap> r1 = r1.f17157b
            boolean r0 = r1 instanceof Kc.r
            if (r0 == 0) goto Lb
            Kc.r r1 = (Kc.r) r1
            r1.a()
        Lb:
            return
    }

    @Override // Kc.v
    public final void b() {
            r0 = this;
            Kc.v<android.graphics.Bitmap> r0 = r0.f17157b
            r0.b()
            return
    }

    @Override // Kc.v
    public final java.lang.Class<android.graphics.drawable.BitmapDrawable> c() {
            r0 = this;
            java.lang.Class<android.graphics.drawable.BitmapDrawable> r0 = android.graphics.drawable.BitmapDrawable.class
            return r0
    }

    @Override // Kc.v
    public final android.graphics.drawable.BitmapDrawable get() {
            r2 = this;
            android.graphics.drawable.BitmapDrawable r0 = new android.graphics.drawable.BitmapDrawable
            Kc.v<android.graphics.Bitmap> r1 = r2.f17157b
            java.lang.Object r1 = r1.get()
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            android.content.res.Resources r2 = r2.f17156a
            r0.<init>(r2, r1)
            return r0
    }

    @Override // Kc.v
    public final int getSize() {
            r0 = this;
            Kc.v<android.graphics.Bitmap> r0 = r0.f17157b
            int r0 = r0.getSize()
            return r0
    }
}
