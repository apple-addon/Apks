package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::CredentialsAuthenticateTask::Options"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class CredentialsAuthenticateTaskOptions extends com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptions {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public CredentialsAuthenticateTaskOptions(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2)
            return
    }

    public CredentialsAuthenticateTaskOptions(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.IdMSBagService getIdMSBagService();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String getOverrideA();
}
