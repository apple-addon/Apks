package com.apple.mediaservices.amskit.mediaapi;

import ai.C8538o;
import ai.C8541r;
import ai.InterfaceC8527d;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.AccountProvider;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.BagService;
import com.apple.mediaservices.amskit.bindings.CachedTokenProvider;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties;
import com.apple.mediaservices.amskit.bindings.MediaTokenRefreshPropertiesGuaranteedTask;
import com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptions;
import com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder;
import com.apple.mediaservices.amskit.bindings.MediaTokenTask;
import com.apple.mediaservices.amskit.bindings.QueryParams;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0101g;
import p389Sb.C6074j0;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\n¢\u0006\u0004\b\b\u0010\u000bJ\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;", "", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "provider", "Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;", "bag", "Lcom/apple/mediaservices/amskit/bindings/BagService;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;Lcom/apple/mediaservices/amskit/bindings/BagService;)V", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;)V", "load", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;", "options", "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;", "(Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "OptionsBuilder", "Options", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaTokenService {
    private final AMSKit amsKit;
    private final BagService bag;
    private final com.apple.mediaservices.amskit.bindings.MediaTokenProvider provider;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\r8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;", "", "native", "Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptions;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptions;)V", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptions;", "forceRefresh", "", "getForceRefresh", "()Z", "additionalQueryParams", "", "Lkotlin/Pair;", "", "getAdditionalQueryParams", "()Ljava/lang/Iterable;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Options {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final MediaTokenServiceOptions native;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;", "invoke", "()Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;", "", "block", "build", "(Loi/l;)Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$0(OptionsBuilder build) {
                C19981l.m26525g(build, "$this$build");
                return Unit.f64582a;
            }

            public final Options build(InterfaceC21233l<? super OptionsBuilder, Unit> block) {
                C19981l.m26525g(block, "block");
                OptionsBuilder optionsBuilder = new OptionsBuilder();
                block.invoke(optionsBuilder);
                return optionsBuilder.build();
            }

            public final Options invoke() {
                return build(new C0101g(5));
            }

            private Companion() {
            }
        }

        public Options(MediaTokenServiceOptions mediaTokenServiceOptions) {
            C19981l.m26525g(mediaTokenServiceOptions, "native");
            this.native = mediaTokenServiceOptions;
        }

        public final Iterable<Pair<String, String>> getAdditionalQueryParams() {
            QueryParams additionalQueryParams = this.native.getAdditionalQueryParams();
            C19981l.m26524f(additionalQueryParams, "getAdditionalQueryParams(...)");
            return additionalQueryParams;
        }

        public final boolean getForceRefresh() {
            return this.native.getForceRefresh();
        }

        /* JADX INFO: renamed from: getNative$AMSKit_fullRelease, reason: from getter */
        public final MediaTokenServiceOptions getNative() {
            return this.native;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.mediaapi.MediaTokenService$load$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.mediaapi.MediaTokenService", m24904f = "MediaTokenService.kt", m24905l = {35, 47, 48}, m24906m = "load")
    public static final class C158741 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C158741(Continuation<? super C158741> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaTokenService.this.load(null, this);
        }
    }

    private MediaTokenService(AMSKit aMSKit, com.apple.mediaservices.amskit.bindings.MediaTokenProvider mediaTokenProvider, BagService bagService) {
        this.amsKit = aMSKit;
        this.provider = mediaTokenProvider;
        this.bag = bagService;
    }

    public static /* synthetic */ Object load$default(MediaTokenService mediaTokenService, Options options, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            options = Options.INSTANCE.invoke();
        }
        return mediaTokenService.load(options, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaToken load$lambda$0(MediaTokenRefreshProperties mediaTokenRefreshProperties, com.apple.mediaservices.amskit.bindings.MediaToken mediaToken) {
        C19981l.m26522d(mediaToken);
        C19981l.m26522d(mediaTokenRefreshProperties);
        return new MediaToken(mediaToken, mediaTokenRefreshProperties);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object load(Options options, Continuation<? super Expected<MediaToken>> continuation) {
        C158741 c158741;
        Expected expected;
        Expected expected2;
        if (continuation instanceof C158741) {
            c158741 = (C158741) continuation;
            int i10 = c158741.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158741.label = i10 - Integer.MIN_VALUE;
            } else {
                c158741 = new C158741(continuation);
            }
        } else {
            c158741 = new C158741(continuation);
        }
        Object localMediaAccount = c158741.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158741.label;
        if (i11 == 0) {
            C8541r.m11034b(localMediaAccount);
            AccountProvider accountProvider = new AccountProvider(this.amsKit);
            String identifier = this.amsKit.getBundleInfo().getIdentifier();
            C19981l.m26524f(identifier, "getIdentifier(...)");
            c158741.L$0 = options;
            c158741.label = 1;
            localMediaAccount = accountProvider.getLocalMediaAccount(identifier, c158741);
            if (localMediaAccount != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            options = (Options) c158741.L$0;
            C8541r.m11034b(localMediaAccount);
        } else {
            if (i11 == 2) {
                C8541r.m11034b(localMediaAccount);
                expected = (Expected) localMediaAccount;
                MediaTokenRefreshPropertiesGuaranteedTask mediaTokenRefreshPropertiesGuaranteedTaskMake = MediaTokenRefreshProperties.make(this.bag);
                c158741.L$0 = expected;
                c158741.label = 3;
                localMediaAccount = mediaTokenRefreshPropertiesGuaranteedTaskMake.await(null, c158741);
                if (localMediaAccount != enumC18475a) {
                    expected2 = expected;
                }
                return enumC18475a;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            expected2 = (Expected) c158741.L$0;
            C8541r.m11034b(localMediaAccount);
        }
        return ExpectedKt.map(expected2, new C6074j0((MediaTokenRefreshProperties) localMediaAccount, 6));
        MediaAccount mediaAccount = (MediaAccount) ((Expected) localMediaAccount).getOrNull();
        if (mediaAccount == null) {
            return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.noAccount, AMSException.Category.Accounts, "no account found", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
        }
        MediaTokenTask mediaTokenTaskLoad = this.provider.load(mediaAccount.getInternal(), options.getNative());
        com.apple.mediaservices.amskit.bindings.MediaTokenProvider mediaTokenProvider = this.provider;
        c158741.L$0 = null;
        c158741.label = 2;
        localMediaAccount = mediaTokenTaskLoad.await(mediaTokenProvider, c158741);
        if (localMediaAccount != enumC18475a) {
            expected = (Expected) localMediaAccount;
            MediaTokenRefreshPropertiesGuaranteedTask mediaTokenRefreshPropertiesGuaranteedTaskMake2 = MediaTokenRefreshProperties.make(this.bag);
            c158741.L$0 = expected;
            c158741.label = 3;
            localMediaAccount = mediaTokenRefreshPropertiesGuaranteedTaskMake2.await(null, c158741);
            if (localMediaAccount != enumC18475a) {
                expected2 = expected;
                return ExpectedKt.map(expected2, new C6074j0((MediaTokenRefreshProperties) localMediaAccount, 6));
            }
        }
        return enumC18475a;
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RH\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b2\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00108G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;", "", "nativeOptionsBuilder", "Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;)V", "()V", "value", "", "Lkotlin/Pair;", "", "additionalQueryParams", "getAdditionalQueryParams", "()Ljava/util/List;", "setAdditionalQueryParams", "(Ljava/util/List;)V", "", "forceRefresh", "getForceRefresh", "()Z", "setForceRefresh", "(Z)V", "build", "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class OptionsBuilder {
        private final MediaTokenServiceOptionsBuilder nativeOptionsBuilder;

        private OptionsBuilder(MediaTokenServiceOptionsBuilder mediaTokenServiceOptionsBuilder) {
            this.nativeOptionsBuilder = mediaTokenServiceOptionsBuilder;
        }

        public final Options build() {
            MediaTokenServiceOptions mediaTokenServiceOptionsBuild = this.nativeOptionsBuilder.build();
            C19981l.m26524f(mediaTokenServiceOptionsBuild, "build(...)");
            return new Options(mediaTokenServiceOptionsBuild);
        }

        @InterfaceC8527d
        public final List<Pair<String, String>> getAdditionalQueryParams() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final boolean getForceRefresh() {
            throw new C8538o();
        }

        public final void setAdditionalQueryParams(List<Pair<String, String>> value) {
            C19981l.m26525g(value, "value");
            this.nativeOptionsBuilder.withAdditionalQueryParams(QueryParams.INSTANCE.fromPairs(value));
        }

        public final void setForceRefresh(boolean z10) {
            this.nativeOptionsBuilder.withForceRefresh(z10);
        }

        public OptionsBuilder() {
            this(new MediaTokenServiceOptionsBuilder());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaTokenService(AMSKit amsKit, com.apple.mediaservices.amskit.bag.BagService bag) {
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(bag, "bag");
        BagServiceImpl bagServiceImpl = (BagServiceImpl) bag;
        com.apple.mediaservices.amskit.bindings.MediaTokenProvider mediaTokenProviderMake = CachedTokenProvider.make(amsKit.getSessionOrThrow(), bagServiceImpl.getBag());
        C19981l.m26524f(mediaTokenProviderMake, "make(...)");
        this(amsKit, mediaTokenProviderMake, bagServiceImpl.getBag());
    }
}
