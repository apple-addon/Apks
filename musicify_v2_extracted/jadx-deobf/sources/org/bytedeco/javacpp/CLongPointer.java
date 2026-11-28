package org.bytedeco.javacpp;

import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Name({"long"})
@Properties(inherit = {javacpp.class})
public class CLongPointer extends Pointer {
    private static final Logger logger = Logger.create(CLongPointer.class);

    static {
        try {
            Loader.load();
        } catch (Throwable th2) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load CLongPointer: " + th2);
            }
        }
    }

    public CLongPointer(long... jArr) {
        this(jArr.length);
        put(jArr);
    }

    private native void allocateArray(long j10);

    public long get() {
        return get(0L);
    }

    @Cast({"long"})
    public native long get(long j10);

    public CLongPointer put(long j10) {
        return put(0L, j10);
    }

    public native CLongPointer put(long j10, long j11);

    @Override // org.bytedeco.javacpp.Pointer
    public CLongPointer capacity(long j10) {
        return (CLongPointer) super.capacity(j10);
    }

    public CLongPointer get(long[] jArr) {
        return get(jArr, 0, jArr.length);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CLongPointer getPointer(long j10) {
        return (CLongPointer) new CLongPointer(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CLongPointer limit(long j10) {
        return (CLongPointer) super.limit(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public CLongPointer position(long j10) {
        return (CLongPointer) super.position(j10);
    }

    public CLongPointer put(long... jArr) {
        return put(jArr, 0, jArr.length);
    }

    public CLongPointer(long j10) {
        try {
            allocateArray(j10);
            if (j10 > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e10) {
            StringBuilder sbM3021g = C1787a.m3021g(j10, "Cannot allocate new CLongPointer(", "): totalBytes = ");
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

    public CLongPointer get(long[] jArr, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            jArr[i12] = get(i12);
        }
        return this;
    }

    public CLongPointer put(long[] jArr, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            put(i12, jArr[i12]);
        }
        return this;
    }

    public CLongPointer() {
    }

    public CLongPointer(Pointer pointer) {
        super(pointer);
    }
}
