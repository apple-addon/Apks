package com.apple.mediaservices.amskit.network;

import Nj.G;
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
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0010\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerImpl;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "outer", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;)V", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "request", "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "handleDialog", "(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;)Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "handleAuthentication", "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "Lcom/apple/mediaservices/amskit/bindings/PageRequest;", "Lcom/apple/mediaservices/amskit/bindings/PageRequestResultTask;", "handlePageRequest", "(Lcom/apple/mediaservices/amskit/bindings/PageRequest;)Lcom/apple/mediaservices/amskit/bindings/PageRequestResultTask;", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "url", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "handleOpenUrl", "(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "getOuter", "()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class FinanceRequestHandlerImpl extends FinanceRequestHandlerAdaptor {
    private final FinanceRequestHandler outer;
    private final G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleAuthentication$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleAuthentication$1", f = "FinanceRequestHandler.kt", l = {84}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AuthenticateRequest $request;
        final /* synthetic */ AuthenticateResultTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AuthenticateRequest authenticateRequest, AuthenticateResultTask.Completable completable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$request = authenticateRequest;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinanceRequestHandlerImpl.this.new AnonymousClass1(this.$request, this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                FinanceRequestHandler outer = FinanceRequestHandlerImpl.this.getOuter();
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest authenticateRequest = new com.apple.mediaservices.amskit.authentication.AuthenticateRequest(this.$request);
                this.label = 1;
                obj = outer.handleAuthentication(authenticateRequest, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            this.$task.complete(new ExpectedAuthenticateResult(((AuthenticateResult) ((Expected) obj).getOrThrow()).getInternal()));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleDialog$1", f = "FinanceRequestHandler.kt", l = {72}, m = "invokeSuspend")
    public static final class C42431 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ DialogRequest $request;
        final /* synthetic */ DialogResultTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42431(DialogRequest dialogRequest, DialogResultTask.Completable completable, Continuation<? super C42431> continuation) {
            super(2, continuation);
            this.$request = dialogRequest;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinanceRequestHandlerImpl.this.new C42431(this.$request, this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                FinanceRequestHandler outer = FinanceRequestHandlerImpl.this.getOuter();
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest dialogRequest = new com.apple.mediaservices.amskit.dialoghandling.DialogRequest(this.$request);
                this.label = 1;
                obj = outer.handleDialog(dialogRequest, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            this.$task.complete(new ExpectedDialogResult(((DialogResult) ((Expected) obj).getOrThrow()).getInternal()));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42431) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleOpenUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleOpenUrl$1", f = "FinanceRequestHandler.kt", l = {110}, m = "invokeSuspend")
    public static final class C42441 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ UnitTask.Completable $task;
        final /* synthetic */ AMSURL $url;
        int label;
        final /* synthetic */ FinanceRequestHandlerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42441(AMSURL amsurl, FinanceRequestHandlerImpl financeRequestHandlerImpl, UnitTask.Completable completable, Continuation<? super C42441> continuation) {
            super(2, continuation);
            this.$url = amsurl;
            this.this$0 = financeRequestHandlerImpl;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42441(this.$url, this.this$0, this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                this.$url.deswizzle();
                FinanceRequestHandler outer = this.this$0.getOuter();
                URL uRL$AMSKit_fullRelease = this.$url.toURL$AMSKit_fullRelease();
                this.label = 1;
                obj = outer.handleOpenUrl(uRL$AMSKit_fullRelease, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            ((Expected) obj).getOrThrow();
            this.$task.complete(new ExpectedUnit());
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42441) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handlePageRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handlePageRequest$1", f = "FinanceRequestHandler.kt", l = {99}, m = "invokeSuspend")
    public static final class C42451 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ PageRequest $request;
        final /* synthetic */ PageRequestResultTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42451(PageRequest pageRequest, PageRequestResultTask.Completable completable, Continuation<? super C42451> continuation) {
            super(2, continuation);
            this.$request = pageRequest;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinanceRequestHandlerImpl.this.new C42451(this.$request, this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                FinanceRequestHandler outer = FinanceRequestHandlerImpl.this.getOuter();
                com.apple.mediaservices.amskit.presentation.PageRequest pageRequest = new com.apple.mediaservices.amskit.presentation.PageRequest(this.$request);
                this.label = 1;
                obj = outer.handlePageRequest(pageRequest, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            this.$task.complete(new ExpectedPageRequestResult(((PageRequestResult) ((Expected) obj).getOrThrow()).getInternal()));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42451) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinanceRequestHandlerImpl(AMSKit amsKit, G scope, FinanceRequestHandler outer) {
        super(amsKit);
        l.g(amsKit, "amsKit");
        l.g(scope, "scope");
        l.g(outer, "outer");
        this.scope = scope;
        this.outer = outer;
    }

    public final FinanceRequestHandler getOuter() {
        return this.outer;
    }

    public final G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor
    public AuthenticateResultTask handleAuthentication(AuthenticateRequest request) {
        l.g(request, "request");
        AuthenticateResultTask.Completable completableMake = AuthenticateResultTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new AnonymousClass1(request, completableMake, null));
        AuthenticateResultTask authenticateResultTaskTakeTask = completableMake.takeTask();
        l.f(authenticateResultTaskTakeTask, "takeTask(...)");
        return authenticateResultTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor, com.apple.mediaservices.amskit.network.IHandlerAdaptor
    public DialogResultTask handleDialog(DialogRequest request) {
        l.g(request, "request");
        DialogResultTask.Completable completableMake = DialogResultTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42431(request, completableMake, null));
        DialogResultTask dialogResultTaskTakeTask = completableMake.takeTask();
        l.f(dialogResultTaskTakeTask, "takeTask(...)");
        return dialogResultTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor, com.apple.mediaservices.amskit.network.IHandlerAdaptor
    public UnitTask handleOpenUrl(AMSURL url) {
        l.g(url, "url");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42441(url, this, completableMake, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        l.f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor
    public PageRequestResultTask handlePageRequest(PageRequest request) {
        l.g(request, "request");
        PageRequestResultTask.Completable completableMake = PageRequestResultTask.Completable.make();
        G g10 = this.scope;
        l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new C42451(request, completableMake, null));
        PageRequestResultTask pageRequestResultTaskTakeTask = completableMake.takeTask();
        l.f(pageRequestResultTaskTakeTask, "takeTask(...)");
        return pageRequestResultTaskTakeTask;
    }
}
