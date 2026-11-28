package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ic.h<Ic.b> f17125f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ic.h<Ic.j> f17126g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Ic.h<java.lang.Boolean> f17127h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Ic.h<java.lang.Boolean> f17128i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.util.Set<java.lang.String> f17129j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Rc.n.a f17130k = null;
    public static final java.util.Set<com.bumptech.glide.load.ImageHeaderParser.ImageType> l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final java.util.ArrayDeque f17131m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.b f17132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.util.DisplayMetrics f17133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lc.g f17134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f17135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rc.s f17136e;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Rc.n.b {
        @Override // Rc.n.b
        public final void a() {
                r0 = this;
                return
        }

        @Override // Rc.n.b
        public final void b(Lc.b r1, android.graphics.Bitmap r2) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();

        void b(Lc.b r1, android.graphics.Bitmap r2) throws java.io.IOException;
    }

    static {
            java.lang.String r0 = "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat"
            Ic.b r1 = Ic.b.DEFAULT
            Ic.h r0 = Ic.h.a(r1, r0)
            Rc.n.f17125f = r0
            Ic.h r0 = new Ic.h
            Ic.h$a r1 = Ic.h.f7589e
            r2 = 0
            java.lang.String r3 = "com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace"
            r0.<init>(r3, r2, r1)
            Rc.n.f17126g = r0
            Rc.m$e r0 = Rc.m.f17118a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.String r1 = "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize"
            Ic.h r1 = Ic.h.a(r0, r1)
            Rc.n.f17127h = r1
            java.lang.String r1 = "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode"
            Ic.h r0 = Ic.h.a(r0, r1)
            Rc.n.f17128i = r0
            java.util.HashSet r0 = new java.util.HashSet
            java.lang.String r1 = "image/vnd.wap.wbmp"
            java.lang.String r2 = "image/x-ico"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.<init>(r1)
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r0)
            Rc.n.f17129j = r0
            Rc.n$a r0 = new Rc.n$a
            r0.<init>()
            Rc.n.f17130k = r0
            com.bumptech.glide.load.ImageHeaderParser$ImageType r0 = com.bumptech.glide.load.ImageHeaderParser.ImageType.JPEG
            com.bumptech.glide.load.ImageHeaderParser$ImageType r1 = com.bumptech.glide.load.ImageHeaderParser.ImageType.PNG_A
            com.bumptech.glide.load.ImageHeaderParser$ImageType r2 = com.bumptech.glide.load.ImageHeaderParser.ImageType.PNG
            java.util.EnumSet r0 = java.util.EnumSet.of(r0, r1, r2)
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r0)
            Rc.n.l = r0
            char[] r0 = p103ed.l.f57242a
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r1 = 0
            r0.<init>(r1)
            Rc.n.f17131m = r0
            return
    }

    public n(java.util.ArrayList r2, android.util.DisplayMetrics r3, Lc.b r4, Lc.g r5) {
            r1 = this;
            r1.<init>()
            Rc.s r0 = Rc.s.a()
            r1.f17136e = r0
            r1.f17135d = r2
            java.lang.String r2 = "Argument must not be null"
            P0.o.h(r3, r2)
            r1.f17133b = r3
            P0.o.h(r4, r2)
            r1.f17132a = r4
            P0.o.h(r5, r2)
            r1.f17134c = r5
            return
    }

    public static android.graphics.Bitmap c(Rc.t r8, android.graphics.BitmapFactory.Options r9, Rc.n.b r10, Lc.b r11) throws java.io.IOException {
            boolean r0 = r9.inJustDecodeBounds
            if (r0 != 0) goto La
            r10.a()
            r8.b()
        La:
            int r0 = r9.outWidth
            int r1 = r9.outHeight
            java.lang.String r2 = r9.outMimeType
            java.util.concurrent.locks.Lock r3 = Rc.B.f17087d
            r3.lock()
            android.graphics.Bitmap r8 = r8.a(r9)     // Catch: java.lang.IllegalArgumentException -> L1d java.lang.Throwable -> L5e
            r3.unlock()
            return r8
        L1d:
            r3 = move-exception
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L5e
            java.lang.String r5 = "Exception decoding bitmap, outWidth: "
            java.lang.String r6 = ", outHeight: "
            java.lang.String r7 = ", outMimeType: "
            java.lang.StringBuilder r0 = A.e.d(r5, r0, r6, r1, r7)     // Catch: java.lang.Throwable -> L5e
            r0.append(r2)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r1 = ", inBitmap: "
            r0.append(r1)     // Catch: java.lang.Throwable -> L5e
            android.graphics.Bitmap r1 = r9.inBitmap     // Catch: java.lang.Throwable -> L5e
            java.lang.String r1 = d(r1)     // Catch: java.lang.Throwable -> L5e
            r0.append(r1)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L5e
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r0 = "Downsampler"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L5e
            android.graphics.Bitmap r0 = r9.inBitmap     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L5d
            r11.c(r0)     // Catch: java.io.IOException -> L5c java.lang.Throwable -> L5e
            r0 = 0
            r9.inBitmap = r0     // Catch: java.io.IOException -> L5c java.lang.Throwable -> L5e
            android.graphics.Bitmap r8 = c(r8, r9, r10, r11)     // Catch: java.io.IOException -> L5c java.lang.Throwable -> L5e
            java.util.concurrent.locks.Lock r9 = Rc.B.f17087d
            r9.unlock()
            return r8
        L5c:
            throw r4     // Catch: java.lang.Throwable -> L5e
        L5d:
            throw r4     // Catch: java.lang.Throwable -> L5e
        L5e:
            r8 = move-exception
            java.util.concurrent.locks.Lock r9 = Rc.B.f17087d
            r9.unlock()
            throw r8
    }

    @android.annotation.TargetApi(19)
    public static java.lang.String d(android.graphics.Bitmap r3) {
            if (r3 != 0) goto L4
            r3 = 0
            return r3
        L4:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = " ("
            r0.<init>(r1)
            int r1 = r3.getAllocationByteCount()
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "["
            r1.<init>(r2)
            int r2 = r3.getWidth()
            r1.append(r2)
            java.lang.String r2 = "x"
            r1.append(r2)
            int r2 = r3.getHeight()
            r1.append(r2)
            java.lang.String r2 = "] "
            r1.append(r2)
            android.graphics.Bitmap$Config r3 = r3.getConfig()
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = r1.toString()
            return r3
    }

    public static void e(android.graphics.BitmapFactory.Options r3) {
            r0 = 0
            r3.inTempStorage = r0
            r1 = 0
            r3.inDither = r1
            r3.inScaled = r1
            r2 = 1
            r3.inSampleSize = r2
            r3.inPreferredConfig = r0
            r3.inJustDecodeBounds = r1
            r3.inDensity = r1
            r3.inTargetDensity = r1
            r3.inPreferredColorSpace = r0
            r3.outColorSpace = r0
            r3.outConfig = r0
            r3.outWidth = r1
            r3.outHeight = r1
            r3.outMimeType = r0
            r3.inBitmap = r0
            r3.inMutable = r2
            return
    }

    public final Rc.C1885e a(Rc.t r15, int r16, int r17, Ic.i r18, Rc.n.b r19) throws java.io.IOException {
            r14 = this;
            r0 = r18
            Lc.g r2 = r14.f17134c
            r3 = 65536(0x10000, float:9.1835E-41)
            java.lang.Class<byte[]> r4 = byte[].class
            java.lang.Object r2 = r2.d(r3, r4)
            r12 = r2
            byte[] r12 = (byte[]) r12
            java.lang.Class<Rc.n> r2 = Rc.n.class
            monitor-enter(r2)
            java.util.ArrayDeque r13 = Rc.n.f17131m     // Catch: java.lang.Throwable -> L27
            monitor-enter(r13)     // Catch: java.lang.Throwable -> L27
            java.lang.Object r3 = r13.poll()     // Catch: java.lang.Throwable -> La4
            android.graphics.BitmapFactory$Options r3 = (android.graphics.BitmapFactory.Options) r3     // Catch: java.lang.Throwable -> La4
            monitor-exit(r13)     // Catch: java.lang.Throwable -> La4
            if (r3 != 0) goto L2a
            android.graphics.BitmapFactory$Options r3 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Throwable -> L27
            r3.<init>()     // Catch: java.lang.Throwable -> L27
            e(r3)     // Catch: java.lang.Throwable -> L27
            goto L2a
        L27:
            r0 = move-exception
            goto La7
        L2a:
            monitor-exit(r2)
            r3.inTempStorage = r12
            Ic.h<Ic.b> r2 = Rc.n.f17125f
            java.lang.Object r2 = r0.c(r2)
            r5 = r2
            Ic.b r5 = (Ic.b) r5
            Ic.h<Ic.j> r2 = Rc.n.f17126g
            java.lang.Object r2 = r0.c(r2)
            r6 = r2
            Ic.j r6 = (Ic.j) r6
            Ic.h<Rc.m> r2 = Rc.m.f17123f
            java.lang.Object r2 = r0.c(r2)
            r4 = r2
            Rc.m r4 = (Rc.m) r4
            Ic.h<java.lang.Boolean> r2 = Rc.n.f17127h
            java.lang.Object r2 = r0.c(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r10 = r2.booleanValue()
            Ic.h<java.lang.Boolean> r2 = Rc.n.f17128i
            java.lang.Object r7 = r0.c(r2)
            if (r7 == 0) goto L73
            java.lang.Object r0 = r0.c(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L73
            r0 = 1
        L69:
            r1 = r14
            r2 = r15
            r8 = r16
            r9 = r17
            r11 = r19
            r7 = r0
            goto L75
        L73:
            r0 = 0
            goto L69
        L75:
            android.graphics.Bitmap r0 = r1.b(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L90
            Lc.b r2 = r14.f17132a     // Catch: java.lang.Throwable -> L90
            Rc.e r0 = Rc.C1885e.d(r2, r0)     // Catch: java.lang.Throwable -> L90
            e(r3)
            monitor-enter(r13)
            r13.offer(r3)     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L8d
            Lc.g r1 = r14.f17134c
            r1.h(r12)
            return r0
        L8d:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L8d
            throw r0
        L90:
            r0 = move-exception
            e(r3)
            java.util.ArrayDeque r4 = Rc.n.f17131m
            monitor-enter(r4)
            r4.offer(r3)     // Catch: java.lang.Throwable -> La1
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La1
            Lc.g r1 = r14.f17134c
            r1.h(r12)
            throw r0
        La1:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La1
            throw r0
        La4:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> La4
            throw r0     // Catch: java.lang.Throwable -> L27
        La7:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L27
            throw r0
    }

    public final android.graphics.Bitmap b(Rc.t r29, android.graphics.BitmapFactory.Options r30, Rc.m r31, Ic.b r32, Ic.j r33, boolean r34, int r35, int r36, boolean r37, Rc.n.b r38) throws java.io.IOException {
            r28 = this;
            r0 = r28
            r1 = r29
            r2 = r30
            r3 = r31
            r5 = r38
            r6 = 1
            int r7 = p103ed.h.f57232a
            android.os.SystemClock.elapsedRealtimeNanos()
            r2.inJustDecodeBounds = r6
            Lc.b r7 = r0.f17132a
            c(r1, r2, r5, r7)
            r8 = 0
            r2.inJustDecodeBounds = r8
            int r9 = r2.outWidth
            int r10 = r2.outHeight
            int[] r9 = new int[]{r9, r10}
            r10 = r9[r8]
            r9 = r9[r6]
            r11 = -1
            if (r10 == r11) goto L2f
            if (r9 != r11) goto L2c
            goto L2f
        L2c:
            r11 = r34
            goto L30
        L2f:
            r11 = r8
        L30:
            int r12 = r1.c()
            r13 = 90
            r14 = 270(0x10e, float:3.78E-43)
            switch(r12) {
                case 3: goto L41;
                case 4: goto L41;
                case 5: goto L3f;
                case 6: goto L3f;
                case 7: goto L3d;
                case 8: goto L3d;
                default: goto L3b;
            }
        L3b:
            r15 = r8
            goto L43
        L3d:
            r15 = r14
            goto L43
        L3f:
            r15 = r13
            goto L43
        L41:
            r15 = 180(0xb4, float:2.52E-43)
        L43:
            switch(r12) {
                case 2: goto L49;
                case 3: goto L49;
                case 4: goto L49;
                case 5: goto L49;
                case 6: goto L49;
                case 7: goto L49;
                case 8: goto L49;
                default: goto L46;
            }
        L46:
            r16 = r8
            goto L4b
        L49:
            r16 = r6
        L4b:
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r35
            if (r6 != r8) goto L5e
            if (r15 == r13) goto L5a
            if (r15 != r14) goto L56
            goto L5a
        L56:
            r14 = r36
            r6 = r10
            goto L60
        L5a:
            r14 = r36
            r6 = r9
            goto L60
        L5e:
            r14 = r36
        L60:
            if (r14 != r8) goto L6c
            if (r15 == r13) goto L6b
            r8 = 270(0x10e, float:3.78E-43)
            if (r15 != r8) goto L69
            goto L6b
        L69:
            r14 = r9
            goto L6c
        L6b:
            r14 = r10
        L6c:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r8 = r1.d()
            r36 = 0
            r18 = 1065353216(0x3f800000, float:1.0)
            java.lang.String r13 = "Downsampler"
            if (r10 <= 0) goto L7a
            if (r9 > 0) goto L82
        L7a:
            r4 = r10
            r19 = r11
            r17 = r12
            r0 = 3
            goto L1f3
        L82:
            r17 = r12
            r12 = 90
            if (r15 == r12) goto L90
            r12 = 270(0x10e, float:3.78E-43)
            if (r15 != r12) goto L8d
            goto L90
        L8d:
            r15 = r9
            r12 = r10
            goto L92
        L90:
            r12 = r9
            r15 = r10
        L92:
            float r4 = r3.b(r12, r15, r6, r14)
            int r19 = (r4 > r36 ? 1 : (r4 == r36 ? 0 : -1))
            if (r19 <= 0) goto L1b7
            r19 = r11
            Rc.m$g r11 = r3.a(r12, r15, r6, r14)
            if (r11 == 0) goto L1af
            float r0 = (float) r12
            r34 = r0
            float r0 = r4 * r34
            r21 = r9
            r20 = r10
            double r9 = (double) r0
            r22 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r9 = r9 + r22
            int r0 = (int) r9
            float r9 = (float) r15
            float r10 = r4 * r9
            r24 = r9
            double r9 = (double) r10
            double r9 = r9 + r22
            int r9 = (int) r9
            int r0 = r12 / r0
            int r9 = r15 / r9
            Rc.m$g r10 = Rc.m.g.MEMORY
            if (r11 != r10) goto Lc7
            int r0 = java.lang.Math.max(r0, r9)
            goto Lcb
        Lc7:
            int r0 = java.lang.Math.min(r0, r9)
        Lcb:
            int r0 = java.lang.Integer.highestOneBit(r0)
            r9 = 1
            int r0 = java.lang.Math.max(r9, r0)
            if (r11 != r10) goto Lde
            float r10 = (float) r0
            float r4 = r18 / r4
            int r4 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r4 >= 0) goto Lde
            int r0 = r0 << r9
        Lde:
            r2.inSampleSize = r0
            com.bumptech.glide.load.ImageHeaderParser$ImageType r4 = com.bumptech.glide.load.ImageHeaderParser.ImageType.JPEG
            if (r8 != r4) goto L101
            r4 = 8
            int r8 = java.lang.Math.min(r0, r4)
            float r8 = (float) r8
            float r9 = r34 / r8
            double r9 = (double) r9
            double r9 = java.lang.Math.ceil(r9)
            int r9 = (int) r9
            float r8 = r24 / r8
            double r10 = (double) r8
            double r10 = java.lang.Math.ceil(r10)
            int r8 = (int) r10
            int r0 = r0 / r4
            if (r0 <= 0) goto L155
            int r9 = r9 / r0
            int r8 = r8 / r0
            goto L155
        L101:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r4 = com.bumptech.glide.load.ImageHeaderParser.ImageType.PNG
            if (r8 == r4) goto L144
            com.bumptech.glide.load.ImageHeaderParser$ImageType r4 = com.bumptech.glide.load.ImageHeaderParser.ImageType.PNG_A
            if (r8 != r4) goto L10a
            goto L144
        L10a:
            boolean r4 = r8.isWebp()
            if (r4 == 0) goto L11e
            float r0 = (float) r0
            float r4 = r34 / r0
            int r9 = java.lang.Math.round(r4)
            float r0 = r24 / r0
            int r8 = java.lang.Math.round(r0)
            goto L155
        L11e:
            int r4 = r12 % r0
            if (r4 != 0) goto L126
            int r4 = r15 % r0
            if (r4 == 0) goto L128
        L126:
            r9 = 1
            goto L12d
        L128:
            int r9 = r12 / r0
            int r8 = r15 / r0
            goto L155
        L12d:
            r2.inJustDecodeBounds = r9
            c(r1, r2, r5, r7)
            r0 = 0
            r2.inJustDecodeBounds = r0
            int r4 = r2.outWidth
            int r8 = r2.outHeight
            int[] r4 = new int[]{r4, r8}
            r8 = r4[r0]
            r0 = r4[r9]
            r9 = r8
            r8 = r0
            goto L155
        L144:
            float r0 = (float) r0
            float r4 = r34 / r0
            double r8 = (double) r4
            double r8 = java.lang.Math.floor(r8)
            int r9 = (int) r8
            float r0 = r24 / r0
            double r10 = (double) r0
            double r10 = java.lang.Math.floor(r10)
            int r8 = (int) r10
        L155:
            float r0 = r3.b(r9, r8, r6, r14)
            double r3 = (double) r0
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 > 0) goto L162
            r10 = r3
            goto L164
        L162:
            double r10 = r8 / r3
        L164:
            r24 = 4746794007244308480(0x41dfffffffc00000, double:2.147483647E9)
            double r10 = r10 * r24
            long r10 = java.lang.Math.round(r10)
            int r10 = (int) r10
            double r11 = (double) r10
            double r11 = r11 * r3
            double r11 = r11 + r22
            int r11 = (int) r11
            float r12 = (float) r11
            float r10 = (float) r10
            float r12 = r12 / r10
            r26 = r8
            double r8 = (double) r12
            double r8 = r3 / r8
            double r10 = (double) r11
            double r8 = r8 * r10
            double r8 = r8 + r22
            int r8 = (int) r8
            r2.inTargetDensity = r8
            if (r0 > 0) goto L187
            goto L189
        L187:
            double r3 = r26 / r3
        L189:
            double r3 = r3 * r24
            long r3 = java.lang.Math.round(r3)
            int r0 = (int) r3
            r2.inDensity = r0
            int r3 = r2.inTargetDensity
            if (r3 <= 0) goto L19f
            if (r0 <= 0) goto L19f
            if (r3 == r0) goto L19f
            r9 = 1
            r2.inScaled = r9
        L19d:
            r0 = 2
            goto L1a5
        L19f:
            r0 = 0
            r2.inTargetDensity = r0
            r2.inDensity = r0
            goto L19d
        L1a5:
            android.util.Log.isLoggable(r13, r0)
            r0 = r28
            r4 = r20
            r9 = r21
            goto L1fe
        L1af:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot round with null rounding"
            r0.<init>(r1)
            throw r0
        L1b7:
            r21 = r9
            r20 = r10
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot scale with factor: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r2 = " from: "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r2 = ", source: ["
            r1.append(r2)
            java.lang.String r2 = "x"
            java.lang.String r3 = "], target: ["
            r4 = r20
            I3.C1283d.f(r1, r4, r2, r9, r3)
            r1.append(r6)
            r1.append(r2)
            r1.append(r14)
            java.lang.String r2 = "]"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L1f3:
            boolean r3 = android.util.Log.isLoggable(r13, r0)
            if (r3 == 0) goto L1fc
            java.util.Objects.toString(r8)
        L1fc:
            r0 = r28
        L1fe:
            Rc.s r3 = r0.f17136e
            r10 = r16
            r8 = r19
            boolean r3 = r3.b(r6, r14, r8, r10)
            if (r3 == 0) goto L212
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.HARDWARE
            r2.inPreferredConfig = r8
            r8 = 0
            r2.inMutable = r8
            goto L213
        L212:
            r8 = 0
        L213:
            if (r3 == 0) goto L217
        L215:
            r3 = 1
            goto L247
        L217:
            Ic.b r3 = Ic.b.PREFER_ARGB_8888
            r10 = r32
            if (r10 == r3) goto L242
            com.bumptech.glide.load.ImageHeaderParser$ImageType r3 = r1.d()     // Catch: java.io.IOException -> L226
            boolean r3 = r3.hasAlpha()     // Catch: java.io.IOException -> L226
            goto L231
        L226:
            r3 = 3
            boolean r3 = android.util.Log.isLoggable(r13, r3)
            if (r3 == 0) goto L230
            java.util.Objects.toString(r10)
        L230:
            r3 = r8
        L231:
            if (r3 == 0) goto L236
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
            goto L238
        L236:
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.RGB_565
        L238:
            r2.inPreferredConfig = r3
            android.graphics.Bitmap$Config r10 = android.graphics.Bitmap.Config.RGB_565
            if (r3 != r10) goto L215
            r3 = 1
            r2.inDither = r3
            goto L247
        L242:
            r3 = 1
            android.graphics.Bitmap$Config r10 = android.graphics.Bitmap.Config.ARGB_8888
            r2.inPreferredConfig = r10
        L247:
            if (r4 < 0) goto L24e
            if (r9 < 0) goto L24e
            if (r37 == 0) goto L24e
            goto L289
        L24e:
            int r6 = r2.inTargetDensity
            if (r6 <= 0) goto L25a
            int r10 = r2.inDensity
            if (r10 <= 0) goto L25a
            if (r6 == r10) goto L25a
            r10 = r3
            goto L25b
        L25a:
            r10 = r8
        L25b:
            if (r10 == 0) goto L263
            float r6 = (float) r6
            int r10 = r2.inDensity
            float r10 = (float) r10
            float r6 = r6 / r10
            goto L265
        L263:
            r6 = r18
        L265:
            int r10 = r2.inSampleSize
            float r4 = (float) r4
            float r10 = (float) r10
            float r4 = r4 / r10
            double r11 = (double) r4
            double r11 = java.lang.Math.ceil(r11)
            int r4 = (int) r11
            float r9 = (float) r9
            float r9 = r9 / r10
            double r9 = (double) r9
            double r9 = java.lang.Math.ceil(r9)
            int r9 = (int) r9
            float r4 = (float) r4
            float r4 = r4 * r6
            int r4 = java.lang.Math.round(r4)
            float r9 = (float) r9
            float r9 = r9 * r6
            int r14 = java.lang.Math.round(r9)
            r6 = 2
            android.util.Log.isLoggable(r13, r6)
            r6 = r4
        L289:
            if (r6 <= 0) goto L2a0
            if (r14 <= 0) goto L2a0
            android.graphics.Bitmap$Config r4 = r2.inPreferredConfig
            android.graphics.Bitmap$Config r9 = android.graphics.Bitmap.Config.HARDWARE
            if (r4 != r9) goto L294
            goto L2a0
        L294:
            android.graphics.Bitmap$Config r9 = r2.outConfig
            if (r9 != 0) goto L299
            goto L29a
        L299:
            r4 = r9
        L29a:
            android.graphics.Bitmap r4 = r7.b(r6, r14, r4)
            r2.inBitmap = r4
        L2a0:
            if (r33 == 0) goto L2c2
            Ic.j r4 = Ic.j.DISPLAY_P3
            r6 = r33
            if (r6 != r4) goto L2b4
            android.graphics.ColorSpace r4 = r2.outColorSpace
            if (r4 == 0) goto L2b4
            boolean r4 = r4.isWideGamut()
            if (r4 == 0) goto L2b4
            r6 = r3
            goto L2b5
        L2b4:
            r6 = r8
        L2b5:
            if (r6 == 0) goto L2ba
            android.graphics.ColorSpace$Named r3 = android.graphics.ColorSpace.Named.DISPLAY_P3
            goto L2bc
        L2ba:
            android.graphics.ColorSpace$Named r3 = android.graphics.ColorSpace.Named.SRGB
        L2bc:
            android.graphics.ColorSpace r3 = android.graphics.ColorSpace.get(r3)
            r2.inPreferredColorSpace = r3
        L2c2:
            android.graphics.Bitmap r1 = c(r1, r2, r5, r7)
            r5.b(r7, r1)
            r6 = 2
            boolean r3 = android.util.Log.isLoggable(r13, r6)
            if (r3 == 0) goto L2e2
            d(r1)
            android.graphics.Bitmap r2 = r2.inBitmap
            d(r2)
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r2.getName()
            android.os.SystemClock.elapsedRealtimeNanos()
        L2e2:
            if (r1 == 0) goto L380
            android.util.DisplayMetrics r0 = r0.f17133b
            int r0 = r0.densityDpi
            r1.setDensity(r0)
            switch(r17) {
                case 2: goto L2f1;
                case 3: goto L2f1;
                case 4: goto L2f1;
                case 5: goto L2f1;
                case 6: goto L2f1;
                case 7: goto L2f1;
                case 8: goto L2f1;
                default: goto L2ee;
            }
        L2ee:
            r3 = r1
            goto L376
        L2f1:
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r2 = 1127481344(0x43340000, float:180.0)
            r3 = 1119092736(0x42b40000, float:90.0)
            r4 = -1028390912(0xffffffffc2b40000, float:-90.0)
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            switch(r17) {
                case 2: goto L329;
                case 3: goto L325;
                case 4: goto L31c;
                case 5: goto L313;
                case 6: goto L30f;
                case 7: goto L306;
                case 8: goto L302;
                default: goto L301;
            }
        L301:
            goto L32e
        L302:
            r0.setRotate(r4)
            goto L32e
        L306:
            r0.setRotate(r4)
            r4 = r18
            r0.postScale(r5, r4)
            goto L32e
        L30f:
            r0.setRotate(r3)
            goto L32e
        L313:
            r4 = r18
            r0.setRotate(r3)
            r0.postScale(r5, r4)
            goto L32e
        L31c:
            r4 = r18
            r0.setRotate(r2)
            r0.postScale(r5, r4)
            goto L32e
        L325:
            r0.setRotate(r2)
            goto L32e
        L329:
            r4 = r18
            r0.setScale(r5, r4)
        L32e:
            android.graphics.RectF r2 = new android.graphics.RectF
            int r3 = r1.getWidth()
            float r3 = (float) r3
            int r4 = r1.getHeight()
            float r4 = (float) r4
            r5 = r36
            r2.<init>(r5, r5, r3, r4)
            r0.mapRect(r2)
            float r3 = r2.width()
            int r3 = java.lang.Math.round(r3)
            float r4 = r2.height()
            int r4 = java.lang.Math.round(r4)
            android.graphics.Bitmap$Config r5 = r1.getConfig()
            if (r5 == 0) goto L35d
            android.graphics.Bitmap$Config r5 = r1.getConfig()
            goto L35f
        L35d:
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
        L35f:
            android.graphics.Bitmap r3 = r7.e(r3, r4, r5)
            float r4 = r2.left
            float r4 = -r4
            float r2 = r2.top
            float r2 = -r2
            r0.postTranslate(r4, r2)
            boolean r2 = r1.hasAlpha()
            r3.setHasAlpha(r2)
            Rc.B.a(r1, r3, r0)
        L376:
            boolean r0 = r1.equals(r3)
            if (r0 != 0) goto L381
            r7.c(r1)
            goto L381
        L380:
            r3 = 0
        L381:
            return r3
    }
}
