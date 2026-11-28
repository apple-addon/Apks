package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class WebJSResponse extends Pointer {
    static {
        Loader.load();
    }

    public WebJSResponse(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    public static native ExpectedWebJSResponse make(@ByVal @Cast({"", "std::shared_ptr<const AMSCore::WebJSRequest>"}) @SharedPtr("const AMSCore::WebJSRequest") WebJSRequest webJSRequest, @ByRef @Const DataBuffer dataBuffer, @ByVal Chrono.Milliseconds milliseconds);

    @ByRef
    @Const
    public native AMSAnyMapImpl getBody();

    @ByRef
    @Const
    public native Chrono.Milliseconds getDuration();

    @ByRef
    @SharedPtr("const AMSCore::WebJSRequest")
    @Cast({"", "std::shared_ptr<const AMSCore::WebJSRequest>"})
    @Const
    public native WebJSRequest getRequest();
}
