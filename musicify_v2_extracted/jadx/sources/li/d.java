package li;

import Gj.A;
import Gj.C1150b;
import com.apple.android.music.library3.librarypin.p;
import com.google.android.exoplayer2.C;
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
import kotlin.jvm.internal.l;
import li.b.C0762b;
import p242la.C5335f0;
import p378s7.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends x {
    public static boolean h(File file) {
        l.g(file, "<this>");
        c direction = c.BOTTOM_UP;
        l.g(direction, "direction");
        b.C0762b c0762b = new b(file, direction).new C0762b();
        while (true) {
            boolean z10 = true;
            while (c0762b.hasNext()) {
                File next = c0762b.next();
                if (next.delete() || !next.exists()) {
                    if (z10) {
                    }
                }
                z10 = false;
            }
            return z10;
        }
    }

    public static byte[] i(File file) throws IOException {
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
                l.f(bArrCopyOf, "copyOf(...)");
            } else {
                int i14 = fileInputStream.read();
                if (i14 != -1) {
                    a aVar = new a(8193);
                    aVar.write(i14);
                    byte[] bArr = new byte[C.ROLE_FLAG_EASY_TO_READ];
                    for (int i15 = fileInputStream.read(bArr); i15 >= 0; i15 = fileInputStream.read(bArr)) {
                        aVar.write(bArr, 0, i15);
                    }
                    int size = aVar.size() + i10;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrA = aVar.a();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    l.f(bArrCopyOf, "copyOf(...)");
                    C5335f0.h(i10, bArrA, 0, bArrCopyOf, aVar.size());
                }
            }
            fileInputStream.close();
            return bArrCopyOf;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                Bd.c.g(fileInputStream, th2);
                throw th3;
            }
        }
    }

    public static String j(File file, Charset charset) {
        l.g(file, "<this>");
        l.g(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strN = p.n(inputStreamReader);
            inputStreamReader.close();
            return strN;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                Bd.c.g(inputStreamReader, th2);
                throw th3;
            }
        }
    }

    public static File k(File file) {
        int length;
        int iN;
        File file2 = new File("image_cache");
        String path = file2.getPath();
        l.f(path, "getPath(...)");
        char c10 = File.separatorChar;
        int iN2 = A.N(path, c10, 0, 4);
        if (iN2 == 0) {
            if (path.length() <= 1 || path.charAt(1) != c10 || (iN = A.N(path, c10, 2, 4)) < 0) {
                length = 1;
            } else {
                int iN3 = A.N(path, c10, iN + 1, 4);
                length = iN3 >= 0 ? iN3 + 1 : path.length();
            }
        } else if (iN2 <= 0 || path.charAt(iN2 - 1) != ':') {
            length = (iN2 == -1 && A.I(path, ':')) ? path.length() : 0;
        } else {
            length = iN2 + 1;
        }
        if (length > 0) {
            return file2;
        }
        String string = file.toString();
        l.f(string, "toString(...)");
        if ((string.length() == 0) || A.I(string, c10)) {
            return new File(string + file2);
        }
        return new File(string + c10 + file2);
    }

    public static void l(File file, String text) {
        Charset charset = C1150b.f5517b;
        l.g(file, "<this>");
        l.g(text, "text");
        l.g(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            m(fileOutputStream, text, charset);
            Unit unit = Unit.f62964a;
            fileOutputStream.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                Bd.c.g(fileOutputStream, th2);
                throw th3;
            }
        }
    }

    public static final void m(FileOutputStream fileOutputStream, String text, Charset charset) throws IOException {
        l.g(text, "text");
        if (text.length() < 16384) {
            byte[] bytes = text.getBytes(charset);
            l.f(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder charsetEncoderOnUnmappableCharacter = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer charBufferAllocate = CharBuffer.allocate(C.ROLE_FLAG_EASY_TO_READ);
        l.d(charsetEncoderOnUnmappableCharacter);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(C.ROLE_FLAG_EASY_TO_READ * ((int) Math.ceil(charsetEncoderOnUnmappableCharacter.maxBytesPerChar())));
        l.f(byteBufferAllocate, "allocate(...)");
        int i10 = 0;
        int i11 = 0;
        while (i10 < text.length()) {
            int iMin = Math.min(8192 - i11, text.length() - i10);
            int i12 = i10 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            l.f(cArrArray, "array(...)");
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
