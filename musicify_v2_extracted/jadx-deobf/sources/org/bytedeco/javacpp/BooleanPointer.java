package org.bytedeco.javacpp;

import java.nio.ByteBuffer;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Properties(inherit = {javacpp.class})
public class BooleanPointer extends Pointer {
    private static final Logger logger = Logger.create(BooleanPointer.class);

    static {
        try {
            Loader.load();
        } catch (Throwable th2) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load BooleanPointer: " + th2);
            }
        }
    }

    public BooleanPointer(boolean... zArr) {
        this(zArr.length);
        put(zArr);
    }

    private native void allocateArray(long j10);

    public native BooleanPointer get(boolean[] zArr, int i10, int i11);

    public boolean get() {
        return get(0L);
    }

    public native boolean get(long j10);

    public native BooleanPointer put(long j10, boolean z10);

    public BooleanPointer put(boolean z10) {
        return put(0L, z10);
    }

    public native BooleanPointer put(boolean[] zArr, int i10, int i11);

    @Override // org.bytedeco.javacpp.Pointer
    public int sizeof() {
        if (getClass() == BooleanPointer.class) {
            return 1;
        }
        return super.sizeof();
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BooleanPointer capacity(long j10) {
        return (BooleanPointer) super.capacity(j10);
    }

    public BooleanPointer get(boolean[] zArr) {
        return get(zArr, 0, zArr.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BooleanPointer getPointer(long j10) {
        return (BooleanPointer) new BooleanPointer(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BooleanPointer limit(long j10) {
        return (BooleanPointer) super.limit(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BooleanPointer position(long j10) {
        return (BooleanPointer) super.position(j10);
    }

    public BooleanPointer put(boolean... zArr) {
        return put(zArr, 0, zArr.length);
    }

    public BooleanPointer(ByteBuffer byteBuffer) {
        super(byteBuffer);
        if (byteBuffer == null || byteBuffer.isDirect() || !byteBuffer.hasArray()) {
            return;
        }
        byte[] bArrArray = byteBuffer.array();
        allocateArray(bArrArray.length - byteBuffer.arrayOffset());
        for (int iArrayOffset = byteBuffer.arrayOffset(); iArrayOffset < bArrArray.length; iArrayOffset++) {
            put(iArrayOffset - byteBuffer.arrayOffset(), bArrArray[iArrayOffset] != 0);
        }
        position(byteBuffer.position());
        limit(byteBuffer.limit());
    }

    public BooleanPointer(long j10) {
        try {
            allocateArray(j10);
            if (j10 > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e10) {
            StringBuilder sbM3021g = C1787a.m3021g(j10, "Cannot allocate new BooleanPointer(", "): totalBytes = ");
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

    public BooleanPointer() {
    }

    public BooleanPointer(Pointer pointer) {
        super(pointer);
    }
}
