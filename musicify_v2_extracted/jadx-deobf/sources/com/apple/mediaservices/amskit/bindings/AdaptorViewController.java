package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class AdaptorViewController extends ViewController {
    static {
        Loader.load();
    }

    public AdaptorViewController(Pointer pointer) {
        super(pointer);
    }

    @SharedPtr
    public static native AdaptorViewController make(@ByVal @SharedPtr WebViewController webViewController, @ByVal @Cast({"", "std::shared_ptr<AMSCore::IView>"}) @SharedPtr IView iView);
}
