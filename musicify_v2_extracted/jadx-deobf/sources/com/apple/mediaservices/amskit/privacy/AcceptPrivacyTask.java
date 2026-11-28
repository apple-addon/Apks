package com.apple.mediaservices.amskit.privacy;

import ai.C8537n;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u001a\u001b\u001c\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0087@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;", "", "<init>", "()V", "accept", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", AMSStableIdentifier.COLUMN_IDENTIFIER, "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "syncOption", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;", "privacyProvider", "Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNeedsAcceptance", "", "getStatus", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;", "merge", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;", "acknowledgementData", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "PrivacyIdentifier", "SyncOptions", "Status", "MergeResult", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AcceptPrivacyTask {
    public static final AcceptPrivacyTask INSTANCE = new AcceptPrivacyTask();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\f\u0010\t¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$MergeResult;", "", "intValue", "", "<init>", "(I)V", "hasLocalMissing", "", "getHasLocalMissing", "()Z", "hasRemoteMissing", "getHasRemoteMissing", "isSame", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class MergeResult {
        private final int intValue;

        public MergeResult(int i10) {
            this.intValue = i10;
        }

        public final boolean getHasLocalMissing() {
            int i10 = this.intValue;
            int i11 = AppleMediaServicesCore.MergeResult.localMissing.value;
            return (i10 & i11) == i11;
        }

        public final boolean getHasRemoteMissing() {
            int i10 = this.intValue;
            int i11 = AppleMediaServicesCore.MergeResult.remoteMissing.value;
            return (i10 & i11) == i11;
        }

        public final boolean isSame() {
            return this.intValue == AppleMediaServicesCore.MergeResult.same.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", "", AMSStableIdentifier.COLUMN_IDENTIFIER, "", "<init>", "(Ljava/lang/String;)V", "getIdentifier$AMSKit_fullRelease", "()Ljava/lang/String;", "DevicesIdentifier", "MusicIdentifier", "TVIdentifier", "Custom", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$Custom;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$DevicesIdentifier;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$MusicIdentifier;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$TVIdentifier;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static abstract class PrivacyIdentifier {
        private final String identifier;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$Custom;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", AMSStableIdentifier.COLUMN_IDENTIFIER, "", "<init>", "(Ljava/lang/String;)V", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Custom extends PrivacyIdentifier {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Custom(String identifier) {
                super(identifier, null);
                C19981l.m26525g(identifier, "identifier");
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$DevicesIdentifier;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class DevicesIdentifier extends PrivacyIdentifier {
            public static final DevicesIdentifier INSTANCE = new DevicesIdentifier();

            private DevicesIdentifier() {
                super("com.apple.onboarding.analyticsdevice", null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof DevicesIdentifier);
            }

            public int hashCode() {
                return -347969176;
            }

            public String toString() {
                return "DevicesIdentifier";
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$MusicIdentifier;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class MusicIdentifier extends PrivacyIdentifier {
            public static final MusicIdentifier INSTANCE = new MusicIdentifier();

            private MusicIdentifier() {
                super("com.apple.onboarding.applemusic", null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof MusicIdentifier);
            }

            public int hashCode() {
                return 704825648;
            }

            public String toString() {
                return "MusicIdentifier";
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$TVIdentifier;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class TVIdentifier extends PrivacyIdentifier {
            public static final TVIdentifier INSTANCE = new TVIdentifier();

            private TVIdentifier() {
                super("com.apple.onboarding.tvapp", null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof TVIdentifier);
            }

            public int hashCode() {
                return -905730199;
            }

            public String toString() {
                return "TVIdentifier";
            }
        }

        public /* synthetic */ PrivacyIdentifier(String str, C19976g c19976g) {
            this(str);
        }

        /* JADX INFO: renamed from: getIdentifier$AMSKit_fullRelease, reason: from getter */
        public final String getIdentifier() {
            return this.identifier;
        }

        private PrivacyIdentifier(String str) {
            this.identifier = str;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$Status;", "", "intValue", "", "<init>", "(Ljava/lang/String;II)V", "getIntValue$AMSKit_fullRelease", "()I", "None", "AcceptedCurrent", "AcceptedPrevious", "Rejected", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Status {
        None(AppleMediaServicesCore.Status.none.value),
        AcceptedCurrent(AppleMediaServicesCore.Status.acceptedCurrent.value),
        AcceptedPrevious(AppleMediaServicesCore.Status.acceptedPrevious.value),
        Rejected(AppleMediaServicesCore.Status.rejected.value);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int intValue;

        Status(int i10) {
            this.intValue = i10;
        }

        public static InterfaceC18961a<Status> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getIntValue$AMSKit_fullRelease, reason: from getter */
        public final int getIntValue() {
            return this.intValue;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;", "", "NoSync", "Sync", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$NoSync;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$Sync;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public interface SyncOptions {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÀ\u0003¢\u0006\u0002\b\nJ\u0017\u0010\u000b\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$NoSync;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;", "clientIdentifier", "", "Lcom/apple/mediaservices/amskit/accounts/ClientIdentifier;", "<init>", "(Ljava/lang/String;)V", "getClientIdentifier$AMSKit_fullRelease", "()Ljava/lang/String;", "component1", "component1$AMSKit_fullRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class NoSync implements SyncOptions {
            private final String clientIdentifier;

            public NoSync(String clientIdentifier) {
                C19981l.m26525g(clientIdentifier, "clientIdentifier");
                this.clientIdentifier = clientIdentifier;
            }

            public static /* synthetic */ NoSync copy$default(NoSync noSync, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = noSync.clientIdentifier;
                }
                return noSync.copy(str);
            }

            /* JADX INFO: renamed from: component1$AMSKit_fullRelease, reason: from getter */
            public final String getClientIdentifier() {
                return this.clientIdentifier;
            }

            public final NoSync copy(String clientIdentifier) {
                C19981l.m26525g(clientIdentifier, "clientIdentifier");
                return new NoSync(clientIdentifier);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NoSync) && C19981l.m26521c(this.clientIdentifier, ((NoSync) other).clientIdentifier);
            }

            public final String getClientIdentifier$AMSKit_fullRelease() {
                return this.clientIdentifier;
            }

            public int hashCode() {
                return this.clientIdentifier.hashCode();
            }

            public String toString() {
                return C1787a.m3020f(new StringBuilder("NoSync(clientIdentifier="), this.clientIdentifier, ')');
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$Sync;", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "<init>", "(Lcom/apple/mediaservices/amskit/bag/BagService;)V", "getBagService$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "component1", "component1$AMSKit_fullRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class Sync implements SyncOptions {
            private final BagService bagService;

            public Sync(BagService bagService) {
                C19981l.m26525g(bagService, "bagService");
                this.bagService = bagService;
            }

            public static /* synthetic */ Sync copy$default(Sync sync, BagService bagService, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    bagService = sync.bagService;
                }
                return sync.copy(bagService);
            }

            /* JADX INFO: renamed from: component1$AMSKit_fullRelease, reason: from getter */
            public final BagService getBagService() {
                return this.bagService;
            }

            public final Sync copy(BagService bagService) {
                C19981l.m26525g(bagService, "bagService");
                return new Sync(bagService);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Sync) && C19981l.m26521c(this.bagService, ((Sync) other).bagService);
            }

            public final BagService getBagService$AMSKit_fullRelease() {
                return this.bagService;
            }

            public int hashCode() {
                return this.bagService.hashCode();
            }

            public String toString() {
                return "Sync(bagService=" + this.bagService + ')';
            }
        }
    }

    private AcceptPrivacyTask() {
    }

    public final Object accept(AMSKit aMSKit, PrivacyIdentifier privacyIdentifier, MediaAccount mediaAccount, SyncOptions syncOptions, PrivacyProvider privacyProvider, Continuation<? super Expected<Unit>> continuation) {
        AcceptPrivacyTaskBindings.SyncOption syncOption;
        Session sessionOrThrow = aMSKit.getSessionOrThrow();
        if (syncOptions instanceof SyncOptions.NoSync) {
            syncOption = new AcceptPrivacyTaskBindings.SyncOption(new AcceptPrivacyTaskBindings.SyncOption.NoSync(((SyncOptions.NoSync) syncOptions).getClientIdentifier$AMSKit_fullRelease()));
        } else {
            if (!(syncOptions instanceof SyncOptions.Sync)) {
                throw new C8537n();
            }
            BagService bagService$AMSKit_fullRelease = ((SyncOptions.Sync) syncOptions).getBagService$AMSKit_fullRelease();
            C19981l.m26523e(bagService$AMSKit_fullRelease, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl");
            syncOption = new AcceptPrivacyTaskBindings.SyncOption(new AcceptPrivacyTaskBindings.SyncOption.Sync(((BagServiceImpl) bagService$AMSKit_fullRelease).getBag()));
        }
        return AcceptPrivacyTaskBindings.accept(sessionOrThrow, privacyIdentifier.getIdentifier(), mediaAccount.getInternal(), syncOption, privacyProvider.toBinding$AMSKit_fullRelease()).await(null, continuation);
    }

    public final boolean getNeedsAcceptance(PrivacyIdentifier identifier, MediaAccount account, PrivacyProvider privacyProvider) {
        C19981l.m26525g(identifier, "identifier");
        C19981l.m26525g(account, "account");
        C19981l.m26525g(privacyProvider, "privacyProvider");
        return AcceptPrivacyTaskBindings.getNeedsAcceptance(identifier.getIdentifier(), account.getInternal(), privacyProvider.toBinding$AMSKit_fullRelease());
    }

    public final Status getStatus(PrivacyIdentifier identifier, MediaAccount account, PrivacyProvider privacyProvider) {
        C19981l.m26525g(identifier, "identifier");
        C19981l.m26525g(account, "account");
        C19981l.m26525g(privacyProvider, "privacyProvider");
        int status = AcceptPrivacyTaskBindings.getStatus(identifier.getIdentifier(), account.getInternal(), privacyProvider.toBinding$AMSKit_fullRelease());
        if (status == AppleMediaServicesCore.Status.none.value) {
            return Status.None;
        }
        if (status == AppleMediaServicesCore.Status.acceptedCurrent.value) {
            return Status.AcceptedCurrent;
        }
        if (status == AppleMediaServicesCore.Status.acceptedPrevious.value) {
            return Status.AcceptedPrevious;
        }
        if (status == AppleMediaServicesCore.Status.rejected.value) {
            return Status.Rejected;
        }
        throw new IllegalStateException(("unknown status returned from AcceptPrivacyTask: " + status).toString());
    }

    public final MergeResult merge(MediaAccount account, AMSAnyMap acknowledgementData) {
        C19981l.m26525g(account, "account");
        C19981l.m26525g(acknowledgementData, "acknowledgementData");
        return new MergeResult(AcceptPrivacyTaskBindings.merge(account.getInternal(), acknowledgementData.getInternal()));
    }
}
