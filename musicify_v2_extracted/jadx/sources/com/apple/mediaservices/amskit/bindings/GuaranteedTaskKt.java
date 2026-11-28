package com.apple.mediaservices.amskit.bindings;

import Nj.C1699g;
import Nj.G;
import Nj.I;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a?\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/GuaranteedTask$ICompletable;", "completable", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "block", "launchCatching", "(LNj/G;Lcom/apple/mediaservices/amskit/bindings/GuaranteedTask$ICompletable;Loi/p;)V", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GuaranteedTaskKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.GuaranteedTaskKt$launchCatching$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.GuaranteedTaskKt$launchCatching$1", f = "GuaranteedTask.kt", l = {51}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ p<G, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ GuaranteedTask.ICompletable $completable;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(p<? super G, ? super Continuation<? super Unit>, ? extends Object> pVar, GuaranteedTask.ICompletable iCompletable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$block = pVar;
            this.$completable = iCompletable;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, this.$completable, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v14 */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    G g10 = (G) this.L$0;
                    p<G, Continuation<? super Unit>, Object> pVar = this.$block;
                    this.label = 1;
                    Object objInvoke = pVar.invoke(g10, this);
                    this = objInvoke;
                    if (objInvoke == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                    this = this;
                }
            } catch (Throwable th2) {
                Class<?> enclosingClass = this.$completable.getClass().getEnclosingClass();
                IllegalStateException illegalStateException = new IllegalStateException("Exception during ".concat(enclosingClass != null ? enclosingClass.getSimpleName() : this.$completable.getClass().getSimpleName()), th2);
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                if (defaultUncaughtExceptionHandler == null) {
                    throw illegalStateException;
                }
                defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), illegalStateException);
            }
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    public static final void launchCatching(G g10, GuaranteedTask.ICompletable completable, p<? super G, ? super Continuation<? super Unit>, ? extends Object> block) {
        l.g(g10, "<this>");
        l.g(completable, "completable");
        l.g(block, "block");
        C1699g.c(g10, null, I.UNDISPATCHED, new AnonymousClass1(block, completable, null), 1);
    }
}
