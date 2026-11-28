package org.bytedeco.javacpp;

import java.nio.DoubleBuffer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Properties(inherit = {javacpp.class})
public class DoublePointer extends Pointer {
    private static final Logger logger = Logger.create(DoublePointer.class);

    static {
        try {
            Loader.load();
        } catch (Throwable th2) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load DoublePointer: " + th2);
            }
        }
    }

    public DoublePointer(double... dArr) {
        this(dArr.length);
        put(dArr);
    }

    private native void allocateArray(long j10);

    public double get() {
        return get(0L);
    }

    public native double get(long j10);

    public native DoublePointer get(double[] dArr, int i10, int i11);

    public DoublePointer put(double d10) {
        return put(0L, d10);
    }

    public native DoublePointer put(long j10, double d10);

    public native DoublePointer put(double[] dArr, int i10, int i11);

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == DoublePointer.class) {
            return 8;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final DoubleBuffer asBuffer() {
        return asByteBuffer().asDoubleBuffer();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public DoublePointer capacity(long j10) {
        return (DoublePointer) super.capacity(j10);
    }

    public DoublePointer get(double[] dArr) {
        return get(dArr, 0, dArr.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public DoublePointer getPointer(long j10) {
        return (DoublePointer) new DoublePointer(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public DoublePointer limit(long j10) {
        return (DoublePointer) super.limit(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public DoublePointer position(long j10) {
        return (DoublePointer) super.position(j10);
    }

    public DoublePointer put(double... dArr) {
        return put(dArr, 0, dArr.length);
    }

    public DoublePointer(DoubleBuffer doubleBuffer) {
        super(doubleBuffer);
        if (doubleBuffer == null || doubleBuffer.isDirect() || !doubleBuffer.hasArray()) {
            return;
        }
        double[] dArrArray = doubleBuffer.array();
        allocateArray(dArrArray.length - doubleBuffer.arrayOffset());
        put(dArrArray, doubleBuffer.arrayOffset(), dArrArray.length - doubleBuffer.arrayOffset());
        position(doubleBuffer.position());
        limit(doubleBuffer.limit());
    }

    public DoublePointer(long j10) {
        try {
            allocateArray(j10);
            if (j10 > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e10) {
            StringBuilder sbM3021g = C1787a.m3021g(j10, "Cannot allocate new DoublePointer(", "): totalBytes = ");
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

    public DoublePointer() {
    }

    public DoublePointer(Pointer pointer) {
        super(pointer);
    }
}
