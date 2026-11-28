package org.bytedeco.javacpp;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.ValueGetter;
import org.bytedeco.javacpp.annotation.ValueSetter;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Properties(inherit = {javacpp.class})
public class BytePointer extends Pointer {
    private static final Logger logger = Logger.create(BytePointer.class);

    static {
        try {
            Loader.load();
        } catch (Throwable th2) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load BytePointer: " + th2);
            }
        }
    }

    public BytePointer(String str, String str2) throws UnsupportedEncodingException {
        this(str.getBytes(str2).length + 1);
        putString(str, str2);
    }

    private native void allocateArray(long j10);

    @Cast({"char*"})
    public static native BytePointer strcat(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"char*"})
    public static native BytePointer strchr(@Cast({"char*"}) BytePointer bytePointer, int i10);

    public static native int strcmp(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    public static native int strcoll(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"char*"})
    public static native BytePointer strcpy(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"size_t"})
    public static native long strcspn(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"char*"})
    public static native BytePointer strerror(int i10);

    @Cast({"size_t"})
    public static native long strlen(@Cast({"char*"}) BytePointer bytePointer);

    @Cast({"char*"})
    public static native BytePointer strncat(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2, @Cast({"size_t"}) long j10);

    public static native int strncmp(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2, @Cast({"size_t"}) long j10);

    @Cast({"char*"})
    public static native BytePointer strncpy(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2, @Cast({"size_t"}) long j10);

    @Cast({"char*"})
    public static native BytePointer strpbrk(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"char*"})
    public static native BytePointer strrchr(@Cast({"char*"}) BytePointer bytePointer, int i10);

    @Cast({"size_t"})
    public static native long strspn(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"char*"})
    public static native BytePointer strstr(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"char*"})
    public static native BytePointer strtok(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2);

    @Cast({"size_t"})
    public static native long strxfrm(@Cast({"char*"}) BytePointer bytePointer, @Cast({"char*"}) BytePointer bytePointer2, @Cast({"size_t"}) long j10);

    public byte get() {
        return get(0L);
    }

    public native byte get(long j10);

    public native BytePointer get(byte[] bArr, int i10, int i11);

    public boolean getBool() {
        return getBool(0L);
    }

    @Cast({"bool"})
    @ValueGetter
    public native boolean getBool(long j10);

    public char getChar() {
        return getChar(0L);
    }

    @Cast({"short"})
    @ValueGetter
    public native char getChar(long j10);

    public double getDouble() {
        return getDouble(0L);
    }

    @Cast({"double"})
    @ValueGetter
    public native double getDouble(long j10);

    public float getFloat() {
        return getFloat(0L);
    }

    @Cast({"float"})
    @ValueGetter
    public native float getFloat(long j10);

    public int getInt() {
        return getInt(0L);
    }

    @Cast({"int"})
    @ValueGetter
    public native int getInt(long j10);

    public long getLong() {
        return getLong(0L);
    }

    @Cast({"long long"})
    @ValueGetter
    public native long getLong(long j10);

    public Pointer getPointerValue() {
        return getPointerValue(0L);
    }

    @Cast({"void*"})
    @ValueGetter
    public native Pointer getPointerValue(long j10);

    public short getShort() {
        return getShort(0L);
    }

    @Cast({"short"})
    @ValueGetter
    public native short getShort(long j10);

    public String getString(String str) throws UnsupportedEncodingException {
        return new String(getStringBytes(), str);
    }

    public byte[] getStringBytes() {
        long jStrlen = this.limit - this.position;
        if (jStrlen <= 0) {
            jStrlen = strlen(this);
        }
        byte[] bArr = new byte[(int) Math.min(jStrlen, 2147483647L)];
        get(bArr);
        return bArr;
    }

    public int getUnsigned() {
        return getUnsigned(0L);
    }

    public BytePointer put(byte b10) {
        return put(0L, b10);
    }

    public native BytePointer put(long j10, byte b10);

    public native BytePointer put(byte[] bArr, int i10, int i11);

    @Cast({"bool"})
    @ValueSetter
    public native BytePointer putBool(long j10, boolean z10);

    public BytePointer putBool(boolean z10) {
        return putBool(0L, z10);
    }

    public BytePointer putChar(char c10) {
        return putChar(0L, c10);
    }

    @Cast({"short"})
    @ValueSetter
    public native BytePointer putChar(long j10, char c10);

    public BytePointer putDouble(double d10) {
        return putDouble(0L, d10);
    }

    @Cast({"double"})
    @ValueSetter
    public native BytePointer putDouble(long j10, double d10);

    public BytePointer putFloat(float f10) {
        return putFloat(0L, f10);
    }

    @Cast({"float"})
    @ValueSetter
    public native BytePointer putFloat(long j10, float f10);

    public BytePointer putInt(int i10) {
        return putInt(0L, i10);
    }

    @Cast({"int"})
    @ValueSetter
    public native BytePointer putInt(long j10, int i10);

    public BytePointer putLong(long j10) {
        return putLong(0L, j10);
    }

    @Cast({"long long"})
    @ValueSetter
    public native BytePointer putLong(long j10, long j11);

    @Cast({"void*"})
    @ValueSetter
    public native BytePointer putPointerValue(long j10, Pointer pointer);

    public BytePointer putPointerValue(Pointer pointer) {
        return putPointerValue(0L, pointer);
    }

    @Cast({"short"})
    @ValueSetter
    public native BytePointer putShort(long j10, short s10);

    public BytePointer putShort(short s10) {
        return putShort(0L, s10);
    }

    public BytePointer putString(String str, String str2) throws UnsupportedEncodingException {
        byte[] bytes = str.getBytes(str2);
        return put(bytes).put(bytes.length, (byte) 0).limit(bytes.length);
    }

    public BytePointer putUnsigned(int i10) {
        return putUnsigned(0L, i10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == BytePointer.class) {
            return 1;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final ByteBuffer asBuffer() {
        return asByteBuffer();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BytePointer capacity(long j10) {
        return (BytePointer) super.capacity(j10);
    }

    public BytePointer get(byte[] bArr) {
        return get(bArr, 0, bArr.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BytePointer getPointer(long j10) {
        return (BytePointer) new BytePointer(this).offsetAddress(j10);
    }

    public String getString(Charset charset) {
        return new String(getStringBytes(), charset);
    }

    public int getUnsigned(long j10) {
        return get(j10) & 255;
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BytePointer limit(long j10) {
        return (BytePointer) super.limit(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BytePointer position(long j10) {
        return (BytePointer) super.position(j10);
    }

    public BytePointer put(byte... bArr) {
        return put(bArr, 0, bArr.length);
    }

    public BytePointer putUnsigned(long j10, int i10) {
        return put(j10, (byte) i10);
    }

    public BytePointer(String str, Charset charset) {
        this(str.getBytes(charset).length + 1);
        putString(str, charset);
    }

    public String getString() {
        return new String(getStringBytes());
    }

    public BytePointer putString(String str, Charset charset) {
        byte[] bytes = str.getBytes(charset);
        return put(bytes).put(bytes.length, (byte) 0).limit(bytes.length);
    }

    public BytePointer(String str) {
        this(str.getBytes().length + 1);
        putString(str);
    }

    public BytePointer putString(String str) {
        byte[] bytes = str.getBytes();
        return put(bytes).put(bytes.length, (byte) 0).limit(bytes.length);
    }

    public BytePointer(byte... bArr) {
        this(bArr.length);
        put(bArr);
    }

    public BytePointer(ByteBuffer byteBuffer) {
        super(byteBuffer);
        if (byteBuffer == null || byteBuffer.isDirect() || !byteBuffer.hasArray()) {
            return;
        }
        byte[] bArrArray = byteBuffer.array();
        allocateArray(bArrArray.length - byteBuffer.arrayOffset());
        put(bArrArray, byteBuffer.arrayOffset(), bArrArray.length - byteBuffer.arrayOffset());
        position(byteBuffer.position());
        limit(byteBuffer.limit());
    }

    public BytePointer(long j10) {
        try {
            allocateArray(j10);
            if (j10 > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e10) {
            StringBuilder sbM3021g = C1787a.m3021g(j10, "Cannot allocate new BytePointer(", "): totalBytes = ");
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

    public BytePointer() {
    }

    public BytePointer(Pointer pointer) {
        super(pointer);
    }
}
