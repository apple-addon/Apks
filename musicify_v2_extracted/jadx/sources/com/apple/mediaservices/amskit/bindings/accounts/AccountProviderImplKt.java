package com.apple.mediaservices.amskit.bindings.accounts;

import Pj.t;
import Qj.InterfaceC1832g;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.accounts.AccountChangedSubject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;", "Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;", "observe", "LQj/g;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountFlow;", "observeAsFlow", "(Loi/l;)LQj/g;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AccountProviderImplKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LPj/t;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "", "<anonymous>", "(LPj/t;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1", f = "AccountProviderImpl.kt", l = {BR.imageAspectRatio}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<t<? super AccountChangedSubject.AccountChangedEvent>, Continuation<? super Unit>, Object> {
        final /* synthetic */ l<AccountProviderObserverCallback, ObserverToken> $observe;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = BR.hideTitle)
        public static final class C06241 implements p308oi.a<Unit> {
            final /* synthetic */ AccountProviderImplKt$observeAsFlow$1$cb$1 $cb;
            final /* synthetic */ ObserverToken $token;

            public C06241(ObserverToken observerToken, AccountProviderImplKt$observeAsFlow$1$cb$1 accountProviderImplKt$observeAsFlow$1$cb$1) {
                this.$token = observerToken;
                this.$cb = accountProviderImplKt$observeAsFlow$1$cb$1;
            }

            @Override // p308oi.a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f62964a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$token.reset();
                this.$token.close();
                this.$cb.close();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(l<? super AccountProviderObserverCallback, ObserverToken> lVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$observe = lVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$observe, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // p308oi.p
        public final Object invoke(t<? super AccountChangedSubject.AccountChangedEvent> tVar, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                t tVar = (t) this.L$0;
                AccountProviderImplKt$observeAsFlow$1$cb$1 accountProviderImplKt$observeAsFlow$1$cb$1 = new AccountProviderImplKt$observeAsFlow$1$cb$1(tVar);
                C06241 c06241 = new C06241(this.$observe.invoke(accountProviderImplKt$observeAsFlow$1$cb$1), accountProviderImplKt$observeAsFlow$1$cb$1);
                this.label = 1;
                if (Pj.r.a(tVar, c06241, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            t tVar = (t) this.L$0;
            AccountProviderImplKt$observeAsFlow$1$cb$1 accountProviderImplKt$observeAsFlow$1$cb$1 = new AccountProviderImplKt$observeAsFlow$1$cb$1(tVar);
            Pj.r.a(tVar, new C06241(this.$observe.invoke(accountProviderImplKt$observeAsFlow$1$cb$1), accountProviderImplKt$observeAsFlow$1$cb$1), this);
            return Unit.f62964a;
        }
    }

    public static final InterfaceC1832g<AccountChangedSubject.AccountChangedEvent> observeAsFlow(l<? super AccountProviderObserverCallback, ObserverToken> observe) {
        kotlin.jvm.internal.l.g(observe, "observe");
        return Q0.h(new AnonymousClass1(observe, null));
    }
}
