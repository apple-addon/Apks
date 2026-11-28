package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::Expected<std::unique_ptr<AMSCore::IPrivacyBundle>, AMSCore::Error>"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class ExpectedIPrivacyBundle extends com.apple.mediaservices.amskit.bindings.NativeExpected<com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle> {
    public ExpectedIPrivacyBundle() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public ExpectedIPrivacyBundle(com.apple.mediaservices.amskit.bindings.Error r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public ExpectedIPrivacyBundle(com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.Name({"AMSCore::createSharedExpectedError<std::unique_ptr<AMSCore::IPrivacyBundle>, AMSCore::Error>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.Error r1);

    @org.bytedeco.javacpp.annotation.Name({"AMSCore::createSharedExpected<std::unique_ptr<AMSCore::IPrivacyBundle>, AMSCore::Error>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) @org.bytedeco.javacpp.annotation.UniquePtr("AMSCore::IPrivacyBundle") com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("")
    @org.bytedeco.javacpp.annotation.UniquePtr("AMSCore::IPrivacyBundle")
    @org.bytedeco.javacpp.annotation.Name({"AMSCore::moveValue<std::unique_ptr<AMSCore::IPrivacyBundle>, AMSCore::Error>"})
    public static native com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle takeValue(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.ExpectedIPrivacyBundle r0);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @org.bytedeco.javacpp.annotation.Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle value() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle r0 = takeValue(r0)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle value() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle r0 = r0.value()
            return r0
    }
}
