package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¨\u0006\u0002"}, d2 = {"T", "LNj/G;", "com/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1", f = "ExecuteHTTPRequestTask.kt", l = {38}, m = "invokeSuspend")
public final class ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result>>, java.lang.Object> {
    final /* synthetic */ com.apple.mediaservices.amskit.AMSKit $amsKit$inlined;
    final /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Result $encodeResult$inlined;
    final /* synthetic */ com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options $option$inlined;
    final /* synthetic */ com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options $option$inlined$1;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V", "com/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2$1"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1$1", f = "ExecuteHTTPRequestTask.kt", l = {27}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options $option$inlined;
        int label;

        public AnonymousClass1(kotlin.coroutines.Continuation r1, com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options r2) {
                r0 = this;
                r0.$option$inlined = r2
                r2 = 2
                r0.<init>(r2, r1)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1$1 r1 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1$1
                com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options r0 = r0.$option$inlined
                r1.<init>(r2, r0)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1$1 r0 = (com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1.AnonymousClass1) r0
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
                com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options r3 = r3.$option$inlined
                Nj.G r3 = r3.getHandlerCoroutineScope$AMSKit_fullRelease()
                java.lang.String r0 = "cleaning up ExecuteHTTPRequestTask"
                Nj.H.c(r3, r0, r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1(kotlin.coroutines.Continuation r1, com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Result r3, com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options r4, com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options r5) {
            r0 = this;
            r0.$amsKit$inlined = r2
            r0.$encodeResult$inlined = r3
            r0.$option$inlined = r4
            r0.$option$inlined$1 = r5
            r2 = 2
            r0.<init>(r2, r1)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1 r0 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1
            com.apple.mediaservices.amskit.AMSKit r2 = r6.$amsKit$inlined
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Result r3 = r6.$encodeResult$inlined
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options r4 = r6.$option$inlined
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options r5 = r6.$option$inlined$1
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.L$0 = r7
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result>> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1 r0 = (com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 1
            java.lang.Class<com.apple.mediaservices.amskit.bindings.Expected> r3 = com.apple.mediaservices.amskit.bindings.Expected.class
            java.lang.String r4 = "cleaning up task for "
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r10 = r10.L$0
            Nj.r0 r10 = (Nj.InterfaceC1721r0) r10
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L15
            goto L5a
        L15:
            r11 = move-exception
            goto L71
        L17:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1f:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.L$0
            Nj.G r11 = (Nj.G) r11
            r1 = 0
            Nj.I r5 = Nj.I.UNDISPATCHED     // Catch: java.lang.Throwable -> L6e
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1$1 r6 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$performForResult$$inlined$launchWithCancellationListener$1$1     // Catch: java.lang.Throwable -> L6e
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options r7 = r10.$option$inlined$1     // Catch: java.lang.Throwable -> L6e
            r6.<init>(r1, r7)     // Catch: java.lang.Throwable -> L6e
            Nj.J0 r11 = Nj.C1699g.c(r11, r1, r5, r6, r2)     // Catch: java.lang.Throwable -> L6e
            com.apple.mediaservices.amskit.AMSKit r5 = r10.$amsKit$inlined     // Catch: java.lang.Throwable -> L69
            com.apple.mediaservices.amskit.bindings.Session r5 = r5.getSessionOrThrow()     // Catch: java.lang.Throwable -> L69
            com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings r6 = com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.INSTANCE     // Catch: java.lang.Throwable -> L69
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Result r7 = r10.$encodeResult$inlined     // Catch: java.lang.Throwable -> L69
            com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings$Result r7 = r7.getNative$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> L69
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options r8 = r10.$option$inlined     // Catch: java.lang.Throwable -> L69
            com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings$Options r8 = r8.getNative$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> L69
            com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestResultTask r5 = r6.perform(r5, r7, r8)     // Catch: java.lang.Throwable -> L69
            r10.L$0 = r11     // Catch: java.lang.Throwable -> L69
            r10.label = r2     // Catch: java.lang.Throwable -> L69
            java.lang.Object r10 = r5.await(r1, r10)     // Catch: java.lang.Throwable -> L69
            if (r10 != r0) goto L57
            return r0
        L57:
            r9 = r11
            r11 = r10
            r10 = r9
        L5a:
            if (r10 == 0) goto L68
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r1 = Hd.a.c(r3, r4)
            r0.<init>(r1)
            r10.a(r0)
        L68:
            return r11
        L69:
            r10 = move-exception
            r9 = r11
            r11 = r10
            r10 = r9
            goto L71
        L6e:
            r10 = move-exception
            r11 = r10
            r10 = r1
        L71:
            if (r10 == 0) goto L7f
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r1 = Hd.a.c(r3, r4)
            r0.<init>(r1)
            r10.a(r0)
        L7f:
            throw r11
    }
}
