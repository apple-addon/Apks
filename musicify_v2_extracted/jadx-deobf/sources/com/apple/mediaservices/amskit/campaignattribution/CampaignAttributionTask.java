package com.apple.mediaservices.amskit.campaignattribution;

import ai.C8541r;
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
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p170I.C2060J0;
import p298O4.C4391x;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000b¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Ljava/net/URL;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "OptionsBuilder", "Options", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CampaignAttributionTask {
    public static final CampaignAttributionTask INSTANCE = new CampaignAttributionTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "", "native", "Lcom/apple/mediaservices/amskit/bindings/Options;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/Options;)V", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/Options;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final com.apple.mediaservices.amskit.bindings.Options native;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options$Companion;", "", "<init>", "()V", "Ljava/net/URL;", "url", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "", "ignoreMarketing", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$OptionsBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "build", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;ZLoi/l;)Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Options build$default(Companion companion, URL url, MediaAccount mediaAccount, BagService bagService, boolean z10, InterfaceC21233l interfaceC21233l, int i10, Object obj) {
                if ((i10 & 16) != 0) {
                    interfaceC21233l = new C4391x(8);
                }
                return companion.build(url, mediaAccount, bagService, z10, interfaceC21233l);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit build$lambda$0(OptionsBuilder optionsBuilder) {
                C19981l.m26525g(optionsBuilder, "<this>");
                return Unit.f64582a;
            }

            public final Options build(URL url, MediaAccount account, BagService bagService, boolean ignoreMarketing, InterfaceC21233l<? super OptionsBuilder, Unit> block) {
                C19981l.m26525g(url, "url");
                C19981l.m26525g(bagService, "bagService");
                C19981l.m26525g(block, "block");
                OptionsBuilder optionsBuilder = new OptionsBuilder(url, account, bagService, ignoreMarketing);
                block.invoke(optionsBuilder);
                return optionsBuilder.build();
            }

            private Companion() {
            }
        }

        public Options(com.apple.mediaservices.amskit.bindings.Options options) {
            C19981l.m26525g(options, "native");
            this.native = options;
        }

        /* JADX INFO: renamed from: getNative$AMSKit_fullRelease, reason: from getter */
        public final com.apple.mediaservices.amskit.bindings.Options getNative() {
            return this.native;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u0004\u0010\u000eJ\u0006\u0010\u0011\u001a\u00020\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$OptionsBuilder;", "", "native", "Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;)V", "url", "Ljava/net/URL;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "ignoreMarketing", "", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Z)V", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;", "build", "Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class OptionsBuilder {
        private final com.apple.mediaservices.amskit.bindings.OptionsBuilder native;

        public OptionsBuilder(com.apple.mediaservices.amskit.bindings.OptionsBuilder optionsBuilder) {
            C19981l.m26525g(optionsBuilder, "native");
            this.native = optionsBuilder;
        }

        public final Options build() {
            com.apple.mediaservices.amskit.bindings.Options optionsBuild = this.native.build();
            C19981l.m26524f(optionsBuild, "build(...)");
            return new Options(optionsBuild);
        }

        /* JADX INFO: renamed from: getNative$AMSKit_fullRelease, reason: from getter */
        public final com.apple.mediaservices.amskit.bindings.OptionsBuilder getNative() {
            return this.native;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public OptionsBuilder(URL url, MediaAccount mediaAccount, BagService bagService, boolean z10) {
            MediaAccountAdaptor internal$AMSKit_fullRelease;
            C19981l.m26525g(url, "url");
            C19981l.m26525g(bagService, "bagService");
            this(new com.apple.mediaservices.amskit.bindings.OptionsBuilder(AMSURLKt.toAMSURL(url), (mediaAccount == null || (internal$AMSKit_fullRelease = mediaAccount.getInternal()) == null) ? new MediaAccountAdaptor() : internal$AMSKit_fullRelease, ((BagServiceImpl) bagService).getBag(), z10));
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask$perform$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask", m24904f = "CampaignAttributionTask.kt", m24905l = {31}, m24906m = "perform")
    public static final class C158591 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C158591(Continuation<? super C158591> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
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
        C158591 c158591;
        if (continuation instanceof C158591) {
            c158591 = (C158591) continuation;
            int i10 = c158591.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158591.label = i10 - Integer.MIN_VALUE;
            } else {
                c158591 = new C158591(continuation);
            }
        } else {
            c158591 = new C158591(continuation);
        }
        Object objAwait = c158591.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158591.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwait);
            AMSURLTask aMSURLTaskPerform = CampaignAttributionTaskBindings.perform(aMSKit.getSessionOrThrow(), options.getNative());
            c158591.label = 1;
            objAwait = aMSURLTaskPerform.await(null, c158591);
            if (objAwait == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new C2060J0(5));
    }
}
