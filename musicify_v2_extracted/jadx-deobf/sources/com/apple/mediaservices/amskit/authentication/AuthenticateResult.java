package com.apple.mediaservices.amskit.authentication;

import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0006\u0010\u000e\u001a\u00020\u0007J\b\u0010\u000f\u001a\u0004\u0018\u00010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;)V", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V", "response", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;", "getAccount", "getResponse", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AuthenticateResult {
    private final com.apple.mediaservices.amskit.bindings.AuthenticateResult internal;

    public AuthenticateResult(com.apple.mediaservices.amskit.bindings.AuthenticateResult internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    public final MediaAccount getAccount() {
        MediaAccountAdaptor account = this.internal.getAccount();
        C19981l.m26524f(account, "getAccount(...)");
        return new MediaAccount(account);
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.AuthenticateResult getInternal() {
        return this.internal;
    }

    public final HTTPResponse getResponse() {
        com.apple.mediaservices.amskit.bindings.HTTPResponse response = this.internal.getResponse();
        if (response == null) {
            return null;
        }
        return new HTTPResponse(response);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthenticateResult(MediaAccount account) {
        this(new com.apple.mediaservices.amskit.bindings.AuthenticateResult(account.getInternal(), com.apple.mediaservices.amskit.bindings.HTTPResponse.INSTANCE.nullType()));
        C19981l.m26525g(account, "account");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthenticateResult(MediaAccount account, HTTPResponse response) {
        this(new com.apple.mediaservices.amskit.bindings.AuthenticateResult(account.getInternal(), response.getNative()));
        C19981l.m26525g(account, "account");
        C19981l.m26525g(response, "response");
    }
}
