package com.apple.mediaservices.amskit.bindings;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a?\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m26487d2 = {"LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;", "completable", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "block", "launchCatching", "(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class TaskKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.TaskKt$launchCatching$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.TaskKt$launchCatching$1", m24904f = "Task.kt", m24905l = {75}, m24906m = "invokeSuspend")
    public static final class C158351 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Task.ICompletable $completable;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C158351(InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Task.ICompletable iCompletable, Continuation<? super C158351> continuation) {
            super(2, continuation);
            this.$block = interfaceC21237p;
            this.$completable = iCompletable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C158351 c158351 = new C158351(this.$block, this.$completable, continuation);
            c158351.L$0 = obj;
            return c158351;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v8 */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.L$0;
                    InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> interfaceC21237p = this.$block;
                    this.label = 1;
                    Object objInvoke = interfaceC21237p.invoke(interfaceC4052G, this);
                    this = objInvoke;
                    if (objInvoke == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    this = this;
                }
            } catch (Throwable th2) {
                this.$completable.completeError(Error.INSTANCE.exceptionToError(th2));
            }
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158351) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    public static final void launchCatching(InterfaceC4052G interfaceC4052G, Task.ICompletable completable, InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super Unit>, ? extends Object> block) {
        C19981l.m26525g(interfaceC4052G, "<this>");
        C19981l.m26525g(completable, "completable");
        C19981l.m26525g(block, "block");
        try {
            C4130u0.m6265i(interfaceC4052G.getCoroutineContext());
            C4101g.m6221c(interfaceC4052G, null, EnumC4056I.UNDISPATCHED, new C158351(block, completable, null), 1);
        } catch (Throwable th2) {
            completable.completeError(Error.INSTANCE.exceptionToError(th2));
        }
    }
}
