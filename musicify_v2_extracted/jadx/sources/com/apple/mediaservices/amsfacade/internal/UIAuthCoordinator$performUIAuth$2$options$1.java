package com.apple.mediaservices.amsfacade.internal;

import A.b;
import Nj.C1709l;
import Pj.c;
import com.apple.android.music.library3.W;
import com.apple.android.music.utils.T;
import com.apple.android.music.utils.U;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher;
import com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p496yb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"com/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1", "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "handleOpenUrl", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "presentPrivacySplash", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "privacyIdentifier", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIAuthCoordinator$performUIAuth$2$options$1 implements IPageViewStateHandler {
    final /* synthetic */ BagService $bagService;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[URLPatternMatcher.Type.values().length];
            try {
                iArr[URLPatternMatcher.Type.Web.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[URLPatternMatcher.Type.Dynamic.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[URLPatternMatcher.Type.WebLegacy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public UIAuthCoordinator$performUIAuth$2$options$1(BagService bagService) {
        this.$bagService = bagService;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler
    @InterfaceC2824d
    public Object handleAuthentication(AuthenticateRequest authenticateRequest, Continuation<? super AuthenticateResult> continuation) {
        return IPageViewStateHandler.DefaultImpls.handleAuthentication(this, authenticateRequest, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ef, code lost:
    
        if (r10.r() == r0) goto L34;
     */
    @Override // com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handleOpenUrl(java.net.URL r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1.handleOpenUrl(java.net.URL, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler
    public Object presentPrivacySplash(final String str, Continuation<? super Expected<IPrivacyBundle>> continuation) throws Throwable {
        if (!l.c(str, "com.apple.onboarding.appleid")) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.notSupported, AMSException.Category.Generic, b.e("Privacy splash not yet supported for identifier = ", str), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null));
        }
        final C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        c1709l.u(new p308oi.l<Throwable, Unit>() { // from class: com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$1
            @Override // p308oi.l
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.f62964a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                c cVar = com.apple.android.music.utils.W.f51194a;
                com.apple.android.music.utils.W.a(T.f51186a);
            }
        });
        c cVar = com.apple.android.music.utils.W.f51194a;
        com.apple.android.music.utils.W.a(new U(new p308oi.l<d, Unit>() { // from class: com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$2
            @Override // p308oi.l
            public /* bridge */ /* synthetic */ Unit invoke(d dVar) {
                invoke2(dVar);
                return Unit.f62964a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(d result) {
                l.g(result, "result");
                if (c1709l.isActive()) {
                    c1709l.resumeWith(Expected.INSTANCE.success(new IPrivacyBundle(str, 0L, null)));
                }
            }
        }));
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }
}
