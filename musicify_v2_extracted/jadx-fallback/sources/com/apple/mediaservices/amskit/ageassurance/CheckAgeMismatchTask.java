package com.apple.mediaservices.amskit.ageassurance;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0087@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "activity", "Landroid/app/Activity;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bag", "Lcom/apple/mediaservices/amskit/bag/BagService;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "handler", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CheckAgeMismatchTask {
    public static final com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask INSTANCE = null;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask$perform$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amskit/bindings/Expected;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask$perform$2", f = "CheckAgeMismatchTask.kt", l = {41, 72}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.MediaAccount $account;
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.apple.mediaservices.amskit.AMSKit $amsKit;
        final /* synthetic */ com.apple.mediaservices.amskit.bag.BagService $bag;
        final /* synthetic */ com.apple.mediaservices.amskit.network.FinanceRequestHandler $handler;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        int label;

        public AnonymousClass2(com.apple.mediaservices.amskit.AMSKit r1, android.app.Activity r2, com.apple.mediaservices.amskit.network.FinanceRequestHandler r3, com.apple.mediaservices.amskit.accounts.MediaAccount r4, com.apple.mediaservices.amskit.bag.BagService r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask.AnonymousClass2> r6) {
                r0 = this;
                r0.$amsKit = r1
                r0.$activity = r2
                r0.$handler = r3
                r0.$account = r4
                r0.$bag = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask$perform$2 r0 = new com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask$perform$2
                com.apple.mediaservices.amskit.AMSKit r1 = r7.$amsKit
                android.app.Activity r2 = r7.$activity
                com.apple.mediaservices.amskit.network.FinanceRequestHandler r3 = r7.$handler
                com.apple.mediaservices.amskit.accounts.MediaAccount r4 = r7.$account
                com.apple.mediaservices.amskit.bag.BagService r5 = r7.$bag
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                r0.L$0 = r8
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask$perform$2 r0 = (com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2f
                if (r1 == r3) goto L27
                if (r1 != r2) goto L1f
                java.lang.Object r0 = r9.L$1
                r1 = r0
                java.lang.AutoCloseable r1 = (java.lang.AutoCloseable) r1
                java.lang.Object r9 = r9.L$0
                java.lang.AutoCloseable r9 = (java.lang.AutoCloseable) r9
                p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L1b
                goto Lb8
            L1b:
                r0 = move-exception
                r10 = r0
                goto Lcb
            L1f:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L27:
                java.lang.Object r1 = r9.L$0
                Nj.G r1 = (Nj.G) r1
                p020ai.r.b(r10)
                goto L4a
            L2f:
                p020ai.r.b(r10)
                java.lang.Object r10 = r9.L$0
                r1 = r10
                Nj.G r1 = (Nj.G) r1
                com.apple.mediaservices.amskit.AMSKit r10 = r9.$amsKit
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider r10 = r10.getExternalAgeSignalsProvider()
                android.app.Activity r5 = r9.$activity
                r9.L$0 = r1
                r9.label = r3
                java.lang.Object r10 = r10.getAgeSignals(r5, r9)
                if (r10 != r0) goto L4a
                goto Lb3
            L4a:
                com.apple.mediaservices.amskit.bindings.Expected r10 = (com.apple.mediaservices.amskit.bindings.Expected) r10
                boolean r3 = r10 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r3 == 0) goto Lfe
                com.apple.mediaservices.amskit.bindings.Expected$Success r10 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r10
                java.lang.Object r10 = r10.getValue()
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult r10 = (com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult) r10
                boolean r3 = r10 instanceof com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.Shared
                if (r3 == 0) goto Lda
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$Shared r10 = (com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.Shared) r10
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r10 = r10.getSignals()
                com.apple.mediaservices.amskit.network.FinanceRequestHandler r3 = r9.$handler
                com.apple.mediaservices.amskit.AMSKit r5 = r9.$amsKit
                Xj.c r6 = Nj.Y.f13596a
                Xj.b r6 = Xj.b.f26480b
                ei.e r1 = r1.getCoroutineContext()
                ei.e r1 = r1.plus(r6)
                Nj.F r6 = new Nj.F
                java.lang.String r7 = "CheckAgeMismatchTask"
                r6.<init>(r7)
                Uj.d r7 = new Uj.d
                ei.e r1 = r1.plus(r6)
                r7.<init>(r1)
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r1 = com.apple.mediaservices.amskit.network.IHandlerAdaptorKt.wrap(r3, r5, r7)
                com.apple.mediaservices.amskit.AMSKit r3 = r9.$amsKit
                com.apple.mediaservices.amskit.accounts.MediaAccount r5 = r9.$account
                com.apple.mediaservices.amskit.bag.BagService r6 = r9.$bag
                com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional r10 = com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsNativeKt.toNativeExternalSignals(r10)     // Catch: java.lang.Throwable -> Ld1
                com.apple.mediaservices.amskit.bindings.Session r3 = r3.getSessionOrThrow()     // Catch: java.lang.Throwable -> Lc5
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r5 = r5.getInternal$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> Lc5
                java.lang.String r7 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl"
                kotlin.jvm.internal.l.e(r6, r7)     // Catch: java.lang.Throwable -> Lc5
                com.apple.mediaservices.amskit.bag.BagServiceImpl r6 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r6     // Catch: java.lang.Throwable -> Lc5
                com.apple.mediaservices.amskit.bindings.BagService r6 = r6.getBag()     // Catch: java.lang.Throwable -> Lc5
                com.apple.mediaservices.amskit.bindings.UnitTask r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.performCheckAgeMismatchTask(r3, r5, r6, r1, r10)     // Catch: java.lang.Throwable -> Lc5
                r9.L$0 = r1     // Catch: java.lang.Throwable -> Lc5
                r9.L$1 = r10     // Catch: java.lang.Throwable -> Lc5
                r9.label = r2     // Catch: java.lang.Throwable -> Lc5
                java.lang.Object r9 = r3.await(r4, r9)     // Catch: java.lang.Throwable -> Lc5
                if (r9 != r0) goto Lb4
            Lb3:
                return r0
            Lb4:
                r8 = r10
                r10 = r9
                r9 = r1
                r1 = r8
            Lb8:
                com.apple.mediaservices.amskit.bindings.Expected r10 = (com.apple.mediaservices.amskit.bindings.Expected) r10     // Catch: java.lang.Throwable -> L1b
                N5.b0.b(r1, r4)     // Catch: java.lang.Throwable -> Lc1
                N5.b0.b(r9, r4)
                return r10
            Lc1:
                r0 = move-exception
                r10 = r0
                r1 = r9
                goto Ld3
            Lc5:
                r0 = move-exception
                r9 = r0
                r8 = r10
                r10 = r9
                r9 = r1
                r1 = r8
            Lcb:
                throw r10     // Catch: java.lang.Throwable -> Lcc
            Lcc:
                r0 = move-exception
                N5.b0.b(r1, r10)     // Catch: java.lang.Throwable -> Lc1
                throw r0     // Catch: java.lang.Throwable -> Lc1
            Ld1:
                r0 = move-exception
                r10 = r0
            Ld3:
                throw r10     // Catch: java.lang.Throwable -> Ld4
            Ld4:
                r0 = move-exception
                r9 = r0
                N5.b0.b(r1, r10)
                throw r9
            Lda:
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult$NoAgeSignals r9 = com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult.NoAgeSignals.INSTANCE
                boolean r9 = kotlin.jvm.internal.l.c(r10, r9)
                if (r9 != 0) goto Lf5
                com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult$PlayServicesUnavailable r9 = com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult.PlayServicesUnavailable.INSTANCE
                boolean r9 = kotlin.jvm.internal.l.c(r10, r9)
                if (r9 != 0) goto Lf5
                boolean r9 = r10 instanceof com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.NotShared
                if (r9 == 0) goto Lef
                goto Lf5
            Lef:
                ai.n r9 = new ai.n
                r9.<init>()
                throw r9
            Lf5:
                com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                kotlin.Unit r10 = kotlin.Unit.f62964a
                com.apple.mediaservices.amskit.bindings.Expected r9 = r9.success(r10)
                return r9
            Lfe:
                boolean r9 = r10 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r9 == 0) goto L11b
                com.apple.mediaservices.amskit.bindings.Expected$Failure r10 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r10
                com.apple.mediaservices.amskit.AMSException r4 = r10.getException()
                com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance r1 = com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.ExternalAgeSignalsProviderFailed
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                r5 = 0
                java.lang.String r2 = "Getting external age signals failed"
                java.lang.String r3 = ""
                r0.<init>(r1, r2, r3, r4, r5)
                com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
                return r9
            L11b:
                ai.n r9 = new ai.n
                r9.<init>()
                throw r9
        }
    }

    static {
            com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask r0 = new com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask
            r0.<init>()
            com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask.INSTANCE = r0
            return
    }

    private CheckAgeMismatchTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object perform(android.app.Activity r8, com.apple.mediaservices.amskit.AMSKit r9, com.apple.mediaservices.amskit.bag.BagService r10, com.apple.mediaservices.amskit.accounts.MediaAccount r11, com.apple.mediaservices.amskit.network.FinanceRequestHandler r12, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r13) {
            r7 = this;
            com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask$perform$2 r0 = new com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask$perform$2
            r6 = 0
            r2 = r8
            r1 = r9
            r5 = r10
            r4 = r11
            r3 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.lang.Object r7 = Nj.H.e(r0, r13)
            return r7
    }
}
