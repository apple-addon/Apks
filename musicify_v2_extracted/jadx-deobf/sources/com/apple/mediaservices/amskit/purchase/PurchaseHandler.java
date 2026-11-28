package com.apple.mediaservices.amskit.purchase;

import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\u0005\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;", "", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDialog", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOpenUrl", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface PurchaseHandler {
    static /* synthetic */ Object handleAuthentication$suspendImpl(PurchaseHandler purchaseHandler, AuthenticateRequest authenticateRequest, Continuation<? super Expected<AuthenticateResult>> continuation) {
        return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.inconsistentState, AMSException.Category.Generic, "This handler does not perform authentication.", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
    }

    static /* synthetic */ Object handleDialog$suspendImpl(PurchaseHandler purchaseHandler, DialogRequest dialogRequest, Continuation<? super Expected<DialogResult>> continuation) {
        return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.inconsistentState, AMSException.Category.Dialog, "This handler does not handle dialogs.", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
    }

    static /* synthetic */ Object handleOpenUrl$suspendImpl(PurchaseHandler purchaseHandler, URL url, Continuation<? super Expected<Unit>> continuation) {
        return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.noProvider, AMSException.Category.Dialog, "No IOpenURLProvider found, unable to handle a deep link. deepLink = " + url, (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
    }

    default Object handleAuthentication(AuthenticateRequest authenticateRequest, Continuation<? super Expected<AuthenticateResult>> continuation) {
        return handleAuthentication$suspendImpl(this, authenticateRequest, continuation);
    }

    default Object handleDialog(DialogRequest dialogRequest, Continuation<? super Expected<DialogResult>> continuation) {
        return handleDialog$suspendImpl(this, dialogRequest, continuation);
    }

    default Object handleOpenUrl(URL url, Continuation<? super Expected<Unit>> continuation) {
        return handleOpenUrl$suspendImpl(this, url, continuation);
    }
}
