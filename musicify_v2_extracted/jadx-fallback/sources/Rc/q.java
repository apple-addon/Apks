package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements com.bumptech.glide.load.ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final int a(java.nio.ByteBuffer r2, Lc.g r3) throws java.io.IOException {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<byte[]> r0 = p103ed.a.f57216a
            ed.a$a r0 = new ed.a$a
            r0.<init>(r2)
            int r1 = r1.d(r0, r3)
            return r1
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final com.bumptech.glide.load.ImageHeaderParser.ImageType b(java.nio.ByteBuffer r1) {
            r0 = this;
            com.bumptech.glide.load.ImageHeaderParser$ImageType r0 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            return r0
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final com.bumptech.glide.load.ImageHeaderParser.ImageType c(java.io.InputStream r1) {
            r0 = this;
            com.bumptech.glide.load.ImageHeaderParser$ImageType r0 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            return r0
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final int d(java.io.InputStream r1, Lc.g r2) throws java.io.IOException {
            r0 = this;
            U2.a r0 = new U2.a
            r0.<init>(r1)
            int r0 = r0.c()
            if (r0 != 0) goto Lc
            r0 = -1
        Lc:
            return r0
    }
}
