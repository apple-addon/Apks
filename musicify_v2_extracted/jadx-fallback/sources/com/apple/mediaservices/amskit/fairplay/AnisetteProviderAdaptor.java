package com.apple.mediaservices.amskit.fairplay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"IAnisetteProvider"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ?\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$¨\u0006%"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;", "anisetteProvider", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;LNj/G;)V", "", "dsid", "Lcom/apple/mediaservices/amskit/bindings/OTPResponseTask;", "request", "(J)Lcom/apple/mediaservices/amskit/bindings/OTPResponseTask;", "Lcom/apple/mediaservices/amskit/bindings/Session;", "session", "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "sim", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "identity", "", "type", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "bag", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "bundleInfo", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "synchronize", "(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/DataBuffer;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "spim", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "account", "provision", "(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/DataBuffer;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "eraseProvisioning", "(J)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;", "LNj/G;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnisetteProviderAdaptor extends com.apple.mediaservices.amskit.bindings.IAnisetteProvider {
    private final com.apple.mediaservices.amskit.fairplay.IAnisetteProvider anisetteProvider;
    private final Nj.G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$eraseProvisioning$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$eraseProvisioning$1", f = "IAnisetteProvider.kt", l = {145}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.UnitTask.Completable $completable;
        final /* synthetic */ long $dsid;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.UnitTask.Completable r1, com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor r2, long r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor.AnonymousClass1> r5) {
                r0 = this;
                r0.$completable = r1
                r0.this$0 = r2
                r0.$dsid = r3
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$eraseProvisioning$1 r0 = new com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$eraseProvisioning$1
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r1 = r6.$completable
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor r2 = r6.this$0
                long r3 = r6.$dsid
                r5 = r8
                r0.<init>(r1, r2, r3, r5)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$eraseProvisioning$1 r0 = (com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor.AnonymousClass1) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r6)     // Catch: java.lang.Throwable -> Ld
                goto L2d
            Ld:
                r6 = move-exception
                goto L5d
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                com.apple.mediaservices.amskit.bindings.Expected$Companion r6 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor r6 = r5.this$0
                long r3 = r5.$dsid
                com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r6 = com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor.access$getAnisetteProvider$p(r6)     // Catch: java.lang.Throwable -> Ld
                r5.label = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r6 = r6.mo215eraseProvisioning4PLdz1A(r3, r5)     // Catch: java.lang.Throwable -> Ld
                if (r6 != r0) goto L2d
                return r0
            L2d:
                com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6     // Catch: java.lang.Throwable -> Ld
                boolean r0 = r6 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L45
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected$Failure r6 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r6     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.AMSException r6 = r6.getException()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Error r6 = r0.exceptionToError(r6)     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r6)     // Catch: java.lang.Throwable -> Ld
                goto L68
            L45:
                boolean r0 = r6 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L57
                com.apple.mediaservices.amskit.bindings.Expected$Success r6 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r6     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Throwable -> Ld
                kotlin.Unit r6 = (kotlin.Unit) r6     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r6)     // Catch: java.lang.Throwable -> Ld
                goto L68
            L57:
                ai.n r6 = new ai.n     // Catch: java.lang.Throwable -> Ld
                r6.<init>()     // Catch: java.lang.Throwable -> Ld
                throw r6     // Catch: java.lang.Throwable -> Ld
            L5d:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r6 = r0.exceptionToError(r6)
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
                r0.<init>(r6)
            L68:
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r5 = r5.$completable
                r5.complete(r0)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$provision$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$provision$1", f = "IAnisetteProvider.kt", l = {125}, m = "invokeSuspend")
    public static final class C42391 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor $account;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IBag $bag;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.BundleInfoWrapper $bundleInfo;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.UnitTask.Completable $completable;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.DataBuffer $spim;
        final /* synthetic */ int $type;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor this$0;

        public C42391(com.apple.mediaservices.amskit.bindings.UnitTask.Completable r1, com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor r2, com.apple.mediaservices.amskit.bindings.DataBuffer r3, com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r4, int r5, com.apple.mediaservices.amskit.bindings.IBag r6, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor.C42391> r8) {
                r0 = this;
                r0.$completable = r1
                r0.this$0 = r2
                r0.$spim = r3
                r0.$account = r4
                r0.$type = r5
                r0.$bag = r6
                r0.$bundleInfo = r7
                r1 = 2
                r0.<init>(r1, r8)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
                r9 = this;
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$provision$1 r0 = new com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$provision$1
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r1 = r9.$completable
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor r2 = r9.this$0
                com.apple.mediaservices.amskit.bindings.DataBuffer r3 = r9.$spim
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r4 = r9.$account
                int r5 = r9.$type
                com.apple.mediaservices.amskit.bindings.IBag r6 = r9.$bag
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r7 = r9.$bundleInfo
                r8 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$provision$1 r0 = (com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor.C42391) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r14.label
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                p020ai.r.b(r15)     // Catch: java.lang.Throwable -> Le
                r13 = r14
                goto L53
            Le:
                r0 = move-exception
                r15 = r0
                r13 = r14
                goto L89
            L13:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1b:
                p020ai.r.b(r15)
                com.apple.mediaservices.amskit.bindings.Expected$Companion r15 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor r15 = r14.this$0
                com.apple.mediaservices.amskit.bindings.DataBuffer r1 = r14.$spim
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3 = r14.$account
                int r4 = r14.$type
                com.apple.mediaservices.amskit.bindings.IBag r5 = r14.$bag
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r6 = r14.$bundleInfo
                com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r7 = com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor.access$getAnisetteProvider$p(r15)     // Catch: java.lang.Throwable -> L86
                byte[] r8 = r1.getData()     // Catch: java.lang.Throwable -> L86
                com.apple.mediaservices.amskit.accounts.MediaAccount r9 = new com.apple.mediaservices.amskit.accounts.MediaAccount     // Catch: java.lang.Throwable -> L86
                r9.<init>(r3)     // Catch: java.lang.Throwable -> L86
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType$Companion r15 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.Companion     // Catch: java.lang.Throwable -> L86
                byte r1 = (byte) r4     // Catch: java.lang.Throwable -> L86
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType r10 = r15.fromByte$AMSKit_fullRelease(r1)     // Catch: java.lang.Throwable -> L86
                com.apple.mediaservices.amskit.bag.BagImpl r11 = new com.apple.mediaservices.amskit.bag.BagImpl     // Catch: java.lang.Throwable -> L86
                r11.<init>(r5)     // Catch: java.lang.Throwable -> L86
                com.apple.mediaservices.amskit.AndroidBundleInfo r12 = r6.toAndroidBundleInfo()     // Catch: java.lang.Throwable -> L86
                r14.label = r2     // Catch: java.lang.Throwable -> L86
                r13 = r14
                java.lang.Object r15 = r7.provisioning(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L6b
                if (r15 != r0) goto L53
                return r0
            L53:
                com.apple.mediaservices.amskit.bindings.Expected r15 = (com.apple.mediaservices.amskit.bindings.Expected) r15     // Catch: java.lang.Throwable -> L6b
                boolean r14 = r15 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L6b
                if (r14 == 0) goto L6e
                com.apple.mediaservices.amskit.bindings.Error$Companion r14 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> L6b
                com.apple.mediaservices.amskit.bindings.Expected$Failure r15 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r15     // Catch: java.lang.Throwable -> L6b
                com.apple.mediaservices.amskit.AMSException r15 = r15.getException()     // Catch: java.lang.Throwable -> L6b
                com.apple.mediaservices.amskit.bindings.Error r14 = r14.exceptionToError(r15)     // Catch: java.lang.Throwable -> L6b
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r15 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> L6b
                r15.<init>(r14)     // Catch: java.lang.Throwable -> L6b
                goto L94
            L6b:
                r0 = move-exception
            L6c:
                r15 = r0
                goto L89
            L6e:
                boolean r14 = r15 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L6b
                if (r14 == 0) goto L80
                com.apple.mediaservices.amskit.bindings.Expected$Success r15 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r15     // Catch: java.lang.Throwable -> L6b
                java.lang.Object r14 = r15.getValue()     // Catch: java.lang.Throwable -> L6b
                kotlin.Unit r14 = (kotlin.Unit) r14     // Catch: java.lang.Throwable -> L6b
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r15 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> L6b
                r15.<init>(r14)     // Catch: java.lang.Throwable -> L6b
                goto L94
            L80:
                ai.n r14 = new ai.n     // Catch: java.lang.Throwable -> L6b
                r14.<init>()     // Catch: java.lang.Throwable -> L6b
                throw r14     // Catch: java.lang.Throwable -> L6b
            L86:
                r0 = move-exception
                r13 = r14
                goto L6c
            L89:
                com.apple.mediaservices.amskit.bindings.Error$Companion r14 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r14 = r14.exceptionToError(r15)
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r15 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
                r15.<init>(r14)
            L94:
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r14 = r13.$completable
                r14.complete(r15)
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$request$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$request$1", f = "IAnisetteProvider.kt", l = {73}, m = "invokeSuspend")
    public static final class C42401 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.OTPResponseTask.Completable $completable;
        final /* synthetic */ long $dsid;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor this$0;

        public C42401(com.apple.mediaservices.amskit.bindings.OTPResponseTask.Completable r1, com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor r2, long r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor.C42401> r5) {
                r0 = this;
                r0.$completable = r1
                r0.this$0 = r2
                r0.$dsid = r3
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse c(com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.OTPResponse r0) {
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse r0 = invokeSuspend$lambda$3$lambda$2(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse invokeSuspend$lambda$3$lambda$2(com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.OTPResponse r3) {
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse r0 = new com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse
                r0.<init>()
                com.apple.mediaservices.amskit.bindings.DataBuffer r1 = new com.apple.mediaservices.amskit.bindings.DataBuffer
                byte[] r2 = r3.getMid()
                r1.<init>(r2)
                r0.mid(r1)
                com.apple.mediaservices.amskit.bindings.DataBuffer r1 = new com.apple.mediaservices.amskit.bindings.DataBuffer
                byte[] r3 = r3.getOtp()
                r1.<init>(r3)
                r0.otp(r1)
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$request$1 r0 = new com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$request$1
                com.apple.mediaservices.amskit.bindings.OTPResponseTask$Completable r1 = r6.$completable
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor r2 = r6.this$0
                long r3 = r6.$dsid
                r5 = r8
                r0.<init>(r1, r2, r3, r5)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$request$1 r0 = (com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor.C42401) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r6)     // Catch: java.lang.Throwable -> Ld
                goto L2d
            Ld:
                r6 = move-exception
                goto L66
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                com.apple.mediaservices.amskit.bindings.Expected$Companion r6 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor r6 = r5.this$0
                long r3 = r5.$dsid
                com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r6 = com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor.access$getAnisetteProvider$p(r6)     // Catch: java.lang.Throwable -> Ld
                r5.label = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r6 = r6.mo216request4PLdz1A(r3, r5)     // Catch: java.lang.Throwable -> Ld
                if (r6 != r0) goto L2d
                return r0
            L2d:
                com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.fairplay.a r0 = new com.apple.mediaservices.amskit.fairplay.a     // Catch: java.lang.Throwable -> Ld
                r0.<init>()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected r6 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r6, r0)     // Catch: java.lang.Throwable -> Ld
                boolean r0 = r6 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L4e
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected$Failure r6 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r6     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.AMSException r6 = r6.getException()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Error r6 = r0.exceptionToError(r6)     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse r0 = new com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r6)     // Catch: java.lang.Throwable -> Ld
                goto L71
            L4e:
                boolean r0 = r6 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L60
                com.apple.mediaservices.amskit.bindings.Expected$Success r6 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r6     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse r6 = (com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse) r6     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse r0 = new com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r6)     // Catch: java.lang.Throwable -> Ld
                goto L71
            L60:
                ai.n r6 = new ai.n     // Catch: java.lang.Throwable -> Ld
                r6.<init>()     // Catch: java.lang.Throwable -> Ld
                throw r6     // Catch: java.lang.Throwable -> Ld
            L66:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r6 = r0.exceptionToError(r6)
                com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse r0 = new com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse
                r0.<init>(r6)
            L71:
                com.apple.mediaservices.amskit.bindings.OTPResponseTask$Completable r5 = r5.$completable
                r5.complete(r0)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$synchronize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$synchronize$1", f = "IAnisetteProvider.kt", l = {98}, m = "invokeSuspend")
    public static final class C42411 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IBag $bag;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.BundleInfoWrapper $bundleInfo;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.UnitTask.Completable $completable;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl $identity;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.DataBuffer $sim;
        final /* synthetic */ int $type;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor this$0;

        public C42411(com.apple.mediaservices.amskit.bindings.UnitTask.Completable r1, com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor r2, com.apple.mediaservices.amskit.bindings.DataBuffer r3, com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r4, int r5, com.apple.mediaservices.amskit.bindings.IBag r6, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor.C42411> r8) {
                r0 = this;
                r0.$completable = r1
                r0.this$0 = r2
                r0.$sim = r3
                r0.$identity = r4
                r0.$type = r5
                r0.$bag = r6
                r0.$bundleInfo = r7
                r1 = 2
                r0.<init>(r1, r8)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
                r9 = this;
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$synchronize$1 r0 = new com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$synchronize$1
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r1 = r9.$completable
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor r2 = r9.this$0
                com.apple.mediaservices.amskit.bindings.DataBuffer r3 = r9.$sim
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r4 = r9.$identity
                int r5 = r9.$type
                com.apple.mediaservices.amskit.bindings.IBag r6 = r9.$bag
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r7 = r9.$bundleInfo
                r8 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$synchronize$1 r0 = (com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor.C42411) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r14.label
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                p020ai.r.b(r15)     // Catch: java.lang.Throwable -> Le
                r13 = r14
                goto L53
            Le:
                r0 = move-exception
                r15 = r0
                r13 = r14
                goto L89
            L13:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1b:
                p020ai.r.b(r15)
                com.apple.mediaservices.amskit.bindings.Expected$Companion r15 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor r15 = r14.this$0
                com.apple.mediaservices.amskit.bindings.DataBuffer r1 = r14.$sim
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r3 = r14.$identity
                int r4 = r14.$type
                com.apple.mediaservices.amskit.bindings.IBag r5 = r14.$bag
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r6 = r14.$bundleInfo
                com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r7 = com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor.access$getAnisetteProvider$p(r15)     // Catch: java.lang.Throwable -> L86
                byte[] r8 = r1.getData()     // Catch: java.lang.Throwable -> L86
                com.apple.mediaservices.amskit.accounts.AccountIdentity r9 = new com.apple.mediaservices.amskit.accounts.AccountIdentity     // Catch: java.lang.Throwable -> L86
                r9.<init>(r3)     // Catch: java.lang.Throwable -> L86
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType$Companion r15 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.Companion     // Catch: java.lang.Throwable -> L86
                byte r1 = (byte) r4     // Catch: java.lang.Throwable -> L86
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType r10 = r15.fromByte$AMSKit_fullRelease(r1)     // Catch: java.lang.Throwable -> L86
                com.apple.mediaservices.amskit.bag.BagImpl r11 = new com.apple.mediaservices.amskit.bag.BagImpl     // Catch: java.lang.Throwable -> L86
                r11.<init>(r5)     // Catch: java.lang.Throwable -> L86
                com.apple.mediaservices.amskit.AndroidBundleInfo r12 = r6.toAndroidBundleInfo()     // Catch: java.lang.Throwable -> L86
                r14.label = r2     // Catch: java.lang.Throwable -> L86
                r13 = r14
                java.lang.Object r15 = r7.synchronize(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L6b
                if (r15 != r0) goto L53
                return r0
            L53:
                com.apple.mediaservices.amskit.bindings.Expected r15 = (com.apple.mediaservices.amskit.bindings.Expected) r15     // Catch: java.lang.Throwable -> L6b
                boolean r14 = r15 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L6b
                if (r14 == 0) goto L6e
                com.apple.mediaservices.amskit.bindings.Error$Companion r14 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> L6b
                com.apple.mediaservices.amskit.bindings.Expected$Failure r15 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r15     // Catch: java.lang.Throwable -> L6b
                com.apple.mediaservices.amskit.AMSException r15 = r15.getException()     // Catch: java.lang.Throwable -> L6b
                com.apple.mediaservices.amskit.bindings.Error r14 = r14.exceptionToError(r15)     // Catch: java.lang.Throwable -> L6b
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r15 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> L6b
                r15.<init>(r14)     // Catch: java.lang.Throwable -> L6b
                goto L94
            L6b:
                r0 = move-exception
            L6c:
                r15 = r0
                goto L89
            L6e:
                boolean r14 = r15 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L6b
                if (r14 == 0) goto L80
                com.apple.mediaservices.amskit.bindings.Expected$Success r15 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r15     // Catch: java.lang.Throwable -> L6b
                java.lang.Object r14 = r15.getValue()     // Catch: java.lang.Throwable -> L6b
                kotlin.Unit r14 = (kotlin.Unit) r14     // Catch: java.lang.Throwable -> L6b
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r15 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> L6b
                r15.<init>(r14)     // Catch: java.lang.Throwable -> L6b
                goto L94
            L80:
                ai.n r14 = new ai.n     // Catch: java.lang.Throwable -> L6b
                r14.<init>()     // Catch: java.lang.Throwable -> L6b
                throw r14     // Catch: java.lang.Throwable -> L6b
            L86:
                r0 = move-exception
                r13 = r14
                goto L6c
            L89:
                com.apple.mediaservices.amskit.bindings.Error$Companion r14 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r14 = r14.exceptionToError(r15)
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r15 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
                r15.<init>(r14)
            L94:
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r14 = r13.$completable
                r14.complete(r15)
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    public AnisetteProviderAdaptor(com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r2, Nj.G r3) {
            r1 = this;
            java.lang.String r0 = "anisetteProvider"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.anisetteProvider = r2
            r1.scope = r3
            return
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.fairplay.IAnisetteProvider access$getAnisetteProvider$p(com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor r0) {
            com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r0 = r0.anisetteProvider
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    public com.apple.mediaservices.amskit.bindings.UnitTask eraseProvisioning(long r8) {
            r7 = this;
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r1 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            Nj.G r6 = r7.scope
            kotlin.jvm.internal.l.d(r1)
            com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$eraseProvisioning$1 r0 = new com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$eraseProvisioning$1
            r5 = 0
            r2 = r7
            r3 = r8
            r0.<init>(r1, r2, r3, r5)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r6, r1, r0)
            com.apple.mediaservices.amskit.bindings.UnitTask r7 = r1.takeTask()
            java.lang.String r8 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            return r7
    }

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    public com.apple.mediaservices.amskit.bindings.UnitTask provision(com.apple.mediaservices.amskit.bindings.Session r10, com.apple.mediaservices.amskit.bindings.DataBuffer r11, com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r12, int r13, com.apple.mediaservices.amskit.bindings.IBag r14, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r15) {
            r9 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r10 = "spim"
            kotlin.jvm.internal.l.g(r11, r10)
            java.lang.String r10 = "account"
            kotlin.jvm.internal.l.g(r12, r10)
            java.lang.String r10 = "bag"
            kotlin.jvm.internal.l.g(r14, r10)
            java.lang.String r10 = "bundleInfo"
            kotlin.jvm.internal.l.g(r15, r10)
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r1 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            Nj.G r10 = r9.scope
            kotlin.jvm.internal.l.d(r1)
            com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$provision$1 r0 = new com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$provision$1
            r8 = 0
            r2 = r9
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r10, r1, r0)
            com.apple.mediaservices.amskit.bindings.UnitTask r9 = r1.takeTask()
            java.lang.String r10 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            return r9
    }

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    public com.apple.mediaservices.amskit.bindings.OTPResponseTask request(long r8) {
            r7 = this;
            com.apple.mediaservices.amskit.bindings.OTPResponseTask$Completable r1 = com.apple.mediaservices.amskit.bindings.OTPResponseTask.Completable.make()
            Nj.G r6 = r7.scope
            kotlin.jvm.internal.l.d(r1)
            com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$request$1 r0 = new com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$request$1
            r5 = 0
            r2 = r7
            r3 = r8
            r0.<init>(r1, r2, r3, r5)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r6, r1, r0)
            com.apple.mediaservices.amskit.bindings.OTPResponseTask r7 = r1.takeTask()
            java.lang.String r8 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            return r7
    }

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    public com.apple.mediaservices.amskit.bindings.UnitTask synchronize(com.apple.mediaservices.amskit.bindings.Session r10, com.apple.mediaservices.amskit.bindings.DataBuffer r11, com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r12, int r13, com.apple.mediaservices.amskit.bindings.IBag r14, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r15) {
            r9 = this;
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r10 = "sim"
            kotlin.jvm.internal.l.g(r11, r10)
            java.lang.String r10 = "identity"
            kotlin.jvm.internal.l.g(r12, r10)
            java.lang.String r10 = "bag"
            kotlin.jvm.internal.l.g(r14, r10)
            java.lang.String r10 = "bundleInfo"
            kotlin.jvm.internal.l.g(r15, r10)
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r1 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            Nj.G r10 = r9.scope
            kotlin.jvm.internal.l.d(r1)
            com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$synchronize$1 r0 = new com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor$synchronize$1
            r8 = 0
            r2 = r9
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r10, r1, r0)
            com.apple.mediaservices.amskit.bindings.UnitTask r9 = r1.takeTask()
            java.lang.String r10 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            return r9
    }
}
