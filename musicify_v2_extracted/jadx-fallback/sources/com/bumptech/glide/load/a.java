package com.bumptech.glide.load;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static int a(java.util.ArrayList r4, java.io.InputStream r5, Lc.g r6) throws java.io.IOException {
            r0 = -1
            if (r5 != 0) goto L4
            goto L34
        L4:
            boolean r1 = r5.markSupported()
            if (r1 != 0) goto L10
            Rc.x r1 = new Rc.x
            r1.<init>(r5, r6)
            r5 = r1
        L10:
            r1 = 5242880(0x500000, float:7.34684E-39)
            r5.mark(r1)
            int r1 = r4.size()
            r2 = 0
        L1a:
            if (r2 >= r1) goto L34
            java.lang.Object r3 = r4.get(r2)
            com.bumptech.glide.load.ImageHeaderParser r3 = (com.bumptech.glide.load.ImageHeaderParser) r3
            int r3 = r3.d(r5, r6)     // Catch: java.lang.Throwable -> L2f
            r5.reset()
            if (r3 == r0) goto L2c
            return r3
        L2c:
            int r2 = r2 + 1
            goto L1a
        L2f:
            r4 = move-exception
            r5.reset()
            throw r4
        L34:
            return r0
    }

    public static com.bumptech.glide.load.ImageHeaderParser.ImageType b(java.util.ArrayList r3, java.io.InputStream r4, Lc.g r5) throws java.io.IOException {
            if (r4 != 0) goto L5
            com.bumptech.glide.load.ImageHeaderParser$ImageType r3 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            return r3
        L5:
            boolean r0 = r4.markSupported()
            if (r0 != 0) goto L11
            Rc.x r0 = new Rc.x
            r0.<init>(r4, r5)
            r4 = r0
        L11:
            r5 = 5242880(0x500000, float:7.34684E-39)
            r4.mark(r5)
            int r5 = r3.size()
            r0 = 0
        L1b:
            if (r0 >= r5) goto L37
            java.lang.Object r1 = r3.get(r0)
            com.bumptech.glide.load.ImageHeaderParser r1 = (com.bumptech.glide.load.ImageHeaderParser) r1
            com.bumptech.glide.load.ImageHeaderParser$ImageType r1 = r1.c(r4)     // Catch: java.lang.Throwable -> L32
            r4.reset()
            com.bumptech.glide.load.ImageHeaderParser$ImageType r2 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            if (r1 == r2) goto L2f
            return r1
        L2f:
            int r0 = r0 + 1
            goto L1b
        L32:
            r3 = move-exception
            r4.reset()
            throw r3
        L37:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r3 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            return r3
    }

    public static com.bumptech.glide.load.ImageHeaderParser.ImageType c(java.util.ArrayList r5, java.nio.ByteBuffer r6) throws java.io.IOException {
            if (r6 != 0) goto L5
            com.bumptech.glide.load.ImageHeaderParser$ImageType r5 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            return r5
        L5:
            int r0 = r5.size()
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r0) goto L31
            java.lang.Object r3 = r5.get(r2)
            com.bumptech.glide.load.ImageHeaderParser r3 = (com.bumptech.glide.load.ImageHeaderParser) r3
            com.bumptech.glide.load.ImageHeaderParser$ImageType r3 = r3.b(r6)     // Catch: java.lang.Throwable -> L27
            java.util.concurrent.atomic.AtomicReference<byte[]> r4 = p103ed.a.f57216a
            java.nio.Buffer r4 = r6.position(r1)
            java.nio.ByteBuffer r4 = (java.nio.ByteBuffer) r4
            com.bumptech.glide.load.ImageHeaderParser$ImageType r4 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            if (r3 == r4) goto L24
            return r3
        L24:
            int r2 = r2 + 1
            goto Lb
        L27:
            r5 = move-exception
            java.util.concurrent.atomic.AtomicReference<byte[]> r0 = p103ed.a.f57216a
            java.nio.Buffer r6 = r6.position(r1)
            java.nio.ByteBuffer r6 = (java.nio.ByteBuffer) r6
            throw r5
        L31:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r5 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            return r5
    }
}
