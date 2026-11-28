package com.apple.android.music.storeapi.model.responses;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C17167h0;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p134G4.C1505A;
import p326Pb.C4603e;
import p679hi.InterfaceC18961a;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bC\b\u0086\b\u0018\u0000 a2\u00020\u0001:\u0002abB\u0097\u0002\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n¢\u0006\u0004\b\"\u0010#J\u0011\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0017\u0010H\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nHÆ\u0003J\u0017\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00105J\u000b\u0010O\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00105J\u000b\u0010V\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u0010\u0010X\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010Y\u001a\u0004\u0018\u00010 HÆ\u0003J\u0017\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nHÆ\u0003JÌ\u0002\u0010[\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\\J\u0013\u0010]\u001a\u00020\u00122\b\u0010^\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010_\u001a\u00020\u0007HÖ\u0001J\t\u0010`\u001a\u00020\u0005HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010'R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010'R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010'R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010'R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010'R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010'R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010'R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u00106\u001a\u0004\b\u0019\u00105R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010*\u001a\u0004\b@\u0010)R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u001f\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bC\u0010-¨\u0006c"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;", "", "pings", "", "failureType", "", "errorCode", "", "customerMessage", "headers", "", AccountProperties.Cookies, "accountInfo", "Lcom/apple/android/music/storeapi/model/responses/AccountInfo;", "altDsid", "passwordToken", "clearToken", "mAllowed", "", "isCloudEnabled", "familyId", "dsPersonId", "creditDisplay", "creditBalance", "freeSongBalance", "isManagedStudent", "subscriptionStatus", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", AccountProperties.Flags, "Lcom/apple/android/music/storeapi/model/responses/AccountFlags;", EmojiClass.COLUMN_EMOJI_STATUS, "downloadQueueInfo", "Lcom/apple/android/music/storeapi/model/responses/DownloadQueueInfo;", AccountProperties.PrivacyAcknowledgement, "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/storeapi/model/responses/AccountInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;Lcom/apple/android/music/storeapi/model/responses/AccountFlags;Ljava/lang/Integer;Lcom/apple/android/music/storeapi/model/responses/DownloadQueueInfo;Ljava/util/Map;)V", "getPings", "()Ljava/util/List;", "getFailureType", "()Ljava/lang/String;", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCustomerMessage", "getHeaders", "()Ljava/util/Map;", "getCookies", "getAccountInfo", "()Lcom/apple/android/music/storeapi/model/responses/AccountInfo;", "getAltDsid", "getPasswordToken", "getClearToken", "getMAllowed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFamilyId", "getDsPersonId", "getCreditDisplay", "getCreditBalance", "getFreeSongBalance", "getSubscriptionStatus", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "getAccountFlags", "()Lcom/apple/android/music/storeapi/model/responses/AccountFlags;", "getStatus", "getDownloadQueueInfo", "()Lcom/apple/android/music/storeapi/model/responses/DownloadQueueInfo;", "getPrivacyAcknowledgement", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/storeapi/model/responses/AccountInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;Lcom/apple/android/music/storeapi/model/responses/AccountFlags;Ljava/lang/Integer;Lcom/apple/android/music/storeapi/model/responses/DownloadQueueInfo;Ljava/util/Map;)Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;", "equals", "other", "hashCode", "toString", "Companion", "StatusCode", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AuthenticateStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AccountFlags accountFlags;
    private final AccountInfo accountInfo;
    private final String altDsid;
    private final String clearToken;
    private final Map<String, Object> cookies;
    private final String creditBalance;
    private final String creditDisplay;
    private final String customerMessage;
    private final DownloadQueueInfo downloadQueueInfo;
    private final String dsPersonId;
    private final Integer errorCode;
    private final String failureType;

    @SerializedName("family-id")
    private final String familyId;
    private final String freeSongBalance;
    private final Map<String, String> headers;

    @SerializedName("m-cloud-enabled")
    private final String isCloudEnabled;
    private final Boolean isManagedStudent;

    @SerializedName("m-allowed")
    private final Boolean mAllowed;
    private final String passwordToken;
    private final List<Object> pings;
    private final Map<String, Object> privacyAcknowledgement;
    private final Integer status;
    private final SubscriptionStatus subscriptionStatus;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;", "toAuthenticateStatus", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final AuthenticateStatus toAuthenticateStatus(C23313f<? extends Response> c23313f) {
            C19981l.m26525g(c23313f, "<this>");
            Object objFromJson = new Gson().fromJson(new Gson().toJsonTree(C4603e.m6903d(c23313f.f77956b)), (Class<Object>) AuthenticateStatus.class);
            C19981l.m26524f(objFromJson, "fromJson(...)");
            return (AuthenticateStatus) objFromJson;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;", "", "<init>", "(Ljava/lang/String;I)V", "Success", "Unknown", "FailedToStart", "Cancelled", "StoreFrontChanged", "InvalidCredentials", "NeedsHSA2VerificationCode", "NotAgreedToTerms", "NotITunesStoreAccount", "NotYetBeenUsedWithAppStore", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum StatusCode {
        Success,
        Unknown,
        FailedToStart,
        Cancelled,
        StoreFrontChanged,
        InvalidCredentials,
        NeedsHSA2VerificationCode,
        NotAgreedToTerms,
        NotITunesStoreAccount,
        NotYetBeenUsedWithAppStore;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<StatusCode> getEntries() {
            return $ENTRIES;
        }
    }

    public AuthenticateStatus(List<? extends Object> list, String str, Integer num, String str2, Map<String, String> map, Map<String, ? extends Object> map2, AccountInfo accountInfo, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, String str9, String str10, String str11, Boolean bool2, SubscriptionStatus subscriptionStatus, AccountFlags accountFlags, Integer num2, DownloadQueueInfo downloadQueueInfo, Map<String, ? extends Object> map3) {
        this.pings = list;
        this.failureType = str;
        this.errorCode = num;
        this.customerMessage = str2;
        this.headers = map;
        this.cookies = map2;
        this.accountInfo = accountInfo;
        this.altDsid = str3;
        this.passwordToken = str4;
        this.clearToken = str5;
        this.mAllowed = bool;
        this.isCloudEnabled = str6;
        this.familyId = str7;
        this.dsPersonId = str8;
        this.creditDisplay = str9;
        this.creditBalance = str10;
        this.freeSongBalance = str11;
        this.isManagedStudent = bool2;
        this.subscriptionStatus = subscriptionStatus;
        this.accountFlags = accountFlags;
        this.status = num2;
        this.downloadQueueInfo = downloadQueueInfo;
        this.privacyAcknowledgement = map3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AuthenticateStatus copy$default(AuthenticateStatus authenticateStatus, List list, String str, Integer num, String str2, Map map, Map map2, AccountInfo accountInfo, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, String str9, String str10, String str11, Boolean bool2, SubscriptionStatus subscriptionStatus, AccountFlags accountFlags, Integer num2, DownloadQueueInfo downloadQueueInfo, Map map3, int i10, Object obj) {
        Map map4;
        DownloadQueueInfo downloadQueueInfo2;
        List list2 = (i10 & 1) != 0 ? authenticateStatus.pings : list;
        String str12 = (i10 & 2) != 0 ? authenticateStatus.failureType : str;
        Integer num3 = (i10 & 4) != 0 ? authenticateStatus.errorCode : num;
        String str13 = (i10 & 8) != 0 ? authenticateStatus.customerMessage : str2;
        Map map5 = (i10 & 16) != 0 ? authenticateStatus.headers : map;
        Map map6 = (i10 & 32) != 0 ? authenticateStatus.cookies : map2;
        AccountInfo accountInfo2 = (i10 & 64) != 0 ? authenticateStatus.accountInfo : accountInfo;
        String str14 = (i10 & 128) != 0 ? authenticateStatus.altDsid : str3;
        String str15 = (i10 & 256) != 0 ? authenticateStatus.passwordToken : str4;
        String str16 = (i10 & 512) != 0 ? authenticateStatus.clearToken : str5;
        Boolean bool3 = (i10 & 1024) != 0 ? authenticateStatus.mAllowed : bool;
        String str17 = (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? authenticateStatus.isCloudEnabled : str6;
        String str18 = (i10 & 4096) != 0 ? authenticateStatus.familyId : str7;
        String str19 = (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? authenticateStatus.dsPersonId : str8;
        List list3 = list2;
        String str20 = (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? authenticateStatus.creditDisplay : str9;
        String str21 = (i10 & 32768) != 0 ? authenticateStatus.creditBalance : str10;
        String str22 = (i10 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? authenticateStatus.freeSongBalance : str11;
        Boolean bool4 = (i10 & 131072) != 0 ? authenticateStatus.isManagedStudent : bool2;
        SubscriptionStatus subscriptionStatus2 = (i10 & 262144) != 0 ? authenticateStatus.subscriptionStatus : subscriptionStatus;
        AccountFlags accountFlags2 = (i10 & 524288) != 0 ? authenticateStatus.accountFlags : accountFlags;
        Integer num4 = (i10 & 1048576) != 0 ? authenticateStatus.status : num2;
        DownloadQueueInfo downloadQueueInfo3 = (i10 & 2097152) != 0 ? authenticateStatus.downloadQueueInfo : downloadQueueInfo;
        if ((i10 & 4194304) != 0) {
            downloadQueueInfo2 = downloadQueueInfo3;
            map4 = authenticateStatus.privacyAcknowledgement;
        } else {
            map4 = map3;
            downloadQueueInfo2 = downloadQueueInfo3;
        }
        return authenticateStatus.copy(list3, str12, num3, str13, map5, map6, accountInfo2, str14, str15, str16, bool3, str17, str18, str19, str20, str21, str22, bool4, subscriptionStatus2, accountFlags2, num4, downloadQueueInfo2, map4);
    }

    public final List<Object> component1() {
        return this.pings;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getClearToken() {
        return this.clearToken;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getMAllowed() {
        return this.mAllowed;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getIsCloudEnabled() {
        return this.isCloudEnabled;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getFamilyId() {
        return this.familyId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDsPersonId() {
        return this.dsPersonId;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getCreditDisplay() {
        return this.creditDisplay;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getCreditBalance() {
        return this.creditBalance;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getFreeSongBalance() {
        return this.freeSongBalance;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getIsManagedStudent() {
        return this.isManagedStudent;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final SubscriptionStatus getSubscriptionStatus() {
        return this.subscriptionStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFailureType() {
        return this.failureType;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final AccountFlags getAccountFlags() {
        return this.accountFlags;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final DownloadQueueInfo getDownloadQueueInfo() {
        return this.downloadQueueInfo;
    }

    public final Map<String, Object> component23() {
        return this.privacyAcknowledgement;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCustomerMessage() {
        return this.customerMessage;
    }

    public final Map<String, String> component5() {
        return this.headers;
    }

    public final Map<String, Object> component6() {
        return this.cookies;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AccountInfo getAccountInfo() {
        return this.accountInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAltDsid() {
        return this.altDsid;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPasswordToken() {
        return this.passwordToken;
    }

    public final AuthenticateStatus copy(List<? extends Object> pings, String failureType, Integer errorCode, String customerMessage, Map<String, String> headers, Map<String, ? extends Object> cookies, AccountInfo accountInfo, String altDsid, String passwordToken, String clearToken, Boolean mAllowed, String isCloudEnabled, String familyId, String dsPersonId, String creditDisplay, String creditBalance, String freeSongBalance, Boolean isManagedStudent, SubscriptionStatus subscriptionStatus, AccountFlags accountFlags, Integer status, DownloadQueueInfo downloadQueueInfo, Map<String, ? extends Object> privacyAcknowledgement) {
        return new AuthenticateStatus(pings, failureType, errorCode, customerMessage, headers, cookies, accountInfo, altDsid, passwordToken, clearToken, mAllowed, isCloudEnabled, familyId, dsPersonId, creditDisplay, creditBalance, freeSongBalance, isManagedStudent, subscriptionStatus, accountFlags, status, downloadQueueInfo, privacyAcknowledgement);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthenticateStatus)) {
            return false;
        }
        AuthenticateStatus authenticateStatus = (AuthenticateStatus) other;
        return C19981l.m26521c(this.pings, authenticateStatus.pings) && C19981l.m26521c(this.failureType, authenticateStatus.failureType) && C19981l.m26521c(this.errorCode, authenticateStatus.errorCode) && C19981l.m26521c(this.customerMessage, authenticateStatus.customerMessage) && C19981l.m26521c(this.headers, authenticateStatus.headers) && C19981l.m26521c(this.cookies, authenticateStatus.cookies) && C19981l.m26521c(this.accountInfo, authenticateStatus.accountInfo) && C19981l.m26521c(this.altDsid, authenticateStatus.altDsid) && C19981l.m26521c(this.passwordToken, authenticateStatus.passwordToken) && C19981l.m26521c(this.clearToken, authenticateStatus.clearToken) && C19981l.m26521c(this.mAllowed, authenticateStatus.mAllowed) && C19981l.m26521c(this.isCloudEnabled, authenticateStatus.isCloudEnabled) && C19981l.m26521c(this.familyId, authenticateStatus.familyId) && C19981l.m26521c(this.dsPersonId, authenticateStatus.dsPersonId) && C19981l.m26521c(this.creditDisplay, authenticateStatus.creditDisplay) && C19981l.m26521c(this.creditBalance, authenticateStatus.creditBalance) && C19981l.m26521c(this.freeSongBalance, authenticateStatus.freeSongBalance) && C19981l.m26521c(this.isManagedStudent, authenticateStatus.isManagedStudent) && C19981l.m26521c(this.subscriptionStatus, authenticateStatus.subscriptionStatus) && C19981l.m26521c(this.accountFlags, authenticateStatus.accountFlags) && C19981l.m26521c(this.status, authenticateStatus.status) && C19981l.m26521c(this.downloadQueueInfo, authenticateStatus.downloadQueueInfo) && C19981l.m26521c(this.privacyAcknowledgement, authenticateStatus.privacyAcknowledgement);
    }

    public final AccountFlags getAccountFlags() {
        return this.accountFlags;
    }

    public final AccountInfo getAccountInfo() {
        return this.accountInfo;
    }

    public final String getAltDsid() {
        return this.altDsid;
    }

    public final String getClearToken() {
        return this.clearToken;
    }

    public final Map<String, Object> getCookies() {
        return this.cookies;
    }

    public final String getCreditBalance() {
        return this.creditBalance;
    }

    public final String getCreditDisplay() {
        return this.creditDisplay;
    }

    public final String getCustomerMessage() {
        return this.customerMessage;
    }

    public final DownloadQueueInfo getDownloadQueueInfo() {
        return this.downloadQueueInfo;
    }

    public final String getDsPersonId() {
        return this.dsPersonId;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getFailureType() {
        return this.failureType;
    }

    public final String getFamilyId() {
        return this.familyId;
    }

    public final String getFreeSongBalance() {
        return this.freeSongBalance;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final Boolean getMAllowed() {
        return this.mAllowed;
    }

    public final String getPasswordToken() {
        return this.passwordToken;
    }

    public final List<Object> getPings() {
        return this.pings;
    }

    public final Map<String, Object> getPrivacyAcknowledgement() {
        return this.privacyAcknowledgement;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final SubscriptionStatus getSubscriptionStatus() {
        return this.subscriptionStatus;
    }

    public int hashCode() {
        List<Object> list = this.pings;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.failureType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.errorCode;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.customerMessage;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.headers;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.cookies;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        AccountInfo accountInfo = this.accountInfo;
        int iHashCode7 = (iHashCode6 + (accountInfo == null ? 0 : accountInfo.hashCode())) * 31;
        String str3 = this.altDsid;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.passwordToken;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.clearToken;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.mAllowed;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.isCloudEnabled;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.familyId;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.dsPersonId;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.creditDisplay;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.creditBalance;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.freeSongBalance;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool2 = this.isManagedStudent;
        int iHashCode18 = (iHashCode17 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        SubscriptionStatus subscriptionStatus = this.subscriptionStatus;
        int iHashCode19 = (iHashCode18 + (subscriptionStatus == null ? 0 : subscriptionStatus.hashCode())) * 31;
        AccountFlags accountFlags = this.accountFlags;
        int iHashCode20 = (iHashCode19 + (accountFlags == null ? 0 : accountFlags.hashCode())) * 31;
        Integer num2 = this.status;
        int iHashCode21 = (iHashCode20 + (num2 == null ? 0 : num2.hashCode())) * 31;
        DownloadQueueInfo downloadQueueInfo = this.downloadQueueInfo;
        int iHashCode22 = (iHashCode21 + (downloadQueueInfo == null ? 0 : downloadQueueInfo.hashCode())) * 31;
        Map<String, Object> map3 = this.privacyAcknowledgement;
        return iHashCode22 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String isCloudEnabled() {
        return this.isCloudEnabled;
    }

    public final Boolean isManagedStudent() {
        return this.isManagedStudent;
    }

    public String toString() {
        List<Object> list = this.pings;
        String str = this.failureType;
        Integer num = this.errorCode;
        String str2 = this.customerMessage;
        Map<String, String> map = this.headers;
        Map<String, Object> map2 = this.cookies;
        AccountInfo accountInfo = this.accountInfo;
        String str3 = this.altDsid;
        String str4 = this.passwordToken;
        String str5 = this.clearToken;
        Boolean bool = this.mAllowed;
        String str6 = this.isCloudEnabled;
        String str7 = this.familyId;
        String str8 = this.dsPersonId;
        String str9 = this.creditDisplay;
        String str10 = this.creditBalance;
        String str11 = this.freeSongBalance;
        Boolean bool2 = this.isManagedStudent;
        SubscriptionStatus subscriptionStatus = this.subscriptionStatus;
        AccountFlags accountFlags = this.accountFlags;
        Integer num2 = this.status;
        DownloadQueueInfo downloadQueueInfo = this.downloadQueueInfo;
        Map<String, Object> map3 = this.privacyAcknowledgement;
        StringBuilder sb2 = new StringBuilder("AuthenticateStatus(pings=");
        sb2.append(list);
        sb2.append(", failureType=");
        sb2.append(str);
        sb2.append(", errorCode=");
        sb2.append(num);
        sb2.append(", customerMessage=");
        sb2.append(str2);
        sb2.append(", headers=");
        sb2.append(map);
        sb2.append(", cookies=");
        sb2.append(map2);
        sb2.append(", accountInfo=");
        sb2.append(accountInfo);
        sb2.append(", altDsid=");
        sb2.append(str3);
        sb2.append(", passwordToken=");
        C1505A.m2596c(sb2, str4, ", clearToken=", str5, ", mAllowed=");
        sb2.append(bool);
        sb2.append(", isCloudEnabled=");
        sb2.append(str6);
        sb2.append(", familyId=");
        C1505A.m2596c(sb2, str7, ", dsPersonId=", str8, ", creditDisplay=");
        C1505A.m2596c(sb2, str9, ", creditBalance=", str10, ", freeSongBalance=");
        sb2.append(str11);
        sb2.append(", isManagedStudent=");
        sb2.append(bool2);
        sb2.append(", subscriptionStatus=");
        sb2.append(subscriptionStatus);
        sb2.append(", accountFlags=");
        sb2.append(accountFlags);
        sb2.append(", status=");
        sb2.append(num2);
        sb2.append(", downloadQueueInfo=");
        sb2.append(downloadQueueInfo);
        sb2.append(", privacyAcknowledgement=");
        sb2.append(map3);
        sb2.append(")");
        return sb2.toString();
    }
}
