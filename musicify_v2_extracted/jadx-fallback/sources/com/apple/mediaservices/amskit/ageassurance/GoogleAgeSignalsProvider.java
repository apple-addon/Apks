package com.apple.mediaservices.amskit.ageassurance;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tB\t\b\u0016¢\u0006\u0004\b\b\u0010\nB\u0017\b\u0016\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\b\u0010\rJ\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;", "Lje/e;", "googleApiAvailability", "Lkotlin/Function1;", "Landroid/content/Context;", "LKf/d;", "ageSignalsManagerFactory", "<init>", "(Lje/e;Loi/l;)V", "()V", "Lkotlin/Function0;", "makeAgeSignalsManager", "(Loi/a;)V", "Landroid/app/Activity;", "activity", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;", "getAgeSignals", "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lje/e;", "Loi/l;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleAgeSignalsProvider implements com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider {
    private final p308oi.l<android.content.Context, Kf.d> ageSignalsManagerFactory;
    private final p206je.C5158e googleApiAvailability;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.C5267k implements p308oi.l<android.content.Context, Kf.d> {
        public static final com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider.AnonymousClass1 INSTANCE = null;

        static {
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider$1 r0 = new com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider$1
                r0.<init>()
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider.AnonymousClass1.INSTANCE = r0
                return
        }

        public AnonymousClass1() {
                r6 = this;
                java.lang.String r4 = "create(Landroid/content/Context;)Lcom/google/android/play/agesignals/AgeSignalsManager;"
                r5 = 0
                r1 = 1
                java.lang.Class<Kf.e> r2 = Kf.e.class
                java.lang.String r3 = "create"
                r0 = r6
                r0.<init>(r1, r2, r3, r4, r5)
                return
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Kf.d invoke2(android.content.Context r2) {
                r1 = this;
                java.lang.String r1 = "p0"
                kotlin.jvm.internal.l.g(r2, r1)
                Kf.i r1 = new Kf.i
                Kf.p r0 = new Kf.p
                r0.<init>(r2)
                r1.<init>(r0)
                return r1
        }

        @Override // p308oi.l
        public /* bridge */ /* synthetic */ Kf.d invoke(android.content.Context r1) {
                r0 = this;
                android.content.Context r1 = (android.content.Context) r1
                Kf.d r0 = r0.invoke2(r1)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider$getAgeSignals$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider", f = "GoogleAgeSignalsProvider.kt", l = {58, 83}, m = "getAgeSignals")
    public static final class C42221 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider this$0;

        public C42221(com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider.C42221> r2) {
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
                com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.getAgeSignals(r0, r1)
                return r1
        }
    }

    public GoogleAgeSignalsProvider() {
            r2 = this;
            je.e r0 = p206je.C5158e.f61153d
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider$1 r1 = com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider.AnonymousClass1.INSTANCE
            r2.<init>(r0, r1)
            return
    }

    public GoogleAgeSignalsProvider(p206je.C5158e r2, p308oi.l<? super android.content.Context, ? extends Kf.d> r3) {
            r1 = this;
            java.lang.String r0 = "ageSignalsManagerFactory"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.googleApiAvailability = r2
            r1.ageSignalsManagerFactory = r3
            return
    }

    public GoogleAgeSignalsProvider(p308oi.a<? extends Kf.d> r3) {
            r2 = this;
            java.lang.String r0 = "makeAgeSignalsManager"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.ageassurance.a r0 = new com.apple.mediaservices.amskit.ageassurance.a
            r1 = 0
            r0.<init>(r1, r3)
            r3 = 0
            r2.<init>(r3, r0)
            return
    }

    private static final Kf.d _init_$lambda$0(p308oi.a r1, android.content.Context r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.invoke()
            Kf.d r1 = (Kf.d) r1
            return r1
    }

    public static /* synthetic */ Kf.d a(p308oi.a r0, android.content.Context r1) {
            Kf.d r0 = _init_$lambda$0(r0, r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider
    public java.lang.Object getAgeSignals(android.app.Activity r9, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult>> r10) {
            r8 = this;
            boolean r0 = r10 instanceof com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider.C42221
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider$getAgeSignals$1 r0 = (com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider.C42221) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider$getAgeSignals$1 r0 = new com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider$getAgeSignals$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r8 = r0.L$0
            Kf.b r8 = (Kf.b) r8
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> Le4 java.util.concurrent.CancellationException -> Le8
            goto Lc4
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            java.lang.Object r8 = r0.L$0
            Kf.d r8 = (Kf.d) r8
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L101 java.util.concurrent.CancellationException -> L105
            goto L88
        L40:
            p020ai.r.b(r10)
            je.e r10 = r8.googleApiAvailability
            if (r10 == 0) goto L52
            android.content.Context r2 = r9.getApplicationContext()
            int r6 = p206je.C5159f.f61154a
            int r10 = r10.b(r2, r6)
            goto L53
        L52:
            r10 = r3
        L53:
            if (r10 == 0) goto L5e
            com.apple.mediaservices.amskit.bindings.Expected$Companion r8 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult$PlayServicesUnavailable r9 = com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult.PlayServicesUnavailable.INSTANCE
            com.apple.mediaservices.amskit.bindings.Expected r8 = r8.success(r9)
            return r8
        L5e:
            oi.l<android.content.Context, Kf.d> r8 = r8.ageSignalsManagerFactory
            android.content.Context r10 = r9.getApplicationContext()
            java.lang.String r2 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r10, r2)
            java.lang.Object r8 = r8.invoke(r10)
            Kf.d r8 = (Kf.d) r8
            Kf.q r10 = new Kf.q     // Catch: java.lang.Exception -> L101 java.util.concurrent.CancellationException -> L105
            r10.<init>(r9)     // Catch: java.lang.Exception -> L101 java.util.concurrent.CancellationException -> L105
            Ve.F r9 = r8.a(r10)     // Catch: java.lang.Exception -> L101 java.util.concurrent.CancellationException -> L105
            java.lang.String r10 = "requestAgeSignalsAccess(...)"
            kotlin.jvm.internal.l.f(r9, r10)     // Catch: java.lang.Exception -> L101 java.util.concurrent.CancellationException -> L105
            r0.L$0 = r8     // Catch: java.lang.Exception -> L101 java.util.concurrent.CancellationException -> L105
            r0.label = r5     // Catch: java.lang.Exception -> L101 java.util.concurrent.CancellationException -> L105
            java.lang.Object r10 = com.apple.mediaservices.amskit.utils.PlayExtensionsKt.await(r9, r0)     // Catch: java.lang.Exception -> L101 java.util.concurrent.CancellationException -> L105
            if (r10 != r1) goto L88
            goto Lc2
        L88:
            r9 = r10
            Kf.b r9 = (Kf.b) r9     // Catch: java.lang.Exception -> L101 java.util.concurrent.CancellationException -> L105
            java.lang.Integer r10 = r9.a()
            if (r10 == 0) goto L95
            int r3 = r10.intValue()
        L95:
            if (r3 == r5) goto La9
            com.apple.mediaservices.amskit.bindings.Expected$Companion r8 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$NotShared r10 = new com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$NotShared
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r0 = new com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals
            r1 = 0
            r0.<init>(r9, r1)
            r10.<init>(r0)
            com.apple.mediaservices.amskit.bindings.Expected r8 = r8.success(r10)
            return r8
        La9:
            Kf.f r10 = new Kf.f     // Catch: java.lang.Exception -> Le4 java.util.concurrent.CancellationException -> Le8
            r2 = 0
            r10.<init>(r2)     // Catch: java.lang.Exception -> Le4 java.util.concurrent.CancellationException -> Le8
            Ve.F r8 = r8.b(r10)     // Catch: java.lang.Exception -> Le4 java.util.concurrent.CancellationException -> Le8
            java.lang.String r10 = "checkAgeSignals(...)"
            kotlin.jvm.internal.l.f(r8, r10)     // Catch: java.lang.Exception -> Le4 java.util.concurrent.CancellationException -> Le8
            r0.L$0 = r9     // Catch: java.lang.Exception -> Le4 java.util.concurrent.CancellationException -> Le8
            r0.label = r4     // Catch: java.lang.Exception -> Le4 java.util.concurrent.CancellationException -> Le8
            java.lang.Object r10 = com.apple.mediaservices.amskit.utils.PlayExtensionsKt.await(r8, r0)     // Catch: java.lang.Exception -> Le4 java.util.concurrent.CancellationException -> Le8
            if (r10 != r1) goto Lc3
        Lc2:
            return r1
        Lc3:
            r8 = r9
        Lc4:
            Kf.g r10 = (Kf.g) r10     // Catch: java.lang.Exception -> Le4 java.util.concurrent.CancellationException -> Le8
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$Shared r0 = new com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsResult$Shared
            com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r1 = new com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals
            java.lang.Integer r2 = r10.a()
            java.lang.Integer r3 = r10.c()
            r1.<init>(r2, r3)
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r2 = new com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals
            r2.<init>(r8, r10)
            r0.<init>(r1, r2)
            com.apple.mediaservices.amskit.bindings.Expected r8 = r9.success(r0)
            return r8
        Le4:
            r0 = move-exception
            r8 = r0
            r4 = r8
            goto Leb
        Le8:
            r0 = move-exception
            r8 = r0
            goto L100
        Leb:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r8 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSErrorCode$Generic r1 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.Unknown
            r3 = 0
            r5 = 0
            java.lang.String r2 = "Calling Google Play Age Signals failed"
            r6 = 20
            r7 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            com.apple.mediaservices.amskit.bindings.Expected r8 = r8.failure(r0)
            return r8
        L100:
            throw r8
        L101:
            r0 = move-exception
            r8 = r0
            r4 = r8
            goto L108
        L105:
            r0 = move-exception
            r8 = r0
            goto L11d
        L108:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r8 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSErrorCode$Generic r1 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.Unknown
            r3 = 0
            r5 = 0
            java.lang.String r2 = "Requesting Google Play Age Signals Access failed"
            r6 = 20
            r7 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            com.apple.mediaservices.amskit.bindings.Expected r8 = r8.failure(r0)
            return r8
        L11d:
            throw r8
    }
}
