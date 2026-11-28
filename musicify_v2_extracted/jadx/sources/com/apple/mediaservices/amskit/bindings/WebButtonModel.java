package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::WebButtonModel"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class WebButtonModel extends Pointer {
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
        Loader.load();
    }

    public WebButtonModel(Pointer pointer) {
        super(pointer);
    }

    @StdString
    public native BytePointer getAccessibilityLabel();

    @StdString
    public native BytePointer getIdentifier();

    @Cast({"bool"})
    public native boolean getIsBold();

    @Cast({"bool"})
    public native boolean getIsEnabled();

    @StdString
    public native BytePointer getKeyEquivalent();

    @Cast({"AMSCore::WebButtonModel::Style"})
    public native byte getStyle();

    @StdString
    public native BytePointer getSystemImageName();

    @ByVal
    @Cast({"", "std::string"})
    @StdString
    public native String getTitle();

    @ByRef
    @Const
    public native ViewAction getViewAction();
}
