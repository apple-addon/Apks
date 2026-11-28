package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class INavigationView extends IView {
    static {
        Loader.load();
    }

    public INavigationView() {
        super(null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    @Virtual(true)
    public native void setNavigationBar(@ByVal @Cast({"", "std::shared_ptr<AMSCore::INavigationBar>"}) @SharedPtr INavigationBar iNavigationBar);

    @Virtual(true)
    public native void swapTo(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IView>"}) @SharedPtr IView iView, @Cast({"AMSCore::ViewAnimation"}) byte b10);

    public INavigationView(long j10) {
        super(null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public INavigationView getPointer(long j10) {
        return (INavigationView) new INavigationView(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public INavigationView position(long j10) {
        return (INavigationView) super.position(j10);
    }

    public INavigationView(Pointer pointer) {
        super(pointer);
    }
}
