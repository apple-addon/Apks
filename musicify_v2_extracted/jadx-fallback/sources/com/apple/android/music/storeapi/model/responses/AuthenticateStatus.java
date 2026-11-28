package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bC\b\u0086\b\u0018\u0000 a2\u00020\u0001:\u0002abB\u0097\u0002\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n¢\u0006\u0004\b\"\u0010#J\u0011\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0017\u0010H\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nHÆ\u0003J\u0017\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00105J\u000b\u0010O\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00105J\u000b\u0010V\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u0010\u0010X\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010Y\u001a\u0004\u0018\u00010 HÆ\u0003J\u0017\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nHÆ\u0003JÌ\u0002\u0010[\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\\J\u0013\u0010]\u001a\u00020\u00122\b\u0010^\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010_\u001a\u00020\u0007HÖ\u0001J\t\u0010`\u001a\u00020\u0005HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010'R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010'R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010'R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010'R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010'R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010'R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010'R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u00106\u001a\u0004\b\u0019\u00105R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010*\u001a\u0004\b@\u0010)R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u001f\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bC\u0010-¨\u0006c"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;", "", "pings", "", "failureType", "", "errorCode", "", "customerMessage", "headers", "", "cookies", "accountInfo", "Lcom/apple/android/music/storeapi/model/responses/AccountInfo;", "altDsid", "passwordToken", "clearToken", "mAllowed", "", "isCloudEnabled", "familyId", "dsPersonId", "creditDisplay", "creditBalance", "freeSongBalance", "isManagedStudent", "subscriptionStatus", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "accountFlags", "Lcom/apple/android/music/storeapi/model/responses/AccountFlags;", "status", "downloadQueueInfo", "Lcom/apple/android/music/storeapi/model/responses/DownloadQueueInfo;", "privacyAcknowledgement", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/storeapi/model/responses/AccountInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;Lcom/apple/android/music/storeapi/model/responses/AccountFlags;Ljava/lang/Integer;Lcom/apple/android/music/storeapi/model/responses/DownloadQueueInfo;Ljava/util/Map;)V", "getPings", "()Ljava/util/List;", "getFailureType", "()Ljava/lang/String;", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCustomerMessage", "getHeaders", "()Ljava/util/Map;", "getCookies", "getAccountInfo", "()Lcom/apple/android/music/storeapi/model/responses/AccountInfo;", "getAltDsid", "getPasswordToken", "getClearToken", "getMAllowed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFamilyId", "getDsPersonId", "getCreditDisplay", "getCreditBalance", "getFreeSongBalance", "getSubscriptionStatus", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "getAccountFlags", "()Lcom/apple/android/music/storeapi/model/responses/AccountFlags;", "getStatus", "getDownloadQueueInfo", "()Lcom/apple/android/music/storeapi/model/responses/DownloadQueueInfo;", "getPrivacyAcknowledgement", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/storeapi/model/responses/AccountInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;Lcom/apple/android/music/storeapi/model/responses/AccountFlags;Ljava/lang/Integer;Lcom/apple/android/music/storeapi/model/responses/DownloadQueueInfo;Ljava/util/Map;)Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;", "equals", "other", "hashCode", "toString", "Companion", "StatusCode", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthenticateStatus {
    public static final com.apple.android.music.storeapi.model.responses.AuthenticateStatus.Companion Companion = null;
    private final com.apple.android.music.storeapi.model.responses.AccountFlags accountFlags;
    private final com.apple.android.music.storeapi.model.responses.AccountInfo accountInfo;
    private final java.lang.String altDsid;
    private final java.lang.String clearToken;
    private final java.util.Map<java.lang.String, java.lang.Object> cookies;
    private final java.lang.String creditBalance;
    private final java.lang.String creditDisplay;
    private final java.lang.String customerMessage;
    private final com.apple.android.music.storeapi.model.responses.DownloadQueueInfo downloadQueueInfo;
    private final java.lang.String dsPersonId;
    private final java.lang.Integer errorCode;
    private final java.lang.String failureType;

    @com.google.gson.annotations.SerializedName("family-id")
    private final java.lang.String familyId;
    private final java.lang.String freeSongBalance;
    private final java.util.Map<java.lang.String, java.lang.String> headers;

    @com.google.gson.annotations.SerializedName("m-cloud-enabled")
    private final java.lang.String isCloudEnabled;
    private final java.lang.Boolean isManagedStudent;

    @com.google.gson.annotations.SerializedName("m-allowed")
    private final java.lang.Boolean mAllowed;
    private final java.lang.String passwordToken;
    private final java.util.List<java.lang.Object> pings;
    private final java.util.Map<java.lang.String, java.lang.Object> privacyAcknowledgement;
    private final java.lang.Integer status;
    private final com.apple.android.music.storeapi.model.responses.SubscriptionStatus subscriptionStatus;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;", "toAuthenticateStatus", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.AuthenticateStatus toAuthenticateStatus(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r2) {
                r1 = this;
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r2, r1)
                B extends com.apple.android.music.storeapi.modelprivate.Response r1 = r2.f76211b
                java.util.Map r1 = Pb.e.d(r1)
                com.google.gson.Gson r2 = new com.google.gson.Gson
                r2.<init>()
                com.google.gson.JsonElement r1 = r2.toJsonTree(r1)
                com.google.gson.Gson r2 = new com.google.gson.Gson
                r2.<init>()
                java.lang.Class<com.apple.android.music.storeapi.model.responses.AuthenticateStatus> r0 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.class
                java.lang.Object r1 = r2.fromJson(r1, r0)
                java.lang.String r2 = "fromJson(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus r1 = (com.apple.android.music.storeapi.model.responses.AuthenticateStatus) r1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;", "", "<init>", "(Ljava/lang/String;I)V", "Success", "Unknown", "FailedToStart", "Cancelled", "StoreFrontChanged", "InvalidCredentials", "NeedsHSA2VerificationCode", "NotAgreedToTerms", "NotITunesStoreAccount", "NotYetBeenUsedWithAppStore", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum StatusCode extends java.lang.Enum<com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode[] $VALUES = null;
        public static final com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode Cancelled = null;
        public static final com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode FailedToStart = null;
        public static final com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode InvalidCredentials = null;
        public static final com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode NeedsHSA2VerificationCode = null;
        public static final com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode NotAgreedToTerms = null;
        public static final com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode NotITunesStoreAccount = null;
        public static final com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode NotYetBeenUsedWithAppStore = null;
        public static final com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode StoreFrontChanged = null;
        public static final com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode Success = null;
        public static final com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode Unknown = null;

        private static final /* synthetic */ com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode[] $values() {
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r0 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.Success
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r1 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.Unknown
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r2 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.FailedToStart
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r3 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.Cancelled
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r4 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.StoreFrontChanged
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r5 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.InvalidCredentials
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r6 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NeedsHSA2VerificationCode
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r7 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NotAgreedToTerms
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r8 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NotITunesStoreAccount
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r9 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NotYetBeenUsedWithAppStore
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode[] r0 = new com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
                return r0
        }

        static {
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r0 = new com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode
                java.lang.String r1 = "Success"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.Success = r0
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r0 = new com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode
                java.lang.String r1 = "Unknown"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.Unknown = r0
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r0 = new com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode
                java.lang.String r1 = "FailedToStart"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.FailedToStart = r0
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r0 = new com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode
                java.lang.String r1 = "Cancelled"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.Cancelled = r0
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r0 = new com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode
                java.lang.String r1 = "StoreFrontChanged"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.StoreFrontChanged = r0
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r0 = new com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode
                java.lang.String r1 = "InvalidCredentials"
                r2 = 5
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.InvalidCredentials = r0
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r0 = new com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode
                java.lang.String r1 = "NeedsHSA2VerificationCode"
                r2 = 6
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NeedsHSA2VerificationCode = r0
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r0 = new com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode
                java.lang.String r1 = "NotAgreedToTerms"
                r2 = 7
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NotAgreedToTerms = r0
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r0 = new com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode
                java.lang.String r1 = "NotITunesStoreAccount"
                r2 = 8
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NotITunesStoreAccount = r0
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r0 = new com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode
                java.lang.String r1 = "NotYetBeenUsedWithAppStore"
                r2 = 9
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.NotYetBeenUsedWithAppStore = r0
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode[] r0 = $values()
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.$ENTRIES = r0
                return
        }

        private StatusCode(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode> getEntries() {
                hi.a r0 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.$ENTRIES
                return r0
        }

        public static com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode> r0 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode r1 = (com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode) r1
                return r1
        }

        public static com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode[] values() {
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode[] r0 = com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.storeapi.model.responses.AuthenticateStatus$StatusCode[] r0 = (com.apple.android.music.storeapi.model.responses.AuthenticateStatus.StatusCode[]) r0
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus$Companion r0 = new com.apple.android.music.storeapi.model.responses.AuthenticateStatus$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus.Companion = r0
            return
    }

    public AuthenticateStatus(java.util.List<? extends java.lang.Object> r1, java.lang.String r2, java.lang.Integer r3, java.lang.String r4, java.util.Map<java.lang.String, java.lang.String> r5, java.util.Map<java.lang.String, ? extends java.lang.Object> r6, com.apple.android.music.storeapi.model.responses.AccountInfo r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.Boolean r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.Boolean r18, com.apple.android.music.storeapi.model.responses.SubscriptionStatus r19, com.apple.android.music.storeapi.model.responses.AccountFlags r20, java.lang.Integer r21, com.apple.android.music.storeapi.model.responses.DownloadQueueInfo r22, java.util.Map<java.lang.String, ? extends java.lang.Object> r23) {
            r0 = this;
            r0.<init>()
            r0.pings = r1
            r0.failureType = r2
            r0.errorCode = r3
            r0.customerMessage = r4
            r0.headers = r5
            r0.cookies = r6
            r0.accountInfo = r7
            r0.altDsid = r8
            r0.passwordToken = r9
            r0.clearToken = r10
            r0.mAllowed = r11
            r0.isCloudEnabled = r12
            r0.familyId = r13
            r0.dsPersonId = r14
            r0.creditDisplay = r15
            r1 = r16
            r0.creditBalance = r1
            r1 = r17
            r0.freeSongBalance = r1
            r1 = r18
            r0.isManagedStudent = r1
            r1 = r19
            r0.subscriptionStatus = r1
            r1 = r20
            r0.accountFlags = r1
            r1 = r21
            r0.status = r1
            r1 = r22
            r0.downloadQueueInfo = r1
            r1 = r23
            r0.privacyAcknowledgement = r1
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.AuthenticateStatus copy$default(com.apple.android.music.storeapi.model.responses.AuthenticateStatus r17, java.util.List r18, java.lang.String r19, java.lang.Integer r20, java.lang.String r21, java.util.Map r22, java.util.Map r23, com.apple.android.music.storeapi.model.responses.AccountInfo r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.Boolean r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.Boolean r35, com.apple.android.music.storeapi.model.responses.SubscriptionStatus r36, com.apple.android.music.storeapi.model.responses.AccountFlags r37, java.lang.Integer r38, com.apple.android.music.storeapi.model.responses.DownloadQueueInfo r39, java.util.Map r40, int r41, java.lang.Object r42) {
            r0 = r17
            r1 = r41
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            java.util.List<java.lang.Object> r2 = r0.pings
            goto Ld
        Lb:
            r2 = r18
        Ld:
            r3 = r1 & 2
            if (r3 == 0) goto L14
            java.lang.String r3 = r0.failureType
            goto L16
        L14:
            r3 = r19
        L16:
            r4 = r1 & 4
            if (r4 == 0) goto L1d
            java.lang.Integer r4 = r0.errorCode
            goto L1f
        L1d:
            r4 = r20
        L1f:
            r5 = r1 & 8
            if (r5 == 0) goto L26
            java.lang.String r5 = r0.customerMessage
            goto L28
        L26:
            r5 = r21
        L28:
            r6 = r1 & 16
            if (r6 == 0) goto L2f
            java.util.Map<java.lang.String, java.lang.String> r6 = r0.headers
            goto L31
        L2f:
            r6 = r22
        L31:
            r7 = r1 & 32
            if (r7 == 0) goto L38
            java.util.Map<java.lang.String, java.lang.Object> r7 = r0.cookies
            goto L3a
        L38:
            r7 = r23
        L3a:
            r8 = r1 & 64
            if (r8 == 0) goto L41
            com.apple.android.music.storeapi.model.responses.AccountInfo r8 = r0.accountInfo
            goto L43
        L41:
            r8 = r24
        L43:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L4a
            java.lang.String r9 = r0.altDsid
            goto L4c
        L4a:
            r9 = r25
        L4c:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L53
            java.lang.String r10 = r0.passwordToken
            goto L55
        L53:
            r10 = r26
        L55:
            r11 = r1 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L5c
            java.lang.String r11 = r0.clearToken
            goto L5e
        L5c:
            r11 = r27
        L5e:
            r12 = r1 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L65
            java.lang.Boolean r12 = r0.mAllowed
            goto L67
        L65:
            r12 = r28
        L67:
            r13 = r1 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L6e
            java.lang.String r13 = r0.isCloudEnabled
            goto L70
        L6e:
            r13 = r29
        L70:
            r14 = r1 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L77
            java.lang.String r14 = r0.familyId
            goto L79
        L77:
            r14 = r30
        L79:
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L80
            java.lang.String r15 = r0.dsPersonId
            goto L82
        L80:
            r15 = r31
        L82:
            r18 = r2
            r2 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L8b
            java.lang.String r2 = r0.creditDisplay
            goto L8d
        L8b:
            r2 = r32
        L8d:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r1 & r16
            if (r16 == 0) goto L97
            java.lang.String r1 = r0.creditBalance
            goto L99
        L97:
            r1 = r33
        L99:
            r16 = 65536(0x10000, float:9.1835E-41)
            r16 = r41 & r16
            r19 = r1
            if (r16 == 0) goto La4
            java.lang.String r1 = r0.freeSongBalance
            goto La6
        La4:
            r1 = r34
        La6:
            r16 = 131072(0x20000, float:1.83671E-40)
            r16 = r41 & r16
            r20 = r1
            if (r16 == 0) goto Lb1
            java.lang.Boolean r1 = r0.isManagedStudent
            goto Lb3
        Lb1:
            r1 = r35
        Lb3:
            r16 = 262144(0x40000, float:3.67342E-40)
            r16 = r41 & r16
            r21 = r1
            if (r16 == 0) goto Lbe
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r1 = r0.subscriptionStatus
            goto Lc0
        Lbe:
            r1 = r36
        Lc0:
            r16 = 524288(0x80000, float:7.34684E-40)
            r16 = r41 & r16
            r22 = r1
            if (r16 == 0) goto Lcb
            com.apple.android.music.storeapi.model.responses.AccountFlags r1 = r0.accountFlags
            goto Lcd
        Lcb:
            r1 = r37
        Lcd:
            r16 = 1048576(0x100000, float:1.469368E-39)
            r16 = r41 & r16
            r23 = r1
            if (r16 == 0) goto Ld8
            java.lang.Integer r1 = r0.status
            goto Lda
        Ld8:
            r1 = r38
        Lda:
            r16 = 2097152(0x200000, float:2.938736E-39)
            r16 = r41 & r16
            r24 = r1
            if (r16 == 0) goto Le5
            com.apple.android.music.storeapi.model.responses.DownloadQueueInfo r1 = r0.downloadQueueInfo
            goto Le7
        Le5:
            r1 = r39
        Le7:
            r16 = 4194304(0x400000, float:5.877472E-39)
            r16 = r41 & r16
            if (r16 == 0) goto L122
            r25 = r1
            java.util.Map<java.lang.String, java.lang.Object> r1 = r0.privacyAcknowledgement
            r40 = r25
            r41 = r1
        Lf5:
            r34 = r19
            r35 = r20
            r36 = r21
            r37 = r22
            r38 = r23
            r39 = r24
            r33 = r2
            r20 = r3
            r21 = r4
            r22 = r5
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r28 = r11
            r29 = r12
            r30 = r13
            r31 = r14
            r32 = r15
            r19 = r18
            r18 = r0
            goto L127
        L122:
            r41 = r40
            r40 = r1
            goto Lf5
        L127:
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus r0 = r18.copy(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41)
            return r0
    }

    public final java.util.List<java.lang.Object> component1() {
            r0 = this;
            java.util.List<java.lang.Object> r0 = r0.pings
            return r0
    }

    public final java.lang.String component10() {
            r0 = this;
            java.lang.String r0 = r0.clearToken
            return r0
    }

    public final java.lang.Boolean component11() {
            r0 = this;
            java.lang.Boolean r0 = r0.mAllowed
            return r0
    }

    public final java.lang.String component12() {
            r0 = this;
            java.lang.String r0 = r0.isCloudEnabled
            return r0
    }

    public final java.lang.String component13() {
            r0 = this;
            java.lang.String r0 = r0.familyId
            return r0
    }

    public final java.lang.String component14() {
            r0 = this;
            java.lang.String r0 = r0.dsPersonId
            return r0
    }

    public final java.lang.String component15() {
            r0 = this;
            java.lang.String r0 = r0.creditDisplay
            return r0
    }

    public final java.lang.String component16() {
            r0 = this;
            java.lang.String r0 = r0.creditBalance
            return r0
    }

    public final java.lang.String component17() {
            r0 = this;
            java.lang.String r0 = r0.freeSongBalance
            return r0
    }

    public final java.lang.Boolean component18() {
            r0 = this;
            java.lang.Boolean r0 = r0.isManagedStudent
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatus component19() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r0 = r0.subscriptionStatus
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.failureType
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.AccountFlags component20() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.AccountFlags r0 = r0.accountFlags
            return r0
    }

    public final java.lang.Integer component21() {
            r0 = this;
            java.lang.Integer r0 = r0.status
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.DownloadQueueInfo component22() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.DownloadQueueInfo r0 = r0.downloadQueueInfo
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component23() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.privacyAcknowledgement
            return r0
    }

    public final java.lang.Integer component3() {
            r0 = this;
            java.lang.Integer r0 = r0.errorCode
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.customerMessage
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.String> component5() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.headers
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> component6() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.cookies
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.AccountInfo component7() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.AccountInfo r0 = r0.accountInfo
            return r0
    }

    public final java.lang.String component8() {
            r0 = this;
            java.lang.String r0 = r0.altDsid
            return r0
    }

    public final java.lang.String component9() {
            r0 = this;
            java.lang.String r0 = r0.passwordToken
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.AuthenticateStatus copy(java.util.List<? extends java.lang.Object> r25, java.lang.String r26, java.lang.Integer r27, java.lang.String r28, java.util.Map<java.lang.String, java.lang.String> r29, java.util.Map<java.lang.String, ? extends java.lang.Object> r30, com.apple.android.music.storeapi.model.responses.AccountInfo r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.Boolean r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.Boolean r42, com.apple.android.music.storeapi.model.responses.SubscriptionStatus r43, com.apple.android.music.storeapi.model.responses.AccountFlags r44, java.lang.Integer r45, com.apple.android.music.storeapi.model.responses.DownloadQueueInfo r46, java.util.Map<java.lang.String, ? extends java.lang.Object> r47) {
            r24 = this;
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus r0 = new com.apple.android.music.storeapi.model.responses.AuthenticateStatus
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r29
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r34
            r11 = r35
            r12 = r36
            r13 = r37
            r14 = r38
            r15 = r39
            r16 = r40
            r17 = r41
            r18 = r42
            r19 = r43
            r20 = r44
            r21 = r45
            r22 = r46
            r23 = r47
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.AuthenticateStatus
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.AuthenticateStatus r5 = (com.apple.android.music.storeapi.model.responses.AuthenticateStatus) r5
            java.util.List<java.lang.Object> r1 = r4.pings
            java.util.List<java.lang.Object> r3 = r5.pings
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.failureType
            java.lang.String r3 = r5.failureType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.Integer r1 = r4.errorCode
            java.lang.Integer r3 = r5.errorCode
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.customerMessage
            java.lang.String r3 = r5.customerMessage
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.util.Map<java.lang.String, java.lang.String> r1 = r4.headers
            java.util.Map<java.lang.String, java.lang.String> r3 = r5.headers
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.cookies
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.cookies
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            com.apple.android.music.storeapi.model.responses.AccountInfo r1 = r4.accountInfo
            com.apple.android.music.storeapi.model.responses.AccountInfo r3 = r5.accountInfo
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.String r1 = r4.altDsid
            java.lang.String r3 = r5.altDsid
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            java.lang.String r1 = r4.passwordToken
            java.lang.String r3 = r5.passwordToken
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            java.lang.String r1 = r4.clearToken
            java.lang.String r3 = r5.clearToken
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L7a
            return r2
        L7a:
            java.lang.Boolean r1 = r4.mAllowed
            java.lang.Boolean r3 = r5.mAllowed
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L85
            return r2
        L85:
            java.lang.String r1 = r4.isCloudEnabled
            java.lang.String r3 = r5.isCloudEnabled
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L90
            return r2
        L90:
            java.lang.String r1 = r4.familyId
            java.lang.String r3 = r5.familyId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L9b
            return r2
        L9b:
            java.lang.String r1 = r4.dsPersonId
            java.lang.String r3 = r5.dsPersonId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto La6
            return r2
        La6:
            java.lang.String r1 = r4.creditDisplay
            java.lang.String r3 = r5.creditDisplay
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto Lb1
            return r2
        Lb1:
            java.lang.String r1 = r4.creditBalance
            java.lang.String r3 = r5.creditBalance
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto Lbc
            return r2
        Lbc:
            java.lang.String r1 = r4.freeSongBalance
            java.lang.String r3 = r5.freeSongBalance
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto Lc7
            return r2
        Lc7:
            java.lang.Boolean r1 = r4.isManagedStudent
            java.lang.Boolean r3 = r5.isManagedStudent
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto Ld2
            return r2
        Ld2:
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r1 = r4.subscriptionStatus
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r3 = r5.subscriptionStatus
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto Ldd
            return r2
        Ldd:
            com.apple.android.music.storeapi.model.responses.AccountFlags r1 = r4.accountFlags
            com.apple.android.music.storeapi.model.responses.AccountFlags r3 = r5.accountFlags
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto Le8
            return r2
        Le8:
            java.lang.Integer r1 = r4.status
            java.lang.Integer r3 = r5.status
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto Lf3
            return r2
        Lf3:
            com.apple.android.music.storeapi.model.responses.DownloadQueueInfo r1 = r4.downloadQueueInfo
            com.apple.android.music.storeapi.model.responses.DownloadQueueInfo r3 = r5.downloadQueueInfo
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto Lfe
            return r2
        Lfe:
            java.util.Map<java.lang.String, java.lang.Object> r4 = r4.privacyAcknowledgement
            java.util.Map<java.lang.String, java.lang.Object> r5 = r5.privacyAcknowledgement
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L109
            return r2
        L109:
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.AccountFlags getAccountFlags() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.AccountFlags r0 = r0.accountFlags
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.AccountInfo getAccountInfo() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.AccountInfo r0 = r0.accountInfo
            return r0
    }

    public final java.lang.String getAltDsid() {
            r0 = this;
            java.lang.String r0 = r0.altDsid
            return r0
    }

    public final java.lang.String getClearToken() {
            r0 = this;
            java.lang.String r0 = r0.clearToken
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getCookies() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.cookies
            return r0
    }

    public final java.lang.String getCreditBalance() {
            r0 = this;
            java.lang.String r0 = r0.creditBalance
            return r0
    }

    public final java.lang.String getCreditDisplay() {
            r0 = this;
            java.lang.String r0 = r0.creditDisplay
            return r0
    }

    public final java.lang.String getCustomerMessage() {
            r0 = this;
            java.lang.String r0 = r0.customerMessage
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.DownloadQueueInfo getDownloadQueueInfo() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.DownloadQueueInfo r0 = r0.downloadQueueInfo
            return r0
    }

    public final java.lang.String getDsPersonId() {
            r0 = this;
            java.lang.String r0 = r0.dsPersonId
            return r0
    }

    public final java.lang.Integer getErrorCode() {
            r0 = this;
            java.lang.Integer r0 = r0.errorCode
            return r0
    }

    public final java.lang.String getFailureType() {
            r0 = this;
            java.lang.String r0 = r0.failureType
            return r0
    }

    public final java.lang.String getFamilyId() {
            r0 = this;
            java.lang.String r0 = r0.familyId
            return r0
    }

    public final java.lang.String getFreeSongBalance() {
            r0 = this;
            java.lang.String r0 = r0.freeSongBalance
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.String> getHeaders() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.headers
            return r0
    }

    public final java.lang.Boolean getMAllowed() {
            r0 = this;
            java.lang.Boolean r0 = r0.mAllowed
            return r0
    }

    public final java.lang.String getPasswordToken() {
            r0 = this;
            java.lang.String r0 = r0.passwordToken
            return r0
    }

    public final java.util.List<java.lang.Object> getPings() {
            r0 = this;
            java.util.List<java.lang.Object> r0 = r0.pings
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getPrivacyAcknowledgement() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.privacyAcknowledgement
            return r0
    }

    public final java.lang.Integer getStatus() {
            r0 = this;
            java.lang.Integer r0 = r0.status
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatus getSubscriptionStatus() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r0 = r0.subscriptionStatus
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.util.List<java.lang.Object> r0 = r3.pings
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.failureType
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.errorCode
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.customerMessage
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.Map<java.lang.String, java.lang.String> r2 = r3.headers
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.Map<java.lang.String, java.lang.Object> r2 = r3.cookies
            if (r2 != 0) goto L47
            r2 = r1
            goto L4b
        L47:
            int r2 = r2.hashCode()
        L4b:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.storeapi.model.responses.AccountInfo r2 = r3.accountInfo
            if (r2 != 0) goto L54
            r2 = r1
            goto L58
        L54:
            int r2 = r2.hashCode()
        L58:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.altDsid
            if (r2 != 0) goto L61
            r2 = r1
            goto L65
        L61:
            int r2 = r2.hashCode()
        L65:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.passwordToken
            if (r2 != 0) goto L6e
            r2 = r1
            goto L72
        L6e:
            int r2 = r2.hashCode()
        L72:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.clearToken
            if (r2 != 0) goto L7b
            r2 = r1
            goto L7f
        L7b:
            int r2 = r2.hashCode()
        L7f:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.mAllowed
            if (r2 != 0) goto L88
            r2 = r1
            goto L8c
        L88:
            int r2 = r2.hashCode()
        L8c:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.isCloudEnabled
            if (r2 != 0) goto L95
            r2 = r1
            goto L99
        L95:
            int r2 = r2.hashCode()
        L99:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.familyId
            if (r2 != 0) goto La2
            r2 = r1
            goto La6
        La2:
            int r2 = r2.hashCode()
        La6:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.dsPersonId
            if (r2 != 0) goto Laf
            r2 = r1
            goto Lb3
        Laf:
            int r2 = r2.hashCode()
        Lb3:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.creditDisplay
            if (r2 != 0) goto Lbc
            r2 = r1
            goto Lc0
        Lbc:
            int r2 = r2.hashCode()
        Lc0:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.creditBalance
            if (r2 != 0) goto Lc9
            r2 = r1
            goto Lcd
        Lc9:
            int r2 = r2.hashCode()
        Lcd:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.freeSongBalance
            if (r2 != 0) goto Ld6
            r2 = r1
            goto Lda
        Ld6:
            int r2 = r2.hashCode()
        Lda:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.isManagedStudent
            if (r2 != 0) goto Le3
            r2 = r1
            goto Le7
        Le3:
            int r2 = r2.hashCode()
        Le7:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r2 = r3.subscriptionStatus
            if (r2 != 0) goto Lf0
            r2 = r1
            goto Lf4
        Lf0:
            int r2 = r2.hashCode()
        Lf4:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.storeapi.model.responses.AccountFlags r2 = r3.accountFlags
            if (r2 != 0) goto Lfd
            r2 = r1
            goto L101
        Lfd:
            int r2 = r2.hashCode()
        L101:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.status
            if (r2 != 0) goto L10a
            r2 = r1
            goto L10e
        L10a:
            int r2 = r2.hashCode()
        L10e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.storeapi.model.responses.DownloadQueueInfo r2 = r3.downloadQueueInfo
            if (r2 != 0) goto L117
            r2 = r1
            goto L11b
        L117:
            int r2 = r2.hashCode()
        L11b:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.Map<java.lang.String, java.lang.Object> r3 = r3.privacyAcknowledgement
            if (r3 != 0) goto L123
            goto L127
        L123:
            int r1 = r3.hashCode()
        L127:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String isCloudEnabled() {
            r0 = this;
            java.lang.String r0 = r0.isCloudEnabled
            return r0
    }

    public final java.lang.Boolean isManagedStudent() {
            r0 = this;
            java.lang.Boolean r0 = r0.isManagedStudent
            return r0
    }

    public java.lang.String toString() {
            r24 = this;
            r0 = r24
            java.util.List<java.lang.Object> r1 = r0.pings
            java.lang.String r2 = r0.failureType
            java.lang.Integer r3 = r0.errorCode
            java.lang.String r4 = r0.customerMessage
            java.util.Map<java.lang.String, java.lang.String> r5 = r0.headers
            java.util.Map<java.lang.String, java.lang.Object> r6 = r0.cookies
            com.apple.android.music.storeapi.model.responses.AccountInfo r7 = r0.accountInfo
            java.lang.String r8 = r0.altDsid
            java.lang.String r9 = r0.passwordToken
            java.lang.String r10 = r0.clearToken
            java.lang.Boolean r11 = r0.mAllowed
            java.lang.String r12 = r0.isCloudEnabled
            java.lang.String r13 = r0.familyId
            java.lang.String r14 = r0.dsPersonId
            java.lang.String r15 = r0.creditDisplay
            r16 = r15
            java.lang.String r15 = r0.creditBalance
            r17 = r15
            java.lang.String r15 = r0.freeSongBalance
            r18 = r15
            java.lang.Boolean r15 = r0.isManagedStudent
            r19 = r15
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r15 = r0.subscriptionStatus
            r20 = r15
            com.apple.android.music.storeapi.model.responses.AccountFlags r15 = r0.accountFlags
            r21 = r15
            java.lang.Integer r15 = r0.status
            r22 = r15
            com.apple.android.music.storeapi.model.responses.DownloadQueueInfo r15 = r0.downloadQueueInfo
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.privacyAcknowledgement
            r24 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r23 = r15
            java.lang.String r15 = "AuthenticateStatus(pings="
            r0.<init>(r15)
            r0.append(r1)
            java.lang.String r1 = ", failureType="
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = ", errorCode="
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = ", customerMessage="
            r0.append(r1)
            r0.append(r4)
            java.lang.String r1 = ", headers="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = ", cookies="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r1 = ", accountInfo="
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = ", altDsid="
            r0.append(r1)
            r0.append(r8)
            java.lang.String r1 = ", passwordToken="
            r0.append(r1)
            java.lang.String r1 = ", clearToken="
            java.lang.String r2 = ", mAllowed="
            G4.A.c(r0, r9, r1, r10, r2)
            r0.append(r11)
            java.lang.String r1 = ", isCloudEnabled="
            r0.append(r1)
            r0.append(r12)
            java.lang.String r1 = ", familyId="
            r0.append(r1)
            java.lang.String r1 = ", dsPersonId="
            java.lang.String r2 = ", creditDisplay="
            G4.A.c(r0, r13, r1, r14, r2)
            java.lang.String r1 = ", creditBalance="
            java.lang.String r2 = ", freeSongBalance="
            r3 = r16
            r4 = r17
            G4.A.c(r0, r3, r1, r4, r2)
            r1 = r18
            r0.append(r1)
            java.lang.String r1 = ", isManagedStudent="
            r0.append(r1)
            r1 = r19
            r0.append(r1)
            java.lang.String r1 = ", subscriptionStatus="
            r0.append(r1)
            r1 = r20
            r0.append(r1)
            java.lang.String r1 = ", accountFlags="
            r0.append(r1)
            r1 = r21
            r0.append(r1)
            java.lang.String r1 = ", status="
            r0.append(r1)
            r1 = r22
            r0.append(r1)
            java.lang.String r1 = ", downloadQueueInfo="
            r0.append(r1)
            r1 = r23
            r0.append(r1)
            java.lang.String r1 = ", privacyAcknowledgement="
            r0.append(r1)
            r1 = r24
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
