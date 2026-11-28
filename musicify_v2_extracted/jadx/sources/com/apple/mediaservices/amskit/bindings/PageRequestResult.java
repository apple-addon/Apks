package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class PageRequestResult extends Pointer {
    static {
        Loader.load();
    }

    public PageRequestResult() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    public PageRequestResult(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public PageRequestResult getPointer(long j10) {
        return (PageRequestResult) new PageRequestResult(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public PageRequestResult position(long j10) {
        return (PageRequestResult) super.position(j10);
    }

    public PageRequestResult(Pointer pointer) {
        super(pointer);
    }
}
