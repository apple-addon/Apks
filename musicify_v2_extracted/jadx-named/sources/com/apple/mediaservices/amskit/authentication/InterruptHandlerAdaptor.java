package com.apple.mediaservices.amskit.authentication;

import ai.C8541r;
import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.bindings.DialogRequest;
import com.apple.mediaservices.amskit.bindings.DialogResultTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedDialogResult;
import com.apple.mediaservices.amskit.bindings.ExpectedUnit;
import com.apple.mediaservices.amskit.bindings.TaskKt;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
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
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;", "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandlerAdaptor;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "outer", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;)V", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "request", "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "handleDialog", "(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;)Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "url", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "handleOpenUrl", "(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "getOuter", "()Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class InterruptHandlerAdaptor extends IInterruptHandlerAdaptor {
    private final IInterruptHandler outer;
    private final InterfaceC4052G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.authentication.InterruptHandlerAdaptor$handleDialog$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.authentication.InterruptHandlerAdaptor$handleDialog$1", m24904f = "IAuthenticateHandler.kt", m24905l = {48}, m24906m = "invokeSuspend")
    public static final class C157631 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ DialogRequest $request;
        final /* synthetic */ DialogResultTask.Completable $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C157631(DialogRequest dialogRequest, DialogResultTask.Completable completable, Continuation<? super C157631> continuation) {
            super(2, continuation);
            this.$request = dialogRequest;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InterruptHandlerAdaptor.this.new C157631(this.$request, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                IInterruptHandler outer = InterruptHandlerAdaptor.this.getOuter();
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
            return ((C157631) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.authentication.InterruptHandlerAdaptor$handleOpenUrl$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.authentication.InterruptHandlerAdaptor$handleOpenUrl$1", m24904f = "IAuthenticateHandler.kt", m24905l = {59}, m24906m = "invokeSuspend")
    public static final class C157641 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ UnitTask.Completable $task;
        final /* synthetic */ AMSURL $url;
        int label;
        final /* synthetic */ InterruptHandlerAdaptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C157641(AMSURL amsurl, InterruptHandlerAdaptor interruptHandlerAdaptor, UnitTask.Completable completable, Continuation<? super C157641> continuation) {
            super(2, continuation);
            this.$url = amsurl;
            this.this$0 = interruptHandlerAdaptor;
            this.$task = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C157641(this.$url, this.this$0, this.$task, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.$url.deswizzle();
                IInterruptHandler outer = this.this$0.getOuter();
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
            return ((C157641) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    public InterruptHandlerAdaptor(InterfaceC4052G scope, IInterruptHandler outer) {
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(outer, "outer");
        this.scope = scope;
        this.outer = outer;
    }

    public final IInterruptHandler getOuter() {
        return this.outer;
    }

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.authentication.IInterruptHandlerAdaptor
    public DialogResultTask handleDialog(DialogRequest request) {
        C19981l.m26525g(request, "request");
        DialogResultTask.Completable completableMake = DialogResultTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C157631(request, completableMake, null));
        DialogResultTask dialogResultTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(dialogResultTaskTakeTask, "takeTask(...)");
        return dialogResultTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.authentication.IInterruptHandlerAdaptor
    public UnitTask handleOpenUrl(AMSURL url) {
        C19981l.m26525g(url, "url");
        UnitTask.Completable completableMake = UnitTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C157641(url, this, completableMake, null));
        UnitTask unitTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(unitTaskTakeTask, "takeTask(...)");
        return unitTaskTakeTask;
    }
}
