package org.bytedeco.javacpp;

import java.nio.CharBuffer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Properties(inherit = {javacpp.class})
public class CharPointer extends Pointer {
    private static final Logger logger = Logger.create(CharPointer.class);

    static {
        try {
            Loader.load();
        } catch (Throwable th2) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load CharPointer: " + th2);
            }
        }
    }

    public CharPointer(String str) {
        this(str.toCharArray().length + 1);
        putString(str);
    }

    private native void allocateArray(long j10);

    public char get() {
        return get(0L);
    }

    public native char get(long j10);

    public native CharPointer get(char[] cArr, int i10, int i11);

    public String getString() {
        return new String(getStringChars());
    }

    public char[] getStringChars() {
        long j10 = this.limit;
        long j11 = this.position;
        if (j10 > j11) {
            char[] cArr = new char[(int) Math.min(j10 - j11, 2147483647L)];
            get(cArr);
            return cArr;
        }
        char[] cArr2 = new char[16];
        int i10 = 0;
        while (true) {
            char c10 = get(i10);
            cArr2[i10] = c10;
            if (c10 == 0) {
                char[] cArr3 = new char[i10];
                System.arraycopy(cArr2, 0, cArr3, 0, i10);
                return cArr3;
            }
            i10++;
            if (i10 >= cArr2.length) {
                char[] cArr4 = new char[cArr2.length * 2];
                System.arraycopy(cArr2, 0, cArr4, 0, cArr2.length);
                cArr2 = cArr4;
            }
        }
    }

    public CharPointer put(char c10) {
        return put(0L, c10);
    }

    public native CharPointer put(long j10, char c10);

    public native CharPointer put(char[] cArr, int i10, int i11);

    public CharPointer putString(String str) {
        char[] charArray = str.toCharArray();
        return put(charArray).put(charArray.length, (char) 0).limit(charArray.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == CharPointer.class) {
            return 2;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final CharBuffer asBuffer() {
        return asByteBuffer().asCharBuffer();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CharPointer capacity(long j10) {
        return (CharPointer) super.capacity(j10);
    }

    public CharPointer get(char[] cArr) {
        return get(cArr, 0, cArr.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CharPointer getPointer(long j10) {
        return (CharPointer) new CharPointer(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CharPointer limit(long j10) {
        return (CharPointer) super.limit(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CharPointer position(long j10) {
        return (CharPointer) super.position(j10);
    }

    public CharPointer put(char... cArr) {
        return put(cArr, 0, cArr.length);
    }

    public CharPointer(char... cArr) {
        this(cArr.length);
        put(cArr);
    }

    public CharPointer(CharBuffer charBuffer) {
        super(charBuffer);
        if (charBuffer == null || charBuffer.isDirect() || !charBuffer.hasArray()) {
            return;
        }
        char[] cArrArray = charBuffer.array();
        allocateArray(cArrArray.length - charBuffer.arrayOffset());
        put(cArrArray, charBuffer.arrayOffset(), cArrArray.length - charBuffer.arrayOffset());
        position(charBuffer.position());
        limit(charBuffer.limit());
    }

    public CharPointer(long j10) {
        try {
            allocateArray(j10);
            if (j10 > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e10) {
            StringBuilder sbM3021g = C1787a.m3021g(j10, "Cannot allocate new CharPointer(", "): totalBytes = ");
            sbM3021g.append(Pointer.formatBytes(Pointer.totalBytes()));
            sbM3021g.append(", physicalBytes = ");
            sbM3021g.append(Pointer.formatBytes(Pointer.physicalBytes()));
            OutOfMemoryError outOfMemoryError = new OutOfMemoryError(sbM3021g.toString());
            outOfMemoryError.initCause(e10);
            throw outOfMemoryError;
        } catch (UnsatisfiedLinkError e11) {
            throw new RuntimeException("No native JavaCPP library in memory. (Has Loader.load() been called?)", e11);
        }
    }

    public CharPointer() {
    }

    public CharPointer(Pointer pointer) {
        super(pointer);
    }
}
