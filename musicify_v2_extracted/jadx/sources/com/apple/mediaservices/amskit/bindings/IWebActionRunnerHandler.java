package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IWebActionRunnerHandler extends Pointer {
    static {
        Loader.load();
    }

    public IWebActionRunnerHandler(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    public native AMSAnyImplTask actionDidResolveWithResult(@ByVal ExpectedAMSAnyMapImpl expectedAMSAnyMapImpl);

    @ByVal
    public native AMSAnyImplTask handleAction(@ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    public native AuthenticateResultTask handleAuthenticateRequest(@ByVal AuthenticateRequest authenticateRequest, @Cast({"bool"}) boolean z10);

    @ByVal
    public native DialogResultTask handleDialogRequest(@ByVal DialogRequest dialogRequest, @Cast({"bool"}) boolean z10);
}
