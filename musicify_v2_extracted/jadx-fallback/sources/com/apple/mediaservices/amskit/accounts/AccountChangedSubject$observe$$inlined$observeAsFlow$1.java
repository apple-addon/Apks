package com.apple.mediaservices.amskit.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LPj/t;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "", "<anonymous>", "(LPj/t;)V", "com/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1", f = "IAccountProvider.kt", l = {186}, m = "invokeSuspend")
public final class AccountChangedSubject$observe$$inlined$observeAsFlow$1 extends p150gi.i implements p308oi.p<Pj.t<? super com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ com.apple.mediaservices.amskit.accounts.AccountChangedSubject this$0;



    public AccountChangedSubject$observe$$inlined$observeAsFlow$1(kotlin.coroutines.Continuation r1, com.apple.mediaservices.amskit.accounts.AccountChangedSubject r2) {
            r0 = this;
            r0.this$0 = r2
            r2 = 2
            r0.<init>(r2, r1)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1 r0 = new com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject r1 = r1.this$0
            r0.<init>(r3, r1)
            r0.L$0 = r2
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Pj.t<? super com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1 r0 = (com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Pj.t<? super com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.t r1 = (Pj.t) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L39
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.L$0
            Pj.t r6 = (Pj.t) r6
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1$1 r1 = new com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1$1
            r1.<init>(r6)
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject r3 = r5.this$0
            com.apple.mediaservices.amskit.bindings.accounts.AccountChangedSubjectImpl r3 = r3.getAccountChangedSubjectImpl$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.accounts.ObserverToken r3 = r3.observe(r1)
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1$2 r4 = new com.apple.mediaservices.amskit.accounts.AccountChangedSubject$observe$$inlined$observeAsFlow$1$2
            r4.<init>(r3, r1)
            r5.label = r2
            java.lang.Object r5 = Pj.r.a(r6, r4, r5)
            if (r5 != r0) goto L39
            return r0
        L39:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
