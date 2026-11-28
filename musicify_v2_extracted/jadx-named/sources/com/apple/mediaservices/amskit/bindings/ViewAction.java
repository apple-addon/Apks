package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class ViewAction extends Pointer {
    static {
        Loader.load();
    }

    public ViewAction() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    public native void run();

    public ViewAction(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ViewAction getPointer(long j10) {
        return (ViewAction) new ViewAction(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ViewAction position(long j10) {
        return (ViewAction) super.position(j10);
    }

    public ViewAction(Pointer pointer) {
        super(pointer);
    }
}
