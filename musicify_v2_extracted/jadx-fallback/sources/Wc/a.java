package Wc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Wc.c<android.graphics.Bitmap, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Bitmap.CompressFormat f24988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24989b;

    public a() {
            r1 = this;
            android.graphics.Bitmap$CompressFormat r0 = android.graphics.Bitmap.CompressFormat.JPEG
            r1.<init>()
            r1.f24988a = r0
            r0 = 100
            r1.f24989b = r0
            return
    }

    @Override // Wc.c
    public final Kc.v<byte[]> b(Kc.v<android.graphics.Bitmap> r3, Ic.i r4) {
            r2 = this;
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream
            r4.<init>()
            java.lang.Object r0 = r3.get()
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            android.graphics.Bitmap$CompressFormat r1 = r2.f24988a
            int r2 = r2.f24989b
            r0.compress(r1, r2, r4)
            r3.b()
            Sc.b r2 = new Sc.b
            byte[] r3 = r4.toByteArray()
            r2.<init>(r3)
            return r2
    }
}
