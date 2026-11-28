package p179i7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static java.io.File f59678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.regex.Pattern f59679b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.regex.Pattern f59680c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f59681d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f59682e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f59683f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.regex.Pattern f59684g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static java.util.ArrayList<java.lang.Integer> f59685h;

    static {
            java.lang.String r0 = "(\\d+)x(\\d+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            p179i7.a.f59679b = r0
            java.lang.String r0 = "^(?:\\{w\\}x\\{h\\}|\\d+x\\d+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            p179i7.a.f59680c = r0
            r0 = 2
            byte[] r1 = new byte[r0]
            r1 = {x0034: FILL_ARRAY_DATA , data: [-1, -40} // fill-array
            p179i7.a.f59681d = r1
            byte[] r0 = new byte[r0]
            r0 = {x003a: FILL_ARRAY_DATA , data: [-1, -39} // fill-array
            p179i7.a.f59682e = r0
            r0 = 4
            byte[] r0 = new byte[r0]
            r0 = {x0040: FILL_ARRAY_DATA , data: [-119, 80, 78, 71} // fill-array
            p179i7.a.f59683f = r0
            java.lang.String r0 = "([0-9]+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            p179i7.a.f59684g = r0
            r0 = 0
            p179i7.a.f59685h = r0
            return
    }

    public static java.lang.String a(int r1, int r2, boolean r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = "x"
            r0.append(r1)
            r0.append(r2)
            if (r3 == 0) goto L15
            java.lang.String r1 = "cc"
            goto L17
        L15:
            java.lang.String r1 = "bb"
        L17:
            java.lang.String r2 = ".jpg"
            java.lang.String r1 = J3.B.a(r0, r1, r2)
            return r1
    }

    public static void b(java.io.File r5) {
            r5.getAbsolutePath()
            boolean r0 = r5.exists()
            if (r0 == 0) goto L2f
            java.io.File[] r0 = r5.listFiles()
            if (r0 == 0) goto L38
            int r1 = r0.length
            if (r1 != 0) goto L13
            goto L38
        L13:
            int r1 = r0.length
            r2 = 0
        L15:
            if (r2 >= r1) goto L2f
            r3 = r0[r2]
            boolean r4 = r3.isDirectory()
            if (r4 == 0) goto L23
            b(r3)
            goto L2c
        L23:
            boolean r4 = r3.delete()
            if (r4 != 0) goto L2c
            r3.getAbsolutePath()
        L2c:
            int r2 = r2 + 1
            goto L15
        L2f:
            boolean r0 = r5.delete()
            if (r0 != 0) goto L38
            r5.getAbsolutePath()
        L38:
            return
    }

    public static java.io.File c(long r2) {
            java.io.File r0 = new java.io.File
            java.io.File r1 = g()
            java.lang.String r1 = r1.getAbsolutePath()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r0.<init>(r1, r2)
            return r0
    }

    public static java.io.File d(long r0) {
            java.io.File r0 = c(r0)
            boolean r1 = r0.isDirectory()
            if (r1 != 0) goto Ld
            r0.mkdirs()
        Ld:
            return r0
    }

    public static p179i7.i e(java.lang.String r3) {
            if (r3 == 0) goto L26
            boolean r0 = k(r3)
            if (r0 == 0) goto L9
            goto L26
        L9:
            i7.i r0 = new i7.i
            r0.<init>()
            r1 = 47
            int r1 = r3.lastIndexOf(r1)
            int r1 = r1 + 1
            r2 = 0
            r3.substring(r2, r1)
            int r2 = r3.length()
            java.lang.String r3 = r3.substring(r1, r2)
            l(r0, r3)
            return r0
        L26:
            r3 = 0
            return r3
    }

    public static java.lang.String f(long r1) {
            java.lang.String r0 = "offline:"
            java.lang.String r1 = C3.J.b(r1, r0)
            return r1
    }

    public static java.io.File g() {
            java.io.File r0 = p179i7.a.f59678a
            if (r0 == 0) goto L5
            return r0
        L5:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.io.File r1 = new java.io.File
            java.io.File r0 = r0.getNoBackupFilesDir()
            java.lang.String r2 = "imageAssets"
            r1.<init>(r0, r2)
            boolean r0 = r1.isDirectory()
            if (r0 != 0) goto L1f
            r1.mkdirs()
        L1f:
            boolean r0 = r1.isDirectory()
            if (r0 == 0) goto L27
            p179i7.a.f59678a = r1
        L27:
            return r1
    }

    public static boolean h(long r6) {
            java.io.File r6 = c(r6)
            boolean r7 = r6.exists()
            r0 = 0
            r1 = 1
            if (r7 == 0) goto L14
            boolean r7 = r6.isDirectory()
            if (r7 == 0) goto L14
            r7 = r1
            goto L15
        L14:
            r7 = r0
        L15:
            if (r7 == 0) goto L84
            java.io.File[] r6 = r6.listFiles()
            java.util.ArrayList<java.lang.Integer> r7 = p179i7.a.f59685h
            if (r7 != 0) goto L45
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            p179i7.a.f59685h = r7
            i7.b[] r7 = p179i7.b.values()
            int r2 = r7.length
            r3 = r0
        L2c:
            if (r3 >= r2) goto L40
            r4 = r7[r3]
            java.util.ArrayList<java.lang.Integer> r5 = p179i7.a.f59685h
            int r4 = r4.a()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.add(r4)
            int r3 = r3 + 1
            goto L2c
        L40:
            java.util.ArrayList<java.lang.Integer> r7 = p179i7.a.f59685h
            r7.trimToSize()
        L45:
            if (r6 == 0) goto L7a
            int r7 = r6.length
            r2 = r0
            r3 = r2
        L4a:
            if (r2 >= r7) goto L7b
            r4 = r6[r2]
            if (r4 != 0) goto L51
            goto L77
        L51:
            java.lang.String r4 = r4.getName()
            java.util.regex.Pattern r5 = p179i7.a.f59684g
            java.util.regex.Matcher r4 = r5.matcher(r4)
            boolean r5 = r4.find()
            if (r5 == 0) goto L77
            java.lang.String r4 = r4.group()
            int r4 = java.lang.Integer.parseInt(r4)
            java.util.ArrayList<java.lang.Integer> r5 = p179i7.a.f59685h
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            boolean r4 = r5.contains(r4)
            if (r4 == 0) goto L77
            int r3 = r3 + 1
        L77:
            int r2 = r2 + 1
            goto L4a
        L7a:
            r3 = r0
        L7b:
            java.util.ArrayList<java.lang.Integer> r6 = p179i7.a.f59685h
            int r6 = r6.size()
            if (r6 != r3) goto L84
            return r1
        L84:
            return r0
    }

    public static boolean i(long r2) {
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            java.io.File r2 = c(r2)
            java.lang.String[] r2 = r2.list()
            if (r2 == 0) goto L17
            int r2 = r2.length
            if (r2 <= 0) goto L17
            r2 = 1
            return r2
        L17:
            return r1
    }

    public static boolean j(java.io.File r8) throws java.io.IOException {
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r0.<init>(r8)
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L24
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L24
            byte[] r2 = p179i7.a.f59683f     // Catch: java.lang.Throwable -> L42
            int r3 = r2.length     // Catch: java.lang.Throwable -> L42
            r1.mark(r3)     // Catch: java.lang.Throwable -> L42
            int r3 = r2.length     // Catch: java.lang.Throwable -> L42
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L42
            r5 = 0
            r1.read(r4, r5, r3)     // Catch: java.lang.Throwable -> L42
            boolean r2 = java.util.Arrays.equals(r4, r2)     // Catch: java.lang.Throwable -> L42
            if (r2 == 0) goto L26
            r1.close()     // Catch: java.lang.Throwable -> L24
            r0.close()
            return r5
        L24:
            r8 = move-exception
            goto L8e
        L26:
            r1.reset()     // Catch: java.lang.Throwable -> L42
            byte[] r2 = p179i7.a.f59681d     // Catch: java.lang.Throwable -> L42
            int r3 = r2.length     // Catch: java.lang.Throwable -> L42
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L42
            r1.read(r4, r5, r3)     // Catch: java.lang.Throwable -> L42
            boolean r2 = java.util.Arrays.equals(r4, r2)     // Catch: java.lang.Throwable -> L42
            r3 = 1
            if (r2 != 0) goto L44
            r8.getName()     // Catch: java.lang.Throwable -> L42
            r1.close()     // Catch: java.lang.Throwable -> L24
            r0.close()
            return r3
        L42:
            r8 = move-exception
            goto L85
        L44:
            r1.close()     // Catch: java.lang.Throwable -> L24
            r0.close()
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile
            java.lang.String r1 = "r"
            r0.<init>(r8, r1)
            long r1 = r8.length()     // Catch: java.lang.Throwable -> L73
            byte[] r4 = p179i7.a.f59682e     // Catch: java.lang.Throwable -> L73
            int r6 = r4.length     // Catch: java.lang.Throwable -> L73
            long r6 = (long) r6     // Catch: java.lang.Throwable -> L73
            long r1 = r1 - r6
            r0.seek(r1)     // Catch: java.lang.Throwable -> L73
            int r1 = r4.length     // Catch: java.lang.Throwable -> L73
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L73
            int r2 = r4.length     // Catch: java.lang.Throwable -> L73
            int r2 = r0.read(r1, r5, r2)     // Catch: java.lang.Throwable -> L73
            int r6 = r4.length     // Catch: java.lang.Throwable -> L73
            if (r2 < r6) goto L75
            boolean r1 = java.util.Arrays.equals(r1, r4)     // Catch: java.lang.Throwable -> L73
            if (r1 != 0) goto L6f
            goto L75
        L6f:
            r0.close()
            return r5
        L73:
            r8 = move-exception
            goto L7c
        L75:
            r8.getName()     // Catch: java.lang.Throwable -> L73
            r0.close()
            return r3
        L7c:
            r0.close()     // Catch: java.lang.Throwable -> L80
            goto L84
        L80:
            r0 = move-exception
            r8.addSuppressed(r0)
        L84:
            throw r8
        L85:
            r1.close()     // Catch: java.lang.Throwable -> L89
            goto L8d
        L89:
            r1 = move-exception
            r8.addSuppressed(r1)     // Catch: java.lang.Throwable -> L24
        L8d:
            throw r8     // Catch: java.lang.Throwable -> L24
        L8e:
            r0.close()     // Catch: java.lang.Throwable -> L92
            goto L96
        L92:
            r0 = move-exception
            r8.addSuppressed(r0)
        L96:
            throw r8
    }

    public static boolean k(java.lang.String r1) {
            if (r1 == 0) goto Lc
            java.lang.String r0 = "offline:"
            boolean r1 = r1.contains(r0)
            if (r1 == 0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public static void l(p179i7.i r10, java.lang.String r11) {
            r0 = 63
            int r0 = r11.indexOf(r0)
            r1 = 0
            if (r0 < 0) goto Ld
            java.lang.String r11 = r11.substring(r1, r0)
        Ld:
            java.util.regex.Pattern r0 = p179i7.a.f59679b
            java.util.regex.Matcher r2 = r0.matcher(r11)
            boolean r3 = r2.find()
            r4 = 1
            r5 = 2
            if (r3 == 0) goto L2e
            java.lang.String r3 = r2.group(r4)     // Catch: java.lang.NumberFormatException -> L2e
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L2e
            java.lang.String r2 = r2.group(r5)     // Catch: java.lang.NumberFormatException -> L2e
            int r1 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L2e
            r2 = r1
            r1 = r3
            goto L2f
        L2e:
            r2 = r1
        L2f:
            java.lang.String r3 = "\\n"
            java.lang.String[] r3 = r11.split(r3)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r7 = r4
        L3b:
            int r8 = r3.length
            if (r7 >= r8) goto L76
            r8 = r3[r7]
            if (r8 == 0) goto L73
            java.lang.String r9 = "resize"
            boolean r9 = r8.contains(r9)
            if (r9 != 0) goto L53
            java.lang.String r9 = "_"
            r6.append(r9)
            r6.append(r8)
            goto L73
        L53:
            java.util.regex.Matcher r8 = r0.matcher(r8)
            boolean r9 = r8.find()
            if (r9 == 0) goto L73
            java.lang.String r9 = r8.group(r4)     // Catch: java.lang.NumberFormatException -> L73
            int r9 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.NumberFormatException -> L73
            java.lang.String r8 = r8.group(r5)     // Catch: java.lang.NumberFormatException -> L73
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.NumberFormatException -> L73
            if (r9 <= 0) goto L73
            if (r8 <= 0) goto L73
            r2 = r8
            r1 = r9
        L73:
            int r7 = r7 + 1
            goto L3b
        L76:
            java.lang.String r0 = r6.toString()
            r0.getClass()
            r10.f59715a = r1
            r10.f59716b = r2
            java.lang.String r0 = "cc"
            boolean r0 = r11.contains(r0)
            r10.f59717c = r0
            java.lang.String r10 = "bb"
            r11.contains(r10)
            return
    }

    public static void m(long r3) {
            boolean r0 = i(r3)
            if (r0 == 0) goto L1f
            java.io.File r3 = d(r3)
            java.io.File[] r4 = r3.listFiles()
            if (r4 == 0) goto L1c
            int r0 = r4.length
            r1 = 0
        L12:
            if (r1 >= r0) goto L1c
            r2 = r4[r1]
            r2.delete()
            int r1 = r1 + 1
            goto L12
        L1c:
            r3.delete()
        L1f:
            return
    }

    public static java.lang.String n(int r5, int r6, java.lang.String r7) {
            r0 = 63
            int r0 = r7.indexOf(r0)
            r1 = 0
            if (r0 >= 0) goto Lb
            r2 = r7
            goto Lf
        Lb:
            java.lang.String r2 = r7.substring(r1, r0)
        Lf:
            if (r0 >= 0) goto L14
            java.lang.String r7 = ""
            goto L18
        L14:
            java.lang.String r7 = r7.substring(r0)
        L18:
            r0 = 47
            int r0 = r2.lastIndexOf(r0)
            r3 = 0
            if (r0 >= 0) goto L22
            return r3
        L22:
            int r0 = r0 + 1
            java.lang.String r1 = r2.substring(r1, r0)
            java.lang.String r0 = r2.substring(r0)
            java.util.regex.Pattern r2 = p179i7.a.f59680c
            java.util.regex.Matcher r2 = r2.matcher(r0)
            boolean r4 = r2.find()
            if (r4 != 0) goto L39
            return r3
        L39:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r3.append(r5)
            java.lang.String r5 = "x"
            r3.append(r5)
            r3.append(r6)
            int r5 = r2.end()
            java.lang.String r5 = r0.substring(r5)
            r3.append(r5)
            r3.append(r7)
            java.lang.String r5 = r3.toString()
            return r5
    }

    public static void o(long r9, byte[] r11) {
            int r0 = r11.length
            if (r0 == 0) goto Lb5
            r0 = 0
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 != 0) goto Lb
            goto Lb5
        Lb:
            java.io.File r9 = d(r9)
            android.graphics.BitmapFactory$Options r10 = new android.graphics.BitmapFactory$Options
            r10.<init>()
            r0 = 1
            r10.inJustDecodeBounds = r0
            int r1 = r11.length
            r2 = 0
            android.graphics.BitmapFactory.decodeByteArray(r11, r2, r1, r10)
            i7.b[] r1 = p179i7.b.values()
            int r3 = r1.length
            r4 = r2
            r5 = r4
        L23:
            if (r4 >= r3) goto L32
            r6 = r1[r4]
            int r6 = r6.a()
            int r5 = java.lang.Math.max(r5, r6)
            int r4 = r4 + 1
            goto L23
        L32:
            if (r5 <= 0) goto L47
            int r1 = r10.outWidth
            if (r1 <= 0) goto L47
            int r3 = r10.outHeight
            if (r3 <= 0) goto L47
            int r1 = java.lang.Math.min(r1, r3)
            int r1 = r1 / r5
            int r1 = java.lang.Math.max(r0, r1)
            r10.inSampleSize = r1
        L47:
            r10.inJustDecodeBounds = r2
            int r1 = r11.length
            android.graphics.Bitmap r10 = android.graphics.BitmapFactory.decodeByteArray(r11, r2, r1, r10)
            if (r10 != 0) goto L52
            goto Lb5
        L52:
            i7.b[] r11 = p179i7.b.values()     // Catch: java.lang.Throwable -> L77
            int r1 = r11.length     // Catch: java.lang.Throwable -> L77
            r3 = r2
        L58:
            if (r3 >= r1) goto Lad
            r4 = r11[r3]     // Catch: java.lang.Throwable -> L77
            int r4 = r4.a()     // Catch: java.lang.Throwable -> L77
            java.io.File r5 = new java.io.File     // Catch: java.lang.Throwable -> L77
            java.lang.String r6 = a(r4, r4, r2)     // Catch: java.lang.Throwable -> L77
            r5.<init>(r9, r6)     // Catch: java.lang.Throwable -> L77
            int r6 = r10.getWidth()     // Catch: java.lang.Throwable -> L77
            if (r6 != r4) goto L79
            int r6 = r10.getHeight()     // Catch: java.lang.Throwable -> L77
            if (r6 != r4) goto L79
            r4 = r10
            goto L7d
        L77:
            r9 = move-exception
            goto Lb1
        L79:
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createScaledBitmap(r10, r4, r4, r0)     // Catch: java.lang.Throwable -> L77
        L7d:
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L92 java.io.IOException -> L9e
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L92 java.io.IOException -> L9e
            android.graphics.Bitmap$CompressFormat r7 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> L94
            r8 = 90
            r4.compress(r7, r8, r6)     // Catch: java.lang.Throwable -> L94
            r6.close()     // Catch: java.lang.Throwable -> L92 java.io.IOException -> L9e
            if (r4 == r10) goto La4
        L8e:
            r4.recycle()     // Catch: java.lang.Throwable -> L77
            goto La4
        L92:
            r9 = move-exception
            goto La7
        L94:
            r7 = move-exception
            r6.close()     // Catch: java.lang.Throwable -> L99
            goto L9d
        L99:
            r6 = move-exception
            r7.addSuppressed(r6)     // Catch: java.lang.Throwable -> L92 java.io.IOException -> L9e
        L9d:
            throw r7     // Catch: java.lang.Throwable -> L92 java.io.IOException -> L9e
        L9e:
            r5.delete()     // Catch: java.lang.Throwable -> L92
            if (r4 == r10) goto La4
            goto L8e
        La4:
            int r3 = r3 + 1
            goto L58
        La7:
            if (r4 == r10) goto Lac
            r4.recycle()     // Catch: java.lang.Throwable -> L77
        Lac:
            throw r9     // Catch: java.lang.Throwable -> L77
        Lad:
            r10.recycle()
            goto Lb5
        Lb1:
            r10.recycle()
            throw r9
        Lb5:
            return
    }

    public static void p(java.lang.String r8, long r9, java.io.InputStream r11) {
            boolean r0 = p179i7.e.e(r8)
            if (r0 == 0) goto Lb
            boolean r0 = h(r9)
            goto Lf
        Lb:
            boolean r0 = i(r9)
        Lf:
            if (r0 != 0) goto L89
            i7.i r8 = e(r8)
            r1 = 0
            if (r8 != 0) goto L1a
            r10 = r1
            goto L2d
        L1a:
            java.io.File r9 = d(r9)
            int r10 = r8.f59715a
            int r0 = r8.f59716b
            boolean r8 = r8.f59717c
            java.lang.String r8 = a(r10, r0, r8)
            java.io.File r10 = new java.io.File
            r10.<init>(r9, r8)
        L2d:
            if (r10 == 0) goto L89
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L67 java.io.FileNotFoundException -> L69
            r9 = 1
            r8.<init>(r10, r9)     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L67 java.io.FileNotFoundException -> L69
            java.nio.channels.ReadableByteChannel r3 = java.nio.channels.Channels.newChannel(r11)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L76 java.io.FileNotFoundException -> L81
            r9 = 0
            r4 = r9
        L3c:
            java.nio.channels.FileChannel r2 = r8.getChannel()     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5c java.io.FileNotFoundException -> L5e
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r0 = r2.transferFrom(r3, r4, r6)     // Catch: java.lang.Throwable -> L58 java.io.IOException -> L5c java.io.FileNotFoundException -> L5e
            int r11 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r11 <= 0) goto L4f
            long r4 = r4 + r0
            goto L3c
        L4f:
            if (r3 == 0) goto L54
            r3.close()     // Catch: java.io.IOException -> L89
        L54:
            r8.close()     // Catch: java.io.IOException -> L89
            return
        L58:
            r0 = move-exception
            r9 = r0
            r1 = r3
            goto L6b
        L5c:
            r1 = r3
            goto L76
        L5e:
            r1 = r3
            goto L81
        L60:
            r0 = move-exception
            r9 = r0
            goto L6b
        L63:
            r0 = move-exception
            r9 = r0
            r8 = r1
            goto L6b
        L67:
            r8 = r1
            goto L76
        L69:
            r8 = r1
            goto L81
        L6b:
            if (r1 == 0) goto L70
            r1.close()     // Catch: java.io.IOException -> L75
        L70:
            if (r8 == 0) goto L75
            r8.close()     // Catch: java.io.IOException -> L75
        L75:
            throw r9
        L76:
            if (r1 == 0) goto L7b
            r1.close()     // Catch: java.io.IOException -> L89
        L7b:
            if (r8 == 0) goto L89
        L7d:
            r8.close()     // Catch: java.io.IOException -> L89
            goto L89
        L81:
            if (r1 == 0) goto L86
            r1.close()     // Catch: java.io.IOException -> L89
        L86:
            if (r8 == 0) goto L89
            goto L7d
        L89:
            return
    }
}
