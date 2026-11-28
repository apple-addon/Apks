package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class INavigationBar extends com.apple.mediaservices.amskit.bindings.IView {
    public static final byte alert = 1;
    public static final byte alertLarge = 2;
    public static final byte alertOnboardingKit = 3;
    public static final byte roundedButtons = 0;

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public INavigationBar(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native boolean getIsHidden();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native boolean getIsVisualEffectViewHidden();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native boolean getPrefersLargeTitles();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::INavigationBar::Style"})
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native byte getStyle();

    @org.bytedeco.javacpp.annotation.Cast({"", "std::string"})
    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native java.lang.String getTitle();

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setBackAction(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ViewAction r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setIsHidden(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setIsVisualEffectViewHidden(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setPrefersLargeTitles(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setStyle(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::INavigationBar::Style"}) byte r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setTitle(@org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void swapTo(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::ViewAnimation"}) byte r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void updateLeftBarButtonItems(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IBarButtonItemVector r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void updateRightBarButtonItems(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IBarButtonItemVector r1);
}
