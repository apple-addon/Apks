package com.apple.mediaservices.amskit.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u0004\u0010\u000fJ\u0006\u0010\u0012\u001a\u00020\u000eJ\u0014\u0010\u0013\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001cR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;)V", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "type", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Lcom/apple/mediaservices/amskit/bag/Bag;)V", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;", "build", "withActions", "actions", "", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;", "withAuthContext", "authContext", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "withMessage", "message", "", "withTitle", "title", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthenticateRequestBuilder {
    private final com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder internal;

    public AuthenticateRequestBuilder(com.apple.mediaservices.amskit.accounts.MediaAccount r2, com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type r3, com.apple.mediaservices.amskit.bag.Bag r4) {
            r1 = this;
            java.lang.String r0 = "account"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "bag"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder r0 = new com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2 = r2.getInternal$AMSKit_fullRelease()
            byte r3 = r3.getValue$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bag.BagImpl r4 = (com.apple.mediaservices.amskit.bag.BagImpl) r4
            com.apple.mediaservices.amskit.bindings.IBag r4 = r4.getBag()
            r0.<init>(r2, r3, r4)
            r1.<init>(r0)
            return
    }

    public AuthenticateRequestBuilder(com.apple.mediaservices.amskit.authentication.AuthenticateRequest r2) {
            r1 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder r0 = new com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder
            com.apple.mediaservices.amskit.bindings.AuthenticateRequest r2 = r2.getInternal$AMSKit_fullRelease()
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    public AuthenticateRequestBuilder(com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.authentication.AuthenticateRequest build() {
            r2 = this;
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest r0 = new com.apple.mediaservices.amskit.authentication.AuthenticateRequest
            com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder r2 = r2.internal
            com.apple.mediaservices.amskit.bindings.AuthenticateRequest r2 = r2.build()
            java.lang.String r1 = "build(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.<init>(r2)
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.authentication.AuthenticateRequestBuilder withActions(java.util.List<com.apple.mediaservices.amskit.dialoghandling.DialogAction> r4) {
            r3 = this;
            java.lang.String r0 = "actions"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.bindings.DialogActionsVector r0 = new com.apple.mediaservices.amskit.bindings.DialogActionsVector
            r0.<init>()
            int r1 = r4.size()
            long r1 = (long) r1
            r0.reserve(r1)
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L2a
            java.lang.Object r1 = r4.next()
            com.apple.mediaservices.amskit.dialoghandling.DialogAction r1 = (com.apple.mediaservices.amskit.dialoghandling.DialogAction) r1
            com.apple.mediaservices.amskit.bindings.DialogAction r1 = r1.getInternal$AMSKit_fullRelease()
            r0.pushBack(r1)
            goto L16
        L2a:
            com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder r4 = r3.internal
            r4.withActions(r0)
            return r3
    }

    public final com.apple.mediaservices.amskit.authentication.AuthenticateRequestBuilder withAuthContext(com.apple.mediaservices.amskit.authentication.AuthContext r3) {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder r0 = r2.internal
            if (r3 == 0) goto Le
            com.apple.mediaservices.amskit.bindings.AuthContextOptional r1 = new com.apple.mediaservices.amskit.bindings.AuthContextOptional
            com.apple.mediaservices.amskit.bindings.AuthContext r3 = r3.getInternal$AMSKit_fullRelease()
            r1.<init>(r3)
            goto L13
        Le:
            com.apple.mediaservices.amskit.bindings.AuthContextOptional r1 = new com.apple.mediaservices.amskit.bindings.AuthContextOptional
            r1.<init>()
        L13:
            r0.withAuthContext(r1)
            return r2
    }

    public final com.apple.mediaservices.amskit.authentication.AuthenticateRequestBuilder withMessage(java.lang.String r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder r0 = r1.internal
            r0.withMessage(r2)
            return r1
    }

    public final com.apple.mediaservices.amskit.authentication.AuthenticateRequestBuilder withTitle(java.lang.String r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder r0 = r1.internal
            r0.withTitle(r2)
            return r1
    }
}
