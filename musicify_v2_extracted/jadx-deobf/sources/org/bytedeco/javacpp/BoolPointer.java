package org.bytedeco.javacpp;

import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Name({"bool"})
@Properties(inherit = {javacpp.class})
public class BoolPointer extends Pointer {
    private static final Logger logger = Logger.create(BoolPointer.class);

    static {
        try {
            Loader.load();
        } catch (Throwable th2) {
            if (logger.isDebugEnabled()) {
                logger.debug("Could not load BoolPointer: " + th2);
            }
        }
    }

    public BoolPointer(long j10) {
        try {
            allocateArray(j10);
            if (j10 > 0 && this.address == 0) {
                throw new OutOfMemoryError("Native allocator returned address == 0");
            }
        } catch (OutOfMemoryError e10) {
            StringBuilder sbM3021g = C1787a.m3021g(j10, "Cannot allocate new BoolPointer(", "): totalBytes = ");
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

    private native void allocateArray(long j10);

    public boolean get() {
        return get(0L);
    }

    @Cast({"bool"})
    public native boolean get(long j10);

    public native BoolPointer put(long j10, boolean z10);

    public BoolPointer put(boolean z10) {
        return put(0L, z10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BoolPointer capacity(long j10) {
        return (BoolPointer) super.capacity(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BoolPointer getPointer(long j10) {
        return (BoolPointer) new BoolPointer(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BoolPointer limit(long j10) {
        return (BoolPointer) super.limit(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public BoolPointer position(long j10) {
        return (BoolPointer) super.position(j10);
    }

    public BoolPointer() {
    }

    public BoolPointer(Pointer pointer) {
        super(pointer);
    }
}
