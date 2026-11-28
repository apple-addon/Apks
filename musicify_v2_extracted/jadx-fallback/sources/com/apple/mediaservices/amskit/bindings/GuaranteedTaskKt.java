package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a?\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/GuaranteedTask$ICompletable;", "completable", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "block", "launchCatching", "(LNj/G;Lcom/apple/mediaservices/amskit/bindings/GuaranteedTask$ICompletable;Loi/p;)V", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GuaranteedTaskKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.GuaranteedTaskKt$launchCatching$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.GuaranteedTaskKt$launchCatching$1", f = "GuaranteedTask.kt", l = {51}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $block;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.GuaranteedTask.ICompletable $completable;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        public AnonymousClass1(p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, com.apple.mediaservices.amskit.bindings.GuaranteedTask.ICompletable r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.GuaranteedTaskKt.AnonymousClass1> r3) {
                r0 = this;
                r0.$block = r1
                r0.$completable = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.GuaranteedTaskKt$launchCatching$1 r0 = new com.apple.mediaservices.amskit.bindings.GuaranteedTaskKt$launchCatching$1
                oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r2.$block
                com.apple.mediaservices.amskit.bindings.GuaranteedTask$ICompletable r2 = r2.$completable
                r0.<init>(r1, r2, r4)
                r0.L$0 = r3
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.GuaranteedTaskKt$launchCatching$1 r0 = (com.apple.mediaservices.amskit.bindings.GuaranteedTaskKt.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r4)     // Catch: java.lang.Throwable -> Ld
                goto L5c
            Ld:
                r4 = move-exception
                goto L29
            Lf:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L17:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.L$0
                Nj.G r4 = (Nj.G) r4
                oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r3.$block     // Catch: java.lang.Throwable -> Ld
                r3.label = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r3 = r1.invoke(r4, r3)     // Catch: java.lang.Throwable -> Ld
                if (r3 != r0) goto L5c
                return r0
            L29:
                com.apple.mediaservices.amskit.bindings.GuaranteedTask$ICompletable r0 = r3.$completable
                java.lang.Class r0 = r0.getClass()
                java.lang.Class r0 = r0.getEnclosingClass()
                if (r0 == 0) goto L3a
                java.lang.String r3 = r0.getSimpleName()
                goto L44
            L3a:
                com.apple.mediaservices.amskit.bindings.GuaranteedTask$ICompletable r3 = r3.$completable
                java.lang.Class r3 = r3.getClass()
                java.lang.String r3 = r3.getSimpleName()
            L44:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "Exception during "
                java.lang.String r3 = r1.concat(r3)
                r0.<init>(r3, r4)
                java.lang.Thread$UncaughtExceptionHandler r3 = java.lang.Thread.getDefaultUncaughtExceptionHandler()
                if (r3 == 0) goto L5f
                java.lang.Thread r4 = java.lang.Thread.currentThread()
                r3.uncaughtException(r4, r0)
            L5c:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L5f:
                throw r0
        }
    }

    public static final void launchCatching(Nj.G r3, com.apple.mediaservices.amskit.bindings.GuaranteedTask.ICompletable r4, p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "completable"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r5, r0)
            Nj.I r0 = Nj.I.UNDISPATCHED
            com.apple.mediaservices.amskit.bindings.GuaranteedTaskKt$launchCatching$1 r1 = new com.apple.mediaservices.amskit.bindings.GuaranteedTaskKt$launchCatching$1
            r2 = 0
            r1.<init>(r5, r4, r2)
            r4 = 1
            Nj.C1699g.c(r3, r2, r0, r1, r4)
            return
    }
}
