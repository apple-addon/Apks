package com.apple.mediaservices.amskit.network;

import ai.C8541r;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.bindings.AuthenticateRequest;
import com.apple.mediaservices.amskit.bindings.AuthenticateResultTask;
import com.apple.mediaservices.amskit.bindings.DialogRequest;
import com.apple.mediaservices.amskit.bindings.DialogResultTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedAuthenticateResult;
import com.apple.mediaservices.amskit.bindings.ExpectedDialogResult;
import com.apple.mediaservices.amskit.bindings.ExpectedPageRequestResult;
import com.apple.mediaservices.amskit.bindings.ExpectedUnit;
import com.apple.mediaservices.amskit.bindings.PageRequest;
import com.apple.mediaservices.amskit.bindings.PageRequestResultTask;
import com.apple.mediaservices.amskit.bindings.TaskKt;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amskit.presentation.PageRequestResult;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0010\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerImpl;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "outer", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;)V", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "request", "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "handleDialog", "(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;)Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "handleAuthentication", "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "Lcom/apple/mediaservices/amskit/bindings/PageRequest;", "Lcom/apple/mediaservices/amskit/bindings/PageRequestResultTask;", "handlePageRequest", "(Lcom/apple/mediaservices/amskit/bindings/PageRequest;)Lcom/apple/mediaservices/amskit/bindings/PageRequestResultTask;", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "url", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "handleOpenUrl", "(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "getOuter", "()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class FinanceRequestHandlerImpl extends FinanceRequestHandlerAdaptor {
    private final FinanceRequestHandler outer;
    private final InterfaceC4052G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleAuthentication$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleAuthentication$1", m24904f = "FinanceRequestHandler.kt", m24905l = {84}, m24906m = "invokeSuspend")
    public static final class C158801 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AuthenticateRequest $request;
        final /* synthetic */ AuthenticateResultTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158801(AuthenticateRequest authenticateRequest, AuthenticateResultTask.Completable completable, Continuation<? super C158801> continuation) {
            super(2, continuation);
            this.$request = authenticateRequest;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinanceRequestHandlerImpl.this.new C158801(this.$request, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                FinanceRequestHandler outer = FinanceRequestHandlerImpl.this.getOuter();
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest authenticateRequest = new com.apple.mediaservices.amskit.authentication.AuthenticateRequest(this.$request);
                this.label = 1;
                obj = outer.handleAuthentication(authenticateRequest, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            this.$task.complete(new ExpectedAuthenticateResult(((AuthenticateResult) ((Expected) obj).getOrThrow()).getInternal()));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158801) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleDialog$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleDialog$1", m24904f = "FinanceRequestHandler.kt", m24905l = {72}, m24906m = "invokeSuspend")
    public static final class C158811 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ DialogRequest $request;
        final /* synthetic */ DialogResultTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158811(DialogRequest dialogRequest, DialogResultTask.Completable completable, Continuation<? super C158811> continuation) {
            super(2, continuation);
            this.$request = dialogRequest;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinanceRequestHandlerImpl.this.new C158811(this.$request, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                FinanceRequestHandler outer = FinanceRequestHandlerImpl.this.getOuter();
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest dialogRequest = new com.apple.mediaservices.amskit.dialoghandling.DialogRequest(this.$request);
                this.label = 1;
                obj = outer.handleDialog(dialogRequest, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            this.$task.complete(new ExpectedDialogResult(((DialogResult) ((Expected) obj).getOrThrow()).getInternal()));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158811) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleOpenUrl$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleOpenUrl$1", m24904f = "FinanceRequestHandler.kt", m24905l = {110}, m24906m = "invokeSuspend")
    public static final class C158821 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ UnitTask.Completable $task;
        final /* synthetic */ AMSURL $url;
        int label;
        final /* synthetic */ FinanceRequestHandlerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158821(AMSURL amsurl, FinanceRequestHandlerImpl financeRequestHandlerImpl, UnitTask.Completable completable, Continuation<? super C158821> continuation) {
            super(2, continuation);
            this.$url = amsurl;
            this.this$0 = financeRequestHandlerImpl;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C158821(this.$url, this.this$0, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.$url.deswizzle();
                FinanceRequestHandler outer = this.this$0.getOuter();
                URL uRL$AMSKit_fullRelease = this.$url.toURL$AMSKit_fullRelease();
                this.label = 1;
                obj = outer.handleOpenUrl(uRL$AMSKit_fullRelease, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            ((Expected) obj).getOrThrow();
            this.$task.complete(new ExpectedUnit());
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158821) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handlePageRequest$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handlePageRequest$1", m24904f = "FinanceRequestHandler.kt", m24905l = {99}, m24906m = "invokeSuspend")
    public static final class C158831 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ PageRequest $request;
        final /* synthetic */ PageRequestResultTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158831(PageRequest pageRequest, PageRequestResultTask.Completable completable, Continuation<? super C158831> continuation) {
            super(2, continuation);
            this.$request = pageRequest;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinanceRequestHandlerImpl.this.new C158831(this.$request, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                FinanceRequestHandler outer = FinanceRequestHandlerImpl.this.getOuter();
                com.apple.mediaservices.amskit.presentation.PageRequest pageRequest = new com.apple.mediaservices.amskit.presentation.PageRequest(this.$request);
                this.label = 1;
                obj = outer.handlePageRequest(pageRequest, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            this.$task.complete(new ExpectedPageRequestResult(((PageRequestResult) ((Expected) obj).getOrThrow()).getInternal()));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158831) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinanceRequestHandlerImpl(AMSKit amsKit, InterfaceC4052G scope, FinanceRequestHandler outer) {
        super(amsKit);
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(outer, "outer");
        this.scope = scope;
        this.outer = outer;
    }

    public final FinanceRequestHandler getOuter() {
        return this.outer;
    }

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor
    public AuthenticateResultTask handleAuthentication(AuthenticateRequest request) {
        C19981l.m26525g(request, "request");
        AuthenticateResultTask.Completable completableMake = AuthenticateResultTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158801(request, completableMake, null));
        AuthenticateResultTask authenticateResultTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(authenticateResultTaskTakeTask, "takeTask(...)");
        return authenticateResultTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor, com.apple.mediaservices.amskit.network.IHandlerAdaptor
    public DialogResultTask handleDialog(DialogRequest request) {
        C19981l.m26525g(request, "request");
        DialogResultTask.Completable completableMake = DialogResultTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158811(request, completableMake, null));
        DialogResultTask dialogResultTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(dialogResultTaskTakeTask, "takeTask(...)");
        return dialogResultTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor, com.apple.mediaservices.amskit.network.IHandlerAdaptor
    public UnitTask handleOpenUrl(AMSURL url) {
        C19981l.m26525g(url, "url");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158821(url, this, completableMake, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor
    public PageRequestResultTask handlePageRequest(PageRequest request) {
        C19981l.m26525g(request, "request");
        PageRequestResultTask.Completable completableMake = PageRequestResultTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C158831(request, completableMake, null));
        PageRequestResultTask pageRequestResultTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(pageRequestResultTaskTakeTask, "takeTask(...)");
        return pageRequestResultTaskTakeTask;
    }
}
