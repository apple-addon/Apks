package org.bytedeco.javacpp;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Properties(inherit = {javacpp.class})
public class PointerPointer<P extends Pointer> extends Pointer {
    private static final Logger logger = Logger.create(PointerPointer.class);
    private P[] pointerArray;

    static {
        try {
            Loader.load();
        } catch (Throwable th2) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load PointerPointer: " + th2);
            }
        }
    }

    public PointerPointer(String... strArr) {
        this(strArr.length);
        putString(strArr);
    }

    private native void allocateArray(long j10);

    public Pointer get() {
        return get(0L);
    }

    public native P get(Class<P> cls, long j10);

    public String getString(long j10) {
        BytePointer bytePointer = (BytePointer) get(BytePointer.class, j10);
        if (bytePointer != null) {
            return bytePointer.getString();
        }
        return null;
    }

    public native PointerPointer<P> put(long j10, Pointer pointer);

    public PointerPointer<P> putString(String... strArr) {
        this.pointerArray = new BytePointer[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            this.pointerArray[i10] = strArr[i10] != null ? new BytePointer(strArr[i10]) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer(String[] strArr, String str) throws UnsupportedEncodingException {
        this(strArr.length);
        putString(strArr, str);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public PointerPointer<P> capacity(long j10) {
        return (PointerPointer) super.capacity(j10);
    }

    public P get(Class<P> cls) {
        return (P) get(cls, 0L);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public PointerPointer<P> getPointer(long j10) {
        return (PointerPointer) new PointerPointer(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public PointerPointer<P> limit(long j10) {
        return (PointerPointer) super.limit(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public PointerPointer<P> position(long j10) {
        return (PointerPointer) super.position(j10);
    }

    public PointerPointer<P> put(P... pArr) {
        this.pointerArray = pArr;
        for (int i10 = 0; i10 < pArr.length; i10++) {
            put(i10, pArr[i10]);
        }
        return this;
    }

    public PointerPointer(String[] strArr, Charset charset) {
        this(strArr.length);
        putString(strArr, charset);
    }

    public Pointer get(long j10) {
        return get(Pointer.class, j10);
    }

    public String getString(long j10, String str) throws UnsupportedEncodingException {
        BytePointer bytePointer = (BytePointer) get(BytePointer.class, j10);
        if (bytePointer != null) {
            return bytePointer.getString(str);
        }
        return null;
    }

    public PointerPointer(P... pArr) {
        this(pArr.length);
        put(pArr);
    }

    public PointerPointer(byte[]... bArr) {
        this(bArr.length);
        put(bArr);
    }

    public String getString(long j10, Charset charset) {
        BytePointer bytePointer = (BytePointer) get(BytePointer.class, j10);
        if (bytePointer != null) {
            return bytePointer.getString(charset);
        }
        return null;
    }

    public PointerPointer<P> put(byte[]... bArr) {
        this.pointerArray = new BytePointer[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            this.pointerArray[i10] = bArr[i10] != null ? new BytePointer(bArr[i10]) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer<P> putString(String[] strArr, String str) throws UnsupportedEncodingException {
        this.pointerArray = new BytePointer[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            this.pointerArray[i10] = strArr[i10] != null ? new BytePointer(strArr[i10], str) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer(short[]... sArr) {
        this(sArr.length);
        put(sArr);
    }

    public PointerPointer(int[]... iArr) {
        this(iArr.length);
        put(iArr);
    }

    public PointerPointer(long[]... jArr) {
        this(jArr.length);
        put(jArr);
    }

    public PointerPointer(float[]... fArr) {
        this(fArr.length);
        put(fArr);
    }

    public PointerPointer<P> put(short[]... sArr) {
        this.pointerArray = new ShortPointer[sArr.length];
        for (int i10 = 0; i10 < sArr.length; i10++) {
            this.pointerArray[i10] = sArr[i10] != null ? new ShortPointer(sArr[i10]) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer<P> putString(String[] strArr, Charset charset) {
        this.pointerArray = new BytePointer[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            this.pointerArray[i10] = strArr[i10] != null ? new BytePointer(strArr[i10], charset) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer(double[]... dArr) {
        this(dArr.length);
        put(dArr);
    }

    public PointerPointer(char[]... cArr) {
        this(cArr.length);
        put(cArr);
    }

    public PointerPointer(long j10) {
        try {
            allocateArray(j10);
            if (j10 > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e10) {
            StringBuilder sbM3021g = C1787a.m3021g(j10, "Cannot allocate new PointerPointer(", "): totalBytes = ");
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

    public PointerPointer<P> put(int[]... iArr) {
        this.pointerArray = new IntPointer[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            this.pointerArray[i10] = iArr[i10] != null ? new IntPointer(iArr[i10]) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer<P> put(long[]... jArr) {
        this.pointerArray = new LongPointer[jArr.length];
        for (int i10 = 0; i10 < jArr.length; i10++) {
            this.pointerArray[i10] = jArr[i10] != null ? new LongPointer(jArr[i10]) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer<P> put(float[]... fArr) {
        this.pointerArray = new FloatPointer[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            this.pointerArray[i10] = fArr[i10] != null ? new FloatPointer(fArr[i10]) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer<P> put(double[]... dArr) {
        this.pointerArray = new DoublePointer[dArr.length];
        for (int i10 = 0; i10 < dArr.length; i10++) {
            this.pointerArray[i10] = dArr[i10] != null ? new DoublePointer(dArr[i10]) : null;
        }
        return put(this.pointerArray);
    }

    public PointerPointer() {
    }

    public PointerPointer(Pointer pointer) {
        super(pointer);
    }

    public PointerPointer<P> put(char[]... cArr) {
        this.pointerArray = new CharPointer[cArr.length];
        for (int i10 = 0; i10 < cArr.length; i10++) {
            this.pointerArray[i10] = cArr[i10] != null ? new CharPointer(cArr[i10]) : null;
        }
        return put(this.pointerArray);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public PointerPointer<P> put(Pointer pointer) {
        return put(0L, pointer);
    }
}
