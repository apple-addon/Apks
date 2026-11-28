package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::WebButtonModel"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class WebButtonModel extends org.bytedeco.javacpp.Pointer {
    public static final byte _default = 0;
    public static final byte cancel = 2;
    public static final byte destructive = 1;
    public static final byte dismiss = 3;
    public static final byte dismissCompact = 4;
    public static final byte help = 6;
    public static final byte payment = 5;
    public static final byte primary = 7;
    public static final byte secondary = 8;

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public WebButtonModel(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getAccessibilityLabel();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getIdentifier();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIsBold();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIsEnabled();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getKeyEquivalent();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::WebButtonModel::Style"})
    public native byte getStyle();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getSystemImageName();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Cast({"", "std::string"})
    @org.bytedeco.javacpp.annotation.StdString
    public native java.lang.String getTitle();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.ViewAction getViewAction();
}
