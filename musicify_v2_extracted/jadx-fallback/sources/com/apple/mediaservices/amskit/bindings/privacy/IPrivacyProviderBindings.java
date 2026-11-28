package com.apple.mediaservices.amskit.bindings.privacy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Privacy/PrivacyProvider.hpp", "AMSKit/Android/library/src/main/cpp/AndroidPrivacyBundle.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0097 ¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "getBundle", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "identifier", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"IPrivacyProvider"})
public class IPrivacyProviderBindings extends org.bytedeco.javacpp.Pointer {
    public IPrivacyProviderBindings() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"::std::make_shared<JavaCPP__0003a_0003aAMSCore_0003a_0003aIPrivacyProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private final native void allocate();

    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.UniquePtr("AMSCore::IPrivacyBundle")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.Cast({"", "std::unique_ptr<AMSCore::IPrivacyBundle>"})
    @org.bytedeco.javacpp.annotation.Const({true, true, true})
    public native com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle getBundle(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);
}
