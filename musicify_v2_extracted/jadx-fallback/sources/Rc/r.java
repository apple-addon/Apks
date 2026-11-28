package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends Rc.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f17140b = null;

    static {
            java.lang.String r0 = "com.bumptech.glide.load.resource.bitmap.FitCenter"
            java.nio.charset.Charset r1 = Ic.f.f7587a
            byte[] r0 = r0.getBytes(r1)
            Rc.r.f17140b = r0
            return
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r1) {
            r0 = this;
            byte[] r0 = Rc.r.f17140b
            r1.update(r0)
            return
    }

    @Override // Rc.f
    public final android.graphics.Bitmap c(Lc.b r1, android.graphics.Bitmap r2, int r3, int r4) {
            r0 = this;
            android.graphics.Bitmap r0 = Rc.B.b(r1, r2, r3, r4)
            return r0
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof Rc.r
            return r0
    }

    @Override // Ic.f
    public final int hashCode() {
            r0 = this;
            r0 = 1572326941(0x5db7ce1d, float:1.6555694E18)
            return r0
    }
}
