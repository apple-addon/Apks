package com.apple.mediaservices.amskit.ratings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0087@¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/RatingsProviderTask;", "", "<init>", "()V", "getVideo", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/ratings/RatingsStorefront;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "storefront", "", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RatingsProviderTask {
    public static final com.apple.mediaservices.amskit.ratings.RatingsProviderTask INSTANCE = null;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ratings.RatingsProviderTask$getVideo$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.ratings.RatingsProviderTask", f = "RatingsProviderTask.kt", l = {87}, m = "getVideo")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.ratings.RatingsProviderTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.ratings.RatingsProviderTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.ratings.RatingsProviderTask.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.ratings.RatingsProviderTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.getVideo(r0, r0, r0, r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.ratings.RatingsProviderTask r0 = new com.apple.mediaservices.amskit.ratings.RatingsProviderTask
            r0.<init>()
            com.apple.mediaservices.amskit.ratings.RatingsProviderTask.INSTANCE = r0
            return
    }

    private RatingsProviderTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object getVideo(com.apple.mediaservices.amskit.AMSKit r5, com.apple.mediaservices.amskit.bag.BagService r6, java.lang.String r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.ratings.RatingsStorefront>> r8) {
            r4 = this;
            boolean r0 = r8 instanceof com.apple.mediaservices.amskit.ratings.RatingsProviderTask.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.mediaservices.amskit.ratings.RatingsProviderTask$getVideo$1 r0 = (com.apple.mediaservices.amskit.ratings.RatingsProviderTask.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.ratings.RatingsProviderTask$getVideo$1 r0 = new com.apple.mediaservices.amskit.ratings.RatingsProviderTask$getVideo$1
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L3b
            if (r1 != r2) goto L33
            java.lang.Object r5 = r0.L$1
            java.lang.AutoCloseable r5 = (java.lang.AutoCloseable) r5
            java.lang.Object r6 = r0.L$0
            java.lang.AutoCloseable r6 = (java.lang.AutoCloseable) r6
            p020ai.r.b(r4)     // Catch: java.lang.Throwable -> L30
            goto L6f
        L30:
            r4 = move-exception
            goto Lb6
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            p020ai.r.b(r4)
            com.apple.mediaservices.amskit.bindings.Session r4 = r5.getSessionOrThrow()
            java.lang.String r5 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl"
            kotlin.jvm.internal.l.e(r6, r5)
            com.apple.mediaservices.amskit.bag.BagServiceImpl r6 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r6
            com.apple.mediaservices.amskit.bindings.BagService r5 = r6.getBag()
            com.apple.mediaservices.amskit.bindings.StringView$Companion r6 = com.apple.mediaservices.amskit.bindings.StringView.Companion
            org.bytedeco.javacpp.BytePointer r6 = new org.bytedeco.javacpp.BytePointer
            r6.<init>(r7)
            com.apple.mediaservices.amskit.bindings.StringView r1 = new com.apple.mediaservices.amskit.bindings.StringView     // Catch: java.lang.Throwable -> Lb2
            int r7 = r7.length()     // Catch: java.lang.Throwable -> Lb2
            r1.<init>(r6, r7, r3)     // Catch: java.lang.Throwable -> Lb2
            com.apple.mediaservices.amskit.bindings.RatingsStorefrontTask r4 = com.apple.mediaservices.amskit.bindings.ratings.RatingsProviderTaskBindings.getVideo(r4, r5, r1)     // Catch: java.lang.Throwable -> Lb4
            r0.L$0 = r6     // Catch: java.lang.Throwable -> Lb4
            r0.L$1 = r1     // Catch: java.lang.Throwable -> Lb4
            r0.label = r2     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r4 = r4.await(r3, r0)     // Catch: java.lang.Throwable -> Lb4
            if (r4 != r8) goto L6e
            return r8
        L6e:
            r5 = r1
        L6f:
            com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4     // Catch: java.lang.Throwable -> L30
            N5.b0.b(r5, r3)     // Catch: java.lang.Throwable -> Lb2
            N5.b0.b(r6, r3)
            boolean r5 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r5 == 0) goto L9b
            com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4
            java.lang.Object r4 = r4.getValue()
            com.apple.mediaservices.amskit.bindings.RatingsStorefront r4 = (com.apple.mediaservices.amskit.bindings.RatingsStorefront) r4
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Throwable -> L94
            com.apple.mediaservices.amskit.ratings.RatingsStorefront r5 = com.apple.mediaservices.amskit.ratings.RatingsProviderTaskKt.access$toPublic(r4)     // Catch: java.lang.Throwable -> L94
            r4.close()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r4 = r4.success(r5)
            return r4
        L94:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> L96
        L96:
            r6 = move-exception
            N5.b0.b(r4, r5)
            throw r6
        L9b:
            boolean r5 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r5 == 0) goto Lac
            com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4
            com.apple.mediaservices.amskit.AMSException r4 = r4.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r4 = r5.failure(r4)
            return r4
        Lac:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        Lb2:
            r4 = move-exception
            goto Lbc
        Lb4:
            r4 = move-exception
            r5 = r1
        Lb6:
            throw r4     // Catch: java.lang.Throwable -> Lb7
        Lb7:
            r7 = move-exception
            N5.b0.b(r5, r4)     // Catch: java.lang.Throwable -> Lb2
            throw r7     // Catch: java.lang.Throwable -> Lb2
        Lbc:
            throw r4     // Catch: java.lang.Throwable -> Lbd
        Lbd:
            r5 = move-exception
            N5.b0.b(r6, r4)
            throw r5
    }
}
