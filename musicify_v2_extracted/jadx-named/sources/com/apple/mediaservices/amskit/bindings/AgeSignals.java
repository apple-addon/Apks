package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore::GetAgeSignalsTask")
@Properties(inherit = {NativeLibraryConfig.class})
public class AgeSignals extends Pointer {
    static {
        Loader.load();
    }

    public AgeSignals() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    public native AppleMediaServicesCore.AgeCategory category();

    public native AgeSignals under13(boolean z10);

    @Cast({"bool"})
    public native boolean under13();

    public native AgeSignals under18OrCountrysEquivalent(boolean z10);

    @Cast({"bool"})
    public native boolean under18OrCountrysEquivalent();

    public AgeSignals(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AgeSignals getPointer(long j10) {
        return (AgeSignals) new AgeSignals(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AgeSignals position(long j10) {
        return (AgeSignals) super.position(j10);
    }

    public AgeSignals(Pointer pointer) {
        super(pointer);
    }
}
