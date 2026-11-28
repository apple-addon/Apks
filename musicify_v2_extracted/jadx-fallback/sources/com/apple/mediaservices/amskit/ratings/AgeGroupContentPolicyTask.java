package com.apple.mediaservices.amskit.ratings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\b0\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicy;", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyResult;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Options", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AgeGroupContentPolicyTask {
    public static final com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;", "", "native", "Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;)V", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {
        public static final com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask.Options.Companion Companion = null;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        private final com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyTaskOptions f16native;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options$Companion;", "", "<init>", "()V", "build", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "mediaType", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask.Options build(com.apple.mediaservices.amskit.accounts.MediaAccount r1, com.apple.mediaservices.amskit.bag.BagService r2, com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyMediaType r3) {
                    r0 = this;
                    java.lang.String r0 = "account"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "bagService"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "mediaType"
                    kotlin.jvm.internal.l.g(r3, r0)
                    com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyTaskOptionsBuilder r0 = new com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyTaskOptionsBuilder
                    com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1 = r1.getInternal$AMSKit_fullRelease()
                    com.apple.mediaservices.amskit.bag.BagServiceImpl r2 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r2
                    com.apple.mediaservices.amskit.bindings.BagService r2 = r2.getBag()
                    byte r3 = r3.getNative$AMSKit_fullRelease()
                    r0.<init>(r1, r2, r3)
                    com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask$Options r1 = new com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask$Options
                    com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyTaskOptions r0 = r0.build()
                    java.lang.String r2 = "build(...)"
                    kotlin.jvm.internal.l.f(r0, r2)
                    r1.<init>(r0)
                    return r1
            }
        }

        static {
                com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask$Options$Companion r0 = new com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask$Options$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask.Options.Companion = r0
                return
        }

        public Options(com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyTaskOptions r2) {
                r1 = this;
                java.lang.String r0 = "native"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f16native = r2
                return
        }

        public final com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyTaskOptions getNative$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyTaskOptions r0 = r0.f16native
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask", f = "AgeGroupContentPolicyTask.kt", l = {82}, m = "perform")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.perform(r0, r0, r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask r0 = new com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask
            r0.<init>()
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask.INSTANCE = r0
            return
    }

    private AgeGroupContentPolicyTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r5, com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask.Options r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<java.util.List<com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy>>> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask$perform$1 r0 = (com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask$perform$1 r0 = new com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTask$perform$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L48
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            com.apple.mediaservices.amskit.bindings.Session r4 = r5.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyTaskOptions r5 = r6.getNative$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyResultTask r4 = com.apple.mediaservices.amskit.bindings.ratings.AgeGroupContentPolicyTaskBindings.perform(r4, r5)
            r0.label = r2
            r5 = 0
            java.lang.Object r4 = r4.await(r5, r0)
            if (r4 != r7) goto L48
            return r7
        L48:
            com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
            boolean r5 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r5 == 0) goto L9e
            com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4
            java.lang.Object r4 = r4.getValue()
            com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyResult r4 = (com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyResult) r4
            long r5 = r4.size()     // Catch: java.lang.Throwable -> L8c
            ui.i r5 = p425ui.j.o(r5)     // Catch: java.lang.Throwable -> L8c
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L8c
            r7 = 10
            int r7 = p042bi.p.A(r5, r7)     // Catch: java.lang.Throwable -> L8c
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L8c
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L8c
        L6d:
            r7 = r5
            ui.h r7 = (p425ui.h) r7     // Catch: java.lang.Throwable -> L8c
            boolean r7 = r7.f76989c     // Catch: java.lang.Throwable -> L8c
            if (r7 == 0) goto L8e
            r7 = r5
            bi.E r7 = (p042bi.E) r7     // Catch: java.lang.Throwable -> L8c
            long r0 = r7.a()     // Catch: java.lang.Throwable -> L8c
            com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicy r7 = r4.get(r0)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.l.f(r7, r0)     // Catch: java.lang.Throwable -> L8c
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy r7 = com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicyTaskKt.access$toPublic(r7)     // Catch: java.lang.Throwable -> L8c
            r6.add(r7)     // Catch: java.lang.Throwable -> L8c
            goto L6d
        L8c:
            r5 = move-exception
            goto L98
        L8e:
            r4.close()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r4 = r4.success(r6)
            return r4
        L98:
            throw r5     // Catch: java.lang.Throwable -> L99
        L99:
            r6 = move-exception
            N5.b0.b(r4, r5)
            throw r6
        L9e:
            boolean r5 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r5 == 0) goto Laf
            com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4
            com.apple.mediaservices.amskit.AMSException r4 = r4.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r4 = r5.failure(r4)
            return r4
        Laf:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
    }
}
