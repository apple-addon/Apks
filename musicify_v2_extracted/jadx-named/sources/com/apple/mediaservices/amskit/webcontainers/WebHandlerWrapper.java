package com.apple.mediaservices.amskit.webcontainers;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.bindings.AMSAnyImplTask;
import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.bindings.AndroidWebViewUtils;
import com.apple.mediaservices.amskit.bindings.AuthenticateRequest;
import com.apple.mediaservices.amskit.bindings.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.AuthenticateResultTask;
import com.apple.mediaservices.amskit.bindings.DialogRequest;
import com.apple.mediaservices.amskit.bindings.DialogResult;
import com.apple.mediaservices.amskit.bindings.DialogResultTask;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl;
import com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl;
import com.apple.mediaservices.amskit.bindings.ExpectedAuthenticateResult;
import com.apple.mediaservices.amskit.bindings.ExpectedDialogResult;
import com.apple.mediaservices.amskit.bindings.ExpectedIPrivacyBundle;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.ExpectedPurchaseTaskResult;
import com.apple.mediaservices.amskit.bindings.ExpectedUnit;
import com.apple.mediaservices.amskit.bindings.HTTPRequest;
import com.apple.mediaservices.amskit.bindings.HTTPRequestKt;
import com.apple.mediaservices.amskit.bindings.IPrivacyBundleTask;
import com.apple.mediaservices.amskit.bindings.TaskKt;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle;
import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.apple.mediaservices.amskit.purchase.PurchaseTaskResult;
import com.apple.mediaservices.amskit.purchase.PurchaseTaskResultKt;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.net.URL;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020.H\u0016¢\u0006\u0004\b1\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b6\u00107¨\u00068"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;", "Lcom/apple/mediaservices/amskit/bindings/IWebHandler;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;", "webHandler", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;)V", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;", "request", "", "didEncodeNetworkRequest", "(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)V", "Lcom/apple/mediaservices/amskit/bindings/ExpectedPurchaseTaskResult;", "result", "didFinishPurchaseWithResult", "(Lcom/apple/mediaservices/amskit/bindings/ExpectedPurchaseTaskResult;)V", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "handleAuthenticateRequest", "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "action", "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "handleAction", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "handleDialogRequest", "(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;)Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;", "didResolveWithResult", "(Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "url", "", "type", "handleOpenURL", "(Lcom/apple/mediaservices/amskit/bindings/AMSURL;B)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "didDismissController", "()V", "", "privacyIdentifier", "Lcom/apple/mediaservices/amskit/bindings/IPrivacyBundleTask;", "presentPrivacySplash", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IPrivacyBundleTask;", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "resumeInUIContext", "()Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "performSafeTransition", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;", "getWebHandler", "()Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final class WebHandlerWrapper extends com.apple.mediaservices.amskit.bindings.IWebHandler {
    private final InterfaceC4052G scope;
    private final IWebHandler webHandler;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$didResolveWithResult$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$didResolveWithResult$1", m24904f = "IWebHandler.kt", m24905l = {C13449BR.hasCollab}, m24906m = "invokeSuspend")
    public static final class C159241 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ ExpectedAMSAnyMapImpl $result;
        final /* synthetic */ AMSAnyImplTask.Completable $task;
        int label;
        final /* synthetic */ WebHandlerWrapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C159241(ExpectedAMSAnyMapImpl expectedAMSAnyMapImpl, WebHandlerWrapper webHandlerWrapper, AMSAnyImplTask.Completable completable, Continuation<? super C159241> continuation) {
            super(2, continuation);
            this.$result = expectedAMSAnyMapImpl;
            this.this$0 = webHandlerWrapper;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C159241(this.$result, this.this$0, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            ExpectedAMSAnyImpl expectedAMSAnyImpl;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Expected<AMSAnyMap> map = ExpectedKt.map(this.$result.toExpected(), new C15944c());
                IWebHandler webHandler = this.this$0.getWebHandler();
                this.label = 1;
                obj = webHandler.didResolveWithResult(map, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            Expected.Companion companion = Expected.INSTANCE;
            try {
                Expected map2 = ExpectedKt.map(expected, new C15945d());
                if (map2 instanceof Expected.Failure) {
                    expectedAMSAnyImpl = new ExpectedAMSAnyImpl(Error.INSTANCE.exceptionToError(((Expected.Failure) map2).getException()));
                } else {
                    if (!(map2 instanceof Expected.Success)) {
                        throw new C8537n();
                    }
                    expectedAMSAnyImpl = new ExpectedAMSAnyImpl((AMSAnyImpl) ((Expected.Success) map2).getValue());
                }
            } catch (Throwable th2) {
                expectedAMSAnyImpl = new ExpectedAMSAnyImpl(Error.INSTANCE.exceptionToError(th2));
            }
            this.$task.complete(expectedAMSAnyImpl);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C159241) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAction$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAction$1", m24904f = "IWebHandler.kt", m24905l = {C13449BR.duration}, m24906m = "invokeSuspend")
    public static final class C159251 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AMSAnyMapImpl $action;
        final /* synthetic */ AMSAnyImplTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C159251(AMSAnyMapImpl aMSAnyMapImpl, AMSAnyImplTask.Completable completable, Continuation<? super C159251> continuation) {
            super(2, continuation);
            this.$action = aMSAnyMapImpl;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebHandlerWrapper.this.new C159251(this.$action, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            ExpectedAMSAnyImpl expectedAMSAnyImpl;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                IWebHandler webHandler = WebHandlerWrapper.this.getWebHandler();
                AMSAnyMap aMSAnyMapWrap = this.$action.wrap();
                this.label = 1;
                obj = webHandler.handleAction(aMSAnyMapWrap, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            Expected.Companion companion = Expected.INSTANCE;
            try {
                Expected map = ExpectedKt.map(expected, new C15946e());
                if (map instanceof Expected.Failure) {
                    expectedAMSAnyImpl = new ExpectedAMSAnyImpl(Error.INSTANCE.exceptionToError(((Expected.Failure) map).getException()));
                } else {
                    if (!(map instanceof Expected.Success)) {
                        throw new C8537n();
                    }
                    expectedAMSAnyImpl = new ExpectedAMSAnyImpl((AMSAnyImpl) ((Expected.Success) map).getValue());
                }
            } catch (Throwable th2) {
                expectedAMSAnyImpl = new ExpectedAMSAnyImpl(Error.INSTANCE.exceptionToError(th2));
            }
            this.$task.complete(expectedAMSAnyImpl);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C159251) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAuthenticateRequest$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAuthenticateRequest$1", m24904f = "IWebHandler.kt", m24905l = {99}, m24906m = "invokeSuspend")
    public static final class C159261 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AuthenticateRequest $request;
        final /* synthetic */ AuthenticateResultTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C159261(AuthenticateRequest authenticateRequest, AuthenticateResultTask.Completable completable, Continuation<? super C159261> continuation) {
            super(2, continuation);
            this.$request = authenticateRequest;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebHandlerWrapper.this.new C159261(this.$request, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            ExpectedAuthenticateResult expectedAuthenticateResult;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                IWebHandler webHandler = WebHandlerWrapper.this.getWebHandler();
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest authenticateRequest = new com.apple.mediaservices.amskit.authentication.AuthenticateRequest(this.$request);
                this.label = 1;
                obj = webHandler.handleAuthenticateRequest(authenticateRequest, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            Expected.Companion companion = Expected.INSTANCE;
            try {
                Expected map = ExpectedKt.map(expected, new C15947f());
                if (map instanceof Expected.Failure) {
                    expectedAuthenticateResult = new ExpectedAuthenticateResult(Error.INSTANCE.exceptionToError(((Expected.Failure) map).getException()));
                } else {
                    if (!(map instanceof Expected.Success)) {
                        throw new C8537n();
                    }
                    expectedAuthenticateResult = new ExpectedAuthenticateResult((AuthenticateResult) ((Expected.Success) map).getValue());
                }
            } catch (Throwable th2) {
                expectedAuthenticateResult = new ExpectedAuthenticateResult(Error.INSTANCE.exceptionToError(th2));
            }
            this.$task.complete(expectedAuthenticateResult);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C159261) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleDialogRequest$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleDialogRequest$1", m24904f = "IWebHandler.kt", m24905l = {C13449BR.explicit}, m24906m = "invokeSuspend")
    public static final class C159271 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ DialogRequest $request;
        final /* synthetic */ DialogResultTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C159271(DialogRequest dialogRequest, DialogResultTask.Completable completable, Continuation<? super C159271> continuation) {
            super(2, continuation);
            this.$request = dialogRequest;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebHandlerWrapper.this.new C159271(this.$request, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            ExpectedDialogResult expectedDialogResult;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                IWebHandler webHandler = WebHandlerWrapper.this.getWebHandler();
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest dialogRequest = new com.apple.mediaservices.amskit.dialoghandling.DialogRequest(this.$request);
                this.label = 1;
                obj = webHandler.handleDialogRequest(dialogRequest, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            Expected.Companion companion = Expected.INSTANCE;
            try {
                Expected map = ExpectedKt.map(expected, new C15948g());
                if (map instanceof Expected.Failure) {
                    expectedDialogResult = new ExpectedDialogResult(Error.INSTANCE.exceptionToError(((Expected.Failure) map).getException()));
                } else {
                    if (!(map instanceof Expected.Success)) {
                        throw new C8537n();
                    }
                    expectedDialogResult = new ExpectedDialogResult((DialogResult) ((Expected.Success) map).getValue());
                }
            } catch (Throwable th2) {
                expectedDialogResult = new ExpectedDialogResult(Error.INSTANCE.exceptionToError(th2));
            }
            this.$task.complete(expectedDialogResult);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C159271) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleOpenURL$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleOpenURL$1", m24904f = "IWebHandler.kt", m24905l = {C13449BR.hideSchedule}, m24906m = "invokeSuspend")
    public static final class C159281 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AMSAnyImplTask.Completable $task;
        final /* synthetic */ byte $type;
        final /* synthetic */ AMSURL $url;
        int label;
        final /* synthetic */ WebHandlerWrapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C159281(AMSAnyImplTask.Completable completable, WebHandlerWrapper webHandlerWrapper, AMSURL amsurl, byte b10, Continuation<? super C159281> continuation) {
            super(2, continuation);
            this.$task = completable;
            this.this$0 = webHandlerWrapper;
            this.$url = amsurl;
            this.$type = b10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C159281(this.$task, this.this$0, this.$url, this.$type, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            ExpectedAMSAnyImpl expectedAMSAnyImpl;
            IWebHandler.OpenURLType next;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    Expected.Companion companion = Expected.INSTANCE;
                    WebHandlerWrapper webHandlerWrapper = this.this$0;
                    AMSURL amsurl = this.$url;
                    byte b10 = this.$type;
                    Iterator<IWebHandler.OpenURLType> it = IWebHandler.OpenURLType.getEntries().iterator();
                    do {
                        if (!it.hasNext()) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        next = it.next();
                    } while (next.getValue() != b10);
                    IWebHandler webHandler = webHandlerWrapper.getWebHandler();
                    URL uRL$AMSKit_fullRelease = amsurl.toURL$AMSKit_fullRelease();
                    this.label = 1;
                    obj = webHandler.handleOpenUrl(uRL$AMSKit_fullRelease, next, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                Expected map = ExpectedKt.map((Expected) obj, new C15949h());
                if (map instanceof Expected.Failure) {
                    expectedAMSAnyImpl = new ExpectedAMSAnyImpl(Error.INSTANCE.exceptionToError(((Expected.Failure) map).getException()));
                } else {
                    if (!(map instanceof Expected.Success)) {
                        throw new C8537n();
                    }
                    expectedAMSAnyImpl = new ExpectedAMSAnyImpl((AMSAnyImpl) ((Expected.Success) map).getValue());
                }
            } catch (Throwable th2) {
                expectedAMSAnyImpl = new ExpectedAMSAnyImpl(Error.INSTANCE.exceptionToError(th2));
            }
            this.$task.complete(expectedAMSAnyImpl);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C159281) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$presentPrivacySplash$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$presentPrivacySplash$1", m24904f = "IWebHandler.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C159291 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $privacyIdentifier;
        final /* synthetic */ IPrivacyBundleTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C159291(String str, IPrivacyBundleTask.Completable completable, Continuation<? super C159291> continuation) {
            super(2, continuation);
            this.$privacyIdentifier = str;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebHandlerWrapper.this.new C159291(this.$privacyIdentifier, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            ExpectedIPrivacyBundle expectedIPrivacyBundle;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                IWebHandler webHandler = WebHandlerWrapper.this.getWebHandler();
                String str = this.$privacyIdentifier;
                this.label = 1;
                obj = webHandler.presentPrivacySplash(str, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            Expected.Companion companion = Expected.INSTANCE;
            try {
                Expected map = ExpectedKt.map(expected, new C15950i());
                if (map instanceof Expected.Failure) {
                    expectedIPrivacyBundle = new ExpectedIPrivacyBundle(Error.INSTANCE.exceptionToError(((Expected.Failure) map).getException()));
                } else {
                    if (!(map instanceof Expected.Success)) {
                        throw new C8537n();
                    }
                    expectedIPrivacyBundle = new ExpectedIPrivacyBundle((IPrivacyBundle) ((Expected.Success) map).getValue());
                }
            } catch (Throwable th2) {
                expectedIPrivacyBundle = new ExpectedIPrivacyBundle(Error.INSTANCE.exceptionToError(th2));
            }
            this.$task.complete(expectedIPrivacyBundle);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C159291) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final IPrivacyBundle invokeSuspend$lambda$2$lambda$1(IPrivacyBundle iPrivacyBundle) {
            return iPrivacyBundle;
        }
    }

    public WebHandlerWrapper(InterfaceC4052G scope, IWebHandler webHandler) {
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(webHandler, "webHandler");
        this.scope = scope;
        this.webHandler = webHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PurchaseTaskResult didFinishPurchaseWithResult$lambda$0(com.apple.mediaservices.amskit.bindings.PurchaseTaskResult purchaseTaskResult) {
        C19981l.m26522d(purchaseTaskResult);
        return PurchaseTaskResultKt.wrap(purchaseTaskResult);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public void didDismissController() {
        this.webHandler.didDismissController();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public void didEncodeNetworkRequest(HTTPRequest request) {
        C19981l.m26525g(request, "request");
        com.apple.mediaservices.amskit.network.HTTPRequest hTTPRequestDidEncodeNetworkRequest = this.webHandler.didEncodeNetworkRequest(HTTPRequestKt.wrap(request));
        if (hTTPRequestDidEncodeNetworkRequest != null) {
            AndroidWebViewUtils.reassignHTTPRequestReference(request, hTTPRequestDidEncodeNetworkRequest.getInternal());
        }
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public void didFinishPurchaseWithResult(ExpectedPurchaseTaskResult result) {
        C19981l.m26525g(result, "result");
        this.webHandler.didFinishPurchaseWithResult(ExpectedKt.map(result.toExpected(), new C15943b()));
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public AMSAnyImplTask didResolveWithResult(ExpectedAMSAnyMapImpl result) {
        C19981l.m26525g(result, "result");
        AMSAnyImplTask.Completable completableMake = AMSAnyImplTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C159241(result, this, completableMake, null));
        AMSAnyImplTask aMSAnyImplTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(aMSAnyImplTaskTakeTask, "takeTask(...)");
        return aMSAnyImplTaskTakeTask;
    }

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    public final IWebHandler getWebHandler() {
        return this.webHandler;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public AMSAnyImplTask handleAction(AMSAnyMapImpl action) {
        C19981l.m26525g(action, "action");
        AMSAnyImplTask.Completable completableMake = AMSAnyImplTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C159251(action, completableMake, null));
        AMSAnyImplTask aMSAnyImplTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(aMSAnyImplTaskTakeTask, "takeTask(...)");
        return aMSAnyImplTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public AuthenticateResultTask handleAuthenticateRequest(AuthenticateRequest request) {
        C19981l.m26525g(request, "request");
        AuthenticateResultTask.Completable completableMake = AuthenticateResultTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C159261(request, completableMake, null));
        AuthenticateResultTask authenticateResultTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(authenticateResultTaskTakeTask, "takeTask(...)");
        return authenticateResultTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public DialogResultTask handleDialogRequest(DialogRequest request) {
        C19981l.m26525g(request, "request");
        DialogResultTask.Completable completableMake = DialogResultTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C159271(request, completableMake, null));
        DialogResultTask dialogResultTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(dialogResultTaskTakeTask, "takeTask(...)");
        return dialogResultTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public AMSAnyImplTask handleOpenURL(AMSURL url, byte type) {
        C19981l.m26525g(url, "url");
        AMSAnyImplTask.Completable completableMake = AMSAnyImplTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C159281(completableMake, this, url, type, null));
        AMSAnyImplTask aMSAnyImplTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(aMSAnyImplTaskTakeTask, "takeTask(...)");
        return aMSAnyImplTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public UnitTask performSafeTransition() {
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        completableMake.complete(new ExpectedUnit(Unit.f64582a));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public IPrivacyBundleTask presentPrivacySplash(String privacyIdentifier) {
        C19981l.m26525g(privacyIdentifier, "privacyIdentifier");
        IPrivacyBundleTask.Completable completableMake = IPrivacyBundleTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C159291(privacyIdentifier, completableMake, null));
        IPrivacyBundleTask iPrivacyBundleTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(iPrivacyBundleTaskTakeTask, "takeTask(...)");
        return iPrivacyBundleTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public UnitTask resumeInUIContext() {
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        completableMake.complete(new ExpectedUnit(Unit.f64582a));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }
}
