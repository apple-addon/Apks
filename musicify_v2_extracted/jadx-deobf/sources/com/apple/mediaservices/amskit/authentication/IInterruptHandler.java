package com.apple.mediaservices.amskit.authentication;

import com.apple.mediaservices.amskit.AMSException;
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
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "", "handleDialog", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "request", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOpenUrl", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IInterruptHandler {
    static /* synthetic */ Object handleOpenUrl$suspendImpl(IInterruptHandler iInterruptHandler, URL url, Continuation<? super Expected<Unit>> continuation) {
        return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.noProvider, AMSException.Category.Dialog, "No IOpenURLProvider found, unable to handle a deep link. deepLink = " + url, (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
    }

    Object handleDialog(DialogRequest dialogRequest, Continuation<? super Expected<DialogResult>> continuation);

    default Object handleOpenUrl(URL url, Continuation<? super Expected<Unit>> continuation) {
        return handleOpenUrl$suspendImpl(this, url, continuation);
    }
}
