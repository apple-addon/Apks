package com.apple.mediaservices.amskit.webcontainers;

import Nj.G;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.AMSAnyImplTask;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl;
import com.apple.mediaservices.amskit.bindings.TaskKt;
import com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.n;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "jsObject", "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "context", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "clientImplementation", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;)V", "self", "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "runActionAndroid", "(Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit", "()Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "getClientImplementation", "()Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class AndroidWebActionImpl extends AndroidWebAction {
    private final AMSKit amsKit;
    private final IWebAction clientImplementation;
    private final G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl$runActionAndroid$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl$runActionAndroid$1", f = "WebAction.kt", l = {66}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AMSAnyImplTask.Completable $task;
        final /* synthetic */ WebActionContext $wa;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WebActionContext webActionContext, AMSAnyImplTask.Completable completable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$wa = webActionContext;
            this.$task = completable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidWebActionImpl.this.new AnonymousClass1(this.$wa, this.$task, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                IWebAction clientImplementation = AndroidWebActionImpl.this.getClientImplementation();
                WebActionContext webActionContext = this.$wa;
                this.label = 1;
                obj = clientImplementation.runAction(webActionContext, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Expected expected = (Expected) obj;
            AMSAnyImplTask.Completable completable = this.$task;
            if (expected instanceof Expected.Success) {
                this.$task.complete(new ExpectedAMSAnyImpl(((AMSAny) ((Expected.Success) expected).getValue()).getInternal()));
                return Unit.f62964a;
            }
            if (!(expected instanceof Expected.Failure)) {
                throw new n();
            }
            completable.completeError(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException()));
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidWebActionImpl(AMSAnyMapImpl jsObject, com.apple.mediaservices.amskit.bindings.WebClientContext context, G scope, AMSKit amsKit, IWebAction clientImplementation) {
        super(jsObject, context);
        kotlin.jvm.internal.l.g(jsObject, "jsObject");
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(amsKit, "amsKit");
        kotlin.jvm.internal.l.g(clientImplementation, "clientImplementation");
        this.scope = scope;
        this.amsKit = amsKit;
        this.clientImplementation = clientImplementation;
    }

    public final AMSKit getAmsKit() {
        return this.amsKit;
    }

    public final IWebAction getClientImplementation() {
        return this.clientImplementation;
    }

    public final G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction
    public AMSAnyImplTask runActionAndroid(AndroidWebAction self) {
        kotlin.jvm.internal.l.g(self, "self");
        WebActionContext webActionContext = new WebActionContext(self, this.amsKit, this.scope);
        AMSAnyImplTask.Completable completableMake = AMSAnyImplTask.Completable.make();
        G g10 = this.scope;
        kotlin.jvm.internal.l.d(completableMake);
        TaskKt.launchCatching(g10, completableMake, new AnonymousClass1(webActionContext, completableMake, null));
        AMSAnyImplTask aMSAnyImplTaskTakeTask = completableMake.takeTask();
        kotlin.jvm.internal.l.f(aMSAnyImplTaskTakeTask, "takeTask(...)");
        return aMSAnyImplTaskTakeTask;
    }
}
