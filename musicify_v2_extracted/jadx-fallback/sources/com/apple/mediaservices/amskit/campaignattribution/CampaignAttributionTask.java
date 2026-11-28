package com.apple.mediaservices.amskit.campaignattribution;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Ljava/net/URL;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "OptionsBuilder", "Options", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CampaignAttributionTask {
    public static final com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "", "native", "Lcom/apple/mediaservices/amskit/bindings/Options;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/Options;)V", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/Options;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {
        public static final com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.Options.Companion Companion = null;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        private final com.apple.mediaservices.amskit.bindings.Options f7native;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options$Companion;", "", "<init>", "()V", "Ljava/net/URL;", "url", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "", "ignoreMarketing", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$OptionsBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "build", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;ZLoi/l;)Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.OptionsBuilder r0) {
                    kotlin.Unit r0 = build$lambda$0(r0)
                    return r0
            }

            public static /* synthetic */ com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.Options build$default(com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.Options.Companion r6, java.net.URL r7, com.apple.mediaservices.amskit.accounts.MediaAccount r8, com.apple.mediaservices.amskit.bag.BagService r9, boolean r10, p308oi.l r11, int r12, java.lang.Object r13) {
                    r12 = r12 & 16
                    if (r12 == 0) goto Lb
                    O4.x r11 = new O4.x
                    r12 = 8
                    r11.<init>(r12)
                Lb:
                    r0 = r6
                    r1 = r7
                    r2 = r8
                    r3 = r9
                    r4 = r10
                    r5 = r11
                    com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$Options r6 = r0.build(r1, r2, r3, r4, r5)
                    return r6
            }

            private static final kotlin.Unit build$lambda$0(com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.OptionsBuilder r1) {
                    java.lang.String r0 = "<this>"
                    kotlin.jvm.internal.l.g(r1, r0)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }

            public final com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.Options build(java.net.URL r1, com.apple.mediaservices.amskit.accounts.MediaAccount r2, com.apple.mediaservices.amskit.bag.BagService r3, boolean r4, p308oi.l<? super com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.OptionsBuilder, kotlin.Unit> r5) {
                    r0 = this;
                    java.lang.String r0 = "url"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "bagService"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "block"
                    kotlin.jvm.internal.l.g(r5, r0)
                    com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$OptionsBuilder r0 = new com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$OptionsBuilder
                    r0.<init>(r1, r2, r3, r4)
                    r5.invoke(r0)
                    com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$Options r0 = r0.build()
                    return r0
            }
        }

        static {
                com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$Options$Companion r0 = new com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$Options$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.Options.Companion = r0
                return
        }

        public Options(com.apple.mediaservices.amskit.bindings.Options r2) {
                r1 = this;
                java.lang.String r0 = "native"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f7native = r2
                return
        }

        public final com.apple.mediaservices.amskit.bindings.Options getNative$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.Options r0 = r0.f7native
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u0004\u0010\u000eJ\u0006\u0010\u0011\u001a\u00020\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$OptionsBuilder;", "", "native", "Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;)V", "url", "Ljava/net/URL;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "ignoreMarketing", "", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Z)V", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;", "build", "Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OptionsBuilder {

        /* JADX INFO: renamed from: native, reason: not valid java name */
        private final com.apple.mediaservices.amskit.bindings.OptionsBuilder f8native;

        public OptionsBuilder(com.apple.mediaservices.amskit.bindings.OptionsBuilder r2) {
                r1 = this;
                java.lang.String r0 = "native"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f8native = r2
                return
        }

        public OptionsBuilder(java.net.URL r2, com.apple.mediaservices.amskit.accounts.MediaAccount r3, com.apple.mediaservices.amskit.bag.BagService r4, boolean r5) {
                r1 = this;
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "bagService"
                kotlin.jvm.internal.l.g(r4, r0)
                com.apple.mediaservices.amskit.bindings.OptionsBuilder r0 = new com.apple.mediaservices.amskit.bindings.OptionsBuilder
                com.apple.mediaservices.amskit.bindings.AMSURL r2 = com.apple.mediaservices.amskit.bindings.AMSURLKt.toAMSURL(r2)
                if (r3 == 0) goto L18
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3 = r3.getInternal$AMSKit_fullRelease()
                if (r3 != 0) goto L1d
            L18:
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3 = new com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor
                r3.<init>()
            L1d:
                com.apple.mediaservices.amskit.bag.BagServiceImpl r4 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r4
                com.apple.mediaservices.amskit.bindings.BagService r4 = r4.getBag()
                r0.<init>(r2, r3, r4, r5)
                r1.<init>(r0)
                return
        }

        public final com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.Options build() {
                r2 = this;
                com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$Options r0 = new com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$Options
                com.apple.mediaservices.amskit.bindings.OptionsBuilder r2 = r2.f8native
                com.apple.mediaservices.amskit.bindings.Options r2 = r2.build()
                java.lang.String r1 = "build(...)"
                kotlin.jvm.internal.l.f(r2, r1)
                r0.<init>(r2)
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.OptionsBuilder getNative$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.OptionsBuilder r0 = r0.f8native
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask", f = "CampaignAttributionTask.kt", l = {31}, m = "perform")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.perform(r0, r0, r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask r0 = new com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask
            r0.<init>()
            com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.INSTANCE = r0
            return
    }

    private CampaignAttributionTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ java.net.URL a(com.apple.mediaservices.amskit.bindings.AMSURL r0) {
            java.net.URL r0 = perform$lambda$0(r0)
            return r0
    }

    private static final java.net.URL perform$lambda$0(com.apple.mediaservices.amskit.bindings.AMSURL r0) {
            java.net.URL r0 = r0.toURL$AMSKit_fullRelease()
            return r0
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r5, com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.Options r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<java.net.URL>> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$perform$1 r0 = (com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$perform$1 r0 = new com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$perform$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L48
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            com.apple.mediaservices.amskit.bindings.Session r4 = r5.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.Options r5 = r6.getNative$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.AMSURLTask r4 = com.apple.mediaservices.amskit.bindings.campaignattribution.CampaignAttributionTaskBindings.perform(r4, r5)
            r0.label = r2
            r5 = 0
            java.lang.Object r4 = r4.await(r5, r0)
            if (r4 != r7) goto L48
            return r7
        L48:
            com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
            I.J0 r5 = new I.J0
            r6 = 5
            r5.<init>(r6)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r5)
            return r4
    }
}
