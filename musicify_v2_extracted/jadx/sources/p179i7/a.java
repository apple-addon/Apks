package p179i7;

import C3.J;
import J3.B;
import com.apple.android.music.AppleMusicApplication;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static File f59678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f59679b = Pattern.compile("(\\d+)x(\\d+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f59680c = Pattern.compile("^(?:\\{w\\}x\\{h\\}|\\d+x\\d+)");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f59681d = {-1, -40};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f59682e = {-1, -39};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f59683f = {-119, 80, 78, 71};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f59684g = Pattern.compile("([0-9]+)");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static ArrayList<Integer> f59685h = null;

    public static String a(int i10, int i11, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append("x");
        sb2.append(i11);
        return B.a(sb2, z10 ? "cc" : "bb", ".jpg");
    }

    public static void b(File file) {
        file.getAbsolutePath();
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    b(file2);
                } else if (!file2.delete()) {
                    file2.getAbsolutePath();
                }
            }
        }
        if (file.delete()) {
            return;
        }
        file.getAbsolutePath();
    }

    public static File c(long j10) {
        return new File(g().getAbsolutePath(), String.valueOf(j10));
    }

    public static File d(long j10) {
        File fileC = c(j10);
        if (!fileC.isDirectory()) {
            fileC.mkdirs();
        }
        return fileC;
    }

    public static i e(String str) {
        if (str == null || k(str)) {
            return null;
        }
        i iVar = new i();
        int iLastIndexOf = str.lastIndexOf(47) + 1;
        str.substring(0, iLastIndexOf);
        l(iVar, str.substring(iLastIndexOf, str.length()));
        return iVar;
    }

    public static String f(long j10) {
        return J.b(j10, "offline:");
    }

    public static File g() {
        File file = f59678a;
        if (file != null) {
            return file;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        File file2 = new File(AppleMusicApplication.a.a().getNoBackupFilesDir(), "imageAssets");
        if (!file2.isDirectory()) {
            file2.mkdirs();
        }
        if (file2.isDirectory()) {
            f59678a = file2;
        }
        return file2;
    }

    public static boolean h(long j10) {
        int i10;
        File fileC = c(j10);
        if (fileC.exists() && fileC.isDirectory()) {
            File[] fileArrListFiles = fileC.listFiles();
            if (f59685h == null) {
                f59685h = new ArrayList<>();
                for (b bVar : b.values()) {
                    f59685h.add(Integer.valueOf(bVar.a()));
                }
                f59685h.trimToSize();
            }
            if (fileArrListFiles != null) {
                i10 = 0;
                for (File file : fileArrListFiles) {
                    if (file != null) {
                        Matcher matcher = f59684g.matcher(file.getName());
                        if (matcher.find()) {
                            if (f59685h.contains(Integer.valueOf(Integer.parseInt(matcher.group())))) {
                                i10++;
                            }
                        }
                    }
                }
            } else {
                i10 = 0;
            }
            if (f59685h.size() == i10) {
                return true;
            }
        }
        return false;
    }

    public static boolean i(long j10) {
        String[] list;
        return (j10 == 0 || (list = c(j10).list()) == null || list.length <= 0) ? false : true;
    }

    public static boolean j(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                try {
                    byte[] bArr = f59683f;
                    bufferedInputStream.mark(bArr.length);
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    bufferedInputStream.read(bArr2, 0, length);
                    if (Arrays.equals(bArr2, bArr)) {
                        bufferedInputStream.close();
                        fileInputStream.close();
                        return false;
                    }
                    bufferedInputStream.reset();
                    byte[] bArr3 = f59681d;
                    int length2 = bArr3.length;
                    byte[] bArr4 = new byte[length2];
                    bufferedInputStream.read(bArr4, 0, length2);
                    if (!Arrays.equals(bArr4, bArr3)) {
                        file.getName();
                        bufferedInputStream.close();
                        fileInputStream.close();
                        return true;
                    }
                    bufferedInputStream.close();
                    fileInputStream.close();
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                    try {
                        long length3 = file.length();
                        byte[] bArr5 = f59682e;
                        randomAccessFile.seek(length3 - ((long) bArr5.length));
                        byte[] bArr6 = new byte[bArr5.length];
                        if (randomAccessFile.read(bArr6, 0, bArr5.length) >= bArr5.length && Arrays.equals(bArr6, bArr5)) {
                            randomAccessFile.close();
                            return false;
                        }
                        file.getName();
                        randomAccessFile.close();
                        return true;
                    } catch (Throwable th2) {
                        try {
                            randomAccessFile.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (Throwable th6) {
                fileInputStream.close();
                throw th6;
            }
            fileInputStream.close();
        } catch (Throwable th7) {
            th6.addSuppressed(th7);
        }
        throw th6;
    }

    public static boolean k(String str) {
        return str != null && str.contains("offline:");
    }

    public static void l(i iVar, String str) {
        int i10;
        int iIndexOf = str.indexOf(63);
        int i11 = 0;
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        Pattern pattern = f59679b;
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            try {
                int i12 = Integer.parseInt(matcher.group(1));
                i10 = Integer.parseInt(matcher.group(2));
                i11 = i12;
            } catch (NumberFormatException unused) {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        String[] strArrSplit = str.split("\\n");
        StringBuilder sb2 = new StringBuilder();
        for (int i13 = 1; i13 < strArrSplit.length; i13++) {
            String str2 = strArrSplit[i13];
            if (str2 != null) {
                if (str2.contains("resize")) {
                    Matcher matcher2 = pattern.matcher(str2);
                    if (matcher2.find()) {
                        try {
                            int i14 = Integer.parseInt(matcher2.group(1));
                            int i15 = Integer.parseInt(matcher2.group(2));
                            if (i14 > 0 && i15 > 0) {
                                i10 = i15;
                                i11 = i14;
                            }
                        } catch (NumberFormatException unused2) {
                        }
                    }
                } else {
                    sb2.append("_");
                    sb2.append(str2);
                }
            }
        }
        sb2.toString().getClass();
        iVar.f59715a = i11;
        iVar.f59716b = i10;
        iVar.f59717c = str.contains("cc");
        str.contains("bb");
    }

    public static void m(long j10) {
        if (i(j10)) {
            File fileD = d(j10);
            File[] fileArrListFiles = fileD.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
            fileD.delete();
        }
    }

    public static String n(int i10, int i11, String str) {
        int iIndexOf = str.indexOf(63);
        String strSubstring = iIndexOf < 0 ? str : str.substring(0, iIndexOf);
        String strSubstring2 = iIndexOf < 0 ? "" : str.substring(iIndexOf);
        int iLastIndexOf = strSubstring.lastIndexOf(47);
        if (iLastIndexOf < 0) {
            return null;
        }
        int i12 = iLastIndexOf + 1;
        String strSubstring3 = strSubstring.substring(0, i12);
        String strSubstring4 = strSubstring.substring(i12);
        Matcher matcher = f59680c.matcher(strSubstring4);
        if (!matcher.find()) {
            return null;
        }
        return strSubstring3 + i10 + "x" + i11 + strSubstring4.substring(matcher.end()) + strSubstring2;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0077 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void o(long r9, byte[] r11) {
        /*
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
        */
        throw new UnsupportedOperationException("Method not decompiled: p179i7.a.o(long, byte[]):void");
    }

    public static void p(String str, long j10, InputStream inputStream) throws Throwable {
        Throwable th2;
        FileOutputStream fileOutputStream;
        if (e.e(str) ? h(j10) : i(j10)) {
            return;
        }
        i iVarE = e(str);
        ReadableByteChannel readableByteChannel = null;
        File file = iVarE == null ? null : new File(d(j10), a(iVarE.f59715a, iVarE.f59716b, iVarE.f59717c));
        try {
            if (file == null) {
                return;
            }
            try {
                fileOutputStream = new FileOutputStream(file, true);
                try {
                    ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStream);
                    long j11 = 0;
                    while (true) {
                        try {
                            long jTransferFrom = fileOutputStream.getChannel().transferFrom(readableByteChannelNewChannel, j11, Long.MAX_VALUE);
                            if (jTransferFrom <= 0) {
                                break;
                            } else {
                                j11 += jTransferFrom;
                            }
                        } catch (FileNotFoundException unused) {
                            readableByteChannel = readableByteChannelNewChannel;
                            if (readableByteChannel != null) {
                                readableByteChannel.close();
                            }
                            if (fileOutputStream == null) {
                                return;
                            }
                            fileOutputStream.close();
                            return;
                        } catch (IOException unused2) {
                            readableByteChannel = readableByteChannelNewChannel;
                            if (readableByteChannel != null) {
                                readableByteChannel.close();
                            }
                            if (fileOutputStream == null) {
                                return;
                            }
                            fileOutputStream.close();
                            return;
                        } catch (Throwable th3) {
                            th2 = th3;
                            readableByteChannel = readableByteChannelNewChannel;
                            if (readableByteChannel != null) {
                                try {
                                    readableByteChannel.close();
                                } catch (IOException unused3) {
                                    throw th2;
                                }
                            }
                            if (fileOutputStream == null) {
                                throw th2;
                            }
                            fileOutputStream.close();
                            throw th2;
                        }
                    }
                    if (readableByteChannelNewChannel != null) {
                        readableByteChannelNewChannel.close();
                    }
                    fileOutputStream.close();
                } catch (FileNotFoundException unused4) {
                } catch (IOException unused5) {
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (FileNotFoundException unused6) {
                fileOutputStream = null;
            } catch (IOException unused7) {
                fileOutputStream = null;
            } catch (Throwable th5) {
                th2 = th5;
                fileOutputStream = null;
            }
        } catch (IOException unused8) {
        }
    }
}
