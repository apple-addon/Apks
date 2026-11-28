package com.apple.mediaservices.amskit.bindings.accounts;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J \u0010\u0006\u001a\u00020\u00052\f\b\u0001\u0010\u0007\u001a\u00060\bj\u0002`\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "allocate", "", "call", "accountIdentifier", "", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentifier;", "accountChangedMetadata", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class AccountProviderObserverCallback extends FunctionPointer {
    public AccountProviderObserverCallback() {
        allocate();
    }

    private final native void allocate();

    public void call(@ByVal @Cast({"", "std::string"}) @StdString String accountIdentifier, @ByVal AccountProviderImpl.AccountChangedMetadata accountChangedMetadata) {
        C19981l.m26525g(accountIdentifier, "accountIdentifier");
        C19981l.m26525g(accountChangedMetadata, "accountChangedMetadata");
    }
}
