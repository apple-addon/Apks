package p689i7;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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
import p047C3.C0496J;
import p195J3.C2446B;

/* JADX INFO: renamed from: i7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19116a {

    /* JADX INFO: renamed from: a */
    public static File f61246a;

    /* JADX INFO: renamed from: b */
    public static final Pattern f61247b = Pattern.compile("(\\d+)x(\\d+)");

    /* JADX INFO: renamed from: c */
    public static final Pattern f61248c = Pattern.compile("^(?:\\{w\\}x\\{h\\}|\\d+x\\d+)");

    /* JADX INFO: renamed from: d */
    public static final byte[] f61249d = {-1, -40};

    /* JADX INFO: renamed from: e */
    public static final byte[] f61250e = {-1, -39};

    /* JADX INFO: renamed from: f */
    public static final byte[] f61251f = {-119, 80, 78, 71};

    /* JADX INFO: renamed from: g */
    public static final Pattern f61252g = Pattern.compile("([0-9]+)");

    /* JADX INFO: renamed from: h */
    public static ArrayList<Integer> f61253h = null;

    /* JADX INFO: renamed from: a */
    public static String m25323a(int i10, int i11, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append("x");
        sb2.append(i11);
        return C2446B.m3847a(sb2, z10 ? "cc" : "bb", ".jpg");
    }

    /* JADX INFO: renamed from: b */
    public static void m25324b(File file) {
        file.getAbsolutePath();
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    m25324b(file2);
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

    /* JADX INFO: renamed from: c */
    public static File m25325c(long j10) {
        return new File(m25329g().getAbsolutePath(), String.valueOf(j10));
    }

    /* JADX INFO: renamed from: d */
    public static File m25326d(long j10) {
        File fileM25325c = m25325c(j10);
        if (!fileM25325c.isDirectory()) {
            fileM25325c.mkdirs();
        }
        return fileM25325c;
    }

    /* JADX INFO: renamed from: e */
    public static C19124i m25327e(String str) {
        if (str == null || m25333k(str)) {
            return null;
        }
        C19124i c19124i = new C19124i();
        int iLastIndexOf = str.lastIndexOf(47) + 1;
        str.substring(0, iLastIndexOf);
        m25334l(c19124i, str.substring(iLastIndexOf, str.length()));
        return c19124i;
    }

    /* JADX INFO: renamed from: f */
    public static String m25328f(long j10) {
        return C0496J.m865b(j10, "offline:");
    }

    /* JADX INFO: renamed from: g */
    public static File m25329g() {
        File file = f61246a;
        if (file != null) {
            return file;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        File file2 = new File(AppleMusicApplication.C10541a.m15193a().getNoBackupFilesDir(), "imageAssets");
        if (!file2.isDirectory()) {
            file2.mkdirs();
        }
        if (file2.isDirectory()) {
            f61246a = file2;
        }
        return file2;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m25330h(long j10) {
        int i10;
        File fileM25325c = m25325c(j10);
        if (fileM25325c.exists() && fileM25325c.isDirectory()) {
            File[] fileArrListFiles = fileM25325c.listFiles();
            if (f61253h == null) {
                f61253h = new ArrayList<>();
                for (EnumC19117b enumC19117b : EnumC19117b.values()) {
                    f61253h.add(Integer.valueOf(enumC19117b.m25339a()));
                }
                f61253h.trimToSize();
            }
            if (fileArrListFiles != null) {
                i10 = 0;
                for (File file : fileArrListFiles) {
                    if (file != null) {
                        Matcher matcher = f61252g.matcher(file.getName());
                        if (matcher.find()) {
                            if (f61253h.contains(Integer.valueOf(Integer.parseInt(matcher.group())))) {
                                i10++;
                            }
                        }
                    }
                }
            } else {
                i10 = 0;
            }
            if (f61253h.size() == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m25331i(long j10) {
        String[] list;
        return (j10 == 0 || (list = m25325c(j10).list()) == null || list.length <= 0) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m25332j(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                try {
                    byte[] bArr = f61251f;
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
                    byte[] bArr3 = f61249d;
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
                        byte[] bArr5 = f61250e;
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

    /* JADX INFO: renamed from: k */
    public static boolean m25333k(String str) {
        return str != null && str.contains("offline:");
    }

    /* JADX INFO: renamed from: l */
    public static void m25334l(C19124i c19124i, String str) {
        int i10;
        int iIndexOf = str.indexOf(63);
        int i11 = 0;
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        Pattern pattern = f61247b;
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
        c19124i.f61283a = i11;
        c19124i.f61284b = i10;
        c19124i.f61285c = str.contains("cc");
        str.contains("bb");
    }

    /* JADX INFO: renamed from: m */
    public static void m25335m(long j10) {
        if (m25331i(j10)) {
            File fileM25326d = m25326d(j10);
            File[] fileArrListFiles = fileM25326d.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
            fileM25326d.delete();
        }
    }

    /* JADX INFO: renamed from: n */
    public static String m25336n(int i10, int i11, String str) {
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
        Matcher matcher = f61248c.matcher(strSubstring4);
        if (!matcher.find()) {
            return null;
        }
        return strSubstring3 + i10 + "x" + i11 + strSubstring4.substring(matcher.end()) + strSubstring2;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0077 */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m25337o(long j10, byte[] bArr) {
        int i10;
        int i11;
        if (bArr.length == 0 || j10 == 0) {
            return;
        }
        File fileM25326d = m25326d(j10);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int iMax = 0;
        for (EnumC19117b enumC19117b : EnumC19117b.values()) {
            iMax = Math.max(iMax, enumC19117b.m25339a());
        }
        if (iMax > 0 && (i10 = options.outWidth) > 0 && (i11 = options.outHeight) > 0) {
            options.inSampleSize = Math.max(1, Math.min(i10, i11) / iMax);
        }
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (bitmapDecodeByteArray == null) {
            return;
        }
        for (EnumC19117b enumC19117b2 : EnumC19117b.values()) {
            int iM25339a = enumC19117b2.m25339a();
            File file = new File(fileM25326d, m25323a(iM25339a, iM25339a, false));
            Bitmap bitmapCreateScaledBitmap = (bitmapDecodeByteArray.getWidth() == iM25339a && bitmapDecodeByteArray.getHeight() == iM25339a) ? bitmapDecodeByteArray : Bitmap.createScaledBitmap(bitmapDecodeByteArray, iM25339a, iM25339a, true);
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                        fileOutputStream.close();
                        if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                            bitmapCreateScaledBitmap.recycle();
                        }
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                        bitmapCreateScaledBitmap.recycle();
                    }
                    throw th4;
                }
            } catch (IOException unused) {
                file.delete();
                if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                }
            }
        }
        bitmapDecodeByteArray.recycle();
    }

    /* JADX INFO: renamed from: p */
    public static void m25338p(String str, long j10, InputStream inputStream) throws Throwable {
        Throwable th2;
        FileOutputStream fileOutputStream;
        if (C19120e.m25344e(str) ? m25330h(j10) : m25331i(j10)) {
            return;
        }
        C19124i c19124iM25327e = m25327e(str);
        ReadableByteChannel readableByteChannel = null;
        File file = c19124iM25327e == null ? null : new File(m25326d(j10), m25323a(c19124iM25327e.f61283a, c19124iM25327e.f61284b, c19124iM25327e.f61285c));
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
