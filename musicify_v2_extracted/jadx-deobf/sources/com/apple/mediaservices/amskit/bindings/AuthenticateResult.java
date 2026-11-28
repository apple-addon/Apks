package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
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
public class AuthenticateResult extends Pointer {
    static {
        Loader.load();
    }

    public AuthenticateResult(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal @SharedPtr("const AMSCore::HTTPResponse") @Cast({"", "std::shared_ptr<const AMSCore::HTTPResponse>"}) @ByPtr HTTPResponse hTTPResponse);

    @ByRef
    @SharedPtr
    @Const
    @ByPtr
    public native MediaAccountAdaptor getAccount();

    @ByRef
    @SharedPtr("const AMSCore::HTTPResponse")
    @Cast({"", "std::shared_ptr<const AMSCore::HTTPResponse>"})
    @Const
    @ByPtr
    public native HTTPResponse getResponse();

    public AuthenticateResult(@ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal @SharedPtr("const AMSCore::HTTPResponse") @Cast({"", "std::shared_ptr<const AMSCore::HTTPResponse>"}) @ByPtr HTTPResponse hTTPResponse) {
        super((Pointer) null);
        allocate(mediaAccountAdaptor, hTTPResponse);
    }
}
