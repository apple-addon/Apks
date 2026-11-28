package com.apple.android.music.account;

import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10086y;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4861e0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p655g7.C18683a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21240s;
import p974yb.C25370b;
import p974yb.C25372d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 X2\u00020\u0001:\u0001YB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u0018J-\u0010 \u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110\u001cj\u0002`\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010\u0018J%\u0010$\u001a\u00020\u00112\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110\u001cj\u0002`\u001e¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020\u00112\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110\u001cj\u0002`\u001e¢\u0006\u0004\b(\u0010%J!\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e¢\u0006\u0004\b)\u0010'J\u000f\u0010*\u001a\u00020\u0011H\u0014¢\u0006\u0004\b*\u0010\u0018J\u0015\u0010+\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b+\u0010\u0013J\r\u0010,\u001a\u00020\u0011¢\u0006\u0004\b,\u0010\u0018J\r\u0010-\u001a\u00020\u0011¢\u0006\u0004\b-\u0010\u0018J\u0015\u00100\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u0013R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0006098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00108R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n098\u0006¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010=R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00108R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u0006098\u0006¢\u0006\f\n\u0004\bB\u0010;\u001a\u0004\bC\u0010=R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u00108R\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020\u0006098\u0006¢\u0006\f\n\u0004\bE\u0010;\u001a\u0004\bF\u0010=R\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\"\u0010N\u001a\u0010\u0012\f\u0012\n M*\u0004\u0018\u00010\u001a0\u001a0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001a0P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR*\u0010U\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR*\u0010W\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010V¨\u0006Z"}, m26487d2 = {"Lcom/apple/android/music/account/DialogConnectorViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "authentication", "standard", "commerceWebView", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "amsAuthType", "isAnyDialogVisible", "(ZZZLcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)Z", "()Z", "Lg7/a;", "dialogState", "", "showAuthenticationDialog", "(Lg7/a;)V", "authType", "showAMSAuthWithType", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)V", "hideAMSAuthWithType", "()V", "hideAuthenticationDialog", "", "url", "Lkotlin/Function1;", "Lyb/d;", "Lcom/apple/android/music/bootstrapper/storeapi/ProtocolDialogActionCallback;", "dialogActionCallback", "showCommerceWebDialog", "(Ljava/lang/String;Loi/l;)V", "hideCommerceWebDialog", "callback", "setPendingCommerceWebViewCallback", "(Loi/l;)V", "consumePendingCommerceWebViewCallback", "()Loi/l;", "setPendingPrivacySplashCallback", "consumePendingPrivacySplashCallback", "onCleared", "showAuthFlowDialog", "hideAuthFlowDialog", "cancelAction", "Lyb/b;", "buttonSelected", "continueStandardDialog", "(Lyb/b;)V", "Lg7/a;", "getDialogState", "()Lg7/a;", "setDialogState", "LQj/j0;", "_shouldShowAuthenticationDialog", "LQj/j0;", "LQj/x0;", "shouldShowAuthenticationDialog", "LQj/x0;", "getShouldShowAuthenticationDialog", "()LQj/x0;", "_shouldShowAMSAuthWithType", "shouldShowAMSAuthWithType", "getShouldShowAMSAuthWithType", "_shouldShowStandardDialog", "shouldShowStandardDialog", "getShouldShowStandardDialog", "_shouldShowCommerceWebView", "shouldShowCommerceWebView", "getShouldShowCommerceWebView", "LQj/g;", "anyDialogVisible", "LQj/g;", "getAnyDialogVisible", "()LQj/g;", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "_commerceUrl", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "commerceUrl", "Landroidx/lifecycle/H;", "getCommerceUrl", "()Landroidx/lifecycle/H;", "pendingPrivacySplashCallback", "Loi/l;", "pendingCommerceWebViewCallback", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DialogConnectorViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "DialogConnectorViewModel";
    private final MutableLiveData<String> _commerceUrl;
    private final InterfaceC4871j0<AuthenticateRequest.Type> _shouldShowAMSAuthWithType;
    private final InterfaceC4871j0<Boolean> _shouldShowAuthenticationDialog;
    private final InterfaceC4871j0<Boolean> _shouldShowCommerceWebView;
    private final InterfaceC4871j0<Boolean> _shouldShowStandardDialog;
    private final InterfaceC4864g<Boolean> anyDialogVisible;
    private final AbstractC9138H<String> commerceUrl;
    private C18683a dialogState;
    private InterfaceC21233l<? super C25372d, Unit> pendingCommerceWebViewCallback;
    private InterfaceC21233l<? super C25372d, Unit> pendingPrivacySplashCallback;
    private final InterfaceC4899x0<AuthenticateRequest.Type> shouldShowAMSAuthWithType;
    private final InterfaceC4899x0<Boolean> shouldShowAuthenticationDialog;
    private final InterfaceC4899x0<Boolean> shouldShowCommerceWebView;
    private final InterfaceC4899x0<Boolean> shouldShowStandardDialog;

    /* JADX INFO: renamed from: com.apple.android.music.account.DialogConnectorViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.account.DialogConnectorViewModel$anyDialogVisible$1", m24904f = "DialogConnectorViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C10611b extends AbstractC18781i implements InterfaceC21240s<Boolean, Boolean, Boolean, AuthenticateRequest.Type, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ boolean f39455a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ boolean f39456b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ boolean f39457c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ AuthenticateRequest.Type f39458d;

        public C10611b(Continuation<? super C10611b> continuation) {
            super(5, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Boolean.valueOf(DialogConnectorViewModel.this.isAnyDialogVisible(this.f39455a, this.f39456b, this.f39457c, this.f39458d));
        }

        @Override // p803oi.InterfaceC21240s
        /* JADX INFO: renamed from: k */
        public final Object mo3070k(Boolean bool, Boolean bool2, Boolean bool3, AuthenticateRequest.Type type, Continuation<? super Boolean> continuation) {
            boolean zBooleanValue = bool.booleanValue();
            boolean zBooleanValue2 = bool2.booleanValue();
            boolean zBooleanValue3 = bool3.booleanValue();
            C10611b c10611b = DialogConnectorViewModel.this.new C10611b(continuation);
            c10611b.f39455a = zBooleanValue;
            c10611b.f39456b = zBooleanValue2;
            c10611b.f39457c = zBooleanValue3;
            c10611b.f39458d = type;
            return c10611b.invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.account.DialogConnectorViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.account.DialogConnectorViewModel$continueStandardDialog$1", m24904f = "DialogConnectorViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C10612c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C25370b f39461b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10612c(C25370b c25370b, Continuation<? super C10612c> continuation) {
            super(2, continuation);
            this.f39461b = c25370b;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DialogConnectorViewModel.this.new C10612c(this.f39461b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10612c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C18683a dialogState = DialogConnectorViewModel.this.getDialogState();
            if (dialogState != null) {
                C25370b c25370b = this.f39461b;
                C10086y c10086y = C10086y.f36820a;
                C25372d c25372d = new C25372d();
                C25372d.a aVar = C25372d.a.None;
                c25372d.f87094b = new LinkedHashMap();
                c25372d.f87093a = c25370b;
                c25372d.f87094b = C10056H.m14321B(c10086y);
                dialogState.f60207b.invoke(c25372d);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogConnectorViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        Boolean bool = Boolean.FALSE;
        C4901y0 c4901y0M7132a = C4903z0.m7132a(bool);
        this._shouldShowAuthenticationDialog = c4901y0M7132a;
        this.shouldShowAuthenticationDialog = C12947Q0.m16676f(c4901y0M7132a);
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(null);
        this._shouldShowAMSAuthWithType = c4901y0M7132a2;
        this.shouldShowAMSAuthWithType = C12947Q0.m16676f(c4901y0M7132a2);
        C4901y0 c4901y0M7132a3 = C4903z0.m7132a(bool);
        this._shouldShowStandardDialog = c4901y0M7132a3;
        this.shouldShowStandardDialog = C12947Q0.m16676f(c4901y0M7132a3);
        C4901y0 c4901y0M7132a4 = C4903z0.m7132a(bool);
        this._shouldShowCommerceWebView = c4901y0M7132a4;
        this.shouldShowCommerceWebView = C12947Q0.m16676f(c4901y0M7132a4);
        this.anyDialogVisible = new C4861e0(new InterfaceC4864g[]{c4901y0M7132a, c4901y0M7132a3, c4901y0M7132a4, c4901y0M7132a2}, new C10611b(null));
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>("");
        this._commerceUrl = mutableLiveData;
        this.commerceUrl = mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAnyDialogVisible(boolean authentication, boolean standard, boolean commerceWebView, AuthenticateRequest.Type amsAuthType) {
        return authentication || standard || commerceWebView || amsAuthType != null;
    }

    public final void cancelAction() {
        C18683a c18683a = this.dialogState;
        if (c18683a != null) {
            C25372d c25372d = new C25372d();
            c25372d.f87095c = true;
            c18683a.f60207b.invoke(c25372d);
        }
    }

    public final InterfaceC21233l<C25372d, Unit> consumePendingCommerceWebViewCallback() {
        InterfaceC21233l interfaceC21233l = this.pendingCommerceWebViewCallback;
        this.pendingCommerceWebViewCallback = null;
        return interfaceC21233l;
    }

    public final InterfaceC21233l<C25372d, Unit> consumePendingPrivacySplashCallback() {
        InterfaceC21233l interfaceC21233l = this.pendingPrivacySplashCallback;
        this.pendingPrivacySplashCallback = null;
        return interfaceC21233l;
    }

    public final void continueStandardDialog(C25370b buttonSelected) {
        C19981l.m26525g(buttonSelected, "buttonSelected");
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C10612c(buttonSelected, null), 3);
    }

    public final InterfaceC4864g<Boolean> getAnyDialogVisible() {
        return this.anyDialogVisible;
    }

    public final AbstractC9138H<String> getCommerceUrl() {
        return this.commerceUrl;
    }

    public final C18683a getDialogState() {
        return this.dialogState;
    }

    public final InterfaceC4899x0<AuthenticateRequest.Type> getShouldShowAMSAuthWithType() {
        return this.shouldShowAMSAuthWithType;
    }

    public final InterfaceC4899x0<Boolean> getShouldShowAuthenticationDialog() {
        return this.shouldShowAuthenticationDialog;
    }

    public final InterfaceC4899x0<Boolean> getShouldShowCommerceWebView() {
        return this.shouldShowCommerceWebView;
    }

    public final InterfaceC4899x0<Boolean> getShouldShowStandardDialog() {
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
        InterfaceC21233l<C25372d, Unit> interfaceC21233lConsumePendingCommerceWebViewCallback = consumePendingCommerceWebViewCallback();
        if (interfaceC21233lConsumePendingCommerceWebViewCallback != null) {
            C25372d c25372d = new C25372d();
            c25372d.f87095c = true;
            interfaceC21233lConsumePendingCommerceWebViewCallback.invoke(c25372d);
        }
        this._shouldShowCommerceWebView.setValue(Boolean.FALSE);
        ExtensionsKt.m19318x(this._commerceUrl, "");
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        InterfaceC21233l<C25372d, Unit> interfaceC21233lConsumePendingPrivacySplashCallback = consumePendingPrivacySplashCallback();
        if (interfaceC21233lConsumePendingPrivacySplashCallback != null) {
            C25372d c25372d = new C25372d();
            c25372d.f87095c = true;
            interfaceC21233lConsumePendingPrivacySplashCallback.invoke(c25372d);
        }
        InterfaceC21233l<C25372d, Unit> interfaceC21233lConsumePendingCommerceWebViewCallback = consumePendingCommerceWebViewCallback();
        if (interfaceC21233lConsumePendingCommerceWebViewCallback != null) {
            C25372d c25372d2 = new C25372d();
            c25372d2.f87095c = true;
            interfaceC21233lConsumePendingCommerceWebViewCallback.invoke(c25372d2);
        }
    }

    public final void setDialogState(C18683a c18683a) {
        this.dialogState = c18683a;
    }

    public final void setPendingCommerceWebViewCallback(InterfaceC21233l<? super C25372d, Unit> callback) {
        C19981l.m26525g(callback, "callback");
        InterfaceC21233l<? super C25372d, Unit> interfaceC21233l = this.pendingCommerceWebViewCallback;
        if (interfaceC21233l != null) {
            C25372d c25372d = new C25372d();
            c25372d.f87095c = true;
            interfaceC21233l.invoke(c25372d);
        }
        this.pendingCommerceWebViewCallback = callback;
    }

    public final void setPendingPrivacySplashCallback(InterfaceC21233l<? super C25372d, Unit> callback) {
        C19981l.m26525g(callback, "callback");
        InterfaceC21233l<? super C25372d, Unit> interfaceC21233l = this.pendingPrivacySplashCallback;
        if (interfaceC21233l != null) {
            C25372d c25372d = new C25372d();
            c25372d.f87095c = true;
            interfaceC21233l.invoke(c25372d);
        }
        this.pendingPrivacySplashCallback = callback;
    }

    public final void showAMSAuthWithType(AuthenticateRequest.Type authType) {
        C19981l.m26525g(authType, "authType");
        this._shouldShowAMSAuthWithType.setValue(authType);
    }

    public final void showAuthFlowDialog(C18683a dialogState) {
        C19981l.m26525g(dialogState, "dialogState");
        this.dialogState = dialogState;
        this._shouldShowStandardDialog.setValue(Boolean.TRUE);
    }

    public final void showAuthenticationDialog(C18683a dialogState) {
        this.dialogState = dialogState;
        this._shouldShowAuthenticationDialog.setValue(Boolean.TRUE);
    }

    public final void showCommerceWebDialog(String url, InterfaceC21233l<? super C25372d, Unit> dialogActionCallback) {
        C19981l.m26525g(url, "url");
        C19981l.m26525g(dialogActionCallback, "dialogActionCallback");
        setPendingCommerceWebViewCallback(dialogActionCallback);
        this._shouldShowCommerceWebView.setValue(Boolean.TRUE);
        ExtensionsKt.m19318x(this._commerceUrl, url);
    }

    public final boolean isAnyDialogVisible() {
        return isAnyDialogVisible(this._shouldShowAuthenticationDialog.getValue().booleanValue(), this._shouldShowStandardDialog.getValue().booleanValue(), this._shouldShowCommerceWebView.getValue().booleanValue(), this._shouldShowAMSAuthWithType.getValue());
    }
}
