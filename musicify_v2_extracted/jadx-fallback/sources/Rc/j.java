package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends Rc.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f17112b = null;

    static {
            java.lang.String r0 = "com.bumptech.glide.load.resource.bitmap.CenterInside"
            java.nio.charset.Charset r1 = Ic.f.f7587a
            byte[] r0 = r0.getBytes(r1)
            Rc.j.f17112b = r0
            return
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r1) {
            r0 = this;
            byte[] r0 = Rc.j.f17112b
            r1.update(r0)
            return
    }

    @Override // Rc.f
    public final android.graphics.Bitmap c(Lc.b r3, android.graphics.Bitmap r4, int r5, int r6) {
            r2 = this;
            android.graphics.Paint r2 = Rc.B.f17084a
            int r2 = r4.getWidth()
            r0 = 2
            java.lang.String r1 = "TransformationUtils"
            if (r2 > r5) goto L15
            int r2 = r4.getHeight()
            if (r2 > r6) goto L15
            android.util.Log.isLoggable(r1, r0)
            return r4
        L15:
            android.util.Log.isLoggable(r1, r0)
            android.graphics.Bitmap r2 = Rc.B.b(r3, r4, r5, r6)
            return r2
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof Rc.j
            return r0
    }

    @Override // Ic.f
    public final int hashCode() {
            r0 = this;
            r0 = -670243078(0xffffffffd80ce6fa, float:-6.1969466E14)
            return r0
    }
}
