package com.apple.mediaservices.amsfacade.internal;

import Nj.G;
import Sa.C2145t;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.ErrorCode;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.authentication.AuthContext;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.k;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013JJ\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0014\u0010\u001d\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u001c0\u001aH\u0086@¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "accountManager", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "getEnvironment", "", "appPackageName", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsfacade/internal/AccountManager;Loi/a;Ljava/lang/String;)V", "Landroid/os/Bundle;", "signInBundle", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "authContextFrom", "(Landroid/os/Bundle;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "Landroid/content/Context;", "context", "LNj/G;", "scope", "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "authType", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "", "onPageViewState", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "performUIAuth", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "Loi/a;", "Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService$delegate", "Lai/k;", "getIdMSBagService", "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIAuthCoordinator {
    public static final int $stable = 8;
    private final AccountManager accountManager;
    private final AMSKit amsKit;
    private final String appPackageName;
    private final AndroidBundleInfo bundleInfo;
    private final p308oi.a<IdMSBagService.Environment> getEnvironment;

    /* JADX INFO: renamed from: idMSBagService$delegate, reason: from kotlin metadata */
    private final k idMSBagService;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2", f = "UIAuthCoordinator.kt", l = {72, BR.imageWidth}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements l<Continuation<? super ErrorCode>, Object> {
        final /* synthetic */ AmsApi.AuthType $authType;
        final /* synthetic */ Context $context;
        final /* synthetic */ l<PageViewState, Unit> $onPageViewState;
        final /* synthetic */ G $scope;
        final /* synthetic */ Bundle $signInBundle;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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
        public AnonymousClass2(Context context, AmsApi.AuthType authType, Bundle bundle, G g10, l<? super PageViewState, Unit> lVar, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$context = context;
            this.$authType = authType;
            this.$signInBundle = bundle;
            this.$scope = g10;
            this.$onPageViewState = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(l lVar, PageViewState pageViewState) {
            lVar.invoke(pageViewState);
            return Unit.f62964a;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return UIAuthCoordinator.this.new AnonymousClass2(this.$context, this.$authType, this.$signInBundle, this.$scope, this.$onPageViewState, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x00fe, code lost:
        
            if (r0 == r1) goto L32;
         */
        /* JADX WARN: Type inference failed for: r0v8, types: [T, com.apple.mediaservices.amsfacade.ErrorCode] */
        /* JADX WARN: Type inference failed for: r3v1, types: [T, com.apple.mediaservices.amsfacade.ErrorCode] */
        /* JADX WARN: Type inference failed for: r6v6, types: [T, com.apple.mediaservices.amsfacade.ErrorCode] */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 310
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super ErrorCode> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UIAuthCoordinator(AMSKit amsKit, AndroidBundleInfo bundleInfo, AccountManager accountManager, p308oi.a<? extends IdMSBagService.Environment> getEnvironment, String appPackageName) {
        kotlin.jvm.internal.l.g(amsKit, "amsKit");
        kotlin.jvm.internal.l.g(bundleInfo, "bundleInfo");
        kotlin.jvm.internal.l.g(accountManager, "accountManager");
        kotlin.jvm.internal.l.g(getEnvironment, "getEnvironment");
        kotlin.jvm.internal.l.g(appPackageName, "appPackageName");
        this.amsKit = amsKit;
        this.bundleInfo = bundleInfo;
        this.accountManager = accountManager;
        this.getEnvironment = getEnvironment;
        this.appPackageName = appPackageName;
        this.idMSBagService = p020ai.l.b(new C2145t(this, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthContext authContextFrom(Bundle signInBundle) {
        Uri uri;
        String queryParameter = null;
        Objects.toString(signInBundle != null ? signInBundle.keySet() : null);
        if (!kotlin.jvm.internal.l.c(signInBundle != null ? signInBundle.getString("intent_key_auth_context") : null, "cipCarrier")) {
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

    public static /* synthetic */ Object performUIAuth$default(UIAuthCoordinator uIAuthCoordinator, Context context, G g10, AmsApi.AuthType authType, Bundle bundle, l lVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            bundle = null;
        }
        return uIAuthCoordinator.performUIAuth(context, g10, authType, bundle, lVar, continuation);
    }

    public final Object performUIAuth(Context context, G g10, AmsApi.AuthType authType, Bundle bundle, l<? super PageViewState, Unit> lVar, Continuation<? super ErrorCode> continuation) {
        return ErrorMappingKt.apiExceptionToErrorCode(new AnonymousClass2(context, authType, bundle, g10, lVar, null), continuation);
    }
}
