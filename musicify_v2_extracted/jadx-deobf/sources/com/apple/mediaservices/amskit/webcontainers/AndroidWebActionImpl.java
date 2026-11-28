package com.apple.mediaservices.amskit.webcontainers;

import ai.C8537n;
import ai.C8541r;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.AMSAnyImplTask;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl;
import com.apple.mediaservices.amskit.bindings.TaskKt;
import com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "jsObject", "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "context", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "clientImplementation", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;)V", "self", "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "runActionAndroid", "(Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit", "()Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "getClientImplementation", "()Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final class AndroidWebActionImpl extends AndroidWebAction {
    private final AMSKit amsKit;
    private final IWebAction clientImplementation;
    private final InterfaceC4052G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl$runActionAndroid$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl$runActionAndroid$1", m24904f = "WebAction.kt", m24905l = {66}, m24906m = "invokeSuspend")
    public static final class C159141 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ AMSAnyImplTask.Completable $task;
        final /* synthetic */ WebActionContext $wa;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C159141(WebActionContext webActionContext, AMSAnyImplTask.Completable completable, Continuation<? super C159141> continuation) {
            super(2, continuation);
            this.$wa = webActionContext;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidWebActionImpl.this.new C159141(this.$wa, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                IWebAction clientImplementation = AndroidWebActionImpl.this.getClientImplementation();
                WebActionContext webActionContext = this.$wa;
                this.label = 1;
                obj = clientImplementation.runAction(webActionContext, this);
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
            AMSAnyImplTask.Completable completable = this.$task;
            if (expected instanceof Expected.Success) {
                this.$task.complete(new ExpectedAMSAnyImpl(((AMSAny) ((Expected.Success) expected).getValue()).getInternal()));
                return Unit.f64582a;
            }
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            completable.completeError(Error.INSTANCE.exceptionToError(((Expected.Failure) expected).getException()));
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C159141) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidWebActionImpl(AMSAnyMapImpl jsObject, com.apple.mediaservices.amskit.bindings.WebClientContext context, InterfaceC4052G scope, AMSKit amsKit, IWebAction clientImplementation) {
        super(jsObject, context);
        C19981l.m26525g(jsObject, "jsObject");
        C19981l.m26525g(context, "context");
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(clientImplementation, "clientImplementation");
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

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction
    public AMSAnyImplTask runActionAndroid(AndroidWebAction self) {
        C19981l.m26525g(self, "self");
        WebActionContext webActionContext = new WebActionContext(self, this.amsKit, this.scope);
        AMSAnyImplTask.Completable completableMake = AMSAnyImplTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C159141(webActionContext, completableMake, null));
        AMSAnyImplTask aMSAnyImplTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(aMSAnyImplTaskTakeTask, "takeTask(...)");
        return aMSAnyImplTaskTakeTask;
    }
}
