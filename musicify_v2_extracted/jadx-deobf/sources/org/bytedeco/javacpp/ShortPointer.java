package org.bytedeco.javacpp;

import java.nio.ShortBuffer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Properties(inherit = {javacpp.class})
public class ShortPointer extends Pointer {
    private static final Logger logger = Logger.create(ShortPointer.class);

    static {
        try {
            Loader.load();
        } catch (Throwable th2) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load ShortPointer: " + th2);
            }
        }
    }

    public ShortPointer(short... sArr) {
        this(sArr.length);
        put(sArr);
    }

    private native void allocateArray(long j10);

    public native ShortPointer get(short[] sArr, int i10, int i11);

    public short get() {
        return get(0L);
    }

    public native short get(long j10);

    public native ShortPointer put(long j10, short s10);

    public ShortPointer put(short s10) {
        return put(0L, s10);
    }

    public native ShortPointer put(short[] sArr, int i10, int i11);

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == ShortPointer.class) {
            return 2;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final ShortBuffer asBuffer() {
        return asByteBuffer().asShortBuffer();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ShortPointer capacity(long j10) {
        return (ShortPointer) super.capacity(j10);
    }

    public ShortPointer get(short[] sArr) {
        return get(sArr, 0, sArr.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ShortPointer getPointer(long j10) {
        return (ShortPointer) new ShortPointer(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ShortPointer limit(long j10) {
        return (ShortPointer) super.limit(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ShortPointer position(long j10) {
        return (ShortPointer) super.position(j10);
    }

    public ShortPointer put(short... sArr) {
        return put(sArr, 0, sArr.length);
    }

    public ShortPointer(ShortBuffer shortBuffer) {
        super(shortBuffer);
        if (shortBuffer == null || shortBuffer.isDirect() || !shortBuffer.hasArray()) {
            return;
        }
        short[] sArrArray = shortBuffer.array();
        allocateArray(sArrArray.length - shortBuffer.arrayOffset());
        put(sArrArray, shortBuffer.arrayOffset(), sArrArray.length - shortBuffer.arrayOffset());
        position(shortBuffer.position());
        limit(shortBuffer.limit());
    }

    public ShortPointer(long j10) {
        try {
            allocateArray(j10);
            if (j10 > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e10) {
            StringBuilder sbM3021g = C1787a.m3021g(j10, "Cannot allocate new ShortPointer(", "): totalBytes = ");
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

    public ShortPointer() {
    }

    public ShortPointer(Pointer pointer) {
        super(pointer);
    }
}
