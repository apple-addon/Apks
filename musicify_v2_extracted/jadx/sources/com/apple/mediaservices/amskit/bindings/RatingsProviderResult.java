package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class RatingsProviderResult extends RatingsStorefrontVector {
    static {
        Loader.load();
    }

    public RatingsProviderResult() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    public RatingsProviderResult(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public RatingsProviderResult getPointer(long j10) {
        return (RatingsProviderResult) new RatingsProviderResult(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public RatingsProviderResult position(long j10) {
        return (RatingsProviderResult) super.position(j10);
    }

    public RatingsProviderResult(Pointer pointer) {
        super(pointer);
    }
}
