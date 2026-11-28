package com.apple.mediaservices.amskit.bag;

import ai.C8537n;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Date;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p355Qj.InterfaceC4864g;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00162\u00020\u0001:\u0005\u0017\u0018\u0019\u001a\u0016J4\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fH'¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0001\u0001\u001bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001cÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService;", "", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;", "expiredDataUsage", "Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;", "autoUpdatePolicy", "", "permitPersistedData", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "createBag", "(Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "limitedToKeys", "LQj/g;", "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;", "addChangeObserver", "(Ljava/util/Set;)LQj/g;", "", "addInvalidatedObserver", "()LQj/g;", "Companion", "ExpiredDataUsage", "AutoUpdatePolicy", "AccountSource", "BagChange", "Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface BagService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;", "", "ActiveAccount", "Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource$ActiveAccount;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public interface AccountSource {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource$ActiveAccount;", "Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;", "<init>", "()V", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class ActiveAccount implements AccountSource {
            public static final ActiveAccount INSTANCE = new ActiveAccount();

            private ActiveAccount() {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;", "", "<init>", "(Ljava/lang/String;I)V", "Never", "Opportunistically", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum AutoUpdatePolicy {
        Never,
        Opportunistically;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<AutoUpdatePolicy> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;", "", "changedKeys", "", "", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "<init>", "(Ljava/util/Set;Lcom/apple/mediaservices/amskit/bag/BagService;)V", "getChangedKeys", "()Ljava/util/Set;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class BagChange {
        private final BagService bagService;
        private final Set<String> changedKeys;

        public BagChange(Set<String> changedKeys, BagService bagService) {
            C19981l.m26525g(changedKeys, "changedKeys");
            C19981l.m26525g(bagService, "bagService");
            this.changedKeys = changedKeys;
            this.bagService = bagService;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BagChange copy$default(BagChange bagChange, Set set, BagService bagService, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                set = bagChange.changedKeys;
            }
            if ((i10 & 2) != 0) {
                bagService = bagChange.bagService;
            }
            return bagChange.copy(set, bagService);
        }

        public final Set<String> component1() {
            return this.changedKeys;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BagService getBagService() {
            return this.bagService;
        }

        public final BagChange copy(Set<String> changedKeys, BagService bagService) {
            C19981l.m26525g(changedKeys, "changedKeys");
            C19981l.m26525g(bagService, "bagService");
            return new BagChange(changedKeys, bagService);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BagChange)) {
                return false;
            }
            BagChange bagChange = (BagChange) other;
            return C19981l.m26521c(this.changedKeys, bagChange.changedKeys) && C19981l.m26521c(this.bagService, bagChange.bagService);
        }

        public final BagService getBagService() {
            return this.bagService;
        }

        public final Set<String> getChangedKeys() {
            return this.changedKeys;
        }

        public int hashCode() {
            return this.bagService.hashCode() + (this.changedKeys.hashCode() * 31);
        }

        public String toString() {
            return "BagChange(changedKeys=" + this.changedKeys + ", bagService=" + this.bagService + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;", "", "NotPermitted", "Permitted", "permittedWithMaxExpirationDuration", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$NotPermitted;", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$Permitted;", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$permittedWithMaxExpirationDuration;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public interface ExpiredDataUsage {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$NotPermitted;", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;", "<init>", "()V", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class NotPermitted implements ExpiredDataUsage {
            public static final NotPermitted INSTANCE = new NotPermitted();

            private NotPermitted() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$Permitted;", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;", "<init>", "()V", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Permitted implements ExpiredDataUsage {
            public static final Permitted INSTANCE = new Permitted();

            private Permitted() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$permittedWithMaxExpirationDuration;", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;", "LHj/a;", "maxExpirationDuration", "<init>", "(JLkotlin/jvm/internal/g;)V", "component1-UwyO8pc", "()J", "component1", "copy-LRDsOJo", "(J)Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$permittedWithMaxExpirationDuration;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getMaxExpirationDuration-UwyO8pc", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class permittedWithMaxExpirationDuration implements ExpiredDataUsage {
            private final long maxExpirationDuration;

            public /* synthetic */ permittedWithMaxExpirationDuration(long j10, C19976g c19976g) {
                this(j10);
            }

            /* JADX INFO: renamed from: copy-LRDsOJo$default, reason: not valid java name */
            public static /* synthetic */ permittedWithMaxExpirationDuration m32508copyLRDsOJo$default(permittedWithMaxExpirationDuration permittedwithmaxexpirationduration, long j10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = permittedwithmaxexpirationduration.maxExpirationDuration;
                }
                return permittedwithmaxexpirationduration.m32510copyLRDsOJo(j10);
            }

            /* JADX INFO: renamed from: component1-UwyO8pc, reason: not valid java name and from getter */
            public final long getMaxExpirationDuration() {
                return this.maxExpirationDuration;
            }

            /* JADX INFO: renamed from: copy-LRDsOJo, reason: not valid java name */
            public final permittedWithMaxExpirationDuration m32510copyLRDsOJo(long maxExpirationDuration) {
                return new permittedWithMaxExpirationDuration(maxExpirationDuration, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof permittedWithMaxExpirationDuration)) {
                    return false;
                }
                long j10 = this.maxExpirationDuration;
                long j11 = ((permittedWithMaxExpirationDuration) other).maxExpirationDuration;
                int i10 = C2035a.f6615d;
                return j10 == j11;
            }

            /* JADX INFO: renamed from: getMaxExpirationDuration-UwyO8pc, reason: not valid java name */
            public final long m32511getMaxExpirationDurationUwyO8pc() {
                return this.maxExpirationDuration;
            }

            public int hashCode() {
                long j10 = this.maxExpirationDuration;
                int i10 = C2035a.f6615d;
                return Long.hashCode(j10);
            }

            public String toString() {
                return "permittedWithMaxExpirationDuration(maxExpirationDuration=" + ((Object) C2035a.m3380u(this.maxExpirationDuration)) + ')';
            }

            private permittedWithMaxExpirationDuration(long j10) {
                this.maxExpirationDuration = j10;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ InterfaceC4864g addChangeObserver$default(BagService bagService, Set set, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addChangeObserver");
        }
        if ((i10 & 1) != 0) {
            set = null;
        }
        return bagService.addChangeObserver(set);
    }

    static /* synthetic */ Object createBag$default(BagService bagService, ExpiredDataUsage expiredDataUsage, AutoUpdatePolicy autoUpdatePolicy, boolean z10, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createBag");
        }
        if ((i10 & 1) != 0) {
            expiredDataUsage = ExpiredDataUsage.NotPermitted.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            autoUpdatePolicy = AutoUpdatePolicy.Never;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return bagService.createBag(expiredDataUsage, autoUpdatePolicy, z10, continuation);
    }

    InterfaceC4864g<BagChange> addChangeObserver(Set<String> limitedToKeys);

    InterfaceC4864g<Unit> addInvalidatedObserver();

    Object createBag(ExpiredDataUsage expiredDataUsage, AutoUpdatePolicy autoUpdatePolicy, boolean z10, Continuation<? super Expected<Bag>> continuation);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0086\u0002J5\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0086\u0002J3\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0087\u0002J\r\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bag/BagService$Companion;", "", "<init>", "()V", "invoke", "Lcom/apple/mediaservices/amskit/bag/BagService;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "accountSource", "Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;", "profile", "", "profileVersion", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "json", "expirationTime", "Ljava/util/Date;", "clearCache", "", "clearCache$AMSKit_fullRelease", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public static /* synthetic */ BagService invoke$default(Companion companion, AMSKit aMSKit, AndroidBundleInfo androidBundleInfo, AccountSource accountSource, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                androidBundleInfo = aMSKit.getBundleInfo();
            }
            if ((i10 & 4) != 0) {
                accountSource = AccountSource.ActiveAccount.INSTANCE;
            }
            return companion.invoke(aMSKit, androidBundleInfo, accountSource);
        }

        public final void clearCache$AMSKit_fullRelease() {
            com.apple.mediaservices.amskit.bindings.BagService.clearCache();
        }

        public final BagService invoke(AMSKit amsKit, AndroidBundleInfo bundleInfo, AccountSource accountSource) {
            C19981l.m26525g(amsKit, "amsKit");
            C19981l.m26525g(bundleInfo, "bundleInfo");
            C19981l.m26525g(accountSource, "accountSource");
            AndroidBundleInfo.BagProfile bagProfile = bundleInfo.getBagProfile();
            if (bagProfile == null) {
                throw new IllegalArgumentException("Bag profile was null");
            }
            String name = bagProfile.name;
            C19981l.m26524f(name, "name");
            String version = bagProfile.version;
            C19981l.m26524f(version, "version");
            return invoke(amsKit, name, version, bundleInfo, accountSource);
        }

        public static /* synthetic */ BagService invoke$default(Companion companion, AMSKit aMSKit, String str, String str2, AndroidBundleInfo androidBundleInfo, AccountSource accountSource, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                androidBundleInfo = aMSKit.getBundleInfo();
            }
            AndroidBundleInfo androidBundleInfo2 = androidBundleInfo;
            if ((i10 & 16) != 0) {
                accountSource = AccountSource.ActiveAccount.INSTANCE;
            }
            return companion.invoke(aMSKit, str, str2, androidBundleInfo2, accountSource);
        }

        public final BagService invoke(AMSKit amsKit, String profile, String profileVersion, AndroidBundleInfo bundleInfo, AccountSource accountSource) {
            C19981l.m26525g(amsKit, "amsKit");
            C19981l.m26525g(profile, "profile");
            C19981l.m26525g(profileVersion, "profileVersion");
            C19981l.m26525g(bundleInfo, "bundleInfo");
            C19981l.m26525g(accountSource, "accountSource");
            return new BagServiceImpl(amsKit, profile, profileVersion, bundleInfo);
        }

        public final Expected<BagService> invoke(AMSKit amsKit, String json, AndroidBundleInfo bundleInfo, Date expirationTime) {
            C19981l.m26525g(amsKit, "amsKit");
            C19981l.m26525g(json, "json");
            C19981l.m26525g(bundleInfo, "bundleInfo");
            C19981l.m26525g(expirationTime, "expirationTime");
            Expected<com.apple.mediaservices.amskit.bindings.BagService> expected = BagImpl.Helpers.bagFromString(amsKit.getSessionOrThrow(), BundleInfoWrapper.INSTANCE.invoke(bundleInfo), json, new Chrono.TimePoint(expirationTime)).toExpected();
            if (expected instanceof Expected.Success) {
                com.apple.mediaservices.amskit.bindings.BagService bagService = (com.apple.mediaservices.amskit.bindings.BagService) ((Expected.Success) expected).getValue();
                Expected.Companion companion = Expected.INSTANCE;
                C19981l.m26522d(bagService);
                return companion.success(new BagServiceImpl(bagService));
            }
            if (expected instanceof Expected.Failure) {
                return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
            }
            throw new C8537n();
        }

        public static /* synthetic */ Expected invoke$default(Companion companion, AMSKit aMSKit, String str, AndroidBundleInfo androidBundleInfo, Date date, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                androidBundleInfo = aMSKit.getBundleInfo();
            }
            if ((i10 & 8) != 0) {
                date = new Date();
                long time = date.getTime();
                int i11 = C2035a.f6615d;
                date.setTime(C2035a.m3373n(C1710a.m2907u(10, EnumC2037c.SECONDS)) + time);
            }
            return companion.invoke(aMSKit, str, androidBundleInfo, date);
        }
    }
}
