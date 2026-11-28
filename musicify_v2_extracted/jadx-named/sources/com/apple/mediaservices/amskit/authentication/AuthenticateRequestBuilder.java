package com.apple.mediaservices.amskit.authentication;

import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bindings.AuthContextOptional;
import com.apple.mediaservices.amskit.bindings.DialogActionsVector;
import com.apple.mediaservices.amskit.dialoghandling.DialogAction;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u0004\u0010\u000fJ\u0006\u0010\u0012\u001a\u00020\u000eJ\u0014\u0010\u0013\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001cR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;)V", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "type", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Lcom/apple/mediaservices/amskit/bag/Bag;)V", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequestBuilder;", "build", "withActions", "actions", "", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;", "withAuthContext", "authContext", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "withMessage", "message", "", "withTitle", "title", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AuthenticateRequestBuilder {
    private final com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder internal;

    public AuthenticateRequestBuilder(com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    public final AuthenticateRequest build() {
        com.apple.mediaservices.amskit.bindings.AuthenticateRequest authenticateRequestBuild = this.internal.build();
        C19981l.m26524f(authenticateRequestBuild, "build(...)");
        return new AuthenticateRequest(authenticateRequestBuild);
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder getInternal() {
        return this.internal;
    }

    public final AuthenticateRequestBuilder withActions(List<DialogAction> actions) {
        C19981l.m26525g(actions, "actions");
        DialogActionsVector dialogActionsVector = new DialogActionsVector();
        dialogActionsVector.reserve(actions.size());
        Iterator<DialogAction> it = actions.iterator();
        while (it.hasNext()) {
            dialogActionsVector.pushBack(it.next().getInternal());
        }
        this.internal.withActions(dialogActionsVector);
        return this;
    }

    public final AuthenticateRequestBuilder withAuthContext(AuthContext authContext) {
        this.internal.withAuthContext(authContext != null ? new AuthContextOptional(authContext.getInternal()) : new AuthContextOptional());
        return this;
    }

    public final AuthenticateRequestBuilder withMessage(String message) {
        this.internal.withMessage(message);
        return this;
    }

    public final AuthenticateRequestBuilder withTitle(String title) {
        this.internal.withTitle(title);
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthenticateRequestBuilder(MediaAccount account, AuthenticateRequest.Type type, Bag bag) {
        this(new com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder(account.getInternal(), type.getValue(), ((BagImpl) bag).getBag()));
        C19981l.m26525g(account, "account");
        C19981l.m26525g(type, "type");
        C19981l.m26525g(bag, "bag");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthenticateRequestBuilder(AuthenticateRequest request) {
        this(new com.apple.mediaservices.amskit.bindings.AuthenticateRequestBuilder(request.getInternal()));
        C19981l.m26525g(request, "request");
    }
}
