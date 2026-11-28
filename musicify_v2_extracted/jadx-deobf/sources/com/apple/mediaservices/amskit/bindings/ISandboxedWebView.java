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
public class ISandboxedWebView extends IView {
    static {
        Loader.load();
    }

    public ISandboxedWebView(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    @Virtual(true)
    @WeakHandle
    @Cast({"", "std::weak_ptr<AMSCore::ISandboxedWebHandler>"})
    public native AndroidSandboxedWebHandler getHandler();

    @Cast({"", "std::string"})
    @StdString
    @Virtual(true)
    public native String getLogKey();

    @Cast({"", "std::string"})
    @StdString
    @Virtual(true)
    public native String getScheme();

    @ByVal
    @Virtual(true)
    public native double getTopInset();

    @Virtual(true)
    public native void setHandler(@WeakHandle @ByVal @Cast({"", "std::weak_ptr<AMSCore::ISandboxedWebHandler>"}) AndroidSandboxedWebHandler androidSandboxedWebHandler);

    @Virtual(true)
    public native void setLogKey(@Const @StdString String str);

    @Virtual(true)
    public native void setScheme(@Const @StdString String str);

    @Virtual(true)
    public native void setTopInset(@ByVal double d10);
}
