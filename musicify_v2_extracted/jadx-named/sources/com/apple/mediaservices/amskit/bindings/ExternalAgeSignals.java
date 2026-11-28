package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class ExternalAgeSignals extends Pointer {
    static {
        Loader.load();
    }

    public ExternalAgeSignals() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    @Cast({"std::uint8_t"})
    public native byte ageLower();

    public native ExternalAgeSignals ageLower(byte b10);

    public ExternalAgeSignals(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ExternalAgeSignals getPointer(long j10) {
        return (ExternalAgeSignals) new ExternalAgeSignals(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ExternalAgeSignals position(long j10) {
        return (ExternalAgeSignals) super.position(j10);
    }

    public ExternalAgeSignals(Pointer pointer) {
        super(pointer);
    }
}
