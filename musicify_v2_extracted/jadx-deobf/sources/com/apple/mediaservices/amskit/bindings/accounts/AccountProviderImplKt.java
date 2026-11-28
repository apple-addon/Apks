package com.apple.mediaservices.amskit.bindings.accounts;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.accounts.AccountChangedSubject;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p334Pj.C4692r;
import p334Pj.InterfaceC4694t;
import p355Qj.InterfaceC4864g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, m26487d2 = {"Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;", "Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;", "observe", "LQj/g;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountFlow;", "observeAsFlow", "(Loi/l;)LQj/g;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountProviderImplKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LPj/t;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "", "<anonymous>", "(LPj/t;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1", m24904f = "AccountProviderImpl.kt", m24905l = {C13449BR.imageAspectRatio}, m24906m = "invokeSuspend")
    public static final class C158401 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super AccountChangedSubject.AccountChangedEvent>, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC21233l<AccountProviderObserverCallback, ObserverToken> $observe;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = C13449BR.hideTitle)
        public static final class AnonymousClass1 implements InterfaceC21222a<Unit> {
            final /* synthetic */ AccountProviderImplKt$observeAsFlow$1$cb$1 $cb;
            final /* synthetic */ ObserverToken $token;

            public AnonymousClass1(ObserverToken observerToken, AccountProviderImplKt$observeAsFlow$1$cb$1 accountProviderImplKt$observeAsFlow$1$cb$1) {
                this.$token = observerToken;
                this.$cb = accountProviderImplKt$observeAsFlow$1$cb$1;
            }

            @Override // p803oi.InterfaceC21222a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f64582a;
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
        public C158401(InterfaceC21233l<? super AccountProviderObserverCallback, ObserverToken> interfaceC21233l, Continuation<? super C158401> continuation) {
            super(2, continuation);
            this.$observe = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C158401 c158401 = new C158401(this.$observe, continuation);
            c158401.L$0 = obj;
            return c158401;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4694t<? super AccountChangedSubject.AccountChangedEvent> interfaceC4694t, Continuation<? super Unit> continuation) {
            return ((C158401) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4694t interfaceC4694t = (InterfaceC4694t) this.L$0;
                AccountProviderImplKt$observeAsFlow$1$cb$1 accountProviderImplKt$observeAsFlow$1$cb$1 = new AccountProviderImplKt$observeAsFlow$1$cb$1(interfaceC4694t);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$observe.invoke(accountProviderImplKt$observeAsFlow$1$cb$1), accountProviderImplKt$observeAsFlow$1$cb$1);
                this.label = 1;
                if (C4692r.m6982a(interfaceC4694t, anonymousClass1, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            InterfaceC4694t interfaceC4694t = (InterfaceC4694t) this.L$0;
            AccountProviderImplKt$observeAsFlow$1$cb$1 accountProviderImplKt$observeAsFlow$1$cb$1 = new AccountProviderImplKt$observeAsFlow$1$cb$1(interfaceC4694t);
            C4692r.m6982a(interfaceC4694t, new AnonymousClass1(this.$observe.invoke(accountProviderImplKt$observeAsFlow$1$cb$1), accountProviderImplKt$observeAsFlow$1$cb$1), this);
            return Unit.f64582a;
        }
    }

    public static final InterfaceC4864g<AccountChangedSubject.AccountChangedEvent> observeAsFlow(InterfaceC21233l<? super AccountProviderObserverCallback, ObserverToken> observe) {
        C19981l.m26525g(observe, "observe");
        return C12947Q0.m16678h(new C158401(observe, null));
    }
}
