package org.bytedeco.javacpp;

import java.nio.FloatBuffer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Properties(inherit = {javacpp.class})
public class FloatPointer extends Pointer {
    private static final Logger logger = Logger.create(FloatPointer.class);

    static {
        try {
            Loader.load();
        } catch (Throwable th2) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load FloatPointer: " + th2);
            }
        }
    }

    public FloatPointer(float... fArr) {
        this(fArr.length);
        put(fArr);
    }

    private native void allocateArray(long j10);

    public float get() {
        return get(0L);
    }

    public native float get(long j10);

    public native FloatPointer get(float[] fArr, int i10, int i11);

    public FloatPointer put(float f10) {
        return put(0L, f10);
    }

    public native FloatPointer put(long j10, float f10);

    public native FloatPointer put(float[] fArr, int i10, int i11);

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == FloatPointer.class) {
            return 4;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public final FloatBuffer asBuffer() {
        return asByteBuffer().asFloatBuffer();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public FloatPointer capacity(long j10) {
        return (FloatPointer) super.capacity(j10);
    }

    public FloatPointer get(float[] fArr) {
        return get(fArr, 0, fArr.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public FloatPointer getPointer(long j10) {
        return (FloatPointer) new FloatPointer(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public FloatPointer limit(long j10) {
        return (FloatPointer) super.limit(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public FloatPointer position(long j10) {
        return (FloatPointer) super.position(j10);
    }

    public FloatPointer put(float... fArr) {
        return put(fArr, 0, fArr.length);
    }

    public FloatPointer(FloatBuffer floatBuffer) {
        super(floatBuffer);
        if (floatBuffer == null || floatBuffer.isDirect() || !floatBuffer.hasArray()) {
            return;
        }
        float[] fArrArray = floatBuffer.array();
        allocateArray(fArrArray.length - floatBuffer.arrayOffset());
        put(fArrArray, floatBuffer.arrayOffset(), fArrArray.length - floatBuffer.arrayOffset());
        position(floatBuffer.position());
        limit(floatBuffer.limit());
    }

    public FloatPointer(long j10) {
        try {
            allocateArray(j10);
            if (j10 > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e10) {
            StringBuilder sbM3021g = C1787a.m3021g(j10, "Cannot allocate new FloatPointer(", "): totalBytes = ");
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

    public FloatPointer() {
    }

    public FloatPointer(Pointer pointer) {
        super(pointer);
    }
}
