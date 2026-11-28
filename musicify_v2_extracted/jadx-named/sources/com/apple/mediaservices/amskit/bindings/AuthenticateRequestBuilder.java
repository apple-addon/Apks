package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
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
public class AuthenticateRequestBuilder extends Pointer {
    static {
        Loader.load();
    }

    public AuthenticateRequestBuilder(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByVal AuthenticateRequest authenticateRequest);

    private native void allocate(@ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @Cast({"AMSCore::AuthenticateRequest::Type"}) byte b10, @ByVal @ByPtr @SharedPtr IBag iBag);

    @ByRef(true)
    public native AuthenticateRequest build();

    @ByRef
    public native AuthenticateRequestBuilder withActions(@ByVal DialogActionsVector dialogActionsVector);

    @ByRef
    public native AuthenticateRequestBuilder withAuthContext(@ByVal AuthContextOptional authContextOptional);

    @ByRef
    public native AuthenticateRequestBuilder withMessage(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native AuthenticateRequestBuilder withTitle(@ByVal @OptionalStringAdapter String str);

    public AuthenticateRequestBuilder(@ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @Cast({"AMSCore::AuthenticateRequest::Type"}) byte b10, @ByVal @ByPtr @SharedPtr IBag iBag) {
        super((Pointer) null);
        allocate(mediaAccountAdaptor, b10, iBag);
    }

    public AuthenticateRequestBuilder(@ByVal AuthenticateRequest authenticateRequest) {
        super((Pointer) null);
        allocate(authenticateRequest);
    }
}
