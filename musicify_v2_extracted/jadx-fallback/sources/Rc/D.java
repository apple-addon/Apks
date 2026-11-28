package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D<T> implements Ic.k<T, android.graphics.Bitmap> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ic.h<java.lang.Long> f17089d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ic.h<java.lang.Integer> f17090e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Rc.D.f f17091f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.List<java.lang.String> f17092g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rc.D.e<T> f17093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lc.b f17094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rc.D.f f17095c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Ic.h.b<java.lang.Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.nio.ByteBuffer f17096a;

        public a() {
                r1 = this;
                r1.<init>()
                r0 = 8
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
                r1.f17096a = r0
                return
        }

        @Override // Ic.h.b
        public final void a(byte[] r3, java.lang.Long r4, java.security.MessageDigest r5) {
                r2 = this;
                java.lang.Long r4 = (java.lang.Long) r4
                r5.update(r3)
                java.nio.ByteBuffer r3 = r2.f17096a
                monitor-enter(r3)
                java.nio.ByteBuffer r0 = r2.f17096a     // Catch: java.lang.Throwable -> L21
                r1 = 0
                r0.position(r1)     // Catch: java.lang.Throwable -> L21
                java.nio.ByteBuffer r2 = r2.f17096a     // Catch: java.lang.Throwable -> L21
                long r0 = r4.longValue()     // Catch: java.lang.Throwable -> L21
                java.nio.ByteBuffer r2 = r2.putLong(r0)     // Catch: java.lang.Throwable -> L21
                byte[] r2 = r2.array()     // Catch: java.lang.Throwable -> L21
                r5.update(r2)     // Catch: java.lang.Throwable -> L21
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L21
                return
            L21:
                r2 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L21
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Ic.h.b<java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.nio.ByteBuffer f17097a;

        public b() {
                r1 = this;
                r1.<init>()
                r0 = 4
                java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
                r1.f17097a = r0
                return
        }

        @Override // Ic.h.b
        public final void a(byte[] r3, java.lang.Integer r4, java.security.MessageDigest r5) {
                r2 = this;
                java.lang.Integer r4 = (java.lang.Integer) r4
                if (r4 != 0) goto L5
                return
            L5:
                r5.update(r3)
                java.nio.ByteBuffer r3 = r2.f17097a
                monitor-enter(r3)
                java.nio.ByteBuffer r0 = r2.f17097a     // Catch: java.lang.Throwable -> L24
                r1 = 0
                r0.position(r1)     // Catch: java.lang.Throwable -> L24
                java.nio.ByteBuffer r2 = r2.f17097a     // Catch: java.lang.Throwable -> L24
                int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L24
                java.nio.ByteBuffer r2 = r2.putInt(r4)     // Catch: java.lang.Throwable -> L24
                byte[] r2 = r2.array()     // Catch: java.lang.Throwable -> L24
                r5.update(r2)     // Catch: java.lang.Throwable -> L24
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
                return
            L24:
                r2 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Rc.D.e<android.content.res.AssetFileDescriptor> {
        @Override // Rc.D.e
        public final void a(android.media.MediaExtractor r7, android.content.res.AssetFileDescriptor r8) throws java.io.IOException {
                r6 = this;
                android.content.res.AssetFileDescriptor r8 = (android.content.res.AssetFileDescriptor) r8
                java.io.FileDescriptor r1 = r8.getFileDescriptor()
                long r2 = r8.getStartOffset()
                long r4 = r8.getLength()
                r0 = r7
                r0.setDataSource(r1, r2, r4)
                return
        }

        @Override // Rc.D.e
        public final void b(android.media.MediaMetadataRetriever r7, android.content.res.AssetFileDescriptor r8) {
                r6 = this;
                android.content.res.AssetFileDescriptor r8 = (android.content.res.AssetFileDescriptor) r8
                java.io.FileDescriptor r1 = r8.getFileDescriptor()
                long r2 = r8.getStartOffset()
                long r4 = r8.getLength()
                r0 = r7
                r0.setDataSource(r1, r2, r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements Rc.D.e<java.nio.ByteBuffer> {
        @Override // Rc.D.e
        public final void a(android.media.MediaExtractor r1, java.nio.ByteBuffer r2) throws java.io.IOException {
                r0 = this;
                java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
                Rc.E r0 = new Rc.E
                r0.<init>(r2)
                r1.setDataSource(r0)
                return
        }

        @Override // Rc.D.e
        public final void b(android.media.MediaMetadataRetriever r1, java.nio.ByteBuffer r2) {
                r0 = this;
                java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
                Rc.E r0 = new Rc.E
                r0.<init>(r2)
                r1.setDataSource(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e<T> {
        void a(android.media.MediaExtractor r1, T r2) throws java.io.IOException;

        void b(android.media.MediaMetadataRetriever r1, T r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements Rc.D.e<android.os.ParcelFileDescriptor> {
        @Override // Rc.D.e
        public final void a(android.media.MediaExtractor r1, android.os.ParcelFileDescriptor r2) throws java.io.IOException {
                r0 = this;
                android.os.ParcelFileDescriptor r2 = (android.os.ParcelFileDescriptor) r2
                java.io.FileDescriptor r0 = r2.getFileDescriptor()
                r1.setDataSource(r0)
                return
        }

        @Override // Rc.D.e
        public final void b(android.media.MediaMetadataRetriever r1, android.os.ParcelFileDescriptor r2) {
                r0 = this;
                android.os.ParcelFileDescriptor r2 = (android.os.ParcelFileDescriptor) r2
                java.io.FileDescriptor r0 = r2.getFileDescriptor()
                r1.setDataSource(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends java.lang.RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;
    }

    static {
            r0 = -1
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            Rc.D$a r1 = new Rc.D$a
            r1.<init>()
            Ic.h r2 = new Ic.h
            java.lang.String r3 = "com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame"
            r2.<init>(r3, r0, r1)
            Rc.D.f17089d = r2
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            Rc.D$b r1 = new Rc.D$b
            r1.<init>()
            Ic.h r2 = new Ic.h
            java.lang.String r3 = "com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption"
            r2.<init>(r3, r0, r1)
            Rc.D.f17090e = r2
            Rc.D$f r0 = new Rc.D$f
            r0.<init>()
            Rc.D.f17091f = r0
            java.lang.String r0 = "TP1A"
            java.lang.String r1 = "TD1A.220804.031"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.util.List r0 = java.util.Arrays.asList(r0)
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            Rc.D.f17092g = r0
            return
    }

    public D(Lc.b r1, Rc.D.e<T> r2) {
            r0 = this;
            r0.<init>()
            r0.f17094b = r1
            r0.f17093a = r2
            Rc.D$f r1 = Rc.D.f17091f
            r0.f17095c = r1
            return
    }

    @Override // Ic.k
    public final boolean a(T r1, Ic.i r2) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Ic.k
    public final Kc.v<android.graphics.Bitmap> b(T r11, int r12, int r13, Ic.i r14) throws java.io.IOException {
            r10 = this;
            Ic.h<java.lang.Long> r0 = Rc.D.f17089d
            java.lang.Object r0 = r14.c(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            long r4 = r0.longValue()
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L25
            r0 = -1
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto L19
            goto L25
        L19:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Requested frame must be non-negative, or DEFAULT_FRAME, given: "
            java.lang.String r11 = C3.J.b(r4, r11)
            r10.<init>(r11)
            throw r10
        L25:
            Ic.h<java.lang.Integer> r0 = Rc.D.f17090e
            java.lang.Object r0 = r14.c(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L34
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L34:
            Ic.h<Rc.m> r1 = Rc.m.f17123f
            java.lang.Object r14 = r14.c(r1)
            Rc.m r14 = (Rc.m) r14
            if (r14 != 0) goto L40
            Rc.m$d r14 = Rc.m.f17122e
        L40:
            r9 = r14
            Rc.D$f r14 = r10.f17095c
            r14.getClass()
            android.media.MediaMetadataRetriever r3 = new android.media.MediaMetadataRetriever
            r3.<init>()
            Rc.D$e<T> r14 = r10.f17093a     // Catch: java.lang.Throwable -> L66
            r14.b(r3, r11)     // Catch: java.lang.Throwable -> L66
            int r6 = r0.intValue()     // Catch: java.lang.Throwable -> L66
            r1 = r10
            r2 = r11
            r7 = r12
            r8 = r13
            android.graphics.Bitmap r10 = r1.c(r2, r3, r4, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L66
            r3.close()
            Lc.b r11 = r1.f17094b
            Rc.e r10 = Rc.C1885e.d(r11, r10)
            return r10
        L66:
            r0 = move-exception
            r10 = r0
            r3.close()
            throw r10
    }

    public final android.graphics.Bitmap c(T r14, android.media.MediaMetadataRetriever r15, long r16, int r18, int r19, int r20, Rc.m r21) {
            r13 = this;
            r1 = r19
            r2 = r20
            r3 = r21
            java.lang.String r4 = android.os.Build.DEVICE
            r6 = 3
            java.lang.String r7 = "VideoDecoder"
            r8 = 0
            if (r4 == 0) goto L68
            java.lang.String r5 = ".+_cheets|cheets_.+"
            boolean r4 = r4.matches(r5)
            if (r4 == 0) goto L68
            r4 = 12
            java.lang.String r4 = r15.extractMetadata(r4)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r5 = "video/webm"
            boolean r4 = r5.equals(r4)     // Catch: java.lang.Throwable -> L5a
            if (r4 != 0) goto L25
            goto L68
        L25:
            android.media.MediaExtractor r4 = new android.media.MediaExtractor     // Catch: java.lang.Throwable -> L5a
            r4.<init>()     // Catch: java.lang.Throwable -> L5a
            Rc.D$e<T> r5 = r13.f17093a     // Catch: java.lang.Throwable -> L5b
            r5.a(r4, r14)     // Catch: java.lang.Throwable -> L5b
            int r5 = r4.getTrackCount()     // Catch: java.lang.Throwable -> L5b
            r9 = 0
        L34:
            if (r9 >= r5) goto L56
            android.media.MediaFormat r10 = r4.getTrackFormat(r9)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r11 = "mime"
            java.lang.String r10 = r10.getString(r11)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r11 = "video/x-vnd.on2.vp8"
            boolean r10 = r11.equals(r10)     // Catch: java.lang.Throwable -> L5b
            if (r10 != 0) goto L4b
            int r9 = r9 + 1
            goto L34
        L4b:
            r4.release()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot decode VP8 video on CrOS."
            r0.<init>(r1)
            throw r0
        L56:
            r4.release()
            goto L68
        L5a:
            r4 = r8
        L5b:
            android.util.Log.isLoggable(r7, r6)     // Catch: java.lang.Throwable -> L61
            if (r4 == 0) goto L68
            goto L56
        L61:
            r0 = move-exception
            if (r4 == 0) goto L67
            r4.release()
        L67:
            throw r0
        L68:
            r9 = 24
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r4) goto Lb8
            if (r2 == r4) goto Lb8
            Rc.m$f r4 = Rc.m.f17121d
            if (r3 == r4) goto Lb8
            r4 = 18
            java.lang.String r4 = r15.extractMetadata(r4)     // Catch: java.lang.Throwable -> Lb5
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.Throwable -> Lb5
            r5 = 19
            java.lang.String r5 = r15.extractMetadata(r5)     // Catch: java.lang.Throwable -> Lb5
            int r5 = java.lang.Integer.parseInt(r5)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r10 = r15.extractMetadata(r9)     // Catch: java.lang.Throwable -> Lb5
            int r10 = java.lang.Integer.parseInt(r10)     // Catch: java.lang.Throwable -> Lb5
            r11 = 90
            if (r10 == r11) goto L98
            r11 = 270(0x10e, float:3.78E-43)
            if (r10 != r11) goto L9b
        L98:
            r12 = r5
            r5 = r4
            r4 = r12
        L9b:
            float r1 = r3.b(r4, r5, r1, r2)     // Catch: java.lang.Throwable -> Lb5
            float r2 = (float) r4     // Catch: java.lang.Throwable -> Lb5
            float r2 = r2 * r1
            int r4 = java.lang.Math.round(r2)     // Catch: java.lang.Throwable -> Lb5
            float r2 = (float) r5     // Catch: java.lang.Throwable -> Lb5
            float r1 = r1 * r2
            int r5 = java.lang.Math.round(r1)     // Catch: java.lang.Throwable -> Lb5
            r0 = r15
            r1 = r16
            r3 = r18
            android.graphics.Bitmap r8 = r0.getScaledFrameAtTime(r1, r3, r4, r5)     // Catch: java.lang.Throwable -> Lb5
            goto Lb8
        Lb5:
            android.util.Log.isLoggable(r7, r6)
        Lb8:
            if (r8 != 0) goto Lbe
            android.graphics.Bitmap r8 = r15.getFrameAtTime(r16, r18)
        Lbe:
            java.lang.String r1 = android.os.Build.MODEL
            java.lang.String r2 = "Pixel"
            boolean r1 = r1.startsWith(r2)
            r2 = 33
            if (r1 == 0) goto Le9
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r1 != r2) goto Le9
            java.util.List<java.lang.String> r1 = Rc.D.f17092g
            java.util.Iterator r1 = r1.iterator()
        Ld4:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L152
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = android.os.Build.ID
            boolean r2 = r3.startsWith(r2)
            if (r2 == 0) goto Ld4
            goto Led
        Le9:
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r1 >= r2) goto L152
        Led:
            r1 = 36
            java.lang.String r1 = r15.extractMetadata(r1)     // Catch: java.lang.NumberFormatException -> L14f
            r2 = 35
            java.lang.String r2 = r15.extractMetadata(r2)     // Catch: java.lang.NumberFormatException -> L14f
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L14f
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L14f
            r3 = 7
            r4 = 6
            if (r1 == r3) goto L107
            if (r1 != r4) goto L152
        L107:
            if (r2 != r4) goto L152
            java.lang.String r0 = r15.extractMetadata(r9)     // Catch: java.lang.NumberFormatException -> L14f
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L14f
            int r0 = java.lang.Math.abs(r0)     // Catch: java.lang.NumberFormatException -> L14f
            r1 = 180(0xb4, float:2.52E-43)
            if (r0 != r1) goto L152
            android.util.Log.isLoggable(r7, r6)
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            int r1 = r8.getWidth()
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            int r3 = r8.getHeight()
            float r3 = (float) r3
            float r3 = r3 / r2
            r2 = 1127481344(0x43340000, float:180.0)
            r0.postRotate(r2, r1, r3)
            int r1 = r8.getWidth()
            int r2 = r8.getHeight()
            r3 = 0
            r4 = 1
            r5 = 0
            r18 = r0
            r16 = r1
            r17 = r2
            r15 = r3
            r19 = r4
            r14 = r5
            r13 = r8
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r13, r14, r15, r16, r17, r18, r19)
            goto L152
        L14f:
            android.util.Log.isLoggable(r7, r6)
        L152:
            if (r8 == 0) goto L155
            return r8
        L155:
            Rc.D$h r0 = new Rc.D$h
            java.lang.String r1 = "MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details"
            r0.<init>(r1)
            throw r0
    }
}
