package com.apple.mediaservices.amskit;

import bi.C10075n;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.EnumC15503K;
import com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import p128Fj.C1457f;
import p128Fj.C1466o;
import p128Fj.C1467p;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u000b2\u00020\u0001:\u0013\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001dR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\u00060\u0007j\u0002`\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0001\u0012\u001e\u001f !\"#$%&'()*+,-./ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00060À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "getValue", "()I", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "Lcom/apple/mediaservices/amskit/AMSErrorCategory;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "Companion", "Generic", "Accounts", "Bag", "Network", "MediaAPI", "JNI", "FairPlay", "Dialog", "Compression", "Data", "Metrics", "Apple", "IdMS", "Purchase", "ChannelLink", MetricsLoggingEvent.Subsystems.WebContainer, "ICloud", "AgeAssurance", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$AgeAssurance;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Apple;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Bag;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Compression;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Data;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Dialog;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$FairPlay;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$ICloud;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$JNI;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Metrics;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Network;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$WebContainer;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface AMSErrorCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "NoAccount", "AuthenticationFailed", "SaveAccountFailed", "FetchAccountImageFailed", "UnderlyingAppleError", "MismatchAccount", "UnsupportedRegion", "AcceptPrivacyFailed", "MismatchAccountIdentifier", "InvalidAccountState", "MismatchAccountDSID", "CommerceAuthenticationFailed", "LogoutFailed", "AccountRemoveFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Accounts implements AMSErrorCode {
        NoAccount(100),
        AuthenticationFailed(101),
        SaveAccountFailed(102),
        FetchAccountImageFailed(103),
        UnderlyingAppleError(104),
        MismatchAccount(106),
        UnsupportedRegion(107),
        AcceptPrivacyFailed(108),
        MismatchAccountIdentifier(109),
        InvalidAccountState(110),
        MismatchAccountDSID(111),
        CommerceAuthenticationFailed(112),
        LogoutFailed(113),
        AccountRemoveFailed(114);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        Accounts(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<Accounts> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.Accounts;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$AgeAssurance;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "CheckAgeMismatchFailed", "GetAgeSignalsFailed", "GetAppleAgeSignalsFailed", "ExternalAgeSignalsProviderFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum AgeAssurance implements AMSErrorCode {
        CheckAgeMismatchFailed(1700),
        GetAgeSignalsFailed(1701),
        GetAppleAgeSignalsFailed(1702),
        ExternalAgeSignalsProviderFailed(1703);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        AgeAssurance(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<AgeAssurance> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.AgeAssurance;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rj\u0002\b\t¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Apple;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "WrappedNsError", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Apple implements AMSErrorCode {
        WrappedNsError(1100);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        Apple(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<Apple> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.Apple;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Bag;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "InvalidValue", "KeyValueTypeMismatch", "LoadFailed", "ValueMissing", "CreateBagSnapshotFailed", "StorefrontMissing", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Bag implements AMSErrorCode {
        InvalidValue(200),
        KeyValueTypeMismatch(C13449BR.isActionDisabled),
        LoadFailed(C13449BR.isActionModeActive),
        ValueMissing(C13449BR.isActivated),
        CreateBagSnapshotFailed(C13449BR.isAddMusicMode),
        StorefrontMissing(C13449BR.isAvailable);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        Bag(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<Bag> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.Bag;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "ChannelLinkFailed", "ChannelLinkParamsMissing", "ProductCodeMissing", "InlineAuthenticationFailed", "AccountMissing", "ChannelLinkInvalidBody", "ChannelLinkServerError", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum ChannelLink implements AMSErrorCode {
        ChannelLinkFailed(1400),
        ChannelLinkParamsMissing(1401),
        ProductCodeMissing(1402),
        InlineAuthenticationFailed(1403),
        AccountMissing(1404),
        ChannelLinkInvalidBody(1405),
        ChannelLinkServerError(1406);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        ChannelLink(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<ChannelLink> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.ChannelLink;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0006R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Companion;", "", "<init>", "()V", "entries", "", "", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "getEntries", "()Ljava/util/Map;", "fromInt", "code", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Map<Integer, AMSErrorCode> entries;

        static {
            C1457f c1457fM2506v = C1467p.m2506v(C10075n.m14352L(new InterfaceC18961a[]{Generic.getEntries(), Accounts.getEntries(), Bag.getEntries(), Network.getEntries(), MediaAPI.getEntries(), JNI.getEntries(), FairPlay.getEntries(), Dialog.getEntries(), Compression.getEntries(), Data.getEntries(), Metrics.getEntries(), Apple.getEntries(), IdMS.getEntries(), Purchase.getEntries(), ChannelLink.getEntries(), WebContainer.getEntries(), ICloud.getEntries(), AgeAssurance.getEntries()}), new C1466o(0));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C1457f.a aVar = new C1457f.a(c1457fM2506v);
            while (aVar.hasNext()) {
                Object next = aVar.next();
                linkedHashMap.put(Integer.valueOf(((AMSErrorCode) next).getValue()), next);
            }
            entries = linkedHashMap;
        }

        private Companion() {
        }

        public final AMSErrorCode fromInt(int code) {
            return entries.get(Integer.valueOf(code));
        }

        public final Map<Integer, AMSErrorCode> getEntries() {
            return entries;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000ej\u0002\b\tj\u0002\b\n¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Compression;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "BufferTooSmall", "Unknown", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Compression implements AMSErrorCode {
        BufferTooSmall(800),
        Unknown(899);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        Compression(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<Compression> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.Compression;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Data;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "SaveValueFailed", "GetValueFailed", "DataTypeMismatch", "DatabaseError", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Data implements AMSErrorCode {
        SaveValueFailed(900),
        GetValueFailed(901),
        DataTypeMismatch(902),
        DatabaseError(903);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        Data(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<Data> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.Data;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Dialog;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "NoUrlProvider", "NoDefaultAction", "DialogInterrupt", "DialogActionNotFound", "Unknown", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Dialog implements AMSErrorCode {
        NoUrlProvider(700),
        NoDefaultAction(701),
        DialogInterrupt(702),
        DialogActionNotFound(703),
        Unknown(799);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        Dialog(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<Dialog> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.Dialog;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010-\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,¨\u00061"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$FairPlay;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "MescalInitFailed", "MescalPrepareExchangeFailed", "MescalExchangeFailed", "MescalSignFailed", "MescalFailed", "GetHWInfoFailed", "MescalFetchCertificateFailed", "MescalResetFailed", "MescalSignPayloadFailed", "MescalSessionFailed", "AnisetteNotSupported", "ADISynchronizeFailed", "AnisetteSyncMachineFailed", "AnisetteProvisioningErase", "AnisetteProvisioningEnd", "AnisetteDeviceSupportInfo", "AnisetteOTPRequest", "AnisetteProvisioningStart", "AnisetteGetGUID", "AnisetteProvisioning", "FailedImportKeyBag", "FailedKeyBagSyncData", "FailedKeyBagInit", "FailedKeyBagNotSupported", "FailedFPDIAttrInit", "FailedFPDIAttrSetAttestationMode", "FailedFPDIAttrSetContextStashingPolicy", "FailedFPDICreate", "FailedFPDIInit", "FailedFPDISetup", "FailedFPDISign", "FailedFPDIDestroyAllContexts", "FailedFPDIConfigParse", "FailedFPDIInitNetworkError", "FailedFPDISetupNetworkError", "FailedFPDILoad", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum FairPlay implements AMSErrorCode {
        MescalInitFailed(EnumC15503K.SMALLEST_WIDTH_TABLET),
        MescalPrepareExchangeFailed(601),
        MescalExchangeFailed(602),
        MescalSignFailed(603),
        MescalFailed(604),
        GetHWInfoFailed(605),
        MescalFetchCertificateFailed(606),
        MescalResetFailed(607),
        MescalSignPayloadFailed(608),
        MescalSessionFailed(609),
        AnisetteNotSupported(650),
        ADISynchronizeFailed(651),
        AnisetteSyncMachineFailed(652),
        AnisetteProvisioningErase(653),
        AnisetteProvisioningEnd(654),
        AnisetteDeviceSupportInfo(655),
        AnisetteOTPRequest(656),
        AnisetteProvisioningStart(657),
        AnisetteGetGUID(658),
        AnisetteProvisioning(659),
        FailedImportKeyBag(660),
        FailedKeyBagSyncData(661),
        FailedKeyBagInit(662),
        FailedKeyBagNotSupported(663),
        FailedFPDIAttrInit(670),
        FailedFPDIAttrSetAttestationMode(671),
        FailedFPDIAttrSetContextStashingPolicy(672),
        FailedFPDICreate(673),
        FailedFPDIInit(674),
        FailedFPDISetup(675),
        FailedFPDISign(676),
        FailedFPDIDestroyAllContexts(677),
        FailedFPDIConfigParse(678),
        FailedFPDIInitNetworkError(679),
        FailedFPDISetupNetworkError(680),
        FailedFPDILoad(681);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        FairPlay(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<FairPlay> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.Fairplay;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u001f\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006#"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "Ok", "Unknown", "Cancelled", "InconsistentState", "InvalidArgument", "InvalidType", "NoBag", "NoProvider", "NotFound", "NotSupported", "Timeout", "UserCancelled", "FailedToGetDeviceId", "ValueMissing", "OutOfMemory", "Busy", "Exists", "IoError", "PatternMatchingFailed", "PermissionDenied", "FileSystemError", "PlayServicesUnavailable", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Generic implements AMSErrorCode {
        Ok(0),
        Unknown(999),
        Cancelled(1),
        InconsistentState(2),
        InvalidArgument(3),
        InvalidType(4),
        NoBag(5),
        NoProvider(6),
        NotFound(7),
        NotSupported(8),
        Timeout(9),
        UserCancelled(10),
        FailedToGetDeviceId(11),
        ValueMissing(12),
        OutOfMemory(13),
        Busy(14),
        Exists(15),
        IoError(16),
        PatternMatchingFailed(17),
        PermissionDenied(18),
        FileSystemError(19),
        PlayServicesUnavailable(20);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        Generic(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<Generic> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.Generic;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rj\u0002\b\t¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$ICloud;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "AuthenticationFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum ICloud implements AMSErrorCode {
        AuthenticationFailed(1600);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        ICloud(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<ICloud> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.ICloud;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010#\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"¨\u0006'"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "ConfigFailed", "SrpInitFailed", "SrpCompleteFailed", "M2Mismatch", "IdmsResponseError", "IdmsAccountLoginFailed", "FetchUserInfoFailed", "HeartBeatFailed", "IdmsUpgradeFailed", "SecondaryAuthFailed", "ConfigValueMissing", "IdmsAccountCKLoginFailed", "CanCreateProfileFailed", "IdmsServiceError", "BackoffInfoMissing", "BackoffInfoMalformed", "BootstrapFailed", "UpgradeTokenFailed", "BackfillTokensFailed", "MissingPETToken", "SrpCompleteParseFailed", "SrpInitParseFailed", "SrpSPDDecodeFailed", "ValueMissing", "MissingTokenHeaders", "SignOutFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum IdMS implements AMSErrorCode {
        ConfigFailed(1200),
        SrpInitFailed(1201),
        SrpCompleteFailed(1202),
        M2Mismatch(1203),
        IdmsResponseError(1204),
        IdmsAccountLoginFailed(1205),
        FetchUserInfoFailed(1206),
        HeartBeatFailed(1207),
        IdmsUpgradeFailed(1208),
        SecondaryAuthFailed(1209),
        ConfigValueMissing(1210),
        IdmsAccountCKLoginFailed(1211),
        CanCreateProfileFailed(1212),
        IdmsServiceError(1213),
        BackoffInfoMissing(1214),
        BackoffInfoMalformed(1215),
        BootstrapFailed(1216),
        UpgradeTokenFailed(1217),
        BackfillTokensFailed(1218),
        MissingPETToken(1219),
        SrpCompleteParseFailed(1220),
        SrpInitParseFailed(1221),
        SrpSPDDecodeFailed(1222),
        ValueMissing(1223),
        MissingTokenHeaders(1224),
        SignOutFailed(1225);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        IdMS(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<IdMS> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.Idms;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\"\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006&"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$JNI;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "JniError", "MakeMediaTokenFailed", "UnknownExceptionType", "AndroidErrnoException", "JniCallObjectMethodFailed", "JniCallVoidMethodFailed", "JniCallBooleanMethodFailed", "JniCallLongMethodFailed", "JniStaticObjectMethodFailed", "JniFindClassFailed", "JniGetFieldIdFailed", "JniGetStaticFieldFailed", "JniGetLongFieldFailed", "JniGetIntFieldFailed", "JniFindObjectFieldFailed", "JniFindStaticObjectFieldFailed", "JniFindStaticObjectFieldNullableFailed", "JniGetObjectFieldFailed", "JniGetStaticObjectFieldFailed", "JniGetObjectFieldNullableFailed", "JniGetMethodIdFailed", "JniGetObjectClass", "JniGetStaticMethodID", "JniNewObjectFailed", "JniGetStringArrayFieldFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum JNI implements AMSErrorCode {
        JniError(500),
        MakeMediaTokenFailed(501),
        UnknownExceptionType(502),
        AndroidErrnoException(503),
        JniCallObjectMethodFailed(554),
        JniCallVoidMethodFailed(555),
        JniCallBooleanMethodFailed(556),
        JniCallLongMethodFailed(557),
        JniStaticObjectMethodFailed(558),
        JniFindClassFailed(559),
        JniGetFieldIdFailed(560),
        JniGetStaticFieldFailed(561),
        JniGetLongFieldFailed(562),
        JniGetIntFieldFailed(563),
        JniFindObjectFieldFailed(564),
        JniFindStaticObjectFieldFailed(565),
        JniFindStaticObjectFieldNullableFailed(566),
        JniGetObjectFieldFailed(567),
        JniGetStaticObjectFieldFailed(568),
        JniGetObjectFieldNullableFailed(569),
        JniGetMethodIdFailed(570),
        JniGetObjectClass(571),
        JniGetStaticMethodID(572),
        JniNewObjectFailed(573),
        JniGetStringArrayFieldFailed(574);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        JNI(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<JNI> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.Jni;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "MediaTokenServiceDisabled", "MediaTokenExpired", "MediaTokenRequestThrottled", "MediaTokenInvalid", "MediaBuildURLFailed", "MediaResourceNotFound", "MediaTokenLoadFailed", "MediaTokenSaveFailed", "NoStorefront", "ParseTokenFailed", "MediaTokenFetchFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum MediaAPI implements AMSErrorCode {
        MediaTokenServiceDisabled(C13449BR.sidePadding),
        MediaTokenExpired(401),
        MediaTokenRequestThrottled(402),
        MediaTokenInvalid(C13449BR.skipTopPadding),
        MediaBuildURLFailed(404),
        MediaResourceNotFound(405),
        MediaTokenLoadFailed(C13449BR.softKeyboardHeight),
        MediaTokenSaveFailed(407),
        NoStorefront(C13449BR.sortOrdering),
        ParseTokenFailed(C13449BR.sourceData),
        MediaTokenFetchFailed(410);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        MediaAPI(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<MediaAPI> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.MediaAPI;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Metrics;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "EnqueueEventFailed", "MetricsDbError", "InvalidMetricsIdentifier", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Metrics implements AMSErrorCode {
        EnqueueEventFailed(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE),
        MetricsDbError(1001),
        InvalidMetricsIdentifier(1002);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        Metrics(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<Metrics> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.Metrics;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Network;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "InvalidRequest", "InvalidResponse", "UnknownContentType", "BodyNotObjectType", "FinanceError", "MaxRetryCount", "NotTrusted", "FailedToConnect", "InvalidBody", "MissingSignedActionHeaders", "MissingSignedActionField", "MissingRedirectHeaderValue", "NetworkInitFailed", "TryAgainLater", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Network implements AMSErrorCode {
        InvalidRequest(C13449BR.negativeOptionDrawable),
        InvalidResponse(C13449BR.networkBadgeUrl),
        UnknownContentType(C13449BR.networkBadgeVisible),
        BodyNotObjectType(C13449BR.nonProfileFollowButtonText),
        FinanceError(C13449BR.notes),
        MaxRetryCount(C13449BR.nrPlayShareParticipants),
        NotTrusted(C13449BR.numberSongs),
        FailedToConnect(C13449BR.offline),
        InvalidBody(C13449BR.onClickListener),
        MissingSignedActionHeaders(C13449BR.onHeaderClickListener),
        MissingSignedActionField(C13449BR.outOfSync),
        MissingRedirectHeaderValue(C13449BR.outlineResource),
        NetworkInitFailed(315),
        TryAgainLater(316);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        Network(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<Network> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.Network;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rj\u0002\b\t¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "PurchaseFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Purchase implements AMSErrorCode {
        PurchaseFailed(1300);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        Purchase(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<Purchase> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.Purchase;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010!\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006%"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$WebContainer;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "UsePrimaryKeychainNotSupported", "IncludeAuthKitTokensNotSupported", "IncludeiCloudTokensNotSupported", "RequiresCellularAccessNotSupported", "MescalNotSupported", "FailedToGetJSAccount", "FailedToGetAccountFromDSID", "FailedToGetAccountFromContext", "FeatureNotSupported", "NetworkActionParseFailed", "NetworkActionRunFailed", "NetworkActionInvalidHeader", "NetworkActionInvalidMethod", "NetworkActionInvalidUrl", "NetworkActionExecuteFailed", "NetworkActionParseResultFailed", "MetricsActionFailedToEnqueueMetrics", "InvalidPageModel", "FetchMetricsIdentifierActionParseFailed", "FetchMetricsIdentifierActionRunFailed", "FetchMetricsIdentifierActionInvalidArgument", "FetchMetricsIdentifierActionMissingProvider", "DialogActionParseFailed", "ResolveFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum WebContainer implements AMSErrorCode {
        UsePrimaryKeychainNotSupported(1500),
        IncludeAuthKitTokensNotSupported(1501),
        IncludeiCloudTokensNotSupported(1502),
        RequiresCellularAccessNotSupported(1503),
        MescalNotSupported(1504),
        FailedToGetJSAccount(1505),
        FailedToGetAccountFromDSID(1506),
        FailedToGetAccountFromContext(1507),
        FeatureNotSupported(1508),
        NetworkActionParseFailed(1510),
        NetworkActionRunFailed(1511),
        NetworkActionInvalidHeader(1512),
        NetworkActionInvalidMethod(1513),
        NetworkActionInvalidUrl(1514),
        NetworkActionExecuteFailed(1515),
        NetworkActionParseResultFailed(1516),
        MetricsActionFailedToEnqueueMetrics(1517),
        InvalidPageModel(1518),
        FetchMetricsIdentifierActionParseFailed(1519),
        FetchMetricsIdentifierActionRunFailed(1520),
        FetchMetricsIdentifierActionInvalidArgument(1521),
        FetchMetricsIdentifierActionMissingProvider(1522),
        DialogActionParseFailed(1523),
        ResolveFailed(1524);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int value;

        WebContainer(int i10) {
            this.value = i10;
        }

        public static InterfaceC18961a<WebContainer> getEntries() {
            return $ENTRIES;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public AMSException.Category getCategory() {
            return AMSException.Category.WebContainer;
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
            return this.value;
        }
    }

    AMSException.Category getCategory();

    int getValue();
}
