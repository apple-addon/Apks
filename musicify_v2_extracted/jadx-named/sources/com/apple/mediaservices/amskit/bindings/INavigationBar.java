package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class INavigationBar extends IView {
    public static final byte alert = 1;
    public static final byte alertLarge = 2;
    public static final byte alertOnboardingKit = 3;
    public static final byte roundedButtons = 0;

    static {
        Loader.load();
    }

    public INavigationBar(Pointer pointer) {
        super(pointer);
    }

    @Cast({"bool"})
    @Virtual(true)
    public native boolean getIsHidden();

    @Cast({"bool"})
    @Virtual(true)
    public native boolean getIsVisualEffectViewHidden();

    @Cast({"bool"})
    @Virtual(true)
    public native boolean getPrefersLargeTitles();

    @Cast({"AMSCore::INavigationBar::Style"})
    @Virtual(true)
    public native byte getStyle();

    @Cast({"", "std::string"})
    @StdString
    @Virtual(true)
    public native String getTitle();

    @Virtual(true)
    public native void setBackAction(@ByVal ViewAction viewAction);

    @Virtual(true)
    public native void setIsHidden(@Cast({"bool"}) boolean z10, @Cast({"bool"}) boolean z11);

    @Virtual(true)
    public native void setIsVisualEffectViewHidden(@Cast({"bool"}) boolean z10);

    @Virtual(true)
    public native void setPrefersLargeTitles(@Cast({"bool"}) boolean z10);

    @Virtual(true)
    public native void setStyle(@Cast({"AMSCore::INavigationBar::Style"}) byte b10);

    @Virtual(true)
    public native void setTitle(@Const @StdString String str);

    @Virtual(true)
    public native void swapTo(@Cast({"AMSCore::ViewAnimation"}) byte b10);

    @Virtual(true)
    public native void updateLeftBarButtonItems(@ByVal IBarButtonItemVector iBarButtonItemVector);

    @Virtual(true)
    public native void updateRightBarButtonItems(@ByVal IBarButtonItemVector iBarButtonItemVector);
}
