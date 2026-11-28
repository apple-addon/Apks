package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IWebContainerView extends IView {
    static {
        Loader.load();
    }

    public IWebContainerView() {
        super(null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    @ByVal
    @StdMove
    @Virtual(true)
    public native UnitGuaranteedTask replace(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IView>"}) @SharedPtr IView iView);

    public IWebContainerView(long j10) {
        super(null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public IWebContainerView getPointer(long j10) {
        return (IWebContainerView) new IWebContainerView(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public IWebContainerView position(long j10) {
        return (IWebContainerView) super.position(j10);
    }

    public IWebContainerView(Pointer pointer) {
        super(pointer);
    }
}
