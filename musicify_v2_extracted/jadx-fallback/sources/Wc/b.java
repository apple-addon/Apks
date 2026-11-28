package Wc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Wc.c<android.graphics.drawable.Drawable, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.b f24990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Wc.a f24991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.library3.librarypin.j f24992c;

    public b(Lc.b r1, Wc.a r2, com.apple.android.music.library3.librarypin.j r3) {
            r0 = this;
            r0.<init>()
            r0.f24990a = r1
            r0.f24991b = r2
            r0.f24992c = r3
            return
    }

    @Override // Wc.c
    public final Kc.v<byte[]> b(Kc.v<android.graphics.drawable.Drawable> r3, Ic.i r4) {
            r2 = this;
            java.lang.Object r0 = r3.get()
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            boolean r1 = r0 instanceof android.graphics.drawable.BitmapDrawable
            if (r1 == 0) goto L1d
            android.graphics.drawable.BitmapDrawable r0 = (android.graphics.drawable.BitmapDrawable) r0
            android.graphics.Bitmap r3 = r0.getBitmap()
            Lc.b r0 = r2.f24990a
            Rc.e r3 = Rc.C1885e.d(r0, r3)
            Wc.a r2 = r2.f24991b
            Kc.v r2 = r2.b(r3, r4)
            return r2
        L1d:
            boolean r0 = r0 instanceof Vc.c
            if (r0 == 0) goto L28
            com.apple.android.music.library3.librarypin.j r2 = r2.f24992c
            Kc.v r2 = r2.b(r3, r4)
            return r2
        L28:
            r2 = 0
            return r2
    }
}
