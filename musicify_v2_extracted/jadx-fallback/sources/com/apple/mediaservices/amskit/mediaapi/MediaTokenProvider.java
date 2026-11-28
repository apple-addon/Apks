package com.apple.mediaservices.amskit.mediaapi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;", "", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "load", "Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;", "profile", "", "profileVersion", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaTokenProvider {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider", f = "MediaTokenProvider.kt", l = {45, 51, 54}, m = "load")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.load(r0, r0, r0, r1)
                return r1
        }
    }

    public MediaTokenProvider(com.apple.mediaservices.amskit.AMSKit r2) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.amsKit = r2
            return
    }

    public static /* synthetic */ java.lang.Object load$default(com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider r0, java.lang.String r1, java.lang.String r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) throws com.apple.mediaservices.amskit.AMSException {
            r5 = r5 & 4
            if (r5 == 0) goto La
            com.apple.mediaservices.amskit.AMSKit r3 = r0.amsKit
            com.apple.mediaservices.amskit.AndroidBundleInfo r3 = r3.getBundleInfo()
        La:
            java.lang.Object r0 = r0.load(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.Object load(java.lang.String r11, java.lang.String r12, com.apple.mediaservices.amskit.AndroidBundleInfo r13, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.mediaapi.MediaToken> r14) throws com.apple.mediaservices.amskit.AMSException {
            r10 = this;
            boolean r0 = r14 instanceof com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r14
            com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider$load$1 r0 = (com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider$load$1 r0 = new com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider$load$1
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L60
            if (r2 == r5) goto L4c
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r10 = r0.L$0
            com.apple.mediaservices.amskit.bindings.MediaToken r10 = (com.apple.mediaservices.amskit.bindings.MediaToken) r10
            p020ai.r.b(r14)
            goto Ld9
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3b:
            java.lang.Object r10 = r0.L$1
            java.lang.AutoCloseable r10 = (java.lang.AutoCloseable) r10
            java.lang.Object r11 = r0.L$0
            com.apple.mediaservices.amskit.bindings.BagService r11 = (com.apple.mediaservices.amskit.bindings.BagService) r11
            p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L48
            goto Lbc
        L48:
            r0 = move-exception
            r11 = r0
            goto Lfc
        L4c:
            java.lang.Object r10 = r0.L$2
            com.apple.mediaservices.amskit.bindings.MediaTokenProvider r10 = (com.apple.mediaservices.amskit.bindings.MediaTokenProvider) r10
            java.lang.Object r11 = r0.L$1
            java.lang.AutoCloseable r11 = (java.lang.AutoCloseable) r11
            java.lang.Object r12 = r0.L$0
            com.apple.mediaservices.amskit.bindings.BagService r12 = (com.apple.mediaservices.amskit.bindings.BagService) r12
            p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L5c
            goto L99
        L5c:
            r0 = move-exception
            r10 = r0
            goto Lf9
        L60:
            p020ai.r.b(r14)
            com.apple.mediaservices.amskit.AMSKit r14 = r10.amsKit
            com.apple.mediaservices.amskit.bindings.Session r14 = r14.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r2 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r2 = r2.invoke(r13)
            com.apple.mediaservices.amskit.bindings.BagService r7 = new com.apple.mediaservices.amskit.bindings.BagService
            r7.<init>(r14, r11, r12, r2)
            com.apple.mediaservices.amskit.bindings.MediaTokenProvider r11 = com.apple.mediaservices.amskit.bindings.NetworkMediaTokenProvider.make(r14, r7)
            com.apple.mediaservices.amskit.accounts.AccountProvider r12 = new com.apple.mediaservices.amskit.accounts.AccountProvider     // Catch: java.lang.Throwable -> L5c
            com.apple.mediaservices.amskit.AMSKit r10 = r10.amsKit     // Catch: java.lang.Throwable -> L5c
            r12.<init>(r10)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r10 = r13.getIdentifier()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r13 = "getIdentifier(...)"
            kotlin.jvm.internal.l.f(r10, r13)     // Catch: java.lang.Throwable -> L5c
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L5c
            r0.L$1 = r11     // Catch: java.lang.Throwable -> L5c
            r0.L$2 = r11     // Catch: java.lang.Throwable -> L5c
            r0.label = r5     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r14 = r12.getLocalMediaAccount(r10, r0)     // Catch: java.lang.Throwable -> L5c
            if (r14 != r1) goto L97
            goto Ld7
        L97:
            r10 = r11
            r12 = r7
        L99:
            com.apple.mediaservices.amskit.bindings.Expected r14 = (com.apple.mediaservices.amskit.bindings.Expected) r14     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r13 = r14.getOrThrow()     // Catch: java.lang.Throwable -> L5c
            com.apple.mediaservices.amskit.accounts.MediaAccount r13 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r13     // Catch: java.lang.Throwable -> L5c
            if (r13 == 0) goto Le7
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r13 = r13.getInternal$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> L5c
            com.apple.mediaservices.amskit.bindings.MediaTokenTask r13 = r10.load(r13)     // Catch: java.lang.Throwable -> L5c
            r0.L$0 = r12     // Catch: java.lang.Throwable -> L5c
            r0.L$1 = r11     // Catch: java.lang.Throwable -> L5c
            r0.L$2 = r6     // Catch: java.lang.Throwable -> L5c
            r0.label = r4     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r14 = r13.await(r10, r0)     // Catch: java.lang.Throwable -> L5c
            if (r14 != r1) goto Lba
            goto Ld7
        Lba:
            r10 = r11
            r11 = r12
        Lbc:
            com.apple.mediaservices.amskit.bindings.Expected r14 = (com.apple.mediaservices.amskit.bindings.Expected) r14     // Catch: java.lang.Throwable -> L48
            java.lang.Object r12 = r14.getOrThrow()     // Catch: java.lang.Throwable -> L48
            com.apple.mediaservices.amskit.bindings.MediaToken r12 = (com.apple.mediaservices.amskit.bindings.MediaToken) r12     // Catch: java.lang.Throwable -> L48
            N5.b0.b(r10, r6)
            com.apple.mediaservices.amskit.bindings.MediaTokenRefreshPropertiesGuaranteedTask r10 = com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties.make(r11)
            r0.L$0 = r12
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r14 = r10.await(r6, r0)
            if (r14 != r1) goto Ld8
        Ld7:
            return r1
        Ld8:
            r10 = r12
        Ld9:
            com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties r14 = (com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties) r14
            com.apple.mediaservices.amskit.mediaapi.MediaToken r11 = new com.apple.mediaservices.amskit.mediaapi.MediaToken
            kotlin.jvm.internal.l.d(r10)
            kotlin.jvm.internal.l.d(r14)
            r11.<init>(r10, r14)
            return r11
        Le7:
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L5c
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.noAccount     // Catch: java.lang.Throwable -> L5c
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Accounts     // Catch: java.lang.Throwable -> L5c
            java.lang.String r3 = "no account found"
            r5 = 0
            r6 = 0
            r7 = 56
            r8 = 0
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L5c
            throw r0     // Catch: java.lang.Throwable -> L5c
        Lf9:
            r9 = r11
            r11 = r10
            r10 = r9
        Lfc:
            throw r11     // Catch: java.lang.Throwable -> Lfd
        Lfd:
            r0 = move-exception
            r12 = r0
            N5.b0.b(r10, r11)
            throw r12
    }
}
