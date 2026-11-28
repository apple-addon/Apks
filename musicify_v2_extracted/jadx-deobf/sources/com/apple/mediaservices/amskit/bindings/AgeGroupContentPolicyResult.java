package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class AgeGroupContentPolicyResult extends AgeGroupContentPolicyVector {
    static {
        Loader.load();
    }

    public AgeGroupContentPolicyResult() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    public AgeGroupContentPolicyResult(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AgeGroupContentPolicyResult getPointer(long j10) {
        return (AgeGroupContentPolicyResult) new AgeGroupContentPolicyResult(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AgeGroupContentPolicyResult position(long j10) {
        return (AgeGroupContentPolicyResult) super.position(j10);
    }

    public AgeGroupContentPolicyResult(Pointer pointer) {
        super(pointer);
    }
}
