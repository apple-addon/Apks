package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class ViewSize extends Pointer {
    static {
        Loader.load();
    }

    public ViewSize() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    public native double height();

    public native ViewSize height(double d10);

    public native double width();

    public native ViewSize width(double d10);

    public ViewSize(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ViewSize getPointer(long j10) {
        return (ViewSize) new ViewSize(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ViewSize position(long j10) {
        return (ViewSize) super.position(j10);
    }

    public ViewSize(Pointer pointer) {
        super(pointer);
    }
}
