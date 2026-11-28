package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::CommerceAuthenticateTask::OptionsBuilder"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class CommerceAuthenticateTaskOptionsBuilder extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public CommerceAuthenticateTaskOptionsBuilder(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3)
            return
    }

    public CommerceAuthenticateTaskOptionsBuilder(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r2, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3)
            return
    }

    public CommerceAuthenticateTaskOptionsBuilder(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptions r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2)
            return
    }

    public CommerceAuthenticateTaskOptionsBuilder(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r1, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r2);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptions r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptions build();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptions peek();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptionsBuilder withAdditionalHTTPHeader(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r2);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptionsBuilder withAdditionalHTTPHeaders(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptionsBuilder withCanMakeAccountActive(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptionsBuilder withCredential(@org.bytedeco.javacpp.annotation.Optional com.apple.mediaservices.amskit.bindings.AccountCredential r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptionsBuilder withHandler(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.authentication.IInterruptHandlerAdaptor r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptionsBuilder withIgnoreAccountConversion(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptionsBuilder withType(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::AuthenticateRequest::Type"}) byte r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptionsBuilder withUserAgent(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptionsBuilder withUserAgentSuffix(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptionsBuilder withUserName(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.CommerceAuthenticateTaskOptionsBuilder withUserName(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);
}
