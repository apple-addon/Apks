package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "provider", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;)V", "Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;", "getAppIntegrityToken", "()Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "getProvider", "()Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExternalAppIntegrityProviderAdaptor extends com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider {
    private final com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider provider;
    private final Nj.G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1", f = "ExternalAppIntegrityProviderAdaptor.kt", l = {15}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptionalTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor r1, com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptionalTask.Completable r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor.AnonymousClass1> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$task = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1 r2 = new com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1
                com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor r0 = r1.this$0
                com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptionalTask$Completable r1 = r1.$task
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1 r0 = (com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor.AnonymousClass1) r0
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
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor r4 = r3.this$0
                com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider r4 = r4.getProvider()
                r3.label = r2
                java.lang.Object r4 = r4.getAppIntegrityToken(r3)
                if (r4 != r0) goto L27
                return r0
            L27:
                com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider$AppIntegrityData r4 = (com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider.AppIntegrityData) r4
                if (r4 == 0) goto L62
                com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider$AppIntegrityData r0 = new com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider$AppIntegrityData
                r0.<init>()
                org.bytedeco.javacpp.BytePointer r1 = new org.bytedeco.javacpp.BytePointer
                java.lang.String r2 = r4.getAppIntegrityToken()
                r1.<init>(r2)
                r0.appIntegrityToken(r1)     // Catch: java.lang.Throwable -> L5b
                r1.close()
                org.bytedeco.javacpp.BytePointer r1 = new org.bytedeco.javacpp.BytePointer
                java.lang.String r4 = r4.getIntegrityApiContextString()
                r1.<init>(r4)
                r0.integrityApiContextString(r1)     // Catch: java.lang.Throwable -> L54
                r1.close()
                com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptional r4 = new com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptional
                r4.<init>(r0)
                goto L67
            L54:
                r3 = move-exception
                throw r3     // Catch: java.lang.Throwable -> L56
            L56:
                r4 = move-exception
                N5.b0.b(r1, r3)
                throw r4
            L5b:
                r3 = move-exception
                throw r3     // Catch: java.lang.Throwable -> L5d
            L5d:
                r4 = move-exception
                N5.b0.b(r1, r3)
                throw r4
            L62:
                com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptional r4 = new com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptional
                r4.<init>()
            L67:
                com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptionalTask$Completable r3 = r3.$task
                com.apple.mediaservices.amskit.bindings.ExpectedAppIntegrityDataOptional r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAppIntegrityDataOptional
                r0.<init>(r4)
                r3.complete(r0)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public ExternalAppIntegrityProviderAdaptor(Nj.G r2, com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider r3) {
            r1 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.scope = r2
            r1.provider = r3
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider
    public com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptionalTask getAppIntegrityToken() {
            r4 = this;
            com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptionalTask$Completable r0 = com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptionalTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1 r2 = new com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1
            r3 = 0
            r2.<init>(r4, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptionalTask r4 = r0.takeTask()
            java.lang.String r0 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            return r4
    }

    public final com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider getProvider() {
            r0 = this;
            com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider r0 = r0.provider
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }
}
