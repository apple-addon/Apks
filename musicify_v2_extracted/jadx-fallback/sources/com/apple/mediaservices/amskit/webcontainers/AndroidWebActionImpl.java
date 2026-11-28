package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/AndroidWebActionImpl;", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "jsObject", "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "context", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "clientImplementation", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;)V", "self", "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "runActionAndroid", "(Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit", "()Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "getClientImplementation", "()Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class AndroidWebActionImpl extends com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final com.apple.mediaservices.amskit.webcontainers.IWebAction clientImplementation;
    private final Nj.G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl$runActionAndroid$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl$runActionAndroid$1", f = "WebAction.kt", l = {66}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable $task;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebActionContext $wa;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl r1, com.apple.mediaservices.amskit.webcontainers.WebActionContext r2, com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl.AnonymousClass1> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$wa = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl$runActionAndroid$1 r3 = new com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl$runActionAndroid$1
                com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl r0 = r2.this$0
                com.apple.mediaservices.amskit.webcontainers.WebActionContext r1 = r2.$wa
                com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r2 = r2.$task
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl$runActionAndroid$1 r0 = (com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl.AnonymousClass1) r0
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
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl r4 = r3.this$0
                com.apple.mediaservices.amskit.webcontainers.IWebAction r4 = r4.getClientImplementation()
                com.apple.mediaservices.amskit.webcontainers.WebActionContext r1 = r3.$wa
                r3.label = r2
                java.lang.Object r4 = r4.runAction(r1, r3)
                if (r4 != r0) goto L29
                return r0
            L29:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
                com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r0 = r3.$task
                boolean r1 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r1 == 0) goto L4a
                com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4
                java.lang.Object r4 = r4.getValue()
                com.apple.mediaservices.amskit.datastorage.AMSAny r4 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r4
                com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r3 = r3.$task
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r4 = r4.getInternal$AMSKit_fullRelease()
                r0.<init>(r4)
                r3.complete(r0)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L4a:
                boolean r3 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r3 == 0) goto L60
                com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4
                com.apple.mediaservices.amskit.AMSException r3 = r4.getException()
                com.apple.mediaservices.amskit.bindings.Error$Companion r4 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r3 = r4.exceptionToError(r3)
                r0.completeError(r3)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L60:
                ai.n r3 = new ai.n
                r3.<init>()
                throw r3
        }
    }

    public AndroidWebActionImpl(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2, com.apple.mediaservices.amskit.bindings.WebClientContext r3, Nj.G r4, com.apple.mediaservices.amskit.AMSKit r5, com.apple.mediaservices.amskit.webcontainers.IWebAction r6) {
            r1 = this;
            java.lang.String r0 = "jsObject"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "clientImplementation"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>(r2, r3)
            r1.scope = r4
            r1.amsKit = r5
            r1.clientImplementation = r6
            return
    }

    public final com.apple.mediaservices.amskit.AMSKit getAmsKit() {
            r0 = this;
            com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.IWebAction getClientImplementation() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWebAction r0 = r0.clientImplementation
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction
    public com.apple.mediaservices.amskit.bindings.AMSAnyImplTask runActionAndroid(com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction r5) {
            r4 = this;
            java.lang.String r0 = "self"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.webcontainers.WebActionContext r0 = new com.apple.mediaservices.amskit.webcontainers.WebActionContext
            com.apple.mediaservices.amskit.AMSKit r1 = r4.amsKit
            Nj.G r2 = r4.scope
            r0.<init>(r5, r1, r2)
            com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r5 = com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r5)
            com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl$runActionAndroid$1 r2 = new com.apple.mediaservices.amskit.webcontainers.AndroidWebActionImpl$runActionAndroid$1
            r3 = 0
            r2.<init>(r4, r0, r5, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r5, r2)
            com.apple.mediaservices.amskit.bindings.AMSAnyImplTask r4 = r5.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }
}
