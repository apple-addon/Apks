package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Accounts/AccountProvider.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0083 ¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderImpl;", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;", "subject", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;)V", "allocate", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"IObservableAccountProvider"})
public class ObservableAccountProviderImpl extends com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl {
    public ObservableAccountProviderImpl(com.apple.mediaservices.amskit.bindings.accounts.AccountChangedSubjectImpl r2) {
            r1 = this;
            java.lang.String r0 = "subject"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.allocate(r2)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"::std::make_shared<JavaCPP__0003a_0003aAMSCore_0003a_0003aIObservableAccountProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "::std::shared_ptr<AMSCore::IAccountProvider::AccountChangedSubject>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.AccountChangedSubjectImpl r1);
}
