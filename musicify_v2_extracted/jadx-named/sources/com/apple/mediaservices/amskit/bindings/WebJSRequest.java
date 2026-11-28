package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class WebJSRequest extends Pointer {
    static {
        Loader.load();
    }

    public WebJSRequest(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    @Cast({"", "std::shared_ptr<const AMSCore::WebJSRequest>"})
    @SharedPtr("const AMSCore::WebJSRequest")
    public static native WebJSRequest make(@StdString String str, @ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    @Cast({"", "std::shared_ptr<const AMSCore::WebJSRequest>"})
    @SharedPtr("const AMSCore::WebJSRequest")
    public static native WebJSRequest make(@StdString String str, @ByVal AMSAnyMapImpl aMSAnyMapImpl, @ByVal(nullValue = "std::optional<std::string>{}") @OptionalStringAdapter String str2);

    @ByVal
    @Cast({"", "std::shared_ptr<const AMSCore::WebJSRequest>"})
    @SharedPtr("const AMSCore::WebJSRequest")
    public static native WebJSRequest make(@StdString BytePointer bytePointer, @ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    @Cast({"", "std::shared_ptr<const AMSCore::WebJSRequest>"})
    @SharedPtr("const AMSCore::WebJSRequest")
    public static native WebJSRequest make(@StdString BytePointer bytePointer, @ByVal AMSAnyMapImpl aMSAnyMapImpl, @ByVal(nullValue = "std::optional<std::string>{}") @OptionalStringAdapter String str);

    @ByRef
    @Const
    @OptionalStringAdapter
    public native String getLogKey();

    @ByRef
    @Const
    public native AMSAnyMapImpl getOptions();

    @StdString
    public native BytePointer getService();

    @ByVal
    public native DataBuffer toJson();
}
