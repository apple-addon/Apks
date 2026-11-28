package com.apple.mediaservices.amsfacade;

import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Qj.i0;
import Qj.j0;
import Qj.n0;
import Qj.o0;
import Qj.q0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.library3.Q0;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "authType", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "signInBundle", "", "startSignIn", "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/content/Context;Landroid/os/Bundle;)V", "userClosedPageView", "()V", "reset", "Lcom/apple/mediaservices/amsfacade/AmsApi;", "amsApi", "Lcom/apple/mediaservices/amsfacade/AmsApi;", "", "TAG", "Ljava/lang/String;", "LQj/j0;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "_pageViewState", "LQj/j0;", "LQj/x0;", "pageViewState", "LQj/x0;", "getPageViewState", "()LQj/x0;", "LQj/i0;", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "_authResult", "LQj/i0;", "LQj/n0;", "authResult", "LQj/n0;", "getAuthResult", "()LQj/n0;", "LNj/r0;", "job", "LNj/r0;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AmsAuthViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final String TAG;
    private final i0<ErrorCode> _authResult;
    private final j0<PageViewState> _pageViewState;
    private final AmsApi amsApi;
    private final n0<ErrorCode> authResult;
    private InterfaceC1721r0 job;
    private final x0<PageViewState> pageViewState;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.AmsAuthViewModel$startSignIn$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amsfacade.AmsAuthViewModel$startSignIn$1", f = "AmsAuthViewModel.kt", l = {35, 42, 47}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AmsApi.AuthType $authType;
        final /* synthetic */ Context $context;
        final /* synthetic */ Bundle $signInBundle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, AmsApi.AuthType authType, Bundle bundle, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$authType = authType;
            this.$signInBundle = bundle;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(AmsAuthViewModel amsAuthViewModel, PageViewState pageViewState) {
            amsAuthViewModel._pageViewState.setValue(pageViewState);
            return Unit.f62964a;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AmsAuthViewModel.this.new AnonymousClass1(this.$context, this.$authType, this.$signInBundle, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
        
            if (r12.emit((com.apple.mediaservices.amsfacade.ErrorCode) r13, r11) == r1) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
        
            if (r12.emit(r3, r11) == r1) goto L30;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r12.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r0 == 0) goto L2a
                if (r0 == r4) goto L25
                if (r0 == r3) goto L1c
                if (r0 != r2) goto L14
                p020ai.r.b(r13)
                goto L88
            L14:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1c:
                p020ai.r.b(r13)     // Catch: java.lang.Exception -> L21 java.util.concurrent.CancellationException -> L8b
                goto L88
            L21:
                r0 = move-exception
                r13 = r0
                r11 = r12
                goto L66
            L25:
                p020ai.r.b(r13)     // Catch: java.lang.Exception -> L21 java.util.concurrent.CancellationException -> L8b
                r11 = r12
                goto L4f
            L2a:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.L$0
                r7 = r13
                Nj.G r7 = (Nj.G) r7
                com.apple.mediaservices.amsfacade.AmsAuthViewModel r13 = com.apple.mediaservices.amsfacade.AmsAuthViewModel.this     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                com.apple.mediaservices.amsfacade.AmsApi r5 = com.apple.mediaservices.amsfacade.AmsAuthViewModel.access$getAmsApi$p(r13)     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                android.content.Context r6 = r12.$context     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r8 = r12.$authType     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                android.os.Bundle r9 = r12.$signInBundle     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                com.apple.mediaservices.amsfacade.AmsAuthViewModel r13 = com.apple.mediaservices.amsfacade.AmsAuthViewModel.this     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                com.apple.mediaservices.amsfacade.a r10 = new com.apple.mediaservices.amsfacade.a     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                r10.<init>()     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                r12.label = r4     // Catch: java.lang.Exception -> L63 java.util.concurrent.CancellationException -> L8b
                r11 = r12
                java.lang.Object r13 = r5.performUISignIn$app_fuseRelease(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L60 java.util.concurrent.CancellationException -> L8b
                if (r13 != r1) goto L4f
                goto L87
            L4f:
                com.apple.mediaservices.amsfacade.ErrorCode r13 = (com.apple.mediaservices.amsfacade.ErrorCode) r13     // Catch: java.lang.Exception -> L60 java.util.concurrent.CancellationException -> L8b
                com.apple.mediaservices.amsfacade.AmsAuthViewModel r12 = com.apple.mediaservices.amsfacade.AmsAuthViewModel.this     // Catch: java.lang.Exception -> L60 java.util.concurrent.CancellationException -> L8b
                Qj.i0 r12 = com.apple.mediaservices.amsfacade.AmsAuthViewModel.access$get_authResult$p(r12)     // Catch: java.lang.Exception -> L60 java.util.concurrent.CancellationException -> L8b
                r11.label = r3     // Catch: java.lang.Exception -> L60 java.util.concurrent.CancellationException -> L8b
                java.lang.Object r12 = r12.emit(r13, r11)     // Catch: java.lang.Exception -> L60 java.util.concurrent.CancellationException -> L8b
                if (r12 != r1) goto L88
                goto L87
            L60:
                r0 = move-exception
            L61:
                r13 = r0
                goto L66
            L63:
                r0 = move-exception
                r11 = r12
                goto L61
            L66:
                com.apple.mediaservices.amsfacade.AmsAuthViewModel r12 = com.apple.mediaservices.amsfacade.AmsAuthViewModel.this
                com.apple.mediaservices.amsfacade.AmsAuthViewModel.access$getTAG$p(r12)
                com.apple.mediaservices.amsfacade.AmsAuthViewModel r12 = com.apple.mediaservices.amsfacade.AmsAuthViewModel.this
                Qj.i0 r12 = com.apple.mediaservices.amsfacade.AmsAuthViewModel.access$get_authResult$p(r12)
                com.apple.mediaservices.amsfacade.ErrorCode r3 = new com.apple.mediaservices.amsfacade.ErrorCode
                com.apple.mediaservices.amsfacade.Error r4 = com.apple.mediaservices.amsfacade.Error.DefaultFailure
                java.lang.String r5 = r13.getMessage()
                r8 = 0
                r6 = 0
                r7 = 4
                r3.<init>(r4, r5, r6, r7, r8)
                r11.label = r2
                java.lang.Object r12 = r12.emit(r3, r11)
                if (r12 != r1) goto L88
            L87:
                return r1
            L88:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            L8b:
                r0 = move-exception
                r12 = r0
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsfacade.AmsAuthViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AmsAuthViewModel(Application app) {
        super(app);
        l.g(app, "app");
        this.amsApi = AmsApiKt.getAmsApi();
        this.TAG = "AmsAuthViewModel";
        y0 y0VarA = z0.a(null);
        this._pageViewState = y0VarA;
        this.pageViewState = Q0.f(y0VarA);
        o0 o0VarB = q0.b(1, 0, null, 6);
        this._authResult = o0VarB;
        this.authResult = Q0.e(o0VarB);
    }

    public static /* synthetic */ void startSignIn$default(AmsAuthViewModel amsAuthViewModel, AmsApi.AuthType authType, Context context, Bundle bundle, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            bundle = null;
        }
        amsAuthViewModel.startSignIn(authType, context, bundle);
    }

    public final n0<ErrorCode> getAuthResult() {
        return this.authResult;
    }

    public final x0<PageViewState> getPageViewState() {
        return this.pageViewState;
    }

    public final void reset() {
        InterfaceC1721r0 interfaceC1721r0 = this.job;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.job = null;
        this._pageViewState.setValue(null);
        this._authResult.h();
    }

    public final void startSignIn(AmsApi.AuthType authType, Context context, Bundle signInBundle) {
        l.g(authType, "authType");
        l.g(context, "context");
        InterfaceC1721r0 interfaceC1721r0 = this.job;
        if (interfaceC1721r0 == null || !interfaceC1721r0.isActive()) {
            this.job = C1699g.c(c0.a(this), null, null, new AnonymousClass1(context, authType, signInBundle, null), 3);
        }
    }

    public final void userClosedPageView() {
        this._pageViewState.setValue(null);
        InterfaceC1721r0 interfaceC1721r0 = this.job;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
    }
}
