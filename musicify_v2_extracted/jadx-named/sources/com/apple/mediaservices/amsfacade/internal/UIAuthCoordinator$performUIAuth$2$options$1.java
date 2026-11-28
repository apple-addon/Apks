package com.apple.mediaservices.amsfacade.internal;

import ai.C8537n;
import ai.C8541r;
import ai.InterfaceC8527d;
import android.net.Uri;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.utils.C15516Q;
import com.apple.android.music.utils.C15519S;
import com.apple.android.music.utils.C15526T;
import com.apple.android.music.utils.C15528U;
import com.apple.android.music.utils.C15532W;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher;
import com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler;
import fi.EnumC18475a;
import java.net.URL;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p292Nj.C4111l;
import p334Pj.C4677c;
import p803oi.InterfaceC21233l;
import p974yb.C25372d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\f¨\u0006\r"}, m26487d2 = {"com/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1", "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "handleOpenUrl", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "presentPrivacySplash", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "privacyIdentifier", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIAuthCoordinator$performUIAuth$2$options$1 implements IPageViewStateHandler {
    final /* synthetic */ BagService $bagService;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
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
    @InterfaceC8527d
    public Object handleAuthentication(AuthenticateRequest authenticateRequest, Continuation<? super AuthenticateResult> continuation) {
        return IPageViewStateHandler.DefaultImpls.handleAuthentication(this, authenticateRequest, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ef, code lost:
    
        if (r10.m6244r() == r0) goto L34;
     */
    @Override // com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object handleOpenUrl(URL url, Continuation<? super Unit> continuation) {
        UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1 uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;
        URLPatternMatcher uRLPatternMatcher;
        final URL url2;
        if (continuation instanceof UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1) {
            uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1 = (UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1) continuation;
            int i10 = uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1.label = i10 - Integer.MIN_VALUE;
            } else {
                uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1 = new UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1(this, continuation);
            }
        } else {
            uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1 = new UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1(this, continuation);
        }
        UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1 uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2 = uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;
        Object obj = uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2.label;
        if (i11 != 0) {
            if (i11 == 1) {
                url = (URL) uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2.L$2;
                uRLPatternMatcher = (URLPatternMatcher) uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2.L$1;
                url2 = (URL) uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2.L$0;
                C8541r.m11034b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        Objects.toString(url);
        URLPatternMatcher uRLPatternMatcher2 = URLPatternMatcher.INSTANCE;
        BagService bagService = this.$bagService;
        uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2.L$0 = url;
        uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2.L$1 = uRLPatternMatcher2;
        uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2.L$2 = url;
        uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2.label = 1;
        Object objCreateBag$default = BagService.createBag$default(bagService, null, null, false, uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2, 7, null);
        if (objCreateBag$default != enumC18475a) {
            obj = objCreateBag$default;
            uRLPatternMatcher = uRLPatternMatcher2;
            url2 = url;
        }
        return enumC18475a;
        int i12 = WhenMappings.$EnumSwitchMapping$0[uRLPatternMatcher.match(url, (Bag) ((Expected) obj).getOrThrow()).getOrThrow().ordinal()];
        if (i12 == 1 || i12 == 2) {
            return Unit.f64582a;
        }
        if (i12 != 3) {
            throw new C8537n();
        }
        String string = url2.toString();
        C19981l.m26524f(string, "toString(...)");
        Uri uri = Uri.parse(string);
        String string2 = url2.toString();
        url2.toString();
        if (C19981l.m26521c(uri.getQueryParameter("action"), "account")) {
            string2 = uri.getQueryParameter("url");
        }
        if (string2 == null) {
            url2.toString();
            return Unit.f64582a;
        }
        uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2.L$0 = url2;
        uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2.L$1 = string2;
        uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2.L$2 = null;
        uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2.label = 2;
        final C4111l c4111l = new C4111l(1, C12957W.m16698c(uIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2));
        c4111l.m6245s();
        c4111l.m6247u(new InterfaceC21233l<Throwable, Unit>() { // from class: com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$1
            @Override // p803oi.InterfaceC21233l
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.f64582a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                C4677c c4677c = C15532W.f52575a;
                C15532W.m19381a(C15516Q.f52544a);
            }
        });
        C4677c c4677c = C15532W.f52575a;
        C15532W.m19381a(new C15519S(string2, new InterfaceC21233l<C25372d, Unit>() { // from class: com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$2
            @Override // p803oi.InterfaceC21233l
            public /* bridge */ /* synthetic */ Unit invoke(C25372d c25372d) {
                invoke2(c25372d);
                return Unit.f64582a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(C25372d result) {
                C19981l.m26525g(result, "result");
                Objects.toString(url2);
                if (c4111l.isActive()) {
                    c4111l.resumeWith(Unit.f64582a);
                }
            }
        }));
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler
    public Object presentPrivacySplash(final String str, Continuation<? super Expected<IPrivacyBundle>> continuation) throws Throwable {
        if (!C19981l.m26521c(str, "com.apple.onboarding.appleid")) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.notSupported, AMSException.Category.Generic, C0001b.m5e("Privacy splash not yet supported for identifier = ", str), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
        }
        final C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        c4111l.m6247u(new InterfaceC21233l<Throwable, Unit>() { // from class: com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$1
            @Override // p803oi.InterfaceC21233l
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.f64582a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                C4677c c4677c = C15532W.f52575a;
                C15532W.m19381a(C15526T.f52567a);
            }
        });
        C4677c c4677c = C15532W.f52575a;
        C15532W.m19381a(new C15528U(new InterfaceC21233l<C25372d, Unit>() { // from class: com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$2
            @Override // p803oi.InterfaceC21233l
            public /* bridge */ /* synthetic */ Unit invoke(C25372d c25372d) {
                invoke2(c25372d);
                return Unit.f64582a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(C25372d result) {
                C19981l.m26525g(result, "result");
                if (c4111l.isActive()) {
                    c4111l.resumeWith(Expected.INSTANCE.success(new IPrivacyBundle(str, 0L, null)));
                }
            }
        }));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }
}
