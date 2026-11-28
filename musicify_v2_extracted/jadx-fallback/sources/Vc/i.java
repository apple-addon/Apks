package Vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Ic.k<java.io.InputStream, Vc.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f24155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Vc.a f24156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lc.g f24157c;

    public i(java.util.ArrayList r1, Vc.a r2, Lc.g r3) {
            r0 = this;
            r0.<init>()
            r0.f24155a = r1
            r0.f24156b = r2
            r0.f24157c = r3
            return
    }

    @Override // Ic.k
    public final boolean a(java.io.InputStream r2, Ic.i r3) throws java.io.IOException {
            r1 = this;
            java.io.InputStream r2 = (java.io.InputStream) r2
            Ic.h<java.lang.Boolean> r0 = Vc.h.f24154b
            java.lang.Object r3 = r3.c(r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L1e
            java.util.ArrayList r3 = r1.f24155a
            Lc.g r1 = r1.f24157c
            com.bumptech.glide.load.ImageHeaderParser$ImageType r1 = com.bumptech.glide.load.a.b(r3, r2, r1)
            com.bumptech.glide.load.ImageHeaderParser$ImageType r2 = com.bumptech.glide.load.ImageHeaderParser.ImageType.GIF
            if (r1 != r2) goto L1e
            r1 = 1
            return r1
        L1e:
            r1 = 0
            return r1
    }

    @Override // Ic.k
    public final Kc.v<Vc.c> b(java.io.InputStream r6, int r7, int r8, Ic.i r9) throws java.io.IOException {
            r5 = this;
            java.io.InputStream r6 = (java.io.InputStream) r6
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r1 = 16384(0x4000, float:2.2959E-41)
            r0.<init>(r1)
            r2 = 0
            byte[] r1 = new byte[r1]     // Catch: java.io.IOException -> L20
        Lc:
            int r3 = r6.read(r1)     // Catch: java.io.IOException -> L20
            r4 = -1
            if (r3 == r4) goto L18
            r4 = 0
            r0.write(r1, r4, r3)     // Catch: java.io.IOException -> L20
            goto Lc
        L18:
            r0.flush()     // Catch: java.io.IOException -> L20
            byte[] r6 = r0.toByteArray()
            goto L27
        L20:
            java.lang.String r6 = "StreamGifDecoder"
            r0 = 5
            android.util.Log.isLoggable(r6, r0)
            r6 = r2
        L27:
            if (r6 != 0) goto L2a
            goto L34
        L2a:
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.wrap(r6)
            Vc.a r5 = r5.f24156b
            Kc.v r2 = r5.b(r6, r7, r8, r9)
        L34:
            return r2
    }
}
