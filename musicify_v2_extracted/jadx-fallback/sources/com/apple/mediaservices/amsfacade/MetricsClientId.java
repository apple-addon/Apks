package com.apple.mediaservices.amsfacade;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR(\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amsfacade/MetricsClientId;", "", "<init>", "()V", "LNj/G;", "scope", "", "refresh", "(LNj/G;)V", "", "TAG", "Ljava/lang/String;", "value", "cachedId", "getCachedId", "()Ljava/lang/String;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetricsClientId {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsfacade.MetricsClientId INSTANCE = null;
    private static final java.lang.String TAG = "MetricsClientId";
    private static volatile java.lang.String cachedId;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.MetricsClientId$refresh$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.MetricsClientId$refresh$1", f = "MetricsClientId.kt", l = {28}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;

        public AnonymousClass1(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.MetricsClientId.AnonymousClass1> r2) {
                r1 = this;
                r0 = 2
                r1.<init>(r0, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.mediaservices.amsfacade.MetricsClientId$refresh$1 r0 = new com.apple.mediaservices.amsfacade.MetricsClientId$refresh$1
                r0.<init>(r2)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsfacade.MetricsClientId$refresh$1 r0 = (com.apple.mediaservices.amsfacade.MetricsClientId.AnonymousClass1) r0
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
                p020ai.r.b(r4)     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L40
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amsfacade.AmsApi r4 = com.apple.mediaservices.amsfacade.AmsApiKt.getAmsApi()     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L40
                r3.label = r2     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L40
                java.lang.Object r4 = r4.getMetricsClientId(r3)     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L40
                if (r4 != r0) goto L25
                return r0
            L25:
                java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L40
                goto L29
            L28:
                r4 = 0
            L29:
                if (r4 == 0) goto L38
                int r3 = r4.length()
                if (r3 != 0) goto L32
                goto L38
            L32:
                com.apple.mediaservices.amsfacade.MetricsClientId.access$setCachedId$p(r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L38:
                com.apple.mediaservices.amsfacade.MetricsClientId r3 = com.apple.mediaservices.amsfacade.MetricsClientId.INSTANCE
                r3.getCachedId()
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L40:
                r3 = move-exception
                throw r3
        }
    }

    static {
            com.apple.mediaservices.amsfacade.MetricsClientId r0 = new com.apple.mediaservices.amsfacade.MetricsClientId
            r0.<init>()
            com.apple.mediaservices.amsfacade.MetricsClientId.INSTANCE = r0
            r0 = 8
            com.apple.mediaservices.amsfacade.MetricsClientId.$stable = r0
            return
    }

    private MetricsClientId() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ void access$setCachedId$p(java.lang.String r0) {
            com.apple.mediaservices.amsfacade.MetricsClientId.cachedId = r0
            return
    }

    public final java.lang.String getCachedId() {
            r0 = this;
            java.lang.String r0 = com.apple.mediaservices.amsfacade.MetricsClientId.cachedId
            return r0
    }

    public final void refresh(Nj.G r4) {
            r3 = this;
            java.lang.String r3 = "scope"
            kotlin.jvm.internal.l.g(r4, r3)
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            com.apple.mediaservices.amsfacade.MetricsClientId$refresh$1 r0 = new com.apple.mediaservices.amsfacade.MetricsClientId$refresh$1
            r1 = 0
            r0.<init>(r1)
            r2 = 2
            Nj.C1699g.c(r4, r3, r1, r0, r2)
            return
    }
}
