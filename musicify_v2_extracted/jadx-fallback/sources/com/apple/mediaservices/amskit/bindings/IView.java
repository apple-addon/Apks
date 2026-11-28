package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IView extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IView(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void addSubview(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.SharedPtr @org.bytedeco.javacpp.annotation.Cast({"", "const std::shared_ptr<AMSCore::IView> &"}) @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.IView r1);

    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void bringSubviewToFront(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.SharedPtr @org.bytedeco.javacpp.annotation.Cast({"", "const std::shared_ptr<AMSCore::IView> &"}) @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.IView r1);

    @org.bytedeco.javacpp.annotation.Cast({"", "std::string"})
    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native java.lang.String debugDescription();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask dismiss(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.Cast({"", "std::string"})
    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native java.lang.String getAccessibilityIdentifier();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IViewColor>"})
    public native com.apple.mediaservices.amskit.bindings.IViewColor getBackgroundColor();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::ViewRectEdges"})
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native byte getEdgesPropagatingSafeAreaInsetsToSubviews();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.ViewRect getFrame();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::UserInterfaceStyle"})
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native byte getUserInterfaceStyle();

    @org.bytedeco.javacpp.annotation.Cast({"", "std::string"})
    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native java.lang.String getViewHierarchyString(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IWindow>"})
    public native com.apple.mediaservices.amskit.bindings.IWindow getWindow();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask present(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IView>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IView r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2);

    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void removeFromSuperview();

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setAccessibilityIdentifier(@org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setAlpha(double r1, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "std::chrono::milliseconds{}") com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds r3);

    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setBackgroundColor(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.SharedPtr @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IViewColor> &"}) @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.IViewColor r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setEdgesPropagatingSafeAreaInsetsToSubviews(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::ViewRectEdges"}) byte r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setUserInterfaceStyle(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::UserInterfaceStyle", "AMSCore::UserInterfaceStyle"}) byte r1);
}
