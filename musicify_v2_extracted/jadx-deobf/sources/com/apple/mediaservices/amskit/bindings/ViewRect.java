package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class ViewRect extends Pointer {
    static {
        Loader.load();
    }

    public ViewRect() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    @ByRef
    public native ViewPoint origin();

    public native ViewRect origin(ViewPoint viewPoint);

    public native ViewRect size(ViewSize viewSize);

    @ByRef
    public native ViewSize size();

    public ViewRect(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ViewRect getPointer(long j10) {
        return (ViewRect) new ViewRect(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ViewRect position(long j10) {
        return (ViewRect) super.position(j10);
    }

    public ViewRect(Pointer pointer) {
        super(pointer);
    }
}
