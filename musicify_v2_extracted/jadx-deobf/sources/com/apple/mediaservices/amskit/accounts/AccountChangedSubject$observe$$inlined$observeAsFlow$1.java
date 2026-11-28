package com.apple.mediaservices.amskit.accounts;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl;
import com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback;
import com.apple.mediaservices.amskit.bindings.accounts.ObserverToken;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p190Ij.C2430b;
import p334Pj.C4692r;
import p334Pj.InterfaceC4694t;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"LPj/t;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "", "<anonymous>", "(LPj/t;)V", "com/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1", m24904f = "IAccountProvider.kt", m24905l = {C13449BR.imageAspectRatio}, m24906m = "invokeSuspend")
public final class AccountChangedSubject$observe$$inlined$observeAsFlow$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super AccountChangedSubject.AccountChangedEvent>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AccountChangedSubject this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountChangedSubject$observe$$inlined$observeAsFlow$1(Continuation continuation, AccountChangedSubject accountChangedSubject) {
        super(2, continuation);
        this.this$0 = accountChangedSubject;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AccountChangedSubject$observe$$inlined$observeAsFlow$1 accountChangedSubject$observe$$inlined$observeAsFlow$1 = new AccountChangedSubject$observe$$inlined$observeAsFlow$1(continuation, this.this$0);
        accountChangedSubject$observe$$inlined$observeAsFlow$1.L$0 = obj;
        return accountChangedSubject$observe$$inlined$observeAsFlow$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1$1, com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            final InterfaceC4694t interfaceC4694t = (InterfaceC4694t) this.L$0;
            final ?? r10 = new AccountProviderObserverCallback() { // from class: com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1.1
                @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback
                public void call(String accountIdentifier, AccountProviderImpl.AccountChangedMetadata accountChangedMetadata) {
                    AccountChangedMetadata.Type type;
                    C19981l.m26525g(accountIdentifier, "accountIdentifier");
                    C19981l.m26525g(accountChangedMetadata, "accountChangedMetadata");
                    int iType = accountChangedMetadata.type();
                    if (iType == 0) {
                        type = AccountChangedMetadata.Type.Added;
                    } else if (iType == 1) {
                        type = AccountChangedMetadata.Type.Modified;
                    } else {
                        if (iType != 2) {
                            throw new IllegalStateException(("unknown AccountChangedMetadata enum value of " + iType).toString());
                        }
                        type = AccountChangedMetadata.Type.Removed;
                    }
                    C2430b.m3835i(interfaceC4694t, new AccountChangedSubject.AccountChangedEvent(accountIdentifier, new AccountChangedMetadata(type, new AccountIdentity(accountChangedMetadata.identity()))));
                }
            };
            final ObserverToken observerTokenObserve = this.this$0.getAccountChangedSubjectImpl().observe(r10);
            InterfaceC21222a<Unit> interfaceC21222a = new InterfaceC21222a<Unit>() { // from class: com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1.2
                @Override // p803oi.InterfaceC21222a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f64582a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    observerTokenObserve.reset();
                    observerTokenObserve.close();
                    close();
                }
            };
            this.label = 1;
            if (C4692r.m6982a(interfaceC4694t, interfaceC21222a, this) == enumC18475a) {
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

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4694t<? super AccountChangedSubject.AccountChangedEvent> interfaceC4694t, Continuation<? super Unit> continuation) {
        return ((AccountChangedSubject$observe$$inlined$observeAsFlow$1) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
    }
}
