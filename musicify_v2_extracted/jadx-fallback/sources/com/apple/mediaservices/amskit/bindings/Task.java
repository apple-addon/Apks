package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0087@¢\u0006\u0002\u0010\bJ \u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0087@¢\u0006\u0002\u0010\bJ\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0007J\u001c\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000eH$¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Task;", "T", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "await", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "keepAlive", "(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitNullable", "blockingWait", "fromContinuation", "", "continuation", "Lkotlin/coroutines/Continuation;", "Lcom/apple/mediaservices/amskit/bindings/NativeExpected;", "ICompletable", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Task<T> extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;", "", "completeError", "", "error", "Lcom/apple/mediaservices/amskit/bindings/Error;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ICompletable {
        void completeError(com.apple.mediaservices.amskit.bindings.Error r1);
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.Task$await$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.Task", f = "Task.kt", l = {29}, m = "await")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.Task<T> this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.Task<T> r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Task.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.bindings.Task<T> r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.await(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.Task$blockingWait$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amskit/bindings/Expected;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.Task$blockingWait$1", f = "Task.kt", l = {51}, m = "invokeSuspend")
    public static final class C42271 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<T>>, java.lang.Object> {
        final /* synthetic */ org.bytedeco.javacpp.Pointer $keepAlive;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.Task<T> this$0;

        public C42271(com.apple.mediaservices.amskit.bindings.Task<T> r1, org.bytedeco.javacpp.Pointer r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Task.C42271> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$keepAlive = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.Task$blockingWait$1 r2 = new com.apple.mediaservices.amskit.bindings.Task$blockingWait$1
                com.apple.mediaservices.amskit.bindings.Task<T> r0 = r1.this$0
                org.bytedeco.javacpp.Pointer r1 = r1.$keepAlive
                r2.<init>(r0, r1, r3)
                return r2
        }

        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<T>> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.Task$blockingWait$1 r0 = (com.apple.mediaservices.amskit.bindings.Task.C42271) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.bindings.Task<T> r4 = r3.this$0
                org.bytedeco.javacpp.Pointer r1 = r3.$keepAlive
                r3.label = r2
                java.lang.Object r3 = r4.await(r1, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                return r3
        }
    }

    public Task() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object await(org.bytedeco.javacpp.Pointer r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<T>> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amskit.bindings.Task.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amskit.bindings.Task$await$1 r0 = (com.apple.mediaservices.amskit.bindings.Task.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.bindings.Task$await$1 r0 = new com.apple.mediaservices.amskit.bindings.Task$await$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            org.bytedeco.javacpp.Pointer r5 = (org.bytedeco.javacpp.Pointer) r5
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L2b
            goto L4f
        L2b:
            r6 = move-exception
            goto L5e
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            p020ai.r.b(r6)
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L2b
            r0.label = r3     // Catch: java.lang.Throwable -> L2b
            ei.g r6 = new ei.g     // Catch: java.lang.Throwable -> L2b
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)     // Catch: java.lang.Throwable -> L2b
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L2b
            r4.fromContinuation(r6)     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r6 = r6.a()     // Catch: java.lang.Throwable -> L2b
            if (r6 != r1) goto L4f
            return r1
        L4f:
            com.apple.mediaservices.amskit.bindings.NativeExpected r6 = (com.apple.mediaservices.amskit.bindings.NativeExpected) r6     // Catch: java.lang.Throwable -> L2b
            com.apple.mediaservices.amskit.bindings.Expected r6 = r6.toExpected()     // Catch: java.lang.Throwable -> L2b
            java.lang.ref.Reference.reachabilityFence(r4)
            if (r5 == 0) goto L5d
            java.lang.ref.Reference.reachabilityFence(r5)
        L5d:
            return r6
        L5e:
            java.lang.ref.Reference.reachabilityFence(r4)
            if (r5 == 0) goto L66
            java.lang.ref.Reference.reachabilityFence(r5)
        L66:
            throw r6
    }

    public final java.lang.Object awaitNullable(org.bytedeco.javacpp.Pointer r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<T>> r2) {
            r0 = this;
            java.lang.Object r0 = r0.await(r1, r2)
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.Expected<T> blockingWait(org.bytedeco.javacpp.Pointer r3) {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.Task$blockingWait$1 r0 = new com.apple.mediaservices.amskit.bindings.Task$blockingWait$1
            r1 = 0
            r0.<init>(r2, r3, r1)
            ei.f r2 = p108ei.f.f57341a
            java.lang.Object r2 = Nj.C1699g.d(r2, r0)
            com.apple.mediaservices.amskit.bindings.Expected r2 = (com.apple.mediaservices.amskit.bindings.Expected) r2
            return r2
    }

    public abstract void fromContinuation(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.NativeExpected<T>> r1);
}
