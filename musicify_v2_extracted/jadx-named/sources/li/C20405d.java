package li;

import com.apple.android.music.library3.librarypin.C13018p;
import com.google.android.exoplayer2.C16311C;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import li.C20403b.b;
import p035Bd.C0354c;
import p149Gj.C1708A;
import p149Gj.C1711b;
import p869s7.C23116x;

/* JADX INFO: renamed from: li.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20405d extends C23116x {
    /* JADX INFO: renamed from: h */
    public static boolean m26882h(File file) {
        C19981l.m26525g(file, "<this>");
        EnumC20404c direction = EnumC20404c.BOTTOM_UP;
        C19981l.m26525g(direction, "direction");
        C20403b.b bVar = new C20403b(file, direction).new b();
        while (true) {
            boolean z10 = true;
            while (bVar.hasNext()) {
                File next = bVar.next();
                if (next.delete() || !next.exists()) {
                    if (z10) {
                    }
                }
                z10 = false;
            }
            return z10;
        }
    }

    /* JADX INFO: renamed from: i */
    public static byte[] m26883i(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i10 = (int) length;
            byte[] bArrCopyOf = new byte[i10];
            int i11 = i10;
            int i12 = 0;
            while (i11 > 0) {
                int i13 = fileInputStream.read(bArrCopyOf, i12, i11);
                if (i13 < 0) {
                    break;
                }
                i11 -= i13;
                i12 += i13;
            }
            if (i11 > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i12);
                C19981l.m26524f(bArrCopyOf, "copyOf(...)");
            } else {
                int i14 = fileInputStream.read();
                if (i14 != -1) {
                    C20402a c20402a = new C20402a(8193);
                    c20402a.write(i14);
                    byte[] bArr = new byte[C16311C.ROLE_FLAG_EASY_TO_READ];
                    for (int i15 = fileInputStream.read(bArr); i15 >= 0; i15 = fileInputStream.read(bArr)) {
                        c20402a.write(bArr, 0, i15);
                    }
                    int size = c20402a.size() + i10;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrM26879a = c20402a.m26879a();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    C19981l.m26524f(bArrCopyOf, "copyOf(...)");
                    C20236f0.m26726h(i10, bArrM26879a, 0, bArrCopyOf, c20402a.size());
                }
            }
            fileInputStream.close();
            return bArrCopyOf;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C0354c.m563g(fileInputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m26884j(File file, Charset charset) {
        C19981l.m26525g(file, "<this>");
        C19981l.m26525g(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strM16751n = C13018p.m16751n(inputStreamReader);
            inputStreamReader.close();
            return strM16751n;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C0354c.m563g(inputStreamReader, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static File m26885k(File file) {
        int length;
        int iM2857N;
        File file2 = new File("image_cache");
        String path = file2.getPath();
        C19981l.m26524f(path, "getPath(...)");
        char c10 = File.separatorChar;
        int iM2857N2 = C1708A.m2857N(path, c10, 0, 4);
        if (iM2857N2 == 0) {
            if (path.length() <= 1 || path.charAt(1) != c10 || (iM2857N = C1708A.m2857N(path, c10, 2, 4)) < 0) {
                length = 1;
            } else {
                int iM2857N3 = C1708A.m2857N(path, c10, iM2857N + 1, 4);
                length = iM2857N3 >= 0 ? iM2857N3 + 1 : path.length();
            }
        } else if (iM2857N2 <= 0 || path.charAt(iM2857N2 - 1) != ':') {
            length = (iM2857N2 == -1 && C1708A.m2852I(path, ':')) ? path.length() : 0;
        } else {
            length = iM2857N2 + 1;
        }
        if (length > 0) {
            return file2;
        }
        String string = file.toString();
        C19981l.m26524f(string, "toString(...)");
        if ((string.length() == 0) || C1708A.m2852I(string, c10)) {
            return new File(string + file2);
        }
        return new File(string + c10 + file2);
    }

    /* JADX INFO: renamed from: l */
    public static void m26886l(File file, String text) {
        Charset charset = C1711b.f5563b;
        C19981l.m26525g(file, "<this>");
        C19981l.m26525g(text, "text");
        C19981l.m26525g(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            m26887m(fileOutputStream, text, charset);
            Unit unit = Unit.f64582a;
            fileOutputStream.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C0354c.m563g(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m26887m(FileOutputStream fileOutputStream, String text, Charset charset) throws IOException {
        C19981l.m26525g(text, "text");
        if (text.length() < 16384) {
            byte[] bytes = text.getBytes(charset);
            C19981l.m26524f(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder charsetEncoderOnUnmappableCharacter = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer charBufferAllocate = CharBuffer.allocate(C16311C.ROLE_FLAG_EASY_TO_READ);
        C19981l.m26522d(charsetEncoderOnUnmappableCharacter);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(C16311C.ROLE_FLAG_EASY_TO_READ * ((int) Math.ceil(charsetEncoderOnUnmappableCharacter.maxBytesPerChar())));
        C19981l.m26524f(byteBufferAllocate, "allocate(...)");
        int i10 = 0;
        int i11 = 0;
        while (i10 < text.length()) {
            int iMin = Math.min(8192 - i11, text.length() - i10);
            int i12 = i10 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            C19981l.m26524f(cArrArray, "array(...)");
            text.getChars(i10, i12, cArrArray, i11);
            charBufferAllocate.limit(iMin + i11);
            i11 = 1;
            if (!charsetEncoderOnUnmappableCharacter.encode(charBufferAllocate, byteBufferAllocate, i12 == text.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i11 = 0;
            }
            charBufferAllocate.clear();
            byteBufferAllocate.clear();
            i10 = i12;
        }
    }
}
