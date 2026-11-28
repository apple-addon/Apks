package com.apple.mediaservices.amskit.ageassurance;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;", "activity", "Landroid/app/Activity;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "bag", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetAgeSignalsTask {
    public static final com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask INSTANCE = null;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask", f = "GetAgeSignalsTask.kt", l = {35, 60}, m = "perform")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                r6.result = r7
                int r7 = r6.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r7 = r7 | r0
                r6.label = r7
                com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask r0 = r6.this$0
                r3 = 0
                r4 = 0
                r1 = 0
                r2 = 0
                r5 = r6
                java.lang.Object r6 = r0.perform(r1, r2, r3, r4, r5)
                return r6
        }
    }

    static {
            com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask r0 = new com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask
            r0.<init>()
            com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask.INSTANCE = r0
            return
    }

    private GetAgeSignalsTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.ageassurance.AgeSignals a(com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r0, com.apple.mediaservices.amskit.bindings.AgeSignalsOptional r1) {
            com.apple.mediaservices.amskit.ageassurance.AgeSignals r0 = perform$lambda$2$lambda$1(r0, r1)
            return r0
    }

    private static final com.apple.mediaservices.amskit.ageassurance.AgeSignals perform$lambda$2$lambda$1(com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r2, com.apple.mediaservices.amskit.bindings.AgeSignalsOptional r3) {
            boolean r0 = r3.has_value()
            if (r0 == 0) goto L16
            com.apple.mediaservices.amskit.ageassurance.AgeSignals$Companion r0 = com.apple.mediaservices.amskit.ageassurance.AgeSignals.Companion
            com.apple.mediaservices.amskit.bindings.AgeSignals r3 = r3.get()
            java.lang.String r1 = "get(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            com.apple.mediaservices.amskit.ageassurance.AgeSignals r2 = r0.fromNative(r3, r2)
            return r2
        L16:
            r2 = 0
            return r2
    }

    public final java.lang.Object perform(android.app.Activity r8, com.apple.mediaservices.amskit.AMSKit r9, com.apple.mediaservices.amskit.accounts.MediaAccount r10, com.apple.mediaservices.amskit.bag.BagService r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.ageassurance.AgeSignals>> r12) {
            r7 = this;
            boolean r0 = r12 instanceof com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask$perform$1 r0 = (com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask$perform$1 r0 = new com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask$perform$1
            r0.<init>(r7, r12)
        L18:
            java.lang.Object r7 = r0.result
            fi.a r12 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L53
            if (r1 == r3) goto L40
            if (r1 != r2) goto L38
            java.lang.Object r8 = r0.L$1
            java.lang.AutoCloseable r8 = (java.lang.AutoCloseable) r8
            java.lang.Object r9 = r0.L$0
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r9 = (com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals) r9
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L34
            goto Lf2
        L34:
            r0 = move-exception
            r7 = r0
            goto L108
        L38:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L40:
            java.lang.Object r8 = r0.L$2
            r11 = r8
            com.apple.mediaservices.amskit.bag.BagService r11 = (com.apple.mediaservices.amskit.bag.BagService) r11
            java.lang.Object r8 = r0.L$1
            r10 = r8
            com.apple.mediaservices.amskit.accounts.MediaAccount r10 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r10
            java.lang.Object r8 = r0.L$0
            r9 = r8
            com.apple.mediaservices.amskit.AMSKit r9 = (com.apple.mediaservices.amskit.AMSKit) r9
            p020ai.r.b(r7)
            goto L6a
        L53:
            p020ai.r.b(r7)
            com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider r7 = r9.getExternalAgeSignalsProvider()
            r0.L$0 = r9
            r0.L$1 = r10
            r0.L$2 = r11
            r0.label = r3
            java.lang.Object r7 = r7.getAgeSignals(r8, r0)
            if (r7 != r12) goto L6a
            goto Led
        L6a:
            com.apple.mediaservices.amskit.bindings.Expected r7 = (com.apple.mediaservices.amskit.bindings.Expected) r7
            boolean r8 = r7 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r8 == 0) goto L10f
            com.apple.mediaservices.amskit.bindings.Expected$Success r7 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r7
            java.lang.Object r7 = r7.getValue()
            com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult r7 = (com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult) r7
            boolean r8 = r7 instanceof com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.Shared
            if (r8 == 0) goto L8c
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$Shared r7 = (com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.Shared) r7
            com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r8 = r7.getSignals()
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r7 = r7.getGoogleSignals()
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r8, r7)
            goto Lb8
        L8c:
            boolean r8 = r7 instanceof com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.NotShared
            if (r8 == 0) goto L9c
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$NotShared r7 = (com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult.NotShared) r7
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r7 = r7.getGoogleSignals()
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r4, r7)
            goto Lb8
        L9c:
            com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult$NoAgeSignals r8 = com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult.NoAgeSignals.INSTANCE
            boolean r8 = kotlin.jvm.internal.l.c(r7, r8)
            if (r8 != 0) goto Lb3
            com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult$PlayServicesUnavailable r8 = com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult.PlayServicesUnavailable.INSTANCE
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto Lad
            goto Lb3
        Lad:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
        Lb3:
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r4, r4)
        Lb8:
            java.lang.Object r7 = r1.component1()
            com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r7 = (com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals) r7
            java.lang.Object r8 = r1.component2()
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r8 = (com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals) r8
            com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional r7 = com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsNativeKt.toNativeExternalSignals(r7)
            com.apple.mediaservices.amskit.bindings.Session r9 = r9.getSessionOrThrow()     // Catch: java.lang.Throwable -> L103
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r10 = r10.getInternal$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> L103
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl"
            kotlin.jvm.internal.l.e(r11, r1)     // Catch: java.lang.Throwable -> L103
            com.apple.mediaservices.amskit.bag.BagServiceImpl r11 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r11     // Catch: java.lang.Throwable -> L103
            com.apple.mediaservices.amskit.bindings.BagService r11 = r11.getBag()     // Catch: java.lang.Throwable -> L103
            com.apple.mediaservices.amskit.bindings.AgeSignalsOptionalTask r9 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.performGetAgeSignalsTask(r9, r10, r11, r7)     // Catch: java.lang.Throwable -> L103
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L103
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L103
            r0.L$2 = r4     // Catch: java.lang.Throwable -> L103
            r0.label = r2     // Catch: java.lang.Throwable -> L103
            java.lang.Object r9 = r9.await(r4, r0)     // Catch: java.lang.Throwable -> L103
            if (r9 != r12) goto Lee
        Led:
            return r12
        Lee:
            r6 = r8
            r8 = r7
            r7 = r9
            r9 = r6
        Lf2:
            com.apple.mediaservices.amskit.bindings.Expected r7 = (com.apple.mediaservices.amskit.bindings.Expected) r7     // Catch: java.lang.Throwable -> L34
            Fj.n r10 = new Fj.n     // Catch: java.lang.Throwable -> L34
            r11 = 8
            r10.<init>(r9, r11)     // Catch: java.lang.Throwable -> L34
            com.apple.mediaservices.amskit.bindings.Expected r7 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r7, r10)     // Catch: java.lang.Throwable -> L34
            N5.b0.b(r8, r4)
            return r7
        L103:
            r0 = move-exception
            r8 = r0
            r6 = r8
            r8 = r7
            r7 = r6
        L108:
            throw r7     // Catch: java.lang.Throwable -> L109
        L109:
            r0 = move-exception
            r9 = r0
            N5.b0.b(r8, r7)
            throw r9
        L10f:
            boolean r8 = r7 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r8 == 0) goto L12c
            com.apple.mediaservices.amskit.bindings.Expected$Failure r7 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r7
            com.apple.mediaservices.amskit.AMSException r4 = r7.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r7 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance r1 = com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.ExternalAgeSignalsProviderFailed
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            r5 = 0
            java.lang.String r2 = "Getting external age signals failed"
            java.lang.String r3 = ""
            r0.<init>(r1, r2, r3, r4, r5)
            com.apple.mediaservices.amskit.bindings.Expected r7 = r7.failure(r0)
            return r7
        L12c:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
    }
}
