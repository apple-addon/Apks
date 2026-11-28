package com.apple.mediaservices.amskit.bindings.accounts;

import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Accounts/PersistentHTTPCookieProvider.hpp"})
@Namespace("::AMSCore")
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J!\u0010\u0006\u001a\u00020\u00052\f\b\u0001\u0010\u0007\u001a\u00060\bj\u0002`\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0086 J\u0013\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0087 J\t\u0010\u0010\u001a\u00020\u0011H\u0087 ¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "notify", "accountIdentifier", "", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentifier;", "accountChangedMetadata", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;", "observe", "Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;", "observer", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;", "empty", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"IAccountProvider::AccountChangedSubject"})
public final class AccountChangedSubjectImpl extends Pointer {
    public AccountChangedSubjectImpl() {
        allocate();
    }

    @Name({"::std::make_shared<AMSCore::IAccountProvider::AccountChangedSubject>"})
    @SharedPtr
    private final native void allocate();

    @ByVal
    @Const
    @NoException(true)
    public final native boolean empty();

    public final native void notify(@ByVal @StdString String accountIdentifier, @ByVal AccountProviderImpl.AccountChangedMetadata accountChangedMetadata);

    @ByVal
    @StdMove
    @NoException(true)
    public final native ObserverToken observe(@Cast({"AMSCore::IAccountProvider::Observer"}) AccountProviderObserverCallback observer);
}
