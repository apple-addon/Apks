package com.apple.mediaservices.amskit.accounts;

import Ij.b;
import Pj.t;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl;
import com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback;
import com.apple.mediaservices.amskit.bindings.accounts.ObserverToken;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LPj/t;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "", "<anonymous>", "(LPj/t;)V", "com/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1", f = "IAccountProvider.kt", l = {BR.imageAspectRatio}, m = "invokeSuspend")
public final class AccountChangedSubject$observe$$inlined$observeAsFlow$1 extends i implements p<t<? super AccountChangedSubject.AccountChangedEvent>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AccountChangedSubject this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountChangedSubject$observe$$inlined$observeAsFlow$1(Continuation continuation, AccountChangedSubject accountChangedSubject) {
        super(2, continuation);
        this.this$0 = accountChangedSubject;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AccountChangedSubject$observe$$inlined$observeAsFlow$1 accountChangedSubject$observe$$inlined$observeAsFlow$1 = new AccountChangedSubject$observe$$inlined$observeAsFlow$1(continuation, this.this$0);
        accountChangedSubject$observe$$inlined$observeAsFlow$1.L$0 = obj;
        return accountChangedSubject$observe$$inlined$observeAsFlow$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1$1, com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            r.b(obj);
            final t tVar = (t) this.L$0;
            final ?? r10 = new AccountProviderObserverCallback() { // from class: com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1.1
                @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback
                public void call(String accountIdentifier, AccountProviderImpl.AccountChangedMetadata accountChangedMetadata) {
                    AccountChangedMetadata.Type type;
                    l.g(accountIdentifier, "accountIdentifier");
                    l.g(accountChangedMetadata, "accountChangedMetadata");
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
                    b.i(tVar, new AccountChangedSubject.AccountChangedEvent(accountIdentifier, new AccountChangedMetadata(type, new AccountIdentity(accountChangedMetadata.identity()))));
                }
            };
            final ObserverToken observerTokenObserve = this.this$0.getAccountChangedSubjectImpl().observe(r10);
            p308oi.a<Unit> aVar2 = new p308oi.a<Unit>() { // from class: com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1.2
                @Override // p308oi.a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f62964a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    observerTokenObserve.reset();
                    observerTokenObserve.close();
                    close();
                }
            };
            this.label = 1;
            if (Pj.r.a(tVar, aVar2, this) == aVar) {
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

    @Override // p308oi.p
    public final Object invoke(t<? super AccountChangedSubject.AccountChangedEvent> tVar, Continuation<? super Unit> continuation) {
        return ((AccountChangedSubject$observe$$inlined$observeAsFlow$1) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
    }
}
