package com.apple.mediaservices.amsfacade.internal;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.Error;
import com.apple.mediaservices.amsfacade.ErrorCode;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.authentication.AuthContext;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.Platform;
import com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p388Sa.C5815t;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013JJ\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0014\u0010\u001d\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u001c0\u001aH\u0086@¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, m26487d2 = {"Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "accountManager", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "getEnvironment", "", "appPackageName", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsfacade/internal/AccountManager;Loi/a;Ljava/lang/String;)V", "Landroid/os/Bundle;", "signInBundle", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "authContextFrom", "(Landroid/os/Bundle;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "Landroid/content/Context;", "context", "LNj/G;", "scope", "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "authType", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "", "onPageViewState", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "performUIAuth", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "Loi/a;", "Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService$delegate", "Lai/k;", "getIdMSBagService", "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIAuthCoordinator {
    public static final int $stable = 8;
    private final AccountManager accountManager;
    private final AMSKit amsKit;
    private final String appPackageName;
    private final AndroidBundleInfo bundleInfo;
    private final InterfaceC21222a<IdMSBagService.Environment> getEnvironment;

    /* JADX INFO: renamed from: idMSBagService$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k idMSBagService;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m26487d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2", m24904f = "UIAuthCoordinator.kt", m24905l = {72, C13449BR.imageWidth}, m24906m = "invokeSuspend")
    public static final class C157292 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super ErrorCode>, Object> {
        final /* synthetic */ AmsApi.AuthType $authType;
        final /* synthetic */ Context $context;
        final /* synthetic */ InterfaceC21233l<PageViewState, Unit> $onPageViewState;
        final /* synthetic */ InterfaceC4052G $scope;
        final /* synthetic */ Bundle $signInBundle;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AmsApi.AuthType.values().length];
                try {
                    iArr[AmsApi.AuthType.Silent.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AmsApi.AuthType.SilentPreferred.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AmsApi.AuthType.Interactive.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C157292(Context context, AmsApi.AuthType authType, Bundle bundle, InterfaceC4052G interfaceC4052G, InterfaceC21233l<? super PageViewState, Unit> interfaceC21233l, Continuation<? super C157292> continuation) {
            super(1, continuation);
            this.$context = context;
            this.$authType = authType;
            this.$signInBundle = bundle;
            this.$scope = interfaceC4052G;
            this.$onPageViewState = interfaceC21233l;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(InterfaceC21233l interfaceC21233l, PageViewState pageViewState) {
            interfaceC21233l.invoke(pageViewState);
            return Unit.f64582a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return UIAuthCoordinator.this.new C157292(this.$context, this.$authType, this.$signInBundle, this.$scope, this.$onPageViewState, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x00fe, code lost:
        
            if (r0 == r1) goto L32;
         */
        /* JADX WARN: Type inference failed for: r0v8, types: [T, com.apple.mediaservices.amsfacade.ErrorCode] */
        /* JADX WARN: Type inference failed for: r3v1, types: [T, com.apple.mediaservices.amsfacade.ErrorCode] */
        /* JADX WARN: Type inference failed for: r6v6, types: [T, com.apple.mediaservices.amsfacade.ErrorCode] */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object activeAccount$app_fuseRelease;
            AuthenticateRequest.Type type;
            C19964F c19964f;
            Object objPerform;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AccountManager accountManager = UIAuthCoordinator.this.accountManager;
                this.label = 1;
                activeAccount$app_fuseRelease = accountManager.getActiveAccount$app_fuseRelease(this);
                if (activeAccount$app_fuseRelease != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                activeAccount$app_fuseRelease = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C19964F c19964f2 = (C19964F) this.L$0;
                C8541r.m11034b(obj);
                c19964f = c19964f2;
                objPerform = obj;
            }
            Expected expected = (Expected) objPerform;
            if (expected instanceof Expected.Success) {
                c19964f.f64587a = new ErrorCode(Error.Success, null, null, 6, null);
            } else {
                if (!(expected instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                c19964f.f64587a = ErrorMappingKt.mapAmsException(((Expected.Failure) expected).getException());
            }
            return c19964f.f64587a;
            MediaAccount mediaAccount = (MediaAccount) activeAccount$app_fuseRelease;
            int identifier = this.$context.getResources().getIdentifier("isTablet", "bool", this.$context.getPackageName());
            Platform platform = (identifier == 0 || !this.$context.getResources().getBoolean(identifier)) ? Platform.Phone : Platform.Tablet;
            IdMSBagService.Environment environment = (IdMSBagService.Environment) UIAuthCoordinator.this.getEnvironment.invoke();
            BagService bagServiceInvoke$default = BagService.Companion.invoke$default(BagService.INSTANCE, UIAuthCoordinator.this.amsKit, null, null, 6, null);
            int i11 = WhenMappings.$EnumSwitchMapping$0[this.$authType.ordinal()];
            if (i11 == 1) {
                type = AuthenticateRequest.Type.Silent;
            } else if (i11 == 2) {
                type = AuthenticateRequest.Type.SilentPreferred;
            } else {
                if (i11 != 3) {
                    throw new C8537n();
                }
                type = AuthenticateRequest.Type.Interactive;
            }
            UICredentialsAuthenticationTask.Options options = new UICredentialsAuthenticationTask.Options(this.$context, this.$scope, UIAuthCoordinator.this.amsKit, bagServiceInvoke$default, UIAuthCoordinator.this.getIdMSBagService(), mediaAccount, platform, new UIAuthCoordinator$performUIAuth$2$options$1(bagServiceInvoke$default), null, null, null, false, UIAuthCoordinator.this.authContextFrom(this.$signInBundle), false, null, 28416, null);
            Objects.toString(environment);
            Objects.toString(platform);
            Objects.toString(type);
            c19964f = new C19964F();
            c19964f.f64587a = new ErrorCode(Error.DefaultFailure, null, null, 6, null);
            UICredentialsAuthenticationTask uICredentialsAuthenticationTask = UICredentialsAuthenticationTask.INSTANCE;
            final InterfaceC21233l<PageViewState, Unit> interfaceC21233l = this.$onPageViewState;
            InterfaceC21233l<? super PageViewState, Unit> interfaceC21233l2 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsfacade.internal.a
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj2) {
                    return UIAuthCoordinator.C157292.invokeSuspend$lambda$0(interfaceC21233l, (PageViewState) obj2);
                }
            };
            this.L$0 = c19964f;
            this.label = 2;
            objPerform = uICredentialsAuthenticationTask.perform(options, type, interfaceC21233l2, this);
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super ErrorCode> continuation) {
            return ((C157292) create(continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UIAuthCoordinator(AMSKit amsKit, AndroidBundleInfo bundleInfo, AccountManager accountManager, InterfaceC21222a<? extends IdMSBagService.Environment> getEnvironment, String appPackageName) {
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(bundleInfo, "bundleInfo");
        C19981l.m26525g(accountManager, "accountManager");
        C19981l.m26525g(getEnvironment, "getEnvironment");
        C19981l.m26525g(appPackageName, "appPackageName");
        this.amsKit = amsKit;
        this.bundleInfo = bundleInfo;
        this.accountManager = accountManager;
        this.getEnvironment = getEnvironment;
        this.appPackageName = appPackageName;
        this.idMSBagService = C8535l.m11031b(new C5815t(this, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthContext authContextFrom(Bundle signInBundle) {
        Uri uri;
        String queryParameter = null;
        Objects.toString(signInBundle != null ? signInBundle.keySet() : null);
        if (!C19981l.m26521c(signInBundle != null ? signInBundle.getString("intent_key_auth_context") : null, "cipCarrier")) {
            return AuthContext.INSTANCE.organic();
        }
        String string = signInBundle.getString("url");
        if (string != null && (uri = Uri.parse(string)) != null) {
            queryParameter = uri.getQueryParameter(MVPDLinkQueryParameters.TOKEN);
        }
        return AuthContext.INSTANCE.cip(queryParameter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IdMSBagService getIdMSBagService() {
        return (IdMSBagService) this.idMSBagService.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IdMSBagService idMSBagService_delegate$lambda$0(UIAuthCoordinator uIAuthCoordinator) {
        return new IdMSBagService(uIAuthCoordinator.amsKit, uIAuthCoordinator.getEnvironment.invoke());
    }

    public static /* synthetic */ Object performUIAuth$default(UIAuthCoordinator uIAuthCoordinator, Context context, InterfaceC4052G interfaceC4052G, AmsApi.AuthType authType, Bundle bundle, InterfaceC21233l interfaceC21233l, Continuation continuation, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            bundle = null;
        }
        return uIAuthCoordinator.performUIAuth(context, interfaceC4052G, authType, bundle, interfaceC21233l, continuation);
    }

    public final Object performUIAuth(Context context, InterfaceC4052G interfaceC4052G, AmsApi.AuthType authType, Bundle bundle, InterfaceC21233l<? super PageViewState, Unit> interfaceC21233l, Continuation<? super ErrorCode> continuation) {
        return ErrorMappingKt.apiExceptionToErrorCode(new C157292(context, authType, bundle, interfaceC4052G, interfaceC21233l, null), continuation);
    }
}
