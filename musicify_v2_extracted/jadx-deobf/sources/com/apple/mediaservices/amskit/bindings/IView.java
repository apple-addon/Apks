package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IView extends Pointer {
    static {
        Loader.load();
    }

    public IView(Pointer pointer) {
        super(pointer);
    }

    @NoException(true)
    @Virtual(true)
    public native void addSubview(@ByRef @SharedPtr @Cast({"", "const std::shared_ptr<AMSCore::IView> &"}) @Const IView iView);

    @NoException(true)
    @Virtual(true)
    public native void bringSubviewToFront(@ByRef @SharedPtr @Cast({"", "const std::shared_ptr<AMSCore::IView> &"}) @Const IView iView);

    @Cast({"", "std::string"})
    @StdString
    @Virtual(true)
    public native String debugDescription();

    @ByVal
    @StdMove
    @Virtual(true)
    public native UnitGuaranteedTask dismiss(@Cast({"bool"}) boolean z10);

    @Cast({"", "std::string"})
    @StdString
    @Virtual(true)
    public native String getAccessibilityIdentifier();

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IViewColor>"})
    public native IViewColor getBackgroundColor();

    @Cast({"AMSCore::ViewRectEdges"})
    @Virtual(true)
    public native byte getEdgesPropagatingSafeAreaInsetsToSubviews();

    @ByVal
    @Virtual(true)
    public native ViewRect getFrame();

    @Cast({"AMSCore::UserInterfaceStyle"})
    @Virtual(true)
    public native byte getUserInterfaceStyle();

    @Cast({"", "std::string"})
    @StdString
    @Virtual(true)
    public native String getViewHierarchyString(@Cast({"bool"}) boolean z10);

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IWindow>"})
    public native IWindow getWindow();

    @ByVal
    @StdMove
    @Virtual(true)
    public native UnitGuaranteedTask present(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IView>"}) @SharedPtr IView iView, @Cast({"bool"}) boolean z10);

    @NoException(true)
    @Virtual(true)
    public native void removeFromSuperview();

    @Virtual(true)
    public native void setAccessibilityIdentifier(@Const @StdString String str);

    @Virtual(true)
    public native void setAlpha(double d10, @ByVal(nullValue = "std::chrono::milliseconds{}") Chrono.Milliseconds milliseconds);

    @NoException(true)
    @Virtual(true)
    public native void setBackgroundColor(@ByRef @SharedPtr @Cast({"", "std::shared_ptr<AMSCore::IViewColor> &"}) @Const IViewColor iViewColor);

    @Virtual(true)
    public native void setEdgesPropagatingSafeAreaInsetsToSubviews(@Cast({"AMSCore::ViewRectEdges"}) byte b10);

    @Virtual(true)
    public native void setUserInterfaceStyle(@Cast({"AMSCore::UserInterfaceStyle", "AMSCore::UserInterfaceStyle"}) byte b10);
}
