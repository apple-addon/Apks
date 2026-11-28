package org.bytedeco.javacpp;

import java.nio.LongBuffer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Properties(inherit = {javacpp.class})
public class LongPointer extends Pointer {
    private static final Logger logger = Logger.create(LongPointer.class);

    static {
        try {
            Loader.load();
        } catch (Throwable th2) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load LongPointer: " + th2);
            }
        }
    }

    public LongPointer(long... jArr) {
        this(jArr.length);
        put(jArr);
    }

    private native void allocateArray(long j10);

    public long get() {
        return get(0L);
    }

    public native long get(long j10);

    public native LongPointer get(long[] jArr, int i10, int i11);

    public LongPointer put(long j10) {
        return put(0L, j10);
    }

    public native LongPointer put(long j10, long j11);

    public native LongPointer put(long[] jArr, int i10, int i11);

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == LongPointer.class) {
            return 8;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final LongBuffer asBuffer() {
        return asByteBuffer().asLongBuffer();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public LongPointer capacity(long j10) {
        return (LongPointer) super.capacity(j10);
    }

    public LongPointer get(long[] jArr) {
        return get(jArr, 0, jArr.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public LongPointer getPointer(long j10) {
        return (LongPointer) new LongPointer(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public LongPointer limit(long j10) {
        return (LongPointer) super.limit(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public LongPointer position(long j10) {
        return (LongPointer) super.position(j10);
    }

    public LongPointer put(long... jArr) {
        return put(jArr, 0, jArr.length);
    }

    public LongPointer(LongBuffer longBuffer) {
        super(longBuffer);
        if (longBuffer == null || longBuffer.isDirect() || !longBuffer.hasArray()) {
            return;
        }
        long[] jArrArray = longBuffer.array();
        allocateArray(jArrArray.length - longBuffer.arrayOffset());
        put(jArrArray, longBuffer.arrayOffset(), jArrArray.length - longBuffer.arrayOffset());
        position(longBuffer.position());
        limit(longBuffer.limit());
    }

    public LongPointer(long j10) {
        try {
            allocateArray(j10);
            if (j10 > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e10) {
            StringBuilder sbM3021g = C1787a.m3021g(j10, "Cannot allocate new LongPointer(", "): totalBytes = ");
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

    public LongPointer() {
    }

    public LongPointer(Pointer pointer) {
        super(pointer);
    }
}
