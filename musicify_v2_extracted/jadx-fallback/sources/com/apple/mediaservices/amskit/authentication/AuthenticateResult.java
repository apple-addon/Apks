package com.apple.mediaservices.amskit.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0006\u0010\u000e\u001a\u00020\u0007J\b\u0010\u000f\u001a\u0004\u0018\u00010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;)V", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V", "response", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AuthenticateResult;", "getAccount", "getResponse", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthenticateResult {
    private final com.apple.mediaservices.amskit.bindings.AuthenticateResult internal;

    public AuthenticateResult(com.apple.mediaservices.amskit.accounts.MediaAccount r3) {
            r2 = this;
            java.lang.String r0 = "account"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.AuthenticateResult r0 = new com.apple.mediaservices.amskit.bindings.AuthenticateResult
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3 = r3.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.HTTPResponse$Companion r1 = com.apple.mediaservices.amskit.bindings.HTTPResponse.Companion
            com.apple.mediaservices.amskit.bindings.HTTPResponse r1 = r1.nullType()
            r0.<init>(r3, r1)
            r2.<init>(r0)
            return
    }

    public AuthenticateResult(com.apple.mediaservices.amskit.accounts.MediaAccount r2, com.apple.mediaservices.amskit.network.HTTPResponse r3) {
            r1 = this;
            java.lang.String r0 = "account"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.AuthenticateResult r0 = new com.apple.mediaservices.amskit.bindings.AuthenticateResult
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2 = r2.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.HTTPResponse r3 = r3.getNative$AMSKit_fullRelease()
            r0.<init>(r2, r3)
            r1.<init>(r0)
            return
    }

    public AuthenticateResult(com.apple.mediaservices.amskit.bindings.AuthenticateResult r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.accounts.MediaAccount getAccount() {
            r2 = this;
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            com.apple.mediaservices.amskit.bindings.AuthenticateResult r2 = r2.internal
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2 = r2.getAccount()
            java.lang.String r1 = "getAccount(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.<init>(r2)
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.AuthenticateResult getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AuthenticateResult r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.network.HTTPResponse getResponse() {
            r1 = this;
            com.apple.mediaservices.amskit.network.HTTPResponse r0 = new com.apple.mediaservices.amskit.network.HTTPResponse
            com.apple.mediaservices.amskit.bindings.AuthenticateResult r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.HTTPResponse r1 = r1.getResponse()
            if (r1 != 0) goto Lc
            r1 = 0
            return r1
        Lc:
            r0.<init>(r1)
            return r0
    }
}
