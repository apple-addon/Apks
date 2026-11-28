package com.apple.mediaservices.amsfacade;

import ai.C8541r;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import com.apple.android.music.library3.C12947Q0;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4869i0;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4879n0;
import p355Qj.InterfaceC4899x0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, m26487d2 = {"Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "authType", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "signInBundle", "", "startSignIn", "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/content/Context;Landroid/os/Bundle;)V", "userClosedPageView", "()V", "reset", "Lcom/apple/mediaservices/amsfacade/AmsApi;", "amsApi", "Lcom/apple/mediaservices/amsfacade/AmsApi;", "", "TAG", "Ljava/lang/String;", "LQj/j0;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "_pageViewState", "LQj/j0;", "LQj/x0;", "pageViewState", "LQj/x0;", "getPageViewState", "()LQj/x0;", "LQj/i0;", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "_authResult", "LQj/i0;", "LQj/n0;", "authResult", "LQj/n0;", "getAuthResult", "()LQj/n0;", "LNj/r0;", "job", "LNj/r0;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AmsAuthViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final String TAG;
    private final InterfaceC4869i0<ErrorCode> _authResult;
    private final InterfaceC4871j0<PageViewState> _pageViewState;
    private final AmsApi amsApi;
    private final InterfaceC4879n0<ErrorCode> authResult;
    private InterfaceC4124r0 job;
    private final InterfaceC4899x0<PageViewState> pageViewState;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.AmsAuthViewModel$startSignIn$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.AmsAuthViewModel$startSignIn$1", m24904f = "AmsAuthViewModel.kt", m24905l = {35, 42, 47}, m24906m = "invokeSuspend")
    public static final class C157091 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AmsApi.AuthType $authType;
        final /* synthetic */ Context $context;
        final /* synthetic */ Bundle $signInBundle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C157091(Context context, AmsApi.AuthType authType, Bundle bundle, Continuation<? super C157091> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$authType = authType;
            this.$signInBundle = bundle;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(AmsAuthViewModel amsAuthViewModel, PageViewState pageViewState) {
            amsAuthViewModel._pageViewState.setValue(pageViewState);
            return Unit.f64582a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C157091 c157091 = AmsAuthViewModel.this.new C157091(this.$context, this.$authType, this.$signInBundle, continuation);
            c157091.L$0 = obj;
            return c157091;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C157091) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
        
            if (r12.emit((com.apple.mediaservices.amsfacade.ErrorCode) r13, r11) == r1) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
        
            if (r12.emit(r3, r11) == r1) goto L30;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Exception exc;
            C157091 c157091;
            Exception e10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 != 0) {
                    try {
                        if (i10 == 1) {
                            C8541r.m11034b(obj);
                            c157091 = this;
                        } else {
                            if (i10 != 2 && i10 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C8541r.m11034b(obj);
                        }
                    } catch (Exception e11) {
                        exc = e11;
                        c157091 = this;
                        String unused = AmsAuthViewModel.this.TAG;
                        InterfaceC4869i0 interfaceC4869i0 = AmsAuthViewModel.this._authResult;
                        ErrorCode errorCode = new ErrorCode(Error.DefaultFailure, exc.getMessage(), null, 4, null);
                        c157091.label = 3;
                    }
                    return Unit.f64582a;
                }
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.L$0;
                try {
                    AmsApi amsApi = AmsAuthViewModel.this.amsApi;
                    Context context = this.$context;
                    AmsApi.AuthType authType = this.$authType;
                    Bundle bundle = this.$signInBundle;
                    final AmsAuthViewModel amsAuthViewModel = AmsAuthViewModel.this;
                    InterfaceC21233l<? super PageViewState, Unit> interfaceC21233l = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsfacade.a
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj2) {
                            return AmsAuthViewModel.C157091.invokeSuspend$lambda$0(amsAuthViewModel, (PageViewState) obj2);
                        }
                    };
                    this.label = 1;
                    c157091 = this;
                    try {
                        obj = amsApi.performUISignIn$app_fuseRelease(context, interfaceC4052G, authType, bundle, interfaceC21233l, c157091);
                        if (obj == enumC18475a) {
                        }
                    } catch (Exception e12) {
                        e10 = e12;
                        exc = e10;
                        String unused2 = AmsAuthViewModel.this.TAG;
                        InterfaceC4869i0 interfaceC4869i1 = AmsAuthViewModel.this._authResult;
                        ErrorCode errorCode2 = new ErrorCode(Error.DefaultFailure, exc.getMessage(), null, 4, null);
                        c157091.label = 3;
                    }
                } catch (Exception e13) {
                    e10 = e13;
                    c157091 = this;
                    exc = e10;
                    String unused3 = AmsAuthViewModel.this.TAG;
                    InterfaceC4869i0 interfaceC4869i2 = AmsAuthViewModel.this._authResult;
                    ErrorCode errorCode3 = new ErrorCode(Error.DefaultFailure, exc.getMessage(), null, 4, null);
                    c157091.label = 3;
                }
                return enumC18475a;
                InterfaceC4869i0 interfaceC4869i3 = AmsAuthViewModel.this._authResult;
                c157091.label = 2;
            } catch (CancellationException e14) {
                throw e14;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AmsAuthViewModel(Application app) {
        super(app);
        C19981l.m26525g(app, "app");
        this.amsApi = AmsApiKt.getAmsApi();
        this.TAG = "AmsAuthViewModel";
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this._pageViewState = c4901y0M7132a;
        this.pageViewState = C12947Q0.m16676f(c4901y0M7132a);
        C4881o0 c4881o0M7125b = C4885q0.m7125b(1, 0, null, 6);
        this._authResult = c4881o0M7125b;
        this.authResult = C12947Q0.m16675e(c4881o0M7125b);
    }

    public static /* synthetic */ void startSignIn$default(AmsAuthViewModel amsAuthViewModel, AmsApi.AuthType authType, Context context, Bundle bundle, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            bundle = null;
        }
        amsAuthViewModel.startSignIn(authType, context, bundle);
    }

    public final InterfaceC4879n0<ErrorCode> getAuthResult() {
        return this.authResult;
    }

    public final InterfaceC4899x0<PageViewState> getPageViewState() {
        return this.pageViewState;
    }

    public final void reset() {
        InterfaceC4124r0 interfaceC4124r0 = this.job;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.job = null;
        this._pageViewState.setValue(null);
        this._authResult.mo7106h();
    }

    public final void startSignIn(AmsApi.AuthType authType, Context context, Bundle signInBundle) {
        C19981l.m26525g(authType, "authType");
        C19981l.m26525g(context, "context");
        InterfaceC4124r0 interfaceC4124r0 = this.job;
        if (interfaceC4124r0 == null || !interfaceC4124r0.isActive()) {
            this.job = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C157091(context, authType, signInBundle, null), 3);
        }
    }

    public final void userClosedPageView() {
        this._pageViewState.setValue(null);
        InterfaceC4124r0 interfaceC4124r0 = this.job;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
    }
}
