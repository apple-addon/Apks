package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J \u0010\u0006\u001a\u00020\u00052\f\b\u0001\u0010\u0007\u001a\u00060\bj\u0002`\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "allocate", "", "call", "accountIdentifier", "", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentifier;", "accountChangedMetadata", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AccountProviderObserverCallback extends org.bytedeco.javacpp.FunctionPointer {
    public AccountProviderObserverCallback() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private final native void allocate();

    public void call(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::string"}) @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl.AccountChangedMetadata r2) {
            r0 = this;
            java.lang.String r0 = "accountIdentifier"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "accountChangedMetadata"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }
}
