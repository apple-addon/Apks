package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class NavigationController extends com.apple.mediaservices.amskit.bindings.ViewController {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public NavigationController(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean empty();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIsNavigationBarHidden();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::INavigationBar>"})
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.INavigationBar getNavigationBar();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::INavigationBar::Style"})
    public native byte getNavigationBarStyle();

    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.ViewController getTopViewController();

    public native void getViewHierarchy(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r1, @org.bytedeco.javacpp.annotation.Cast({"std::size_t"}) long r2);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean hasAlertNavigationBarStyle();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask popToViewControllerToIndexRelativeToDescendant(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::ViewIndex"}) long r1, @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.ViewController r3, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r4);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask pushViewController(@org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.ViewController r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2);

    public native void setIsNavigationBarHidden(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    public native void setIsNavigationBarHidden(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2);

    public native void setNavigationBarStyle(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::INavigationBar::Style"}) byte r1);

    @org.bytedeco.javacpp.annotation.Cast({"std::size_t"})
    public native long size();

    public native void updateNavigationBar();
}
