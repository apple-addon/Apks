package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;", "Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;", "observe", "LQj/g;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountFlow;", "observeAsFlow", "(Loi/l;)LQj/g;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AccountProviderImplKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LPj/t;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "", "<anonymous>", "(LPj/t;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1", f = "AccountProviderImpl.kt", l = {186}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Pj.t<? super com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ p308oi.l<com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback, com.apple.mediaservices.amskit.bindings.accounts.ObserverToken> $observe;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
        public static final class C06241 implements p308oi.a<kotlin.Unit> {
            final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1$cb$1 $cb;
            final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.ObserverToken $token;

            public C06241(com.apple.mediaservices.amskit.bindings.accounts.ObserverToken r1, com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1$cb$1 r2) {
                    r0 = this;
                    r0.$token = r1
                    r0.$cb = r2
                    r0.<init>()
                    return
            }

            @Override // p308oi.a
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                    r0 = this;
                    r0.invoke2()
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                    r1 = this;
                    com.apple.mediaservices.amskit.bindings.accounts.ObserverToken r0 = r1.$token
                    r0.reset()
                    com.apple.mediaservices.amskit.bindings.accounts.ObserverToken r0 = r1.$token
                    r0.close()
                    com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1$cb$1 r1 = r1.$cb
                    r1.close()
                    return
            }
        }

        public AnonymousClass1(p308oi.l<? super com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback, com.apple.mediaservices.amskit.bindings.accounts.ObserverToken> r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt.AnonymousClass1> r2) {
                r0 = this;
                r0.$observe = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1 r0 = new com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1
                oi.l<com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback, com.apple.mediaservices.amskit.bindings.accounts.ObserverToken> r1 = r1.$observe
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Pj.t<? super com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt.AnonymousClass1) r0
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
                goto L37
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.L$0
                Pj.t r6 = (Pj.t) r6
                com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1$cb$1 r1 = new com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1$cb$1
                r1.<init>(r6)
                oi.l<com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback, com.apple.mediaservices.amskit.bindings.accounts.ObserverToken> r3 = r5.$observe
                java.lang.Object r3 = r3.invoke(r1)
                com.apple.mediaservices.amskit.bindings.accounts.ObserverToken r3 = (com.apple.mediaservices.amskit.bindings.accounts.ObserverToken) r3
                com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1$1 r4 = new com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1$1
                r4.<init>(r3, r1)
                r5.label = r2
                java.lang.Object r5 = Pj.r.a(r6, r4, r5)
                if (r5 != r0) goto L37
                return r0
            L37:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }

        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r4) {
                r3 = this;
                java.lang.Object r4 = r3.L$0
                Pj.t r4 = (Pj.t) r4
                com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1$cb$1 r0 = new com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1$cb$1
                r0.<init>(r4)
                oi.l<com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback, com.apple.mediaservices.amskit.bindings.accounts.ObserverToken> r1 = r3.$observe
                java.lang.Object r1 = r1.invoke(r0)
                com.apple.mediaservices.amskit.bindings.accounts.ObserverToken r1 = (com.apple.mediaservices.amskit.bindings.accounts.ObserverToken) r1
                com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1$1 r2 = new com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1$1
                r2.<init>(r1, r0)
                Pj.r.a(r4, r2, r3)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public static final Qj.InterfaceC1832g<com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent> observeAsFlow(p308oi.l<? super com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback, com.apple.mediaservices.amskit.bindings.accounts.ObserverToken> r2) {
            java.lang.String r0 = "observe"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1 r0 = new com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1
            r1 = 0
            r0.<init>(r2, r1)
            Qj.b r2 = com.apple.android.music.library3.Q0.h(r0)
            return r2
    }
}
