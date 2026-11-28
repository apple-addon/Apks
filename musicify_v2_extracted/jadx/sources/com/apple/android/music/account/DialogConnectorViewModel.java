package com.apple.android.music.account;

import Nj.C1699g;
import Nj.G;
import Qj.C1830e0;
import Qj.InterfaceC1832g;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.y;
import p139g7.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;
import p308oi.s;
import p496yb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 X2\u00020\u0001:\u0001YB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u0018J-\u0010 \u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110\u001cj\u0002`\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010\u0018J%\u0010$\u001a\u00020\u00112\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110\u001cj\u0002`\u001e¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020\u00112\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110\u001cj\u0002`\u001e¢\u0006\u0004\b(\u0010%J!\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e¢\u0006\u0004\b)\u0010'J\u000f\u0010*\u001a\u00020\u0011H\u0014¢\u0006\u0004\b*\u0010\u0018J\u0015\u0010+\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b+\u0010\u0013J\r\u0010,\u001a\u00020\u0011¢\u0006\u0004\b,\u0010\u0018J\r\u0010-\u001a\u00020\u0011¢\u0006\u0004\b-\u0010\u0018J\u0015\u00100\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u0013R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0006098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00108R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n098\u0006¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010=R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00108R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u0006098\u0006¢\u0006\f\n\u0004\bB\u0010;\u001a\u0004\bC\u0010=R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u00108R\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020\u0006098\u0006¢\u0006\f\n\u0004\bE\u0010;\u001a\u0004\bF\u0010=R\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\"\u0010N\u001a\u0010\u0012\f\u0012\n M*\u0004\u0018\u00010\u001a0\u001a0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001a0P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR*\u0010U\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR*\u0010W\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010V¨\u0006Z"}, d2 = {"Lcom/apple/android/music/account/DialogConnectorViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "authentication", "standard", "commerceWebView", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "amsAuthType", "isAnyDialogVisible", "(ZZZLcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)Z", "()Z", "Lg7/a;", "dialogState", "", "showAuthenticationDialog", "(Lg7/a;)V", "authType", "showAMSAuthWithType", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)V", "hideAMSAuthWithType", "()V", "hideAuthenticationDialog", "", "url", "Lkotlin/Function1;", "Lyb/d;", "Lcom/apple/android/music/bootstrapper/storeapi/ProtocolDialogActionCallback;", "dialogActionCallback", "showCommerceWebDialog", "(Ljava/lang/String;Loi/l;)V", "hideCommerceWebDialog", "callback", "setPendingCommerceWebViewCallback", "(Loi/l;)V", "consumePendingCommerceWebViewCallback", "()Loi/l;", "setPendingPrivacySplashCallback", "consumePendingPrivacySplashCallback", "onCleared", "showAuthFlowDialog", "hideAuthFlowDialog", "cancelAction", "Lyb/b;", "buttonSelected", "continueStandardDialog", "(Lyb/b;)V", "Lg7/a;", "getDialogState", "()Lg7/a;", "setDialogState", "LQj/j0;", "_shouldShowAuthenticationDialog", "LQj/j0;", "LQj/x0;", "shouldShowAuthenticationDialog", "LQj/x0;", "getShouldShowAuthenticationDialog", "()LQj/x0;", "_shouldShowAMSAuthWithType", "shouldShowAMSAuthWithType", "getShouldShowAMSAuthWithType", "_shouldShowStandardDialog", "shouldShowStandardDialog", "getShouldShowStandardDialog", "_shouldShowCommerceWebView", "shouldShowCommerceWebView", "getShouldShowCommerceWebView", "LQj/g;", "anyDialogVisible", "LQj/g;", "getAnyDialogVisible", "()LQj/g;", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "_commerceUrl", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "commerceUrl", "Landroidx/lifecycle/H;", "getCommerceUrl", "()Landroidx/lifecycle/H;", "pendingPrivacySplashCallback", "Loi/l;", "pendingCommerceWebViewCallback", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DialogConnectorViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "DialogConnectorViewModel";
    private final MutableLiveData<String> _commerceUrl;
    private final j0<AuthenticateRequest.Type> _shouldShowAMSAuthWithType;
    private final j0<Boolean> _shouldShowAuthenticationDialog;
    private final j0<Boolean> _shouldShowCommerceWebView;
    private final j0<Boolean> _shouldShowStandardDialog;
    private final InterfaceC1832g<Boolean> anyDialogVisible;
    private final H<String> commerceUrl;
    private a dialogState;
    private l<? super d, Unit> pendingCommerceWebViewCallback;
    private l<? super d, Unit> pendingPrivacySplashCallback;
    private final x0<AuthenticateRequest.Type> shouldShowAMSAuthWithType;
    private final x0<Boolean> shouldShowAuthenticationDialog;
    private final x0<Boolean> shouldShowCommerceWebView;
    private final x0<Boolean> shouldShowStandardDialog;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.account.DialogConnectorViewModel$anyDialogVisible$1", f = "DialogConnectorViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class b extends i implements s<Boolean, Boolean, Boolean, AuthenticateRequest.Type, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f38291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f38292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ boolean f38293c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ AuthenticateRequest.Type f38294d;

        public b(Continuation<? super b> continuation) {
            super(5, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            return Boolean.valueOf(DialogConnectorViewModel.this.isAnyDialogVisible(this.f38291a, this.f38292b, this.f38293c, this.f38294d));
        }

        @Override // p308oi.s
        public final Object k(Boolean bool, Boolean bool2, Boolean bool3, AuthenticateRequest.Type type, Continuation<? super Boolean> continuation) {
            boolean zBooleanValue = bool.booleanValue();
            boolean zBooleanValue2 = bool2.booleanValue();
            boolean zBooleanValue3 = bool3.booleanValue();
            b bVar = DialogConnectorViewModel.this.new b(continuation);
            bVar.f38291a = zBooleanValue;
            bVar.f38292b = zBooleanValue2;
            bVar.f38293c = zBooleanValue3;
            bVar.f38294d = type;
            return bVar.invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.account.DialogConnectorViewModel$continueStandardDialog$1", f = "DialogConnectorViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p496yb.b f38297b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p496yb.b bVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f38297b = bVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DialogConnectorViewModel.this.new c(this.f38297b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            a dialogState = DialogConnectorViewModel.this.getDialogState();
            if (dialogState != null) {
                p496yb.b bVar = this.f38297b;
                y yVar = y.f36259a;
                d dVar = new d();
                d.a aVar2 = d.a.None;
                dVar.f85201b = new LinkedHashMap();
                dVar.f85200a = bVar;
                dVar.f85201b = p042bi.H.B(yVar);
                dialogState.f58652b.invoke(dVar);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogConnectorViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        Boolean bool = Boolean.FALSE;
        y0 y0VarA = z0.a(bool);
        this._shouldShowAuthenticationDialog = y0VarA;
        this.shouldShowAuthenticationDialog = Q0.f(y0VarA);
        y0 y0VarA2 = z0.a(null);
        this._shouldShowAMSAuthWithType = y0VarA2;
        this.shouldShowAMSAuthWithType = Q0.f(y0VarA2);
        y0 y0VarA3 = z0.a(bool);
        this._shouldShowStandardDialog = y0VarA3;
        this.shouldShowStandardDialog = Q0.f(y0VarA3);
        y0 y0VarA4 = z0.a(bool);
        this._shouldShowCommerceWebView = y0VarA4;
        this.shouldShowCommerceWebView = Q0.f(y0VarA4);
        this.anyDialogVisible = new C1830e0(new InterfaceC1832g[]{y0VarA, y0VarA3, y0VarA4, y0VarA2}, new b(null));
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>("");
        this._commerceUrl = mutableLiveData;
        this.commerceUrl = mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAnyDialogVisible(boolean authentication, boolean standard, boolean commerceWebView, AuthenticateRequest.Type amsAuthType) {
        return authentication || standard || commerceWebView || amsAuthType != null;
    }

    public final void cancelAction() {
        a aVar = this.dialogState;
        if (aVar != null) {
            d dVar = new d();
            dVar.f85202c = true;
            aVar.f58652b.invoke(dVar);
        }
    }

    public final l<d, Unit> consumePendingCommerceWebViewCallback() {
        l lVar = this.pendingCommerceWebViewCallback;
        this.pendingCommerceWebViewCallback = null;
        return lVar;
    }

    public final l<d, Unit> consumePendingPrivacySplashCallback() {
        l lVar = this.pendingPrivacySplashCallback;
        this.pendingPrivacySplashCallback = null;
        return lVar;
    }

    public final void continueStandardDialog(p496yb.b buttonSelected) {
        kotlin.jvm.internal.l.g(buttonSelected, "buttonSelected");
        C1699g.c(c0.a(this), null, null, new c(buttonSelected, null), 3);
    }

    public final InterfaceC1832g<Boolean> getAnyDialogVisible() {
        return this.anyDialogVisible;
    }

    public final H<String> getCommerceUrl() {
        return this.commerceUrl;
    }

    public final a getDialogState() {
        return this.dialogState;
    }

    public final x0<AuthenticateRequest.Type> getShouldShowAMSAuthWithType() {
        return this.shouldShowAMSAuthWithType;
    }

    public final x0<Boolean> getShouldShowAuthenticationDialog() {
        return this.shouldShowAuthenticationDialog;
    }

    public final x0<Boolean> getShouldShowCommerceWebView() {
        return this.shouldShowCommerceWebView;
    }

    public final x0<Boolean> getShouldShowStandardDialog() {
        return this.shouldShowStandardDialog;
    }

    public final void hideAMSAuthWithType() {
        this._shouldShowAMSAuthWithType.setValue(null);
    }

    public final void hideAuthFlowDialog() {
        this._shouldShowStandardDialog.setValue(Boolean.FALSE);
        this.dialogState = null;
    }

    public final void hideAuthenticationDialog() {
        this._shouldShowAuthenticationDialog.setValue(Boolean.FALSE);
    }

    public final void hideCommerceWebDialog() {
        l<d, Unit> lVarConsumePendingCommerceWebViewCallback = consumePendingCommerceWebViewCallback();
        if (lVarConsumePendingCommerceWebViewCallback != null) {
            d dVar = new d();
            dVar.f85202c = true;
            lVarConsumePendingCommerceWebViewCallback.invoke(dVar);
        }
        this._shouldShowCommerceWebView.setValue(Boolean.FALSE);
        ExtensionsKt.x(this._commerceUrl, "");
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        l<d, Unit> lVarConsumePendingPrivacySplashCallback = consumePendingPrivacySplashCallback();
        if (lVarConsumePendingPrivacySplashCallback != null) {
            d dVar = new d();
            dVar.f85202c = true;
            lVarConsumePendingPrivacySplashCallback.invoke(dVar);
        }
        l<d, Unit> lVarConsumePendingCommerceWebViewCallback = consumePendingCommerceWebViewCallback();
        if (lVarConsumePendingCommerceWebViewCallback != null) {
            d dVar2 = new d();
            dVar2.f85202c = true;
            lVarConsumePendingCommerceWebViewCallback.invoke(dVar2);
        }
    }

    public final void setDialogState(a aVar) {
        this.dialogState = aVar;
    }

    public final void setPendingCommerceWebViewCallback(l<? super d, Unit> callback) {
        kotlin.jvm.internal.l.g(callback, "callback");
        l<? super d, Unit> lVar = this.pendingCommerceWebViewCallback;
        if (lVar != null) {
            d dVar = new d();
            dVar.f85202c = true;
            lVar.invoke(dVar);
        }
        this.pendingCommerceWebViewCallback = callback;
    }

    public final void setPendingPrivacySplashCallback(l<? super d, Unit> callback) {
        kotlin.jvm.internal.l.g(callback, "callback");
        l<? super d, Unit> lVar = this.pendingPrivacySplashCallback;
        if (lVar != null) {
            d dVar = new d();
            dVar.f85202c = true;
            lVar.invoke(dVar);
        }
        this.pendingPrivacySplashCallback = callback;
    }

    public final void showAMSAuthWithType(AuthenticateRequest.Type authType) {
        kotlin.jvm.internal.l.g(authType, "authType");
        this._shouldShowAMSAuthWithType.setValue(authType);
    }

    public final void showAuthFlowDialog(a dialogState) {
        kotlin.jvm.internal.l.g(dialogState, "dialogState");
        this.dialogState = dialogState;
        this._shouldShowStandardDialog.setValue(Boolean.TRUE);
    }

    public final void showAuthenticationDialog(a dialogState) {
        this.dialogState = dialogState;
        this._shouldShowAuthenticationDialog.setValue(Boolean.TRUE);
    }

    public final void showCommerceWebDialog(String url, l<? super d, Unit> dialogActionCallback) {
        kotlin.jvm.internal.l.g(url, "url");
        kotlin.jvm.internal.l.g(dialogActionCallback, "dialogActionCallback");
        setPendingCommerceWebViewCallback(dialogActionCallback);
        this._shouldShowCommerceWebView.setValue(Boolean.TRUE);
        ExtensionsKt.x(this._commerceUrl, url);
    }

    public final boolean isAnyDialogVisible() {
        return isAnyDialogVisible(this._shouldShowAuthenticationDialog.getValue().booleanValue(), this._shouldShowStandardDialog.getValue().booleanValue(), this._shouldShowCommerceWebView.getValue().booleanValue(), this._shouldShowAMSAuthWithType.getValue());
    }
}
