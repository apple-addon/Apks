package com.apple.mediaservices.amskit.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aR\u0010\t\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0018\b\u0004\u0010\u0005\u001a\u0012\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u001e\b\u0004\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001H\u0080H¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Lkotlin/Function1;", "Ljava/util/concurrent/CancellationException;", "Lkotlin/coroutines/cancellation/CancellationException;", "", "onCancel", "Lkotlin/coroutines/Continuation;", "", "nonCancellableTask", "launchWithCancellationListener", "(Loi/l;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AsyncUtilsKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n"}, d2 = {"T", "LNj/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2", f = "AsyncUtils.kt", l = {33}, m = "invokeSuspend")
    public static final class AnonymousClass2<T> extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super T>, java.lang.Object> {
        final /* synthetic */ p308oi.l<kotlin.coroutines.Continuation<? super T>, java.lang.Object> $nonCancellableTask;
        final /* synthetic */ p308oi.l<java.util.concurrent.CancellationException, kotlin.Unit> $onCancel;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @p150gi.e(c = "com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2$1", f = "AsyncUtils.kt", l = {27}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ p308oi.l<java.util.concurrent.CancellationException, kotlin.Unit> $onCancel;
            int label;

            public AnonymousClass1(p308oi.l<? super java.util.concurrent.CancellationException, kotlin.Unit> r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.utils.AsyncUtilsKt.AnonymousClass2.AnonymousClass1> r2) {
                    r0 = this;
                    r0.$onCancel = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2$1 r1 = new com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2$1
                    oi.l<java.util.concurrent.CancellationException, kotlin.Unit> r0 = r0.$onCancel
                    r1.<init>(r0, r2)
                    return r1
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2$1 r0 = (com.apple.mediaservices.amskit.utils.AsyncUtilsKt.AnonymousClass2.AnonymousClass1) r0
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
                    if (r1 == r2) goto L11
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L11:
                    p020ai.r.b(r4)     // Catch: java.util.concurrent.CancellationException -> L15
                    goto L23
                L15:
                    r4 = move-exception
                    goto L29
                L17:
                    p020ai.r.b(r4)
                    r3.label = r2     // Catch: java.util.concurrent.CancellationException -> L15
                    fi.a r4 = Nj.S.a(r3)     // Catch: java.util.concurrent.CancellationException -> L15
                    if (r4 != r0) goto L23
                    return r0
                L23:
                    ai.h r4 = new ai.h     // Catch: java.util.concurrent.CancellationException -> L15
                    r4.<init>()     // Catch: java.util.concurrent.CancellationException -> L15
                    throw r4     // Catch: java.util.concurrent.CancellationException -> L15
                L29:
                    oi.l<java.util.concurrent.CancellationException, kotlin.Unit> r3 = r3.$onCancel
                    r3.invoke(r4)
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }

            public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r1) {
                    r0 = this;
                    Nj.S.a(r0)     // Catch: java.util.concurrent.CancellationException -> L9
                    ai.h r1 = new ai.h     // Catch: java.util.concurrent.CancellationException -> L9
                    r1.<init>()     // Catch: java.util.concurrent.CancellationException -> L9
                    throw r1     // Catch: java.util.concurrent.CancellationException -> L9
                L9:
                    r1 = move-exception
                    oi.l<java.util.concurrent.CancellationException, kotlin.Unit> r0 = r0.$onCancel
                    r0.invoke(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public AnonymousClass2(p308oi.l<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r1, p308oi.l<? super java.util.concurrent.CancellationException, kotlin.Unit> r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.utils.AsyncUtilsKt.AnonymousClass2> r3) {
                r0 = this;
                r0.$nonCancellableTask = r1
                r0.$onCancel = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                kotlin.jvm.internal.l.l()
                r0 = 0
                throw r0
        }

        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super T> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2 r0 = (com.apple.mediaservices.amskit.utils.AsyncUtilsKt.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, java.lang.Object r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L1c
                if (r1 != r2) goto L14
                java.lang.Object r7 = r7.L$0
                Nj.r0 r7 = (Nj.InterfaceC1721r0) r7
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L12
                goto L40
            L12:
                r8 = move-exception
                goto L50
            L14:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1c:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.L$0
                Nj.G r8 = (Nj.G) r8
                Nj.I r1 = Nj.I.UNDISPATCHED     // Catch: java.lang.Throwable -> L4e
                com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2$1 r4 = new com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2$1     // Catch: java.lang.Throwable -> L4e
                oi.l<java.util.concurrent.CancellationException, kotlin.Unit> r5 = r7.$onCancel     // Catch: java.lang.Throwable -> L4e
                r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L4e
                Nj.J0 r8 = Nj.C1699g.c(r8, r3, r1, r4, r2)     // Catch: java.lang.Throwable -> L4e
                oi.l<kotlin.coroutines.Continuation<? super T>, java.lang.Object> r1 = r7.$nonCancellableTask     // Catch: java.lang.Throwable -> L49
                r7.L$0 = r8     // Catch: java.lang.Throwable -> L49
                r7.label = r2     // Catch: java.lang.Throwable -> L49
                java.lang.Object r7 = r1.invoke(r7)     // Catch: java.lang.Throwable -> L49
                if (r7 != r0) goto L3d
                return r0
            L3d:
                r6 = r8
                r8 = r7
                r7 = r6
            L40:
                if (r7 != 0) goto L43
                return r8
            L43:
                java.util.concurrent.CancellationException r7 = new java.util.concurrent.CancellationException
                kotlin.jvm.internal.l.l()
                throw r3
            L49:
                r7 = move-exception
                r6 = r8
                r8 = r7
                r7 = r6
                goto L50
            L4e:
                r8 = move-exception
                r7 = r3
            L50:
                if (r7 == 0) goto L58
                java.util.concurrent.CancellationException r7 = new java.util.concurrent.CancellationException
                kotlin.jvm.internal.l.l()
                throw r3
            L58:
                throw r8
        }

        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r5) {
                r4 = this;
                java.lang.Object r5 = r4.L$0
                Nj.G r5 = (Nj.G) r5
                r0 = 0
                Nj.I r1 = Nj.I.UNDISPATCHED     // Catch: java.lang.Throwable -> L20
                com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2$1 r2 = new com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2$1     // Catch: java.lang.Throwable -> L20
                oi.l<java.util.concurrent.CancellationException, kotlin.Unit> r3 = r4.$onCancel     // Catch: java.lang.Throwable -> L20
                r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L20
                r3 = 1
                Nj.J0 r5 = Nj.C1699g.c(r5, r0, r1, r2, r3)     // Catch: java.lang.Throwable -> L20
                oi.l<kotlin.coroutines.Continuation<? super T>, java.lang.Object> r1 = r4.$nonCancellableTask     // Catch: java.lang.Throwable -> L1e
                r1.invoke(r4)     // Catch: java.lang.Throwable -> L1e
                java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
                kotlin.jvm.internal.l.l()
                throw r0
            L1e:
                r4 = move-exception
                goto L22
            L20:
                r4 = move-exception
                r5 = r0
            L22:
                if (r5 == 0) goto L2a
                java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
                kotlin.jvm.internal.l.l()
                throw r0
            L2a:
                throw r4
        }
    }

    public static final <T> java.lang.Object launchWithCancellationListener(p308oi.l<? super java.util.concurrent.CancellationException, kotlin.Unit> r0, p308oi.l<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r1, kotlin.coroutines.Continuation<? super T> r2) {
            kotlin.jvm.internal.l.l()
            r0 = 0
            throw r0
    }
}
