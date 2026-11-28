package com.apple.mediaservices.amskit.network;

import com.apple.mediaservices.amskit.authentication.AuthContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerWithAuthContext;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "authContext", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "getAuthContext", "()Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface FinanceRequestHandlerWithAuthContext extends FinanceRequestHandler {
    AuthContext getAuthContext();
}
