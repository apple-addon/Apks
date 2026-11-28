package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements com.bumptech.glide.load.ImageHeaderParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f17114a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f17115b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Rc.l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.nio.ByteBuffer f17116a;

        public a(java.nio.ByteBuffer r1) {
                r0 = this;
                r0.<init>()
                r0.f17116a = r1
                java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
                r1.order(r0)
                return
        }

        @Override // Rc.l.b
        public final int a() throws Rc.l.b.a {
                r1 = this;
                short r0 = r1.d()
                int r0 = r0 << 8
                short r1 = r1.d()
                r1 = r1 | r0
                return r1
        }

        @Override // Rc.l.b
        public final int b(int r2, byte[] r3) {
                r1 = this;
                java.nio.ByteBuffer r1 = r1.f17116a
                int r0 = r1.remaining()
                int r2 = java.lang.Math.min(r2, r0)
                if (r2 != 0) goto Le
                r1 = -1
                return r1
            Le:
                r0 = 0
                r1.get(r3, r0, r2)
                return r2
        }

        @Override // Rc.l.b
        public final long c(long r3) {
                r2 = this;
                java.nio.ByteBuffer r2 = r2.f17116a
                int r0 = r2.remaining()
                long r0 = (long) r0
                long r3 = java.lang.Math.min(r0, r3)
                int r3 = (int) r3
                int r4 = r2.position()
                int r4 = r4 + r3
                r2.position(r4)
                long r2 = (long) r3
                return r2
        }

        @Override // Rc.l.b
        public final short d() throws Rc.l.b.a {
                r2 = this;
                java.nio.ByteBuffer r2 = r2.f17116a
                int r0 = r2.remaining()
                r1 = 1
                if (r0 < r1) goto L11
                byte r2 = r2.get()
                r2 = r2 & 255(0xff, float:3.57E-43)
                short r2 = (short) r2
                return r2
            L11:
                Rc.l$b$a r2 = new Rc.l$b$a
                r2.<init>()
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends java.io.IOException {
            private static final long serialVersionUID = 1;

            public a() {
                    r1 = this;
                    java.lang.String r0 = "Unexpectedly reached end of a file"
                    r1.<init>(r0)
                    return
            }
        }

        int a() throws java.io.IOException;

        int b(int r1, byte[] r2) throws java.io.IOException;

        long c(long r1) throws java.io.IOException;

        short d() throws java.io.IOException;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Rc.l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.io.InputStream f17117a;

        public c(java.io.InputStream r1) {
                r0 = this;
                r0.<init>()
                r0.f17117a = r1
                return
        }

        @Override // Rc.l.b
        public final int a() throws java.io.IOException {
                r1 = this;
                short r0 = r1.d()
                int r0 = r0 << 8
                short r1 = r1.d()
                r1 = r1 | r0
                return r1
        }

        @Override // Rc.l.b
        public final int b(int r5, byte[] r6) throws java.io.IOException {
                r4 = this;
                r0 = 0
                r1 = r0
            L2:
                r2 = -1
                if (r0 >= r5) goto L11
                java.io.InputStream r1 = r4.f17117a
                int r3 = r5 - r0
                int r1 = r1.read(r6, r0, r3)
                if (r1 == r2) goto L11
                int r0 = r0 + r1
                goto L2
            L11:
                if (r0 != 0) goto L1c
                if (r1 == r2) goto L16
                goto L1c
            L16:
                Rc.l$b$a r4 = new Rc.l$b$a
                r4.<init>()
                throw r4
            L1c:
                return r0
        }

        @Override // Rc.l.b
        public final long c(long r9) throws java.io.IOException {
                r8 = this;
                r0 = 0
                int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r2 >= 0) goto L7
                return r0
            L7:
                r2 = r9
            L8:
                int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r4 <= 0) goto L24
                java.io.InputStream r4 = r8.f17117a
                long r5 = r4.skip(r2)
                int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r7 <= 0) goto L18
                long r2 = r2 - r5
                goto L8
            L18:
                int r4 = r4.read()
                r5 = -1
                if (r4 != r5) goto L20
                goto L24
            L20:
                r4 = 1
                long r2 = r2 - r4
                goto L8
            L24:
                long r9 = r9 - r2
                return r9
        }

        @Override // Rc.l.b
        public final short d() throws java.io.IOException {
                r1 = this;
                java.io.InputStream r1 = r1.f17117a
                int r1 = r1.read()
                r0 = -1
                if (r1 == r0) goto Lb
                short r1 = (short) r1
                return r1
            Lb:
                Rc.l$b$a r1 = new Rc.l$b$a
                r1.<init>()
                throw r1
        }
    }

    static {
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            java.lang.String r1 = "Exif\u0000\u0000"
            byte[] r0 = r1.getBytes(r0)
            Rc.l.f17114a = r0
            r0 = 13
            int[] r0 = new int[r0]
            r0 = {x0018: FILL_ARRAY_DATA , data: [0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8} // fill-array
            Rc.l.f17115b = r0
            return
    }

    public static int e(Rc.l.b r8, Lc.g r9) throws java.io.IOException {
            r0 = -1
            int r1 = r8.a()     // Catch: Rc.l.b.a -> L71
            r2 = 65496(0xffd8, float:9.178E-41)
            r3 = r1 & r2
            if (r3 == r2) goto L17
            r2 = 19789(0x4d4d, float:2.773E-41)
            if (r1 == r2) goto L17
            r2 = 18761(0x4949, float:2.629E-41)
            if (r1 != r2) goto L15
            goto L17
        L15:
            r1 = 0
            goto L18
        L17:
            r1 = 1
        L18:
            r2 = 3
            java.lang.String r3 = "DfltImageHeaderParser"
            if (r1 != 0) goto L21
            android.util.Log.isLoggable(r3, r2)     // Catch: Rc.l.b.a -> L71
            return r0
        L21:
            short r1 = r8.d()     // Catch: Rc.l.b.a -> L71
            r4 = 255(0xff, float:3.57E-43)
            if (r1 == r4) goto L2e
            android.util.Log.isLoggable(r3, r2)     // Catch: Rc.l.b.a -> L71
        L2c:
            r4 = r0
            goto L56
        L2e:
            short r1 = r8.d()     // Catch: Rc.l.b.a -> L71
            r4 = 218(0xda, float:3.05E-43)
            if (r1 != r4) goto L37
            goto L2c
        L37:
            r4 = 217(0xd9, float:3.04E-43)
            if (r1 != r4) goto L3f
            android.util.Log.isLoggable(r3, r2)     // Catch: Rc.l.b.a -> L71
            goto L2c
        L3f:
            int r4 = r8.a()     // Catch: Rc.l.b.a -> L71
            int r4 = r4 + (-2)
            r5 = 225(0xe1, float:3.15E-43)
            if (r1 == r5) goto L56
            long r4 = (long) r4     // Catch: Rc.l.b.a -> L71
            long r6 = r8.c(r4)     // Catch: Rc.l.b.a -> L71
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 == 0) goto L21
            android.util.Log.isLoggable(r3, r2)     // Catch: Rc.l.b.a -> L71
            goto L2c
        L56:
            if (r4 != r0) goto L5c
            android.util.Log.isLoggable(r3, r2)     // Catch: Rc.l.b.a -> L71
            return r0
        L5c:
            java.lang.Class<byte[]> r1 = byte[].class
            java.lang.Object r1 = r9.d(r4, r1)     // Catch: Rc.l.b.a -> L71
            byte[] r1 = (byte[]) r1     // Catch: Rc.l.b.a -> L71
            int r8 = g(r8, r1, r4)     // Catch: java.lang.Throwable -> L6c
            r9.h(r1)     // Catch: Rc.l.b.a -> L71
            return r8
        L6c:
            r8 = move-exception
            r9.h(r1)     // Catch: Rc.l.b.a -> L71
            throw r8     // Catch: Rc.l.b.a -> L71
        L71:
            return r0
    }

    public static com.bumptech.glide.load.ImageHeaderParser.ImageType f(Rc.l.b r8) throws java.io.IOException {
            int r0 = r8.a()     // Catch: Rc.l.b.a -> L102
            r1 = 65496(0xffd8, float:9.178E-41)
            if (r0 != r1) goto Lc
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.JPEG     // Catch: Rc.l.b.a -> L102
            return r8
        Lc:
            int r0 = r0 << 8
            short r1 = r8.d()     // Catch: Rc.l.b.a -> L102
            r0 = r0 | r1
            r1 = 4671814(0x474946, float:6.546606E-39)
            if (r0 != r1) goto L1b
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.GIF     // Catch: Rc.l.b.a -> L102
            return r8
        L1b:
            int r0 = r0 << 8
            short r1 = r8.d()     // Catch: Rc.l.b.a -> L102
            r0 = r0 | r1
            r1 = -1991225785(0xffffffff89504e47, float:-2.5073895E-33)
            if (r0 != r1) goto L3c
            r0 = 21
            r8.c(r0)     // Catch: Rc.l.b.a -> L102
            short r8 = r8.d()     // Catch: Rc.l.b.a -> L39
            r0 = 3
            if (r8 < r0) goto L36
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.PNG_A     // Catch: Rc.l.b.a -> L39
            return r8
        L36:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.PNG     // Catch: Rc.l.b.a -> L39
            return r8
        L39:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.PNG     // Catch: Rc.l.b.a -> L102
            return r8
        L3c:
            r1 = 1380533830(0x52494646, float:2.1611685E11)
            r2 = 4
            if (r0 == r1) goto La1
            int r1 = r8.a()     // Catch: Rc.l.b.a -> L102
            int r1 = r1 << 16
            int r4 = r8.a()     // Catch: Rc.l.b.a -> L102
            r1 = r1 | r4
            r4 = 1718909296(0x66747970, float:2.8862439E23)
            if (r1 == r4) goto L56
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN     // Catch: Rc.l.b.a -> L102
            return r8
        L56:
            int r1 = r8.a()     // Catch: Rc.l.b.a -> L102
            int r1 = r1 << 16
            int r4 = r8.a()     // Catch: Rc.l.b.a -> L102
            r1 = r1 | r4
            r4 = 1635150195(0x61766973, float:2.8409359E20)
            if (r1 != r4) goto L69
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.ANIMATED_AVIF     // Catch: Rc.l.b.a -> L102
            return r8
        L69:
            r5 = 1
            r6 = 0
            r7 = 1635150182(0x61766966, float:2.8409336E20)
            if (r1 != r7) goto L72
            r1 = r5
            goto L73
        L72:
            r1 = r6
        L73:
            r8.c(r2)     // Catch: Rc.l.b.a -> L102
            int r0 = r0 + (-16)
            int r2 = r0 % 4
            if (r2 != 0) goto L99
        L7c:
            r2 = 5
            if (r6 >= r2) goto L99
            if (r0 <= 0) goto L99
            int r2 = r8.a()     // Catch: Rc.l.b.a -> L102
            int r2 = r2 << 16
            int r3 = r8.a()     // Catch: Rc.l.b.a -> L102
            r2 = r2 | r3
            if (r2 != r4) goto L91
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.ANIMATED_AVIF     // Catch: Rc.l.b.a -> L102
            return r8
        L91:
            if (r2 != r7) goto L94
            r1 = r5
        L94:
            int r6 = r6 + 1
            int r0 = r0 + (-4)
            goto L7c
        L99:
            if (r1 == 0) goto L9e
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.AVIF     // Catch: Rc.l.b.a -> L102
            return r8
        L9e:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN     // Catch: Rc.l.b.a -> L102
            return r8
        La1:
            r8.c(r2)     // Catch: Rc.l.b.a -> L102
            int r0 = r8.a()     // Catch: Rc.l.b.a -> L102
            int r0 = r0 << 16
            int r1 = r8.a()     // Catch: Rc.l.b.a -> L102
            r0 = r0 | r1
            r1 = 1464156752(0x57454250, float:2.168886E14)
            if (r0 == r1) goto Lb7
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN     // Catch: Rc.l.b.a -> L102
            return r8
        Lb7:
            int r0 = r8.a()     // Catch: Rc.l.b.a -> L102
            int r0 = r0 << 16
            int r1 = r8.a()     // Catch: Rc.l.b.a -> L102
            r0 = r0 | r1
            r1 = r0 & (-256(0xffffffffffffff00, float:NaN))
            r4 = 1448097792(0x56503800, float:5.7234734E13)
            if (r1 == r4) goto Lcc
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN     // Catch: Rc.l.b.a -> L102
            return r8
        Lcc:
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 88
            if (r0 != r1) goto Lea
            r8.c(r2)     // Catch: Rc.l.b.a -> L102
            short r8 = r8.d()     // Catch: Rc.l.b.a -> L102
            r0 = r8 & 2
            if (r0 == 0) goto Le0
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.ANIMATED_WEBP     // Catch: Rc.l.b.a -> L102
            return r8
        Le0:
            r8 = r8 & 16
            if (r8 == 0) goto Le7
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.WEBP_A     // Catch: Rc.l.b.a -> L102
            return r8
        Le7:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.WEBP     // Catch: Rc.l.b.a -> L102
            return r8
        Lea:
            r1 = 76
            if (r0 != r1) goto Lff
            r8.c(r2)     // Catch: Rc.l.b.a -> L102
            short r8 = r8.d()     // Catch: Rc.l.b.a -> L102
            r8 = r8 & 8
            if (r8 == 0) goto Lfc
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.WEBP_A     // Catch: Rc.l.b.a -> L102
            return r8
        Lfc:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.WEBP     // Catch: Rc.l.b.a -> L102
            return r8
        Lff:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.WEBP     // Catch: Rc.l.b.a -> L102
            return r8
        L102:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = com.bumptech.glide.load.ImageHeaderParser.ImageType.UNKNOWN
            return r8
    }

    public static int g(Rc.l.b r11, byte[] r12, int r13) throws java.io.IOException {
            int r11 = r11.b(r13, r12)
            r0 = -1
            r1 = 3
            java.lang.String r2 = "DfltImageHeaderParser"
            if (r11 == r13) goto Le
            android.util.Log.isLoggable(r2, r1)
            return r0
        Le:
            r11 = 1
            r3 = 0
            byte[] r4 = Rc.l.f17114a
            if (r12 == 0) goto L19
            int r5 = r4.length
            if (r13 <= r5) goto L19
            r5 = r11
            goto L1a
        L19:
            r5 = r3
        L1a:
            if (r5 == 0) goto L2b
            r6 = r3
        L1d:
            int r7 = r4.length
            if (r6 >= r7) goto L2b
            r7 = r12[r6]
            r8 = r4[r6]
            if (r7 == r8) goto L28
            r5 = r3
            goto L2b
        L28:
            int r6 = r6 + 1
            goto L1d
        L2b:
            if (r5 == 0) goto L105
            java.nio.ByteBuffer r12 = java.nio.ByteBuffer.wrap(r12)
            java.nio.ByteOrder r4 = java.nio.ByteOrder.BIG_ENDIAN
            java.nio.ByteBuffer r12 = r12.order(r4)
            java.nio.Buffer r12 = r12.limit(r13)
            java.nio.ByteBuffer r12 = (java.nio.ByteBuffer) r12
            int r13 = r12.remaining()
            r4 = 6
            int r13 = r13 - r4
            r5 = 2
            if (r13 < r5) goto L4b
            short r13 = r12.getShort(r4)
            goto L4c
        L4b:
            r13 = r0
        L4c:
            r4 = 18761(0x4949, float:2.629E-41)
            if (r13 == r4) goto L5d
            r4 = 19789(0x4d4d, float:2.773E-41)
            if (r13 == r4) goto L5a
            android.util.Log.isLoggable(r2, r1)
            java.nio.ByteOrder r13 = java.nio.ByteOrder.BIG_ENDIAN
            goto L5f
        L5a:
            java.nio.ByteOrder r13 = java.nio.ByteOrder.BIG_ENDIAN
            goto L5f
        L5d:
            java.nio.ByteOrder r13 = java.nio.ByteOrder.LITTLE_ENDIAN
        L5f:
            r12.order(r13)
            int r13 = r12.remaining()
            r4 = 10
            int r13 = r13 - r4
            r6 = 4
            if (r13 < r6) goto L71
            int r13 = r12.getInt(r4)
            goto L72
        L71:
            r13 = r0
        L72:
            int r4 = r13 + 6
            int r7 = r12.remaining()
            int r7 = r7 - r4
            if (r7 < r5) goto L80
            short r4 = r12.getShort(r4)
            goto L81
        L80:
            r4 = r0
        L81:
            if (r3 >= r4) goto L104
            int r7 = r13 + 8
            int r8 = r3 * 12
            int r8 = r8 + r7
            int r7 = r12.remaining()
            int r7 = r7 - r8
            if (r7 < r5) goto L94
            short r7 = r12.getShort(r8)
            goto L95
        L94:
            r7 = r0
        L95:
            r9 = 274(0x112, float:3.84E-43)
            if (r7 == r9) goto L9b
            goto L100
        L9b:
            int r7 = r8 + 2
            int r9 = r12.remaining()
            int r9 = r9 - r7
            if (r9 < r5) goto La9
            short r7 = r12.getShort(r7)
            goto Laa
        La9:
            r7 = r0
        Laa:
            if (r7 < r11) goto Lfd
            r9 = 12
            if (r7 <= r9) goto Lb1
            goto Lfd
        Lb1:
            int r9 = r8 + 4
            int r10 = r12.remaining()
            int r10 = r10 - r9
            if (r10 < r6) goto Lbf
            int r9 = r12.getInt(r9)
            goto Lc0
        Lbf:
            r9 = r0
        Lc0:
            if (r9 >= 0) goto Lc6
            android.util.Log.isLoggable(r2, r1)
            goto L100
        Lc6:
            android.util.Log.isLoggable(r2, r1)
            int[] r10 = Rc.l.f17115b
            r7 = r10[r7]
            int r9 = r9 + r7
            if (r9 <= r6) goto Ld4
            android.util.Log.isLoggable(r2, r1)
            goto L100
        Ld4:
            int r8 = r8 + 8
            if (r8 < 0) goto Lf9
            int r7 = r12.remaining()
            if (r8 <= r7) goto Ldf
            goto Lf9
        Ldf:
            if (r9 < 0) goto Lf5
            int r9 = r9 + r8
            int r7 = r12.remaining()
            if (r9 <= r7) goto Le9
            goto Lf5
        Le9:
            int r11 = r12.remaining()
            int r11 = r11 - r8
            if (r11 < r5) goto Lf4
            short r0 = r12.getShort(r8)
        Lf4:
            return r0
        Lf5:
            android.util.Log.isLoggable(r2, r1)
            goto L100
        Lf9:
            android.util.Log.isLoggable(r2, r1)
            goto L100
        Lfd:
            android.util.Log.isLoggable(r2, r1)
        L100:
            int r3 = r3 + 1
            goto L81
        L104:
            return r0
        L105:
            android.util.Log.isLoggable(r2, r1)
            return r0
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final int a(java.nio.ByteBuffer r2, Lc.g r3) throws java.io.IOException {
            r1 = this;
            Rc.l$a r1 = new Rc.l$a
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.<init>(r2)
            P0.o.h(r3, r0)
            int r1 = e(r1, r3)
            return r1
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final com.bumptech.glide.load.ImageHeaderParser.ImageType b(java.nio.ByteBuffer r2) throws java.io.IOException {
            r1 = this;
            Rc.l$a r1 = new Rc.l$a
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.<init>(r2)
            com.bumptech.glide.load.ImageHeaderParser$ImageType r1 = f(r1)
            return r1
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final com.bumptech.glide.load.ImageHeaderParser.ImageType c(java.io.InputStream r2) throws java.io.IOException {
            r1 = this;
            Rc.l$c r1 = new Rc.l$c
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.<init>(r2)
            com.bumptech.glide.load.ImageHeaderParser$ImageType r1 = f(r1)
            return r1
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final int d(java.io.InputStream r2, Lc.g r3) throws java.io.IOException {
            r1 = this;
            Rc.l$c r1 = new Rc.l$c
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.<init>(r2)
            P0.o.h(r3, r0)
            int r1 = e(r1, r3)
            return r1
    }
}
