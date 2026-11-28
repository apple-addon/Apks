package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C implements Ic.k<android.graphics.Bitmap, android.graphics.Bitmap> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Kc.v<android.graphics.Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Bitmap f17088a;

        public a(android.graphics.Bitmap r1) {
                r0 = this;
                r0.<init>()
                r0.f17088a = r1
                return
        }

        @Override // Kc.v
        public final void b() {
                r0 = this;
                return
        }

        @Override // Kc.v
        public final java.lang.Class<android.graphics.Bitmap> c() {
                r0 = this;
                java.lang.Class<android.graphics.Bitmap> r0 = android.graphics.Bitmap.class
                return r0
        }

        @Override // Kc.v
        public final android.graphics.Bitmap get() {
                r0 = this;
                android.graphics.Bitmap r0 = r0.f17088a
                return r0
        }

        @Override // Kc.v
        public final int getSize() {
                r0 = this;
                android.graphics.Bitmap r0 = r0.f17088a
                int r0 = p103ed.l.c(r0)
                return r0
        }
    }

    @Override // Ic.k
    public final /* bridge */ /* synthetic */ boolean a(android.graphics.Bitmap r1, Ic.i r2) throws java.io.IOException {
            r0 = this;
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r0 = 1
            return r0
    }

    @Override // Ic.k
    public final Kc.v<android.graphics.Bitmap> b(android.graphics.Bitmap r1, int r2, int r3, Ic.i r4) throws java.io.IOException {
            r0 = this;
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            Rc.C$a r0 = new Rc.C$a
            r0.<init>(r1)
            return r0
    }
}
