package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface t {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Rc.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.nio.ByteBuffer f17146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f17147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Lc.g f17148c;

        public a(java.nio.ByteBuffer r1, java.util.ArrayList r2, Lc.g r3) {
                r0 = this;
                r0.<init>()
                r0.f17146a = r1
                r0.f17147b = r2
                r0.f17148c = r3
                return
        }

        @Override // Rc.t
        public final android.graphics.Bitmap a(android.graphics.BitmapFactory.Options r2) {
                r1 = this;
                java.nio.ByteBuffer r1 = r1.f17146a
                java.nio.ByteBuffer r1 = p103ed.a.c(r1)
                ed.a$a r0 = new ed.a$a
                r0.<init>(r1)
                r1 = 0
                android.graphics.Bitmap r1 = android.graphics.BitmapFactory.decodeStream(r0, r1, r2)
                return r1
        }

        @Override // Rc.t
        public final void b() {
                r0 = this;
                return
        }

        @Override // Rc.t
        public final int c() throws java.io.IOException {
                r8 = this;
                java.nio.ByteBuffer r0 = r8.f17146a
                java.nio.ByteBuffer r0 = p103ed.a.c(r0)
                Lc.g r1 = r8.f17148c
                r2 = -1
                if (r0 != 0) goto Lc
                goto L34
            Lc:
                java.util.ArrayList r8 = r8.f17147b
                int r3 = r8.size()
                r4 = 0
                r5 = r4
            L14:
                if (r5 >= r3) goto L34
                java.lang.Object r6 = r8.get(r5)
                com.bumptech.glide.load.ImageHeaderParser r6 = (com.bumptech.glide.load.ImageHeaderParser) r6
                int r6 = r6.a(r0, r1)     // Catch: java.lang.Throwable -> L2c
                java.nio.Buffer r7 = r0.position(r4)
                java.nio.ByteBuffer r7 = (java.nio.ByteBuffer) r7
                if (r6 == r2) goto L29
                return r6
            L29:
                int r5 = r5 + 1
                goto L14
            L2c:
                r8 = move-exception
                java.nio.Buffer r0 = r0.position(r4)
                java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
                throw r8
            L34:
                return r2
        }

        @Override // Rc.t
        public final com.bumptech.glide.load.ImageHeaderParser.ImageType d() throws java.io.IOException {
                r1 = this;
                java.nio.ByteBuffer r0 = r1.f17146a
                java.nio.ByteBuffer r0 = p103ed.a.c(r0)
                java.util.ArrayList r1 = r1.f17147b
                com.bumptech.glide.load.ImageHeaderParser$ImageType r1 = com.bumptech.glide.load.a.c(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Rc.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.bumptech.glide.load.data.k f17149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Lc.g f17150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f17151c;

        public b(p103ed.j r2, java.util.ArrayList r3, Lc.g r4) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = "Argument must not be null"
                P0.o.h(r4, r0)
                r1.f17150b = r4
                P0.o.h(r3, r0)
                r1.f17151c = r3
                com.bumptech.glide.load.data.k r3 = new com.bumptech.glide.load.data.k
                r3.<init>(r2, r4)
                r1.f17149a = r3
                return
        }

        @Override // Rc.t
        public final android.graphics.Bitmap a(android.graphics.BitmapFactory.Options r2) throws java.io.IOException {
                r1 = this;
                com.bumptech.glide.load.data.k r1 = r1.f17149a
                Rc.x r1 = r1.f52446a
                r1.reset()
                r0 = 0
                android.graphics.Bitmap r1 = android.graphics.BitmapFactory.decodeStream(r1, r0, r2)
                return r1
        }

        @Override // Rc.t
        public final void b() {
                r1 = this;
                com.bumptech.glide.load.data.k r1 = r1.f17149a
                Rc.x r1 = r1.f52446a
                monitor-enter(r1)
                byte[] r0 = r1.f17159a     // Catch: java.lang.Throwable -> Lc
                int r0 = r0.length     // Catch: java.lang.Throwable -> Lc
                r1.f17161c = r0     // Catch: java.lang.Throwable -> Lc
                monitor-exit(r1)
                return
            Lc:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
                throw r0
        }

        @Override // Rc.t
        public final int c() throws java.io.IOException {
                r2 = this;
                com.bumptech.glide.load.data.k r0 = r2.f17149a
                Rc.x r0 = r0.f52446a
                r0.reset()
                java.util.ArrayList r1 = r2.f17151c
                Lc.g r2 = r2.f17150b
                int r2 = com.bumptech.glide.load.a.a(r1, r0, r2)
                return r2
        }

        @Override // Rc.t
        public final com.bumptech.glide.load.ImageHeaderParser.ImageType d() throws java.io.IOException {
                r2 = this;
                com.bumptech.glide.load.data.k r0 = r2.f17149a
                Rc.x r0 = r0.f52446a
                r0.reset()
                java.util.ArrayList r1 = r2.f17151c
                Lc.g r2 = r2.f17150b
                com.bumptech.glide.load.ImageHeaderParser$ImageType r2 = com.bumptech.glide.load.a.b(r1, r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Rc.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lc.g f17152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f17153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.data.ParcelFileDescriptorRewinder f17154c;

        public c(android.os.ParcelFileDescriptor r2, java.util.ArrayList r3, Lc.g r4) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = "Argument must not be null"
                P0.o.h(r4, r0)
                r1.f17152a = r4
                P0.o.h(r3, r0)
                r1.f17153b = r3
                com.bumptech.glide.load.data.ParcelFileDescriptorRewinder r3 = new com.bumptech.glide.load.data.ParcelFileDescriptorRewinder
                r3.<init>(r2)
                r1.f17154c = r3
                return
        }

        @Override // Rc.t
        public final android.graphics.Bitmap a(android.graphics.BitmapFactory.Options r2) throws java.io.IOException {
                r1 = this;
                com.bumptech.glide.load.data.ParcelFileDescriptorRewinder r1 = r1.f17154c
                android.os.ParcelFileDescriptor r1 = r1.c()
                java.io.FileDescriptor r1 = r1.getFileDescriptor()
                r0 = 0
                android.graphics.Bitmap r1 = android.graphics.BitmapFactory.decodeFileDescriptor(r1, r0, r2)
                return r1
        }

        @Override // Rc.t
        public final void b() {
                r0 = this;
                return
        }

        @Override // Rc.t
        public final int c() throws java.io.IOException {
                r10 = this;
                com.bumptech.glide.load.data.ParcelFileDescriptorRewinder r0 = r10.f17154c
                Lc.g r1 = r10.f17152a
                java.util.ArrayList r10 = r10.f17153b
                int r2 = r10.size()
                r3 = 0
            Lb:
                r4 = -1
                if (r3 >= r2) goto L44
                java.lang.Object r5 = r10.get(r3)
                com.bumptech.glide.load.ImageHeaderParser r5 = (com.bumptech.glide.load.ImageHeaderParser) r5
                r6 = 0
                Rc.x r7 = new Rc.x     // Catch: java.lang.Throwable -> L3a
                java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3a
                android.os.ParcelFileDescriptor r9 = r0.c()     // Catch: java.lang.Throwable -> L3a
                java.io.FileDescriptor r9 = r9.getFileDescriptor()     // Catch: java.lang.Throwable -> L3a
                r8.<init>(r9)     // Catch: java.lang.Throwable -> L3a
                r7.<init>(r8, r1)     // Catch: java.lang.Throwable -> L3a
                int r5 = r5.d(r7, r1)     // Catch: java.lang.Throwable -> L37
                r7.b()
                r0.c()
                if (r5 == r4) goto L34
                return r5
            L34:
                int r3 = r3 + 1
                goto Lb
            L37:
                r10 = move-exception
                r6 = r7
                goto L3b
            L3a:
                r10 = move-exception
            L3b:
                if (r6 == 0) goto L40
                r6.b()
            L40:
                r0.c()
                throw r10
            L44:
                return r4
        }

        @Override // Rc.t
        public final com.bumptech.glide.load.ImageHeaderParser.ImageType d() throws java.io.IOException {
                r9 = this;
                com.bumptech.glide.load.data.ParcelFileDescriptorRewinder r0 = r9.f17154c
                Lc.g r1 = r9.f17152a
                java.util.ArrayList r9 = r9.f17153b
                int r2 = r9.size()
                r3 = 0
            Lb:
                if (r3 >= r2) goto L45
                java.lang.Object r4 = r9.get(r3)
                com.bumptech.glide.load.ImageHeaderParser r4 = (com.bumptech.glide.load.ImageHeaderParser) r4
                r5 = 0
                Rc.x r6 = new Rc.x     // Catch: java.lang.Throwable -> L3b
                java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3b
                android.os.ParcelFileDescriptor r8 = r0.c()     // Catch: java.lang.Throwable -> L3b
                java.io.FileDescriptor r8 = r8.getFileDescriptor()     // Catch: java.lang.Throwable -> L3b
                r7.<init>(r8)     // Catch: java.lang.Throwable -> L3b
                r6.<init>(r7, r1)     // Catch: java.lang.Throwable -> L3b
                com.bumptech.glide.load.ImageHeaderParser$ImageType r4 = r4.c(r6)     // Catch: java.lang.Throwable -> L38
                r6.b()
                r0.c()
                com.bumptech.glide.load.ImageHeaderParser$ImageType r5 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
                if (r4 == r5) goto L35
                return r4
            L35:
                int r3 = r3 + 1
                goto Lb
            L38:
                r9 = move-exception
                r5 = r6
                goto L3c
            L3b:
                r9 = move-exception
            L3c:
                if (r5 == 0) goto L41
                r5.b()
            L41:
                r0.c()
                throw r9
            L45:
                com.bumptech.glide.load.ImageHeaderParser$ImageType r9 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
                return r9
        }
    }

    android.graphics.Bitmap a(android.graphics.BitmapFactory.Options r1) throws java.io.IOException;

    void b();

    int c() throws java.io.IOException;

    com.bumptech.glide.load.ImageHeaderParser.ImageType d() throws java.io.IOException;
}
