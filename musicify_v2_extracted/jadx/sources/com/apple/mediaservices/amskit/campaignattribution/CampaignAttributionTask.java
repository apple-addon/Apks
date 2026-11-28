package com.apple.mediaservices.amskit.campaignattribution;

import I.J0;
import O4.C1813x;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.AMSURLKt;
import com.apple.mediaservices.amskit.bindings.AMSURLTask;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.bindings.campaignattribution.CampaignAttributionTaskBindings;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Ljava/net/URL;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "OptionsBuilder", "Options", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CampaignAttributionTask {
    public static final CampaignAttributionTask INSTANCE = new CampaignAttributionTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "", "native", "Lcom/apple/mediaservices/amskit/bindings/Options;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/Options;)V", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/Options;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final com.apple.mediaservices.amskit.bindings.Options native;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options$Companion;", "", "<init>", "()V", "Ljava/net/URL;", "url", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "", "ignoreMarketing", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$OptionsBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "build", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;ZLoi/l;)Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Options build$default(Companion companion, URL url, MediaAccount mediaAccount, BagService bagService, boolean z10, l lVar, int i10, Object obj) {
                if ((i10 & 16) != 0) {
                    lVar = new C1813x(8);
                }
                return companion.build(url, mediaAccount, bagService, z10, lVar);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit build$lambda$0(OptionsBuilder optionsBuilder) {
                kotlin.jvm.internal.l.g(optionsBuilder, "<this>");
                return Unit.f62964a;
            }

            public final Options build(URL url, MediaAccount account, BagService bagService, boolean ignoreMarketing, l<? super OptionsBuilder, Unit> block) {
                kotlin.jvm.internal.l.g(url, "url");
                kotlin.jvm.internal.l.g(bagService, "bagService");
                kotlin.jvm.internal.l.g(block, "block");
                OptionsBuilder optionsBuilder = new OptionsBuilder(url, account, bagService, ignoreMarketing);
                block.invoke(optionsBuilder);
                return optionsBuilder.build();
            }

            private Companion() {
            }
        }

        public Options(com.apple.mediaservices.amskit.bindings.Options options) {
            kotlin.jvm.internal.l.g(options, "native");
            this.native = options;
        }

        /* JADX INFO: renamed from: getNative$AMSKit_fullRelease, reason: from getter */
        public final com.apple.mediaservices.amskit.bindings.Options getNative() {
            return this.native;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u0004\u0010\u000eJ\u0006\u0010\u0011\u001a\u00020\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$OptionsBuilder;", "", "native", "Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;)V", "url", "Ljava/net/URL;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "ignoreMarketing", "", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Z)V", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;", "build", "Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OptionsBuilder {
        private final com.apple.mediaservices.amskit.bindings.OptionsBuilder native;

        public OptionsBuilder(com.apple.mediaservices.amskit.bindings.OptionsBuilder optionsBuilder) {
            kotlin.jvm.internal.l.g(optionsBuilder, "native");
            this.native = optionsBuilder;
        }

        public final Options build() {
            com.apple.mediaservices.amskit.bindings.Options optionsBuild = this.native.build();
            kotlin.jvm.internal.l.f(optionsBuild, "build(...)");
            return new Options(optionsBuild);
        }

        /* JADX INFO: renamed from: getNative$AMSKit_fullRelease, reason: from getter */
        public final com.apple.mediaservices.amskit.bindings.OptionsBuilder getNative() {
            return this.native;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public OptionsBuilder(URL url, MediaAccount mediaAccount, BagService bagService, boolean z10) {
            MediaAccountAdaptor internal$AMSKit_fullRelease;
            kotlin.jvm.internal.l.g(url, "url");
            kotlin.jvm.internal.l.g(bagService, "bagService");
            this(new com.apple.mediaservices.amskit.bindings.OptionsBuilder(AMSURLKt.toAMSURL(url), (mediaAccount == null || (internal$AMSKit_fullRelease = mediaAccount.getInternal()) == null) ? new MediaAccountAdaptor() : internal$AMSKit_fullRelease, ((BagServiceImpl) bagService).getBag(), z10));
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask", f = "CampaignAttributionTask.kt", l = {31}, m = "perform")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CampaignAttributionTask.this.perform(null, null, this);
        }
    }

    private CampaignAttributionTask() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object perform(AMSKit aMSKit, Options options, Continuation<? super Expected<URL>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(objAwait);
            AMSURLTask aMSURLTaskPerform = CampaignAttributionTaskBindings.perform(aMSKit.getSessionOrThrow(), options.getNative());
            anonymousClass1.label = 1;
            objAwait = aMSURLTaskPerform.await(null, anonymousClass1);
            if (objAwait == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new J0(5));
    }
}
