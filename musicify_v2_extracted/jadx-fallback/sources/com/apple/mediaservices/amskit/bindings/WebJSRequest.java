package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class WebJSRequest extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public WebJSRequest(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::WebJSRequest>"})
    @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::WebJSRequest")
    public static native com.apple.mediaservices.amskit.bindings.WebJSRequest make(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::WebJSRequest>"})
    @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::WebJSRequest")
    public static native com.apple.mediaservices.amskit.bindings.WebJSRequest make(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "std::optional<std::string>{}") @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::WebJSRequest>"})
    @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::WebJSRequest")
    public static native com.apple.mediaservices.amskit.bindings.WebJSRequest make(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::WebJSRequest>"})
    @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::WebJSRequest")
    public static native com.apple.mediaservices.amskit.bindings.WebJSRequest make(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "std::optional<std::string>{}") @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r2);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String getLogKey();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getOptions();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getService();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.DataBuffer toJson();
}
