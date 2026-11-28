package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Properties(inherit = {NativeLibraryConfig.class})
public class AndroidWebViewUtils extends Pointer {
    static {
        Loader.load();
    }

    public AndroidWebViewUtils() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    public static native void reassignHTTPRequestReference(@ByRef HTTPRequest hTTPRequest, @ByRef(true) HTTPRequest hTTPRequest2);

    public AndroidWebViewUtils(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AndroidWebViewUtils getPointer(long j10) {
        return (AndroidWebViewUtils) new AndroidWebViewUtils(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AndroidWebViewUtils position(long j10) {
        return (AndroidWebViewUtils) super.position(j10);
    }

    public AndroidWebViewUtils(Pointer pointer) {
        super(pointer);
    }
}
