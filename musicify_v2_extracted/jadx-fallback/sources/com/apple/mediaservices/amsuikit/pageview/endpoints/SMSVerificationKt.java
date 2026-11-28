package com.apple.mediaservices.amsuikit.pageview.endpoints;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u001aF\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0081@¢\u0006\u0002\u0010\f\u001aF\u0010\r\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0081@¢\u0006\u0002\u0010\f\u001a*\u0010\u000e\u001a\u00020\u000f*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0081@¢\u0006\u0002\u0010\u0011\u001a*\u0010\u0012\u001a\u00020\u000f*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0081@¢\u0006\u0002\u0010\u0011\u001a\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0002\u001a\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"TAG", "", "sendSMS", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "msisdn", "productCode", "carrier", "carrierName", "handlerFactory", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "sessionId", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendSMSInternal", "verifySMS", "", "otp", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifySMSInternal", "handleErrorMessageFromApi", "", "errorMessageKey", "handleSubCodeErrorFromApi", "subCode", "", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SMSVerificationKt {
    private static final java.lang.String TAG = "SMSVerification";

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode[] r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.Success     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.AlreadyActivated     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.NotEligible     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.CancelledSubscription     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$sendSMS$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$sendSMS$2", f = "SMSVerification.kt", l = {74}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS>, java.lang.Object> {
        final /* synthetic */ java.lang.String $carrier;
        final /* synthetic */ java.lang.String $carrierName;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory $handlerFactory;
        final /* synthetic */ java.lang.String $msisdn;
        final /* synthetic */ java.lang.String $productCode;
        final /* synthetic */ java.lang.String $sessionId;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $this_sendSMS;
        int label;

        public AnonymousClass2(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r6, java.lang.String r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.AnonymousClass2> r8) {
                r0 = this;
                r0.$this_sendSMS = r1
                r0.$msisdn = r2
                r0.$productCode = r3
                r0.$carrier = r4
                r0.$carrierName = r5
                r0.$handlerFactory = r6
                r0.$sessionId = r7
                r1 = 2
                r0.<init>(r1, r8)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
                r9 = this;
                com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$sendSMS$2 r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$sendSMS$2
                com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r9.$this_sendSMS
                java.lang.String r2 = r9.$msisdn
                java.lang.String r3 = r9.$productCode
                java.lang.String r4 = r9.$carrier
                java.lang.String r5 = r9.$carrierName
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r6 = r9.$handlerFactory
                java.lang.String r7 = r9.$sessionId
                r8 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$sendSMS$2 r0 = (com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L31
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r9.$this_sendSMS
                r10 = r2
                java.lang.String r2 = r9.$msisdn
                java.lang.String r3 = r9.$productCode
                java.lang.String r4 = r9.$carrier
                java.lang.String r5 = r9.$carrierName
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r6 = r9.$handlerFactory
                java.lang.String r7 = r9.$sessionId
                r9.label = r10
                r8 = r9
                java.lang.Object r10 = com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.sendSMSInternal(r1, r2, r3, r4, r5, r6, r7, r8)
                if (r10 != r0) goto L31
                return r0
            L31:
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r10 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS) r10
                return r10
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$sendSMSInternal$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt", f = "SMSVerification.kt", l = {95, 129, 144}, m = "sendSMSInternal")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        java.lang.Object L$5;
        java.lang.Object L$6;
        int label;
        /* synthetic */ java.lang.Object result;

        public AnonymousClass1(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.AnonymousClass1> r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                r8.result = r9
                int r9 = r8.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r9 = r9 | r0
                r8.label = r9
                r5 = 0
                r6 = 0
                r0 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r7 = r8
                java.lang.Object r8 = com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.sendSMSInternal(r0, r1, r2, r3, r4, r5, r6, r7)
                return r8
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$verifySMS$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$verifySMS$2", f = "SMSVerification.kt", l = {215}, m = "invokeSuspend")
    public static final class C42762 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory $handlerFactory;
        final /* synthetic */ java.lang.String $otp;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $this_verifySMS;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS $verifySMS;
        int label;

        public C42762(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, java.lang.String r2, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS r3, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.C42762> r5) {
                r0 = this;
                r0.$this_verifySMS = r1
                r0.$otp = r2
                r0.$verifySMS = r3
                r0.$handlerFactory = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$verifySMS$2 r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$verifySMS$2
                com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r6.$this_verifySMS
                java.lang.String r2 = r6.$otp
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r3 = r6.$verifySMS
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r4 = r6.$handlerFactory
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$verifySMS$2 r0 = (com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.C42762) r0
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
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L29
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                com.apple.mediaservices.amsuikit.pageview.PageViewState r6 = r5.$this_verifySMS
                java.lang.String r1 = r5.$otp
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r3 = r5.$verifySMS
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r4 = r5.$handlerFactory
                r5.label = r2
                java.lang.Object r5 = com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.verifySMSInternal(r6, r1, r3, r4, r5)
                if (r5 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$verifySMSInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt", f = "SMSVerification.kt", l = {231, 270, 282}, m = "verifySMSInternal")
    public static final class C42771 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;

        public C42771(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.C42771> r1) {
                r0 = this;
                r0.<init>(r1)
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
                r2 = 0
                java.lang.Object r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.verifySMSInternal(r2, r2, r2, r2, r1)
                return r1
        }
    }

    private static final java.lang.Void handleErrorMessageFromApi(java.lang.String r8) throws com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError {
            if (r8 == 0) goto L82
            int r0 = r8.hashCode()
            switch(r0) {
                case -1535279794: goto L6b;
                case -154333028: goto L54;
                case 234717111: goto L3e;
                case 437001470: goto L27;
                case 1038013480: goto L1e;
                case 1266490796: goto L15;
                case 1668836527: goto Lb;
                default: goto L9;
            }
        L9:
            goto L82
        Lb:
            java.lang.String r0 = "SendSmsInvalidSessionKey"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L5d
            goto L82
        L15:
            java.lang.String r0 = "SmsVerificationInvalidSessionKey"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L5d
            goto L82
        L1e:
            java.lang.String r0 = "SmsVerifyAttemptExceedsLimitKey"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L46
            goto L82
        L27:
            java.lang.String r0 = "SmsSendingTooFrequentKey"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L30
            goto L82
        L30:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.SendingTooFrequent
            r5 = 14
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            throw r0
        L3e:
            java.lang.String r0 = "SmsSendingAttemptExceedsLimitKey"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L82
        L46:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.MaxAttemptExceed
            r5 = 14
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            throw r0
        L54:
            java.lang.String r0 = "SmsVerificationSessionExpiredKey"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L5d
            goto L82
        L5d:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.SessionExpired
            r5 = 14
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            throw r0
        L6b:
            java.lang.String r0 = "SmsVerificationFailedKey"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L74
            goto L82
        L74:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.WrongOtp
            r5 = 14
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            throw r0
        L82:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError
            r6 = 14
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            throw r1
    }

    private static final java.lang.Void handleSubCodeErrorFromApi(int r8, java.lang.String r9) throws com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError {
            hi.a r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.getEntries()
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r0.next()
            r2 = r1
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r2 = (com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode) r2
            int r2 = r2.getCode()
            if (r2 != r8) goto L8
            goto L1d
        L1c:
            r1 = 0
        L1d:
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r1 = (com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode) r1
            r8 = -1
            if (r1 != 0) goto L24
            r0 = r8
            goto L2c
        L24:
            int[] r0 = com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r0 = r0[r1]
        L2c:
            if (r0 == r8) goto L65
            r8 = 1
            if (r0 == r8) goto L5d
            r8 = 2
            if (r0 == r8) goto L4e
            r8 = 3
            if (r0 == r8) goto L40
            r8 = 4
            if (r0 == r8) goto L40
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        L40:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.VerificationFailed
            r5 = 12
            r6 = 0
            r3 = 0
            r4 = 0
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            throw r0
        L4e:
            r2 = r9
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            r3 = r2
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.ContactApple
            r6 = 12
            r7 = 0
            r4 = 0
            r5 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            throw r1
        L5d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "This should never be the case"
            r8.<init>(r9)
            throw r8
        L65:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError
            r5 = 14
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            throw r0
    }

    public static final java.lang.Object sendSMS(com.apple.mediaservices.amsuikit.pageview.PageViewState r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r15, java.lang.String r16, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS> r17) throws com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError {
            Nj.G r0 = r10.getScope$AMSUIKit_release()
            ei.e r0 = r0.getCoroutineContext()
            com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$sendSMS$2 r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$sendSMS$2
            r9 = 0
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r10 = r17
            java.lang.Object r10 = Nj.C1699g.f(r0, r1, r10)
            return r10
    }

    public static /* synthetic */ java.lang.Object sendSMS$default(com.apple.mediaservices.amsuikit.pageview.PageViewState r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r13, java.lang.String r14, kotlin.coroutines.Continuation r15, int r16, java.lang.Object r17) throws com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError {
            r0 = r16 & 32
            if (r0 == 0) goto L5
            r14 = 0
        L5:
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            java.lang.Object r8 = sendSMS(r0, r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public static final java.lang.Object sendSMSInternal(com.apple.mediaservices.amsuikit.pageview.PageViewState r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r21, java.lang.String r22, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS> r23) throws com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError {
            r0 = r23
            boolean r1 = r0 instanceof com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.AnonymousClass1
            if (r1 == 0) goto L16
            r1 = r0
            com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$sendSMSInternal$1 r1 = (com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r6 = r1
            goto L1c
        L16:
            com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$sendSMSInternal$1 r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$sendSMSInternal$1
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r6.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r6.label
            r9 = 3
            r10 = 2
            r3 = 1
            r11 = 0
            if (r2 == 0) goto L93
            if (r2 == r3) goto L70
            if (r2 == r10) goto L4b
            if (r2 != r9) goto L43
            java.lang.Object r1 = r6.L$3
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r6.L$2
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r6.L$1
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r6.L$0
            java.lang.String r4 = (java.lang.String) r4
            p020ai.r.b(r0)
            goto L1c0
        L43:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4b:
            java.lang.Object r2 = r6.L$6
            com.apple.mediaservices.amskit.bag.Bag r2 = (com.apple.mediaservices.amskit.bag.Bag) r2
            java.lang.Object r3 = r6.L$5
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r3 = (com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory) r3
            java.lang.Object r4 = r6.L$4
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r6.L$3
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r7 = r6.L$2
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r6.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r10 = r6.L$0
            com.apple.mediaservices.amsuikit.pageview.PageViewState r10 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r10
            p020ai.r.b(r0)
            r15 = r4
            r14 = r5
            r13 = r7
        L6d:
            r4 = r8
            goto L178
        L70:
            java.lang.Object r2 = r6.L$6
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r6.L$5
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r3 = (com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory) r3
            java.lang.Object r4 = r6.L$4
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r6.L$3
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r7 = r6.L$2
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r6.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r12 = r6.L$0
            com.apple.mediaservices.amsuikit.pageview.PageViewState r12 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r12
            p020ai.r.b(r0)
            r15 = r4
            r14 = r5
            r13 = r7
            goto Lcc
        L93:
            p020ai.r.b(r0)
            com.apple.mediaservices.amskit.bag.BagService r2 = r16.getBagService$AMSUIKit_release()
            r0 = r16
            r6.L$0 = r0
            r12 = r17
            r6.L$1 = r12
            r13 = r18
            r6.L$2 = r13
            r14 = r19
            r6.L$3 = r14
            r15 = r20
            r6.L$4 = r15
            r4 = r21
            r6.L$5 = r4
            r5 = r22
            r6.L$6 = r5
            r6.label = r3
            r7 = 7
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            java.lang.Object r2 = com.apple.mediaservices.amskit.bag.BagService.createBag$default(r2, r3, r4, r5, r6, r7, r8)
            if (r2 != r1) goto Lc5
            goto L1bc
        Lc5:
            r3 = r21
            r8 = r12
            r12 = r0
            r0 = r2
            r2 = r22
        Lcc:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
            boolean r4 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r4 == 0) goto L345
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.bag.Bag r0 = (com.apple.mediaservices.amskit.bag.Bag) r0
            java.lang.String r4 = "sendSMSCode"
            com.apple.mediaservices.amskit.bindings.Expected r4 = r0.urlForKey(r4)
            boolean r5 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r5 == 0) goto L32b
            com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4
            java.lang.Object r4 = r4.getValue()
            java.net.URL r4 = (java.net.URL) r4
            com.apple.mediaservices.amskit.AMSKit r5 = r12.getAmsKit$AMSUIKit_release()
            com.apple.mediaservices.amskit.device.IDeviceInfo r5 = r5.getDeviceInfo()
            java.lang.String r5 = r5.getDeviceId()
            java.lang.String r4 = r4.toExternalForm()
            java.lang.String r7 = "toExternalForm(...)"
            kotlin.jvm.internal.l.f(r4, r7)
            android.net.Uri r4 = android.net.Uri.parse(r4)
            android.net.Uri$Builder r4 = r4.buildUpon()
            java.lang.String r7 = "guid"
            android.net.Uri$Builder r4 = r4.appendQueryParameter(r7, r5)
            android.net.Uri r4 = r4.build()
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion r5 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options.Companion
            java.net.URL r5 = new java.net.URL
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            com.apple.mediaservices.amskit.AndroidBundleInfo r4 = r12.getBundleInfo$AMSUIKit_release()
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder r7 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder
            r7.<init>(r5, r0, r4)
            gk.c$a r4 = gk.AbstractC5005c.f58899d
            com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSRequest r5 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSRequest
            r5.<init>(r8, r13, r14, r2)
            r4.getClass()
            com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSRequest$Companion r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSRequest.Companion
            bk.c r2 = r2.serializer()
            java.lang.String r2 = r4.d(r2, r5)
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r4 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Post
            r7.setMethod(r4)
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Raw r4 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Raw
            java.lang.String r5 = "application/json"
            r4.<init>(r5)
            r7.withBody(r2, r4)
            com.apple.mediaservices.amskit.accounts.MediaAccount r2 = r12.getAccount$AMSUIKit_release()
            r7.setAccount(r2)
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options r2 = r7.build()
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask r4 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.INSTANCE
            com.apple.mediaservices.amskit.AMSKit r5 = r12.getAmsKit$AMSUIKit_release()
            r6.L$0 = r12
            r6.L$1 = r8
            r6.L$2 = r13
            r6.L$3 = r14
            r6.L$4 = r15
            r6.L$5 = r3
            r6.L$6 = r0
            r6.label = r10
            java.lang.Object r2 = r4.perform(r5, r2, r6)
            if (r2 != r1) goto L172
            goto L1bc
        L172:
            r4 = r2
            r2 = r0
            r0 = r4
            r10 = r12
            goto L6d
        L178:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
            boolean r5 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r5 == 0) goto L311
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Result r0 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Result) r0
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options$Companion r5 = com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options.Companion
            com.apple.mediaservices.amskit.AndroidBundleInfo r5 = r10.getBundleInfo$AMSUIKit_release()
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder r7 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder
            r7.<init>(r2, r5)
            com.apple.mediaservices.amskit.AMSKit r2 = r10.getAmsKit$AMSUIKit_release()
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r3 = r3.make()
            r7.withHandler(r2, r3)
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options r2 = r7.build()
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask r3 = com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.INSTANCE
            com.apple.mediaservices.amskit.AMSKit r5 = r10.getAmsKit$AMSUIKit_release()
            r6.L$0 = r4
            r6.L$1 = r13
            r6.L$2 = r14
            r6.L$3 = r15
            r6.L$4 = r11
            r6.L$5 = r11
            r6.L$6 = r11
            r6.label = r9
            java.lang.Object r0 = r3.perform(r5, r0, r2, r6)
            if (r0 != r1) goto L1bd
        L1bc:
            return r1
        L1bd:
            r3 = r13
            r2 = r14
            r1 = r15
        L1c0:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
            boolean r5 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r5 == 0) goto L2f6
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
            java.lang.Object r0 = r0.getValue()
            r5 = r0
            java.lang.AutoCloseable r5 = (java.lang.AutoCloseable) r5
            r0 = r5
            com.apple.mediaservices.amskit.network.HTTPResponse r0 = (com.apple.mediaservices.amskit.network.HTTPResponse) r0     // Catch: java.lang.Throwable -> L20c
            byte[] r6 = r0.getBody()     // Catch: java.lang.Throwable -> L20c java.lang.IllegalArgumentException -> L2b2 p044bk.i -> L2b5
            java.lang.String r6 = Gj.w.w(r6)     // Catch: java.lang.Throwable -> L20c java.lang.IllegalArgumentException -> L2b2 p044bk.i -> L2b5
            gk.c$a r7 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Throwable -> L20c java.lang.IllegalArgumentException -> L2b2 p044bk.i -> L2b5
            r7.getClass()     // Catch: java.lang.Throwable -> L20c java.lang.IllegalArgumentException -> L2b2 p044bk.i -> L2b5
            com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse$Companion r8 = com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse.Companion     // Catch: java.lang.Throwable -> L20c java.lang.IllegalArgumentException -> L2b2 p044bk.i -> L2b5
            bk.c r8 = r8.serializer()     // Catch: java.lang.Throwable -> L20c java.lang.IllegalArgumentException -> L2b2 p044bk.i -> L2b5
            java.lang.Object r6 = r7.b(r8, r6)     // Catch: java.lang.Throwable -> L20c java.lang.IllegalArgumentException -> L2b2 p044bk.i -> L2b5
            com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse r6 = (com.apple.mediaservices.amsuikit.pageview.endpoints.SendSMSResponse) r6     // Catch: java.lang.Throwable -> L20c java.lang.IllegalArgumentException -> L2b2 p044bk.i -> L2b5
            boolean r0 = r0.isStatusCodeSuccessful()     // Catch: java.lang.Throwable -> L20c
            if (r0 == 0) goto L203
            java.lang.Integer r0 = r6.getSubCode()     // Catch: java.lang.Throwable -> L20c
            if (r0 == 0) goto L210
            java.lang.Integer r0 = r6.getSubCode()     // Catch: java.lang.Throwable -> L20c
            com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode r7 = com.apple.mediaservices.amsuikit.pageview.endpoints.SubCode.Success     // Catch: java.lang.Throwable -> L20c
            int r7 = r7.getCode()     // Catch: java.lang.Throwable -> L20c
            if (r0 != 0) goto L205
        L203:
            r15 = r1
            goto L25c
        L205:
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L20c
            if (r0 != r7) goto L203
            goto L210
        L20c:
            r0 = move-exception
            r1 = r0
            goto L2f0
        L210:
            java.lang.String r0 = r6.getErrorMessage()     // Catch: java.lang.Throwable -> L20c
            if (r0 != 0) goto L203
            java.lang.String r0 = r6.getErrorMessageKey()     // Catch: java.lang.Throwable -> L20c
            if (r0 != 0) goto L203
            java.lang.String r0 = r6.getSessionId()     // Catch: java.lang.Throwable -> L20c
            if (r0 == 0) goto L240
            r6.getSessionId()     // Catch: java.lang.Throwable -> L20c
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS     // Catch: java.lang.Throwable -> L20c
            java.lang.String r6 = r6.getSessionId()     // Catch: java.lang.Throwable -> L20c
            r16 = r0
            r20 = r1
            r21 = r2
            r18 = r3
            r17 = r4
            r19 = r6
            r16.<init>(r17, r18, r19, r20, r21)     // Catch: java.lang.Throwable -> L20c
            r0 = r16
            N5.b0.b(r5, r11)
            return r0
        L240:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError     // Catch: java.lang.Throwable -> L20c
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError     // Catch: java.lang.Throwable -> L20c
            java.lang.String r2 = "got a successful response where sessionId is null"
            r3 = 0
            r4 = 0
            r6 = 6
            r7 = 0
            r16 = r0
            r17 = r1
            r20 = r2
            r18 = r3
            r19 = r4
            r21 = r6
            r22 = r7
            r16.<init>(r17, r18, r19, r20, r21, r22)     // Catch: java.lang.Throwable -> L20c
            throw r0     // Catch: java.lang.Throwable -> L20c
        L25c:
            java.lang.String r0 = r6.getErrorMessageKey()     // Catch: java.lang.Throwable -> L20c
            if (r0 != 0) goto L2a5
            java.lang.String r0 = r6.getErrorMessage()     // Catch: java.lang.Throwable -> L20c
            if (r0 != 0) goto L2a5
            java.lang.Integer r0 = r6.getSubCode()     // Catch: java.lang.Throwable -> L20c
            if (r0 == 0) goto L289
            java.lang.Integer r0 = r6.getSubCode()     // Catch: java.lang.Throwable -> L20c
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L20c
            if (r0 < 0) goto L289
            java.lang.Integer r0 = r6.getSubCode()     // Catch: java.lang.Throwable -> L20c
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L20c
            handleSubCodeErrorFromApi(r0, r15)     // Catch: java.lang.Throwable -> L20c
            ai.h r0 = new ai.h     // Catch: java.lang.Throwable -> L20c
            r0.<init>()     // Catch: java.lang.Throwable -> L20c
            throw r0     // Catch: java.lang.Throwable -> L20c
        L289:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError     // Catch: java.lang.Throwable -> L20c
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r1 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError     // Catch: java.lang.Throwable -> L20c
            java.lang.String r2 = "unknown error"
            r3 = 0
            r4 = 0
            r6 = 6
            r7 = 0
            r16 = r0
            r17 = r1
            r20 = r2
            r18 = r3
            r19 = r4
            r21 = r6
            r22 = r7
            r16.<init>(r17, r18, r19, r20, r21, r22)     // Catch: java.lang.Throwable -> L20c
            throw r0     // Catch: java.lang.Throwable -> L20c
        L2a5:
            java.lang.String r0 = r6.getErrorMessageKey()     // Catch: java.lang.Throwable -> L20c
            handleErrorMessageFromApi(r0)     // Catch: java.lang.Throwable -> L20c
            ai.h r0 = new ai.h     // Catch: java.lang.Throwable -> L20c
            r0.<init>()     // Catch: java.lang.Throwable -> L20c
            throw r0     // Catch: java.lang.Throwable -> L20c
        L2b2:
            r0 = move-exception
            r15 = r1
            goto L2b8
        L2b5:
            r0 = move-exception
            r15 = r1
            goto L2d4
        L2b8:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError     // Catch: java.lang.Throwable -> L20c
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError     // Catch: java.lang.Throwable -> L20c
            r3 = 0
            r4 = 0
            r6 = 8
            r19 = r0
            r16 = r1
            r17 = r2
            r22 = r3
            r20 = r4
            r21 = r6
            r18 = r15
            r16.<init>(r17, r18, r19, r20, r21, r22)     // Catch: java.lang.Throwable -> L20c
            r0 = r16
            throw r0     // Catch: java.lang.Throwable -> L20c
        L2d4:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError     // Catch: java.lang.Throwable -> L20c
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError     // Catch: java.lang.Throwable -> L20c
            r3 = 0
            r4 = 0
            r6 = 8
            r19 = r0
            r16 = r1
            r17 = r2
            r22 = r3
            r20 = r4
            r21 = r6
            r18 = r15
            r16.<init>(r17, r18, r19, r20, r21, r22)     // Catch: java.lang.Throwable -> L20c
            r0 = r16
            throw r0     // Catch: java.lang.Throwable -> L20c
        L2f0:
            throw r1     // Catch: java.lang.Throwable -> L2f1
        L2f1:
            r0 = move-exception
            N5.b0.b(r5, r1)
            throw r0
        L2f6:
            r15 = r1
            boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r1 == 0) goto L30b
            com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
            com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError
            java.lang.String r3 = "error executing send-sms-code request"
            r1.<init>(r2, r15, r0, r3)
            throw r1
        L30b:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L311:
            boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r1 == 0) goto L325
            com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
            com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError
            java.lang.String r3 = "error encoding send-sms-code request"
            r1.<init>(r2, r15, r0, r3)
            throw r1
        L325:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L32b:
            boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r0 == 0) goto L33f
            com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4
            com.apple.mediaservices.amskit.AMSException r0 = r4.getException()
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError
            java.lang.String r3 = "failed to get send-sms-code url"
            r1.<init>(r2, r15, r0, r3)
            throw r1
        L33f:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L345:
            boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r1 == 0) goto L359
            com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
            com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError
            java.lang.String r3 = "failed to load bag"
            r1.<init>(r2, r15, r0, r3)
            throw r1
        L359:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }

    public static /* synthetic */ java.lang.Object sendSMSInternal$default(com.apple.mediaservices.amsuikit.pageview.PageViewState r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r13, java.lang.String r14, kotlin.coroutines.Continuation r15, int r16, java.lang.Object r17) throws com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError {
            r0 = r16 & 32
            if (r0 == 0) goto L5
            r14 = 0
        L5:
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            java.lang.Object r8 = sendSMSInternal(r0, r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public static final java.lang.Object verifySMS(com.apple.mediaservices.amsuikit.pageview.PageViewState r7, java.lang.String r8, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS r9, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError {
            Nj.G r0 = r7.getScope$AMSUIKit_release()
            ei.e r0 = r0.getCoroutineContext()
            com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$verifySMS$2 r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$verifySMS$2
            r6 = 0
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r7 = Nj.C1699g.f(r0, r1, r11)
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            if (r7 != r8) goto L1b
            return r7
        L1b:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public static final java.lang.Object verifySMSInternal(com.apple.mediaservices.amsuikit.pageview.PageViewState r16, java.lang.String r17, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS r18, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) throws com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError {
            r0 = r20
            boolean r1 = r0 instanceof com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.C42771
            if (r1 == 0) goto L16
            r1 = r0
            com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$verifySMSInternal$1 r1 = (com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt.C42771) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r6 = r1
            goto L1c
        L16:
            com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$verifySMSInternal$1 r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.SMSVerificationKt$verifySMSInternal$1
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r6.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r6.label
            r9 = 3
            r10 = 2
            r11 = 1
            r12 = 0
            if (r2 == 0) goto L6e
            if (r2 == r11) goto L55
            if (r2 == r10) goto L3f
            if (r2 != r9) goto L37
            java.lang.Object r1 = r6.L$0
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS) r1
            p020ai.r.b(r0)
            goto L183
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r2 = r6.L$3
            com.apple.mediaservices.amskit.bag.Bag r2 = (com.apple.mediaservices.amskit.bag.Bag) r2
            java.lang.Object r3 = r6.L$2
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r3 = (com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory) r3
            java.lang.Object r4 = r6.L$1
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS) r4
            java.lang.Object r5 = r6.L$0
            com.apple.mediaservices.amsuikit.pageview.PageViewState r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r5
            p020ai.r.b(r0)
            r14 = r4
            goto L143
        L55:
            java.lang.Object r2 = r6.L$3
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r2 = (com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory) r2
            java.lang.Object r3 = r6.L$2
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r3 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS) r3
            java.lang.Object r4 = r6.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r6.L$0
            com.apple.mediaservices.amsuikit.pageview.PageViewState r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r5
            p020ai.r.b(r0)
            r15 = r2
            r14 = r3
            r13 = r4
            r2 = r0
            r0 = r5
            goto L94
        L6e:
            p020ai.r.b(r0)
            com.apple.mediaservices.amskit.bag.BagService r2 = r16.getBagService$AMSUIKit_release()
            r0 = r16
            r6.L$0 = r0
            r13 = r17
            r6.L$1 = r13
            r14 = r18
            r6.L$2 = r14
            r15 = r19
            r6.L$3 = r15
            r6.label = r11
            r7 = 7
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            java.lang.Object r2 = com.apple.mediaservices.amskit.bag.BagService.createBag$default(r2, r3, r4, r5, r6, r7, r8)
            if (r2 != r1) goto L94
            goto L181
        L94:
            com.apple.mediaservices.amskit.bindings.Expected r2 = (com.apple.mediaservices.amskit.bindings.Expected) r2
            boolean r3 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r3 == 0) goto L29b
            com.apple.mediaservices.amskit.bindings.Expected$Success r2 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r2
            java.lang.Object r2 = r2.getValue()
            com.apple.mediaservices.amskit.bag.Bag r2 = (com.apple.mediaservices.amskit.bag.Bag) r2
            java.lang.String r3 = "verifySMSCode"
            com.apple.mediaservices.amskit.bindings.Expected r3 = r2.urlForKey(r3)
            boolean r4 = r3 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r4 == 0) goto L27d
            com.apple.mediaservices.amskit.bindings.Expected$Success r3 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r3
            java.lang.Object r3 = r3.getValue()
            java.net.URL r3 = (java.net.URL) r3
            com.apple.mediaservices.amskit.AMSKit r4 = r0.getAmsKit$AMSUIKit_release()
            com.apple.mediaservices.amskit.device.IDeviceInfo r4 = r4.getDeviceInfo()
            java.lang.String r4 = r4.getDeviceId()
            java.lang.String r3 = r3.toExternalForm()
            java.lang.String r5 = "toExternalForm(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            android.net.Uri r3 = android.net.Uri.parse(r3)
            android.net.Uri$Builder r3 = r3.buildUpon()
            java.lang.String r5 = "guid"
            android.net.Uri$Builder r3 = r3.appendQueryParameter(r5, r4)
            android.net.Uri r3 = r3.build()
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion r4 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options.Companion
            java.net.URL r4 = new java.net.URL
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            com.apple.mediaservices.amskit.AndroidBundleInfo r3 = r0.getBundleInfo$AMSUIKit_release()
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder r5 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder
            r5.<init>(r4, r2, r3)
            gk.c$a r3 = gk.AbstractC5005c.f58899d
            com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSRequest r4 = new com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSRequest
            java.lang.String r7 = r14.getMsisdn()
            java.lang.String r8 = r14.getProductCode()
            java.lang.String r11 = r14.getSessionId()
            r4.<init>(r7, r8, r13, r11)
            r3.getClass()
            com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSRequest$Companion r7 = com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSRequest.Companion
            bk.c r7 = r7.serializer()
            java.lang.String r3 = r3.d(r7, r4)
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Raw r4 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Raw
            java.lang.String r7 = "application/json"
            r4.<init>(r7)
            r5.withBody(r3, r4)
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r3 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Post
            r5.setMethod(r3)
            com.apple.mediaservices.amskit.accounts.MediaAccount r3 = r0.getAccount$AMSUIKit_release()
            r5.setAccount(r3)
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options r3 = r5.build()
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask r4 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.INSTANCE
            com.apple.mediaservices.amskit.AMSKit r5 = r0.getAmsKit$AMSUIKit_release()
            r6.L$0 = r0
            r6.L$1 = r14
            r6.L$2 = r15
            r6.L$3 = r2
            r6.label = r10
            java.lang.Object r3 = r4.perform(r5, r3, r6)
            if (r3 != r1) goto L140
            goto L181
        L140:
            r5 = r0
            r0 = r3
            r3 = r15
        L143:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
            boolean r4 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r4 == 0) goto L25f
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Result r0 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Result) r0
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options$Companion r4 = com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options.Companion
            com.apple.mediaservices.amskit.AndroidBundleInfo r4 = r5.getBundleInfo$AMSUIKit_release()
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder r7 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder
            r7.<init>(r2, r4)
            com.apple.mediaservices.amskit.AMSKit r2 = r5.getAmsKit$AMSUIKit_release()
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r3 = r3.make()
            r7.withHandler(r2, r3)
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options r2 = r7.build()
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask r3 = com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.INSTANCE
            com.apple.mediaservices.amskit.AMSKit r4 = r5.getAmsKit$AMSUIKit_release()
            r6.L$0 = r14
            r6.L$1 = r12
            r6.L$2 = r12
            r6.L$3 = r12
            r6.label = r9
            java.lang.Object r0 = r3.perform(r4, r0, r2, r6)
            if (r0 != r1) goto L182
        L181:
            return r1
        L182:
            r1 = r14
        L183:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
            boolean r2 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r2 == 0) goto L241
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
            java.lang.Object r0 = r0.getValue()
            r2 = r0
            java.lang.AutoCloseable r2 = (java.lang.AutoCloseable) r2
            r0 = r2
            com.apple.mediaservices.amskit.network.HTTPResponse r0 = (com.apple.mediaservices.amskit.network.HTTPResponse) r0     // Catch: java.lang.Throwable -> L1c5
            byte[] r0 = r0.getBody()     // Catch: java.lang.Throwable -> L1c5 java.lang.IllegalArgumentException -> L215 p044bk.i -> L218
            java.lang.String r0 = Gj.w.w(r0)     // Catch: java.lang.Throwable -> L1c5 java.lang.IllegalArgumentException -> L215 p044bk.i -> L218
            gk.c$a r3 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Throwable -> L1c5 java.lang.IllegalArgumentException -> L215 p044bk.i -> L218
            r3.getClass()     // Catch: java.lang.Throwable -> L1c5 java.lang.IllegalArgumentException -> L215 p044bk.i -> L218
            com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse$Companion r4 = com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse.Companion     // Catch: java.lang.Throwable -> L1c5 java.lang.IllegalArgumentException -> L215 p044bk.i -> L218
            bk.c r4 = r4.serializer()     // Catch: java.lang.Throwable -> L1c5 java.lang.IllegalArgumentException -> L215 p044bk.i -> L218
            java.lang.Object r0 = r3.b(r4, r0)     // Catch: java.lang.Throwable -> L1c5 java.lang.IllegalArgumentException -> L215 p044bk.i -> L218
            com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse r0 = (com.apple.mediaservices.amsuikit.pageview.endpoints.VerySMSResponse) r0     // Catch: java.lang.Throwable -> L1c5 java.lang.IllegalArgumentException -> L215 p044bk.i -> L218
            java.lang.Integer r3 = r0.getSubCode()     // Catch: java.lang.Throwable -> L1c5
            if (r3 != 0) goto L1b5
            goto L1c9
        L1b5:
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L1c5
            r4 = 1
            if (r3 != r4) goto L1c9
            r1.getSessionId()     // Catch: java.lang.Throwable -> L1c5
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1c5
            N5.b0.b(r2, r12)
            return r0
        L1c5:
            r0 = move-exception
            r1 = r0
            goto L23b
        L1c9:
            java.lang.String r3 = r0.getErrorMessageKey()     // Catch: java.lang.Throwable -> L1c5
            if (r3 != 0) goto L208
            java.lang.String r3 = r0.getErrorMessage()     // Catch: java.lang.Throwable -> L1c5
            if (r3 != 0) goto L208
            java.lang.Integer r3 = r0.getSubCode()     // Catch: java.lang.Throwable -> L1c5
            if (r3 == 0) goto L1fa
            java.lang.Integer r3 = r0.getSubCode()     // Catch: java.lang.Throwable -> L1c5
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L1c5
            if (r3 < 0) goto L1fa
            java.lang.Integer r0 = r0.getSubCode()     // Catch: java.lang.Throwable -> L1c5
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L1c5
            java.lang.String r1 = r1.getCarrierName()     // Catch: java.lang.Throwable -> L1c5
            handleSubCodeErrorFromApi(r0, r1)     // Catch: java.lang.Throwable -> L1c5
            ai.h r0 = new ai.h     // Catch: java.lang.Throwable -> L1c5
            r0.<init>()     // Catch: java.lang.Throwable -> L1c5
            throw r0     // Catch: java.lang.Throwable -> L1c5
        L1fa:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r3 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError     // Catch: java.lang.Throwable -> L1c5
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r4 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError     // Catch: java.lang.Throwable -> L1c5
            java.lang.String r7 = "unknown error"
            r5 = 0
            r6 = 0
            r8 = 6
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L1c5
            throw r3     // Catch: java.lang.Throwable -> L1c5
        L208:
            java.lang.String r0 = r0.getErrorMessageKey()     // Catch: java.lang.Throwable -> L1c5
            handleErrorMessageFromApi(r0)     // Catch: java.lang.Throwable -> L1c5
            ai.h r0 = new ai.h     // Catch: java.lang.Throwable -> L1c5
            r0.<init>()     // Catch: java.lang.Throwable -> L1c5
            throw r0     // Catch: java.lang.Throwable -> L1c5
        L215:
            r0 = move-exception
            r6 = r0
            goto L21b
        L218:
            r0 = move-exception
            r6 = r0
            goto L22b
        L21b:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r3 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError     // Catch: java.lang.Throwable -> L1c5
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r4 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError     // Catch: java.lang.Throwable -> L1c5
            java.lang.String r5 = r1.getCarrierName()     // Catch: java.lang.Throwable -> L1c5
            r9 = 0
            r7 = 0
            r8 = 8
            r3.<init>(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L1c5
            throw r3     // Catch: java.lang.Throwable -> L1c5
        L22b:
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r3 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError     // Catch: java.lang.Throwable -> L1c5
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r4 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError     // Catch: java.lang.Throwable -> L1c5
            java.lang.String r5 = r1.getCarrierName()     // Catch: java.lang.Throwable -> L1c5
            r9 = 0
            r7 = 0
            r8 = 8
            r3.<init>(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L1c5
            throw r3     // Catch: java.lang.Throwable -> L1c5
        L23b:
            throw r1     // Catch: java.lang.Throwable -> L23c
        L23c:
            r0 = move-exception
            N5.b0.b(r2, r1)
            throw r0
        L241:
            boolean r2 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r2 == 0) goto L259
            com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
            com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r2 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r3 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError
            java.lang.String r1 = r1.getCarrierName()
            java.lang.String r4 = "verify sms execute task failed"
            r2.<init>(r3, r1, r0, r4)
            throw r2
        L259:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L25f:
            boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r1 == 0) goto L277
            com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
            com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError
            java.lang.String r3 = r14.getCarrierName()
            java.lang.String r4 = "verify sms encode task failed"
            r1.<init>(r2, r3, r0, r4)
            throw r1
        L277:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L27d:
            boolean r0 = r3 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r0 == 0) goto L295
            com.apple.mediaservices.amskit.bindings.Expected$Failure r3 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r3
            com.apple.mediaservices.amskit.AMSException r0 = r3.getException()
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError
            java.lang.String r3 = r14.getCarrierName()
            java.lang.String r4 = "failed to get send-sms-code url"
            r1.<init>(r2, r3, r0, r4)
            throw r1
        L295:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L29b:
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r0 == 0) goto L2b3
            com.apple.mediaservices.amskit.bindings.Expected$Failure r2 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r2
            com.apple.mediaservices.amskit.AMSException r0 = r2.getException()
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError
            com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError$ErrorCode r2 = com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError.ErrorCode.GeneralError
            java.lang.String r3 = r14.getCarrierName()
            java.lang.String r4 = "failed to load bag"
            r1.<init>(r2, r3, r0, r4)
            throw r1
        L2b3:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }
}
