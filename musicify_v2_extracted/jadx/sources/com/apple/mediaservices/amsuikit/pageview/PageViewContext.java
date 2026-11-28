package com.apple.mediaservices.amsuikit.pageview;

import Ck.l0;
import Nj.G;
import Qj.j0;
import Qj.z0;
import S.C2074k;
import V0.C2558y;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.authentication.AuthContext;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amskit.webcontainers.IWebHandler;
import com.apple.mediaservices.amsuikit.AMSUIMetricsEvent;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask;
import com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cj\u0002`\u001f¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J%\u0010,\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0016¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0014¢\u0006\u0004\b.\u0010$J\r\u0010/\u001a\u00020\u0014¢\u0006\u0004\b/\u0010$JC\u0010:\u001a\u0002072&\b\u0002\u00104\u001a \b\u0001\u0012\u0004\u0012\u000201\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001402\u0012\u0006\u0012\u0004\u0018\u000103\u0018\u0001002\n\b\u0002\u00106\u001a\u0004\u0018\u000105H\u0000¢\u0006\u0004\b8\u00109J\r\u0010<\u001a\u00020;¢\u0006\u0004\b<\u0010=R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010J\u001a\u0004\bK\u0010LR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010R\u001a\u0004\bS\u0010TR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010U\u001a\u0004\bV\u0010WR%\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0015\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010[\u001a\u0004\b\\\u0010]R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010^\u001a\u0004\b_\u0010`R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010a\u001a\u0004\bb\u0010cR'\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cj\u0002`\u001f8\u0006¢\u0006\f\n\u0004\b \u0010d\u001a\u0004\be\u0010fR\u001f\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010h0g8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR#\u0010n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020m0g8\u0006¢\u0006\f\n\u0004\bn\u0010j\u001a\u0004\bo\u0010lR\"\u0010q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010p0g8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bq\u0010j\u001a\u0004\br\u0010lR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020%0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010v\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010^R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020%0w8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bx\u0010y¨\u0006z"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;", "Landroid/content/Context;", "context", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "platform", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;", "", "onMetricsEvent", "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "pageViewStateHandler", "", "enableExperimentalWebContainers", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;", "webContainerOptions", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewModalState;", "modalState", "<init>", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;)V", "cancelDialogs", "()V", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "dialog", "handleDialog", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;)V", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "result", "completeDialog", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;Lcom/apple/mediaservices/amskit/bindings/Expected;)V", "onPresented", "onPresenterGone", "Lkotlin/Function2;", "Ljava/net/URL;", "Lkotlin/coroutines/Continuation;", "", "onLegacyWebView", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "defaultAuthContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "makeFinanceHandlerFactory$AMSUIKit_release", "(Loi/p;Lcom/apple/mediaservices/amskit/authentication/AuthContext;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "makeFinanceHandlerFactory", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;", "makeWebContainerPageContentsHandlerFactory", "()Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit", "()Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "getIdMSBagService", "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "setAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "getBundleInfo", "()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "getPlatform", "()Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "Loi/l;", "getOnMetricsEvent", "()Loi/l;", "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "getPageViewStateHandler", "()Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "Z", "getEnableExperimentalWebContainers", "()Z", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;", "getWebContainerOptions", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "getModalState", "()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "LQj/j0;", "LV0/y;", "tintColorHint", "LQj/j0;", "getTintColorHint", "()LQj/j0;", "Ljava/lang/ref/WeakReference;", "activityContextHint", "getActivityContextHint", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "nestedAuthPageViewState", "getNestedAuthPageViewState$AMSUIKit_release", "LM0/q;", "_dialog", "LM0/q;", "isPresenterGone", "", "getDialog$AMSUIKit_release", "()Ljava/util/List;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageViewContext implements IUIDialogHandler {
    public static final int $stable = 8;
    private final M0.q<PageViewState.Dialog> _dialog;
    private volatile MediaAccount account;
    private final j0<WeakReference<Context>> activityContextHint;
    private final AMSKit amsKit;
    private final BagService bagService;
    private final AndroidBundleInfo bundleInfo;
    private final Context context;
    private final boolean enableExperimentalWebContainers;
    private final IdMSBagService idMSBagService;
    private volatile boolean isPresenterGone;
    private final ModalBottomSheetState<PageViewContents, PageViewResult> modalState;
    private final j0<PageViewState> nestedAuthPageViewState;
    private final p308oi.l<AMSUIMetricsEvent, Unit> onMetricsEvent;
    private final IPageViewStateHandler pageViewStateHandler;
    private final Platform platform;
    private final G scope;
    private final j0<C2558y> tintColorHint;
    private final PageViewState.WebContainerOptions webContainerOptions;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeWebContainerPageContentsHandlerFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000U\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016J\u001e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001c¨\u0006\u001d"}, d2 = {"com/apple/mediaservices/amsuikit/pageview/PageViewContext$makeWebContainerPageContentsHandlerFactory$1", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;", "launchUrlWithIntent", "", "url", "Ljava/net/URL;", "bypassDeepLink", "", "handleDialog", "dialog", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "handleOpenUrl", "type", "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAccount", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "presentPrivacySplash", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "privacyIdentifier", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements IWebContainerPageContentsHandler {

        /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeWebContainerPageContentsHandlerFactory$1$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[IWebHandler.OpenURLType.values().length];
                try {
                    iArr[IWebHandler.OpenURLType.Standard.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[IWebHandler.OpenURLType.AttemptApp.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[IWebHandler.OpenURLType.UniversalLink.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[IWebHandler.OpenURLType.BypassUniversalLink.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit handleAuthentication$lambda$1(PageViewContext pageViewContext, PageViewState it) {
            kotlin.jvm.internal.l.g(it, "it");
            pageViewContext.getNestedAuthPageViewState$AMSUIKit_release().setValue(it);
            return Unit.f62964a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AuthenticateResult handleAuthentication$lambda$2(MediaAccount it) {
            kotlin.jvm.internal.l.g(it, "it");
            return new AuthenticateResult(it);
        }

        private final void launchUrlWithIntent(URL url, boolean bypassDeepLink) {
            String string = url.toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(string));
            intent.addFlags(268435456);
            if (bypassDeepLink) {
                intent.addCategory("android.intent.category.BROWSABLE");
            }
            PageViewContext.this.getContext().startActivity(intent);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
        public Object handleAuthentication(AuthenticateRequest authenticateRequest, Continuation<? super Expected<AuthenticateResult>> continuation) {
            PageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1 pageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1;
            if (continuation instanceof PageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1) {
                pageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1 = (PageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1) continuation;
                int i10 = pageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    pageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    pageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1 = new PageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1(this, continuation);
                }
            } else {
                pageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1 = new PageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1(this, continuation);
            }
            Object objPerform = pageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1.result;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = pageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1.label;
            if (i11 == 0) {
                p020ai.r.b(objPerform);
                UICredentialsAuthenticationTask.Options options = new UICredentialsAuthenticationTask.Options(PageViewContext.this.getContext(), PageViewContext.this.getScope(), PageViewContext.this.getAmsKit(), PageViewContext.this.getBagService(), PageViewContext.this.getIdMSBagService(), authenticateRequest.getAccount(), PageViewContext.this.getPlatform(), PageViewContext.this.getPageViewStateHandler(), null, null, null, false, authenticateRequest.getAuthContext(), false, null, 28416, null);
                l0 l0Var = new l0(PageViewContext.this, 7);
                UICredentialsAuthenticationTask uICredentialsAuthenticationTask = UICredentialsAuthenticationTask.INSTANCE;
                AuthenticateRequest.Type type = authenticateRequest.getType();
                pageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1.label = 1;
                objPerform = uICredentialsAuthenticationTask.perform(options, type, l0Var, pageViewContext$makeWebContainerPageContentsHandlerFactory$1$handleAuthentication$1);
                if (objPerform == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(objPerform);
            }
            return ExpectedKt.map((Expected) objPerform, new C2074k(6));
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
        public void handleDialog(PageViewState.Dialog dialog) {
            kotlin.jvm.internal.l.g(dialog, "dialog");
            PageViewContext.this.handleDialog(dialog);
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
        public Object handleOpenUrl(URL url, IWebHandler.OpenURLType openURLType, Continuation<? super Unit> continuation) {
            int i10 = WhenMappings.$EnumSwitchMapping$0[openURLType.ordinal()];
            if (i10 == 1) {
                launchUrlWithIntent(url, false);
            } else {
                if (i10 == 2) {
                    Object objHandleOpenUrl = PageViewContext.this.getPageViewStateHandler().handleOpenUrl(url, continuation);
                    return objHandleOpenUrl == p129fi.a.COROUTINE_SUSPENDED ? objHandleOpenUrl : Unit.f62964a;
                }
                if (i10 == 3) {
                    launchUrlWithIntent(url, false);
                } else {
                    if (i10 != 4) {
                        throw new p020ai.n();
                    }
                    launchUrlWithIntent(url, true);
                }
            }
            return Unit.f62964a;
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
        public Object presentPrivacySplash(String str, Continuation<? super Expected<IPrivacyBundle>> continuation) {
            return PageViewContext.this.getPageViewStateHandler().presentPrivacySplash(str, continuation);
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
        public void updateAccount(MediaAccount account) {
            kotlin.jvm.internal.l.g(account, "account");
            PageViewContext.this.setAccount(account);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PageViewContext(Context context, G scope, AMSKit amsKit, BagService bagService, IdMSBagService idMSBagService, MediaAccount mediaAccount, AndroidBundleInfo bundleInfo, Platform platform, p308oi.l<? super AMSUIMetricsEvent, Unit> lVar, IPageViewStateHandler pageViewStateHandler, boolean z10, PageViewState.WebContainerOptions webContainerOptions, ModalBottomSheetState<PageViewContents, PageViewResult> modalState) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(amsKit, "amsKit");
        kotlin.jvm.internal.l.g(bagService, "bagService");
        kotlin.jvm.internal.l.g(idMSBagService, "idMSBagService");
        kotlin.jvm.internal.l.g(bundleInfo, "bundleInfo");
        kotlin.jvm.internal.l.g(platform, "platform");
        kotlin.jvm.internal.l.g(pageViewStateHandler, "pageViewStateHandler");
        kotlin.jvm.internal.l.g(webContainerOptions, "webContainerOptions");
        kotlin.jvm.internal.l.g(modalState, "modalState");
        this.context = context;
        this.scope = scope;
        this.amsKit = amsKit;
        this.bagService = bagService;
        this.idMSBagService = idMSBagService;
        this.account = mediaAccount;
        this.bundleInfo = bundleInfo;
        this.platform = platform;
        this.onMetricsEvent = lVar;
        this.pageViewStateHandler = pageViewStateHandler;
        this.enableExperimentalWebContainers = z10;
        this.webContainerOptions = webContainerOptions;
        this.modalState = modalState;
        this.tintColorHint = z0.a(null);
        this.activityContextHint = z0.a(new WeakReference(null));
        this.nestedAuthPageViewState = z0.a(null);
        this._dialog = new M0.q<>();
    }

    private final void cancelDialogs() {
        M0.q<PageViewState.Dialog> qVar = this._dialog;
        qVar.getClass();
        for (PageViewState.Dialog dialog : M0.r.c(qVar).f11951c) {
            Objects.toString(dialog.getDialogRequest());
            completeDialog(dialog, Expected.INSTANCE.failure(new AMSException(AMSErrorCode.Generic.UserCancelled, "dialog cancelled because its PageView was removed", "", (Throwable) null, (AMSAnyMap) null)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PageViewFinanceHandler.Factory makeFinanceHandlerFactory$AMSUIKit_release$default(PageViewContext pageViewContext, p308oi.p pVar, AuthContext authContext, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            pVar = null;
        }
        if ((i10 & 2) != 0) {
            authContext = null;
        }
        return pageViewContext.makeFinanceHandlerFactory$AMSUIKit_release(pVar, authContext);
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.IUIDialogHandler
    public void completeDialog(PageViewState.Dialog dialog, Expected<DialogResult> result) {
        kotlin.jvm.internal.l.g(dialog, "dialog");
        kotlin.jvm.internal.l.g(result, "result");
        if (this._dialog.remove(dialog)) {
            dialog.getOnComplete().invoke(result);
        }
    }

    public final MediaAccount getAccount() {
        return this.account;
    }

    public final j0<WeakReference<Context>> getActivityContextHint() {
        return this.activityContextHint;
    }

    public final AMSKit getAmsKit() {
        return this.amsKit;
    }

    public final BagService getBagService() {
        return this.bagService;
    }

    public final AndroidBundleInfo getBundleInfo() {
        return this.bundleInfo;
    }

    public final Context getContext() {
        return this.context;
    }

    public final List<PageViewState.Dialog> getDialog$AMSUIKit_release() {
        return this._dialog;
    }

    public final boolean getEnableExperimentalWebContainers() {
        return this.enableExperimentalWebContainers;
    }

    public final IdMSBagService getIdMSBagService() {
        return this.idMSBagService;
    }

    public final ModalBottomSheetState<PageViewContents, PageViewResult> getModalState() {
        return this.modalState;
    }

    public final j0<PageViewState> getNestedAuthPageViewState$AMSUIKit_release() {
        return this.nestedAuthPageViewState;
    }

    public final p308oi.l<AMSUIMetricsEvent, Unit> getOnMetricsEvent() {
        return this.onMetricsEvent;
    }

    public final IPageViewStateHandler getPageViewStateHandler() {
        return this.pageViewStateHandler;
    }

    public final Platform getPlatform() {
        return this.platform;
    }

    public final G getScope() {
        return this.scope;
    }

    public final j0<C2558y> getTintColorHint() {
        return this.tintColorHint;
    }

    public final PageViewState.WebContainerOptions getWebContainerOptions() {
        return this.webContainerOptions;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.IUIDialogHandler
    public void handleDialog(PageViewState.Dialog dialog) {
        kotlin.jvm.internal.l.g(dialog, "dialog");
        this._dialog.add(dialog);
        if (this.isPresenterGone) {
            cancelDialogs();
        }
    }

    public final PageViewFinanceHandler.Factory makeFinanceHandlerFactory$AMSUIKit_release(final p308oi.p<? super URL, ? super Continuation<? super Unit>, ? extends Object> onLegacyWebView, AuthContext defaultAuthContext) {
        final IWebContainerPageContentsHandler iWebContainerPageContentsHandlerMakeWebContainerPageContentsHandlerFactory = makeWebContainerPageContentsHandlerFactory();
        return new PageViewFinanceHandler.Factory(this.modalState, this, new IWebContainerPageContentsHandler(onLegacyWebView) { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewContext$makeFinanceHandlerFactory$adaptor$1
            private final /* synthetic */ IWebContainerPageContentsHandler $$delegate_0;
            final /* synthetic */ p308oi.p<URL, Continuation<? super Unit>, Object> $onLegacyWebView;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$onLegacyWebView = onLegacyWebView;
                this.$$delegate_0 = this.$handler;
            }

            @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
            public Object handleAuthentication(AuthenticateRequest authenticateRequest, Continuation<? super Expected<AuthenticateResult>> continuation) {
                return this.$$delegate_0.handleAuthentication(authenticateRequest, continuation);
            }

            @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
            public void handleDialog(PageViewState.Dialog dialog) {
                kotlin.jvm.internal.l.g(dialog, "dialog");
                this.$$delegate_0.handleDialog(dialog);
            }

            @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
            public Object handleOpenUrl(URL url, IWebHandler.OpenURLType openURLType, Continuation<? super Unit> continuation) {
                p308oi.p<URL, Continuation<? super Unit>, Object> pVar = this.$onLegacyWebView;
                if (pVar == null) {
                    Object objHandleOpenUrl = this.$handler.handleOpenUrl(url, openURLType, continuation);
                    return objHandleOpenUrl == p129fi.a.COROUTINE_SUSPENDED ? objHandleOpenUrl : Unit.f62964a;
                }
                Object objInvoke = pVar.invoke(url, continuation);
                return objInvoke == p129fi.a.COROUTINE_SUSPENDED ? objInvoke : Unit.f62964a;
            }

            @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
            public Object presentPrivacySplash(String str, Continuation<? super Expected<IPrivacyBundle>> continuation) {
                return this.$$delegate_0.presentPrivacySplash(str, continuation);
            }

            @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler
            public void updateAccount(MediaAccount account) {
                kotlin.jvm.internal.l.g(account, "account");
                this.$$delegate_0.updateAccount(account);
            }
        }, this, defaultAuthContext);
    }

    public final IWebContainerPageContentsHandler makeWebContainerPageContentsHandlerFactory() {
        return new AnonymousClass1();
    }

    public final void onPresented() {
        this.isPresenterGone = false;
    }

    public final void onPresenterGone() {
        this.isPresenterGone = true;
        cancelDialogs();
    }

    public final void setAccount(MediaAccount mediaAccount) {
        this.account = mediaAccount;
    }

    public /* synthetic */ PageViewContext(Context context, G g10, AMSKit aMSKit, BagService bagService, IdMSBagService idMSBagService, MediaAccount mediaAccount, AndroidBundleInfo androidBundleInfo, Platform platform, p308oi.l lVar, IPageViewStateHandler iPageViewStateHandler, boolean z10, PageViewState.WebContainerOptions webContainerOptions, ModalBottomSheetState modalBottomSheetState, int i10, C5263g c5263g) {
        this(context, g10, aMSKit, bagService, idMSBagService, (i10 & 32) != 0 ? null : mediaAccount, (i10 & 64) != 0 ? aMSKit.getBundleInfo() : androidBundleInfo, platform, lVar, iPageViewStateHandler, z10, webContainerOptions, modalBottomSheetState);
    }
}
