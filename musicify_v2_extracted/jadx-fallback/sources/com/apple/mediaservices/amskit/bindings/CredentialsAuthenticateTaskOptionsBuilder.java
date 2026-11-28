package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::CredentialsAuthenticateTask::OptionsBuilder"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class CredentialsAuthenticateTaskOptionsBuilder extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public CredentialsAuthenticateTaskOptionsBuilder(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IdMSBagService r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r3, @org.bytedeco.javacpp.annotation.StdString java.lang.String r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4)
            return
    }

    public CredentialsAuthenticateTaskOptionsBuilder(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IdMSBagService r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r3, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4)
            return
    }

    public CredentialsAuthenticateTaskOptionsBuilder(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IdMSBagService r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IdMSBagService r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r2, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r3);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptions build();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder withAOverride(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder withAOverride(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder withAdditionalHTTPHeader(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r2);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder withAdditionalHTTPHeaders(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder withCanMakeAccountActive(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder withCredential(@org.bytedeco.javacpp.annotation.Optional com.apple.mediaservices.amskit.bindings.AccountCredential r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder withHandler(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.authentication.IInterruptHandlerAdaptor r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder withIgnoreAccountConversion(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder withType(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::AuthenticateRequest::Type"}) byte r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder withUserAgent(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder withUserAgentSuffix(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder withUserName(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CredentialsAuthenticateTaskOptionsBuilder withUserName(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);
}
