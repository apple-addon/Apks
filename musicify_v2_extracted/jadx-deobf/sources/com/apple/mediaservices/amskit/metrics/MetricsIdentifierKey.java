package com.apple.mediaservices.amskit.metrics;

import ai.C8537n;
import ai.C8541r;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagImpl;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.IBag;
import com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding;
import fi.EnumC18475a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;", "", "binding", "Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;)V", "getBinding$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;", "key", "", "getKey", "()Ljava/lang/String;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MetricsIdentifierKey {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "MetricsIdentifierKey";
    private final MetricsIdentifierKeyBinding binding;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0005J2\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0010J2\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0013J*\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey$Companion;", "", "<init>", "()V", "TAG", "", "make", "Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bagNamespace", "accountIdentity", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "clientDomain", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bagDomain", "resetIntervalSeconds", "", AccountProperties.DSID, "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public static /* synthetic */ MetricsIdentifierKey make$default(Companion companion, String str, long j10, long j11, String str2, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                str2 = null;
            }
            return companion.make(str, j10, j11, str2);
        }

        public final MetricsIdentifierKey make(Bag bag, String bagNamespace, AccountIdentity accountIdentity, String clientDomain) {
            C19981l.m26525g(bagNamespace, "bagNamespace");
            MetricsIdentifierKeyBinding.Companion companion = MetricsIdentifierKeyBinding.INSTANCE;
            BagImpl bagImpl = bag instanceof BagImpl ? (BagImpl) bag : null;
            IBag bag2 = bagImpl != null ? bagImpl.getBag() : null;
            if (accountIdentity == null) {
                accountIdentity = AccountIdentity.INSTANCE.local();
            }
            return new MetricsIdentifierKey(companion.make(bag2, bagNamespace, accountIdentity.getNative(), clientDomain));
        }

        private Companion() {
        }

        public final Object make(BagService bagService, String str, MediaAccount mediaAccount, String str2, Continuation<? super MetricsIdentifierKey> continuation) {
            return make(bagService, str, mediaAccount != null ? mediaAccount.getIdentity() : null, str2, continuation);
        }

        public final MetricsIdentifierKey make(String bagDomain, long resetIntervalSeconds, long dsid, String clientDomain) {
            C19981l.m26525g(bagDomain, "bagDomain");
            return new MetricsIdentifierKey(MetricsIdentifierKeyBinding.INSTANCE.make(bagDomain, new Chrono.Seconds(resetIntervalSeconds), dsid, clientDomain));
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        public final Object make(BagService bagService, String str, AccountIdentity accountIdentity, String str2, Continuation<? super MetricsIdentifierKey> continuation) {
            MetricsIdentifierKey$Companion$make$1 metricsIdentifierKey$Companion$make$1;
            Object value;
            if (continuation instanceof MetricsIdentifierKey$Companion$make$1) {
                metricsIdentifierKey$Companion$make$1 = (MetricsIdentifierKey$Companion$make$1) continuation;
                int i10 = metricsIdentifierKey$Companion$make$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    metricsIdentifierKey$Companion$make$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    metricsIdentifierKey$Companion$make$1 = new MetricsIdentifierKey$Companion$make$1(this, continuation);
                }
            } else {
                metricsIdentifierKey$Companion$make$1 = new MetricsIdentifierKey$Companion$make$1(this, continuation);
            }
            MetricsIdentifierKey$Companion$make$1 metricsIdentifierKey$Companion$make$2 = metricsIdentifierKey$Companion$make$1;
            Object objCreateBag$default = metricsIdentifierKey$Companion$make$2.result;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = metricsIdentifierKey$Companion$make$2.label;
            if (i11 == 0) {
                C8541r.m11034b(objCreateBag$default);
                metricsIdentifierKey$Companion$make$2.L$0 = str;
                metricsIdentifierKey$Companion$make$2.L$1 = accountIdentity;
                metricsIdentifierKey$Companion$make$2.L$2 = str2;
                metricsIdentifierKey$Companion$make$2.label = 1;
                objCreateBag$default = BagService.createBag$default(bagService, null, null, false, metricsIdentifierKey$Companion$make$2, 7, null);
                if (objCreateBag$default == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) metricsIdentifierKey$Companion$make$2.L$2;
                accountIdentity = (AccountIdentity) metricsIdentifierKey$Companion$make$2.L$1;
                str = (String) metricsIdentifierKey$Companion$make$2.L$0;
                C8541r.m11034b(objCreateBag$default);
            }
            Expected expected = (Expected) objCreateBag$default;
            if (expected instanceof Expected.Success) {
                value = ((Expected.Success) expected).getValue();
            } else {
                if (!(expected instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                ((Expected.Failure) expected).getException();
                value = null;
            }
            BagImpl bagImpl = value instanceof BagImpl ? (BagImpl) value : null;
            MetricsIdentifierKeyBinding.Companion companion = MetricsIdentifierKeyBinding.INSTANCE;
            IBag bag = bagImpl != null ? bagImpl.getBag() : null;
            if (accountIdentity == null) {
                accountIdentity = AccountIdentity.INSTANCE.local();
            }
            return new MetricsIdentifierKey(companion.make(bag, str, accountIdentity.getNative(), str2));
        }
    }

    public MetricsIdentifierKey(MetricsIdentifierKeyBinding binding) {
        C19981l.m26525g(binding, "binding");
        this.binding = binding;
    }

    /* JADX INFO: renamed from: getBinding$AMSKit_fullRelease, reason: from getter */
    public final MetricsIdentifierKeyBinding getBinding() {
        return this.binding;
    }

    public final String getKey() {
        return this.binding.buildKey();
    }
}
