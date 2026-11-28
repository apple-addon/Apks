package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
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
public class IBarButtonItem extends IView {
    static {
        Loader.load();
    }

    public IBarButtonItem(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    @Virtual(true)
    public native AMSURL getIconURL();

    @Cast({"", "std::string"})
    @StdString
    @Virtual(true)
    public native String getTitle();

    @Virtual(true)
    public native void setAction(@ByVal ViewAction viewAction);

    @Virtual(true)
    public native void setIconURL(@ByRef @Const AMSURL amsurl);

    @Virtual(true)
    public native void setTitle(@Const @StdString String str);
}
