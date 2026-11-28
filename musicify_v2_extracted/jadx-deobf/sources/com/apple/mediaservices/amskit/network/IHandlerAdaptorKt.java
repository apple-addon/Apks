package com.apple.mediaservices.amskit.network;

import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p279N5.C3874b0;
import p292Nj.InterfaceC4052G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\u0006\u001a\u00020\t*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;", "wrap", "(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class IHandlerAdaptorKt {
    public static final IHandlerAdaptor wrap(ExecuteHTTPRequestTask.IHandler iHandler, AMSKit amsKit, InterfaceC4052G scope) throws Exception {
        C19981l.m26525g(iHandler, "<this>");
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(scope, "scope");
        if (!(iHandler instanceof FinanceRequestHandlerWithAuthContext)) {
            return iHandler instanceof FinanceRequestHandler ? new FinanceRequestHandlerImpl(amsKit, scope, (FinanceRequestHandler) iHandler) : new IHandlerAdaptorImpl(amsKit, scope, iHandler);
        }
        FinanceRequestHandlerImpl financeRequestHandlerImpl = new FinanceRequestHandlerImpl(amsKit, scope, (FinanceRequestHandler) iHandler);
        try {
            FinanceRequestHandlerAdaptor financeRequestHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext = AppleMediaServicesCore.wrapFinanceRequestHandlerWithDefaultAuthContext(amsKit.getSessionOrThrow(), financeRequestHandlerImpl, ((FinanceRequestHandlerWithAuthContext) iHandler).getAuthContext().getInternal());
            financeRequestHandlerImpl.close();
            C19981l.m26522d(financeRequestHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext);
            return financeRequestHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(financeRequestHandlerImpl, th2);
                throw th3;
            }
        }
    }

    public static final FinanceRequestHandlerAdaptor wrap(FinanceRequestHandler financeRequestHandler, AMSKit amsKit, InterfaceC4052G scope) {
        C19981l.m26525g(financeRequestHandler, "<this>");
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(scope, "scope");
        if (financeRequestHandler instanceof FinanceRequestHandlerWithAuthContext) {
            FinanceRequestHandlerImpl financeRequestHandlerImpl = new FinanceRequestHandlerImpl(amsKit, scope, financeRequestHandler);
            try {
                FinanceRequestHandlerAdaptor financeRequestHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext = AppleMediaServicesCore.wrapFinanceRequestHandlerWithDefaultAuthContext(amsKit.getSessionOrThrow(), financeRequestHandlerImpl, ((FinanceRequestHandlerWithAuthContext) financeRequestHandler).getAuthContext().getInternal());
                financeRequestHandlerImpl.close();
                C19981l.m26522d(financeRequestHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext);
                return financeRequestHandlerAdaptorWrapFinanceRequestHandlerWithDefaultAuthContext;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(financeRequestHandlerImpl, th2);
                    throw th3;
                }
            }
        }
        return new FinanceRequestHandlerImpl(amsKit, scope, financeRequestHandler);
    }
}
