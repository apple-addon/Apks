package com.apple.android.music.storeapi.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b7\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b!\u0010\"R\u001c\u0010$\u001a\n #*\u0004\u0018\u00010\u00070\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010\u0006R\"\u0010*\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00100\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010%\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u00103R\"\u00104\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010%\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u00103R\"\u00107\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010%\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u00103R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010%\u001a\u0004\b:\u0010\u001a\"\u0004\b;\u00103R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010>\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR\"\u0010F\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010>\u001a\u0004\bG\u0010@\"\u0004\bH\u0010BR\"\u0010I\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010%\u001a\u0004\bJ\u0010\u001a\"\u0004\bK\u00103R\"\u0010L\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010%\u001a\u0004\bM\u0010\u001a\"\u0004\bN\u00103R*\u0010P\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010%\u001a\u0004\bQ\u0010\u001a\"\u0004\bR\u00103R\"\u0010S\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010%\u001a\u0004\bT\u0010\u001a\"\u0004\bU\u00103R$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010V\u001a\u0004\bW\u0010 \"\u0004\bX\u0010YR$\u0010Z\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010\"\"\u0004\b]\u0010^R\"\u0010_\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010+\u001a\u0004\b`\u0010-\"\u0004\ba\u0010/R$\u0010b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010%\u001a\u0004\bc\u0010\u001a\"\u0004\bd\u00103R\"\u0010e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010%\u001a\u0004\bf\u0010\u001a\"\u0004\bg\u00103R\"\u0010h\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010%\u001a\u0004\bi\u0010\u001a\"\u0004\bj\u00103R\"\u0010k\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010%\u001a\u0004\bl\u0010\u001a\"\u0004\bm\u00103R\"\u0010n\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010%\u001a\u0004\bo\u0010\u001a\"\u0004\bp\u00103R\u0016\u0010q\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010%R\u0018\u0010r\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010&\u001a\u0004\bv\u0010(\"\u0004\bw\u0010\u0006¨\u0006x"}, d2 = {"Lcom/apple/android/music/storeapi/model/Account;", "", "<init>", "()V", "", "dsid", "(J)V", "", "id", "xTokenKeyName", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;", "store", "getxToken", "(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;)Ljava/lang/String;", "newXToken", "", "setxToken", "(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;Ljava/lang/String;)V", "clearxToken", "(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "Lcom/apple/android/music/storeapi/model/AccountFlags;", "flags", "()Lcom/apple/android/music/storeapi/model/AccountFlags;", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "subscriptionStatus", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "getLastSignedInTimestamp", "()Ljava/lang/Long;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "J", "getDsid", "()J", "setDsid", "active", "Z", "getActive", "()Z", "setActive", "(Z)V", "creditString", "getCreditString", "setCreditString", "(Ljava/lang/String;)V", "firstName", "getFirstName", "setFirstName", "lastName", "getLastName", "setLastName", "getId", "setId", "", "imCanSubscribe", "I", "getImCanSubscribe", "()I", "setImCanSubscribe", "(I)V", "imSubscribed", "getImSubscribed", "setImSubscribed", "imSupported", "getImSupported", "setImSupported", "storeFront", "getStoreFront", "setStoreFront", "privacyAcknowledgement", "getPrivacyAcknowledgement", "setPrivacyAcknowledgement", "value", "accountFlagsJson", "getAccountFlagsJson", "setAccountFlagsJson", "guid", "getGuid", "setGuid", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "getSubscriptionStatus", "setSubscriptionStatus", "(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V", "lastSigninTimestamp", "Ljava/lang/Long;", "getLastSigninTimestamp", "setLastSigninTimestamp", "(Ljava/lang/Long;)V", "mergedPrivacyAcknowledgement", "getMergedPrivacyAcknowledgement", "setMergedPrivacyAcknowledgement", "altDsid", "getAltDsid", "setAltDsid", "continuationKeyToken", "getContinuationKeyToken", "setContinuationKeyToken", "idmsAuthToken", "getIdmsAuthToken", "setIdmsAuthToken", "idmsHeartbeatToken", "getIdmsHeartbeatToken", "setIdmsHeartbeatToken", "idmsPersonalEmailToken", "getIdmsPersonalEmailToken", "setIdmsPersonalEmailToken", "xToken", "accountFlags", "Lcom/apple/android/music/storeapi/model/AccountFlags;", "Lai/z;", "lastLivenessTimestamp", "getLastLivenessTimestamp-s-VKNKU", "setLastLivenessTimestamp-VKZWuLQ", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Account {
    private final transient java.lang.String TAG;
    private com.apple.android.music.storeapi.model.AccountFlags accountFlags;
    private java.lang.String accountFlagsJson;
    private boolean active;
    private java.lang.String altDsid;
    private java.lang.String continuationKeyToken;
    private java.lang.String creditString;
    private long dsid;
    private java.lang.String firstName;
    private java.lang.String guid;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f50578id;
    private java.lang.String idmsAuthToken;
    private java.lang.String idmsHeartbeatToken;
    private java.lang.String idmsPersonalEmailToken;
    private int imCanSubscribe;
    private int imSubscribed;
    private int imSupported;
    private long lastLivenessTimestamp;
    private java.lang.String lastName;
    private java.lang.Long lastSigninTimestamp;
    private boolean mergedPrivacyAcknowledgement;
    private java.lang.String privacyAcknowledgement;
    private java.lang.String storeFront;
    private com.apple.android.music.storeapi.model.responses.SubscriptionStatus subscriptionStatus;
    private transient java.lang.String xToken;

    public Account() {
            r3 = this;
            r3.<init>()
            java.lang.String r0 = "Account"
            r3.TAG = r0
            java.lang.String r0 = ""
            r3.creditString = r0
            r3.firstName = r0
            r3.lastName = r0
            r3.f50578id = r0
            r3.storeFront = r0
            r3.privacyAcknowledgement = r0
            r3.accountFlagsJson = r0
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r3.guid = r1
            r3.continuationKeyToken = r0
            r3.idmsAuthToken = r0
            r3.idmsHeartbeatToken = r0
            r3.idmsPersonalEmailToken = r0
            r3.xToken = r0
            return
    }

    public Account(long r4) {
            r3 = this;
            r3.<init>()
            java.lang.String r0 = "Account"
            r3.TAG = r0
            java.lang.String r0 = ""
            r3.creditString = r0
            r3.firstName = r0
            r3.lastName = r0
            r3.f50578id = r0
            r3.storeFront = r0
            r3.privacyAcknowledgement = r0
            r3.accountFlagsJson = r0
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r3.guid = r1
            r3.continuationKeyToken = r0
            r3.idmsAuthToken = r0
            r3.idmsHeartbeatToken = r0
            r3.idmsPersonalEmailToken = r0
            r3.xToken = r0
            r3.dsid = r4
            return
    }

    public final void clearxToken(com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r2) {
            r1 = this;
            java.lang.String r0 = "store"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = ""
            r1.xToken = r0
            java.lang.String r0 = r1.f50578id
            java.lang.String r1 = r1.xTokenKeyName(r0)
            r2.removeKey(r1)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.android.music.storeapi.model.Account
            r1 = 0
            if (r0 == 0) goto L11
            com.apple.android.music.storeapi.model.Account r5 = (com.apple.android.music.storeapi.model.Account) r5
            long r2 = r5.dsid
            long r4 = r4.dsid
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L11
            r4 = 1
            return r4
        L11:
            return r1
    }

    public final com.apple.android.music.storeapi.model.AccountFlags flags() {
            r3 = this;
            com.apple.android.music.storeapi.model.AccountFlags r0 = r3.accountFlags
            java.util.Objects.toString(r0)
            com.apple.android.music.storeapi.model.AccountFlags r0 = r3.accountFlags
            if (r0 != 0) goto L3a
            com.google.gson.Gson r0 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L2a
            r0.<init>()     // Catch: java.lang.Exception -> L2a
            java.lang.String r1 = r3.accountFlagsJson     // Catch: java.lang.Exception -> L2a
            com.apple.android.music.storeapi.model.Account$flags$flagsMap$1 r2 = new com.apple.android.music.storeapi.model.Account$flags$flagsMap$1     // Catch: java.lang.Exception -> L2a
            r2.<init>()     // Catch: java.lang.Exception -> L2a
            java.lang.reflect.Type r2 = r2.getType()     // Catch: java.lang.Exception -> L2a
            java.lang.Object r0 = r0.fromJson(r1, r2)     // Catch: java.lang.Exception -> L2a
            java.lang.String r1 = "fromJson(...)"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Exception -> L2a
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Exception -> L2a
            com.apple.android.music.storeapi.model.AccountFlags r1 = new com.apple.android.music.storeapi.model.AccountFlags     // Catch: java.lang.Exception -> L2a
            r1.<init>(r0)     // Catch: java.lang.Exception -> L2a
            goto L38
        L2a:
            r0 = move-exception
            r0.toString()
            com.apple.android.music.storeapi.model.AccountFlags r1 = new com.apple.android.music.storeapi.model.AccountFlags
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.<init>(r0)
        L38:
            r3.accountFlags = r1
        L3a:
            com.apple.android.music.storeapi.model.AccountFlags r3 = r3.accountFlags
            if (r3 != 0) goto L48
            com.apple.android.music.storeapi.model.AccountFlags r3 = new com.apple.android.music.storeapi.model.AccountFlags
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.<init>(r0)
        L48:
            return r3
    }

    public final java.lang.String getAccountFlagsJson() {
            r0 = this;
            java.lang.String r0 = r0.accountFlagsJson
            return r0
    }

    public final boolean getActive() {
            r0 = this;
            boolean r0 = r0.active
            return r0
    }

    public final java.lang.String getAltDsid() {
            r0 = this;
            java.lang.String r0 = r0.altDsid
            return r0
    }

    public final java.lang.String getContinuationKeyToken() {
            r0 = this;
            java.lang.String r0 = r0.continuationKeyToken
            return r0
    }

    public final java.lang.String getCreditString() {
            r0 = this;
            java.lang.String r0 = r0.creditString
            return r0
    }

    public final long getDsid() {
            r2 = this;
            long r0 = r2.dsid
            return r0
    }

    public final java.lang.String getFirstName() {
            r0 = this;
            java.lang.String r0 = r0.firstName
            return r0
    }

    public final java.lang.String getGuid() {
            r0 = this;
            java.lang.String r0 = r0.guid
            return r0
    }

    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f50578id
            return r0
    }

    public final java.lang.String getIdmsAuthToken() {
            r0 = this;
            java.lang.String r0 = r0.idmsAuthToken
            return r0
    }

    public final java.lang.String getIdmsHeartbeatToken() {
            r0 = this;
            java.lang.String r0 = r0.idmsHeartbeatToken
            return r0
    }

    public final java.lang.String getIdmsPersonalEmailToken() {
            r0 = this;
            java.lang.String r0 = r0.idmsPersonalEmailToken
            return r0
    }

    public final int getImCanSubscribe() {
            r0 = this;
            int r0 = r0.imCanSubscribe
            return r0
    }

    public final int getImSubscribed() {
            r0 = this;
            int r0 = r0.imSubscribed
            return r0
    }

    public final int getImSupported() {
            r0 = this;
            int r0 = r0.imSupported
            return r0
    }

    /* JADX INFO: renamed from: getLastLivenessTimestamp-s-VKNKU, reason: not valid java name */
    public final long m162getLastLivenessTimestampsVKNKU() {
            r2 = this;
            long r0 = r2.lastLivenessTimestamp
            return r0
    }

    public final java.lang.String getLastName() {
            r0 = this;
            java.lang.String r0 = r0.lastName
            return r0
    }

    public final java.lang.Long getLastSignedInTimestamp() {
            r2 = this;
            boolean r0 = r2.active
            if (r0 == 0) goto L12
            java.lang.Long r0 = r2.lastSigninTimestamp
            if (r0 != 0) goto L12
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.lastSigninTimestamp = r0
        L12:
            java.lang.Long r2 = r2.lastSigninTimestamp
            return r2
    }

    public final java.lang.Long getLastSigninTimestamp() {
            r0 = this;
            java.lang.Long r0 = r0.lastSigninTimestamp
            return r0
    }

    public final boolean getMergedPrivacyAcknowledgement() {
            r0 = this;
            boolean r0 = r0.mergedPrivacyAcknowledgement
            return r0
    }

    public final java.lang.String getPrivacyAcknowledgement() {
            r0 = this;
            java.lang.String r0 = r0.privacyAcknowledgement
            return r0
    }

    public final java.lang.String getStoreFront() {
            r0 = this;
            java.lang.String r0 = r0.storeFront
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatus getSubscriptionStatus() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r0 = r0.subscriptionStatus
            return r0
    }

    public final java.lang.String getxToken(com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r2) {
            r1 = this;
            java.lang.String r0 = "store"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = r1.xToken
            int r0 = r0.length()
            if (r0 != 0) goto L1c
            java.lang.String r0 = r1.f50578id
            java.lang.String r1 = r1.xTokenKeyName(r0)
            java.lang.String r1 = r2.valueForKey(r1)
            if (r1 != 0) goto L1b
            java.lang.String r1 = ""
        L1b:
            return r1
        L1c:
            java.lang.String r1 = r1.xToken
            return r1
    }

    public final void setAccountFlagsJson(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.accountFlagsJson = r2
            r2 = 0
            r1.accountFlags = r2
            return
    }

    public final void setActive(boolean r1) {
            r0 = this;
            r0.active = r1
            return
    }

    public final void setAltDsid(java.lang.String r1) {
            r0 = this;
            r0.altDsid = r1
            return
    }

    public final void setContinuationKeyToken(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.continuationKeyToken = r2
            return
    }

    public final void setCreditString(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.creditString = r2
            return
    }

    public final void setDsid(long r1) {
            r0 = this;
            r0.dsid = r1
            return
    }

    public final void setFirstName(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.firstName = r2
            return
    }

    public final void setGuid(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.guid = r2
            return
    }

    public final void setId(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.f50578id = r2
            return
    }

    public final void setIdmsAuthToken(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.idmsAuthToken = r2
            return
    }

    public final void setIdmsHeartbeatToken(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.idmsHeartbeatToken = r2
            return
    }

    public final void setIdmsPersonalEmailToken(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.idmsPersonalEmailToken = r2
            return
    }

    public final void setImCanSubscribe(int r1) {
            r0 = this;
            r0.imCanSubscribe = r1
            return
    }

    public final void setImSubscribed(int r1) {
            r0 = this;
            r0.imSubscribed = r1
            return
    }

    public final void setImSupported(int r1) {
            r0 = this;
            r0.imSupported = r1
            return
    }

    /* JADX INFO: renamed from: setLastLivenessTimestamp-VKZWuLQ, reason: not valid java name */
    public final void m163setLastLivenessTimestampVKZWuLQ(long r1) {
            r0 = this;
            r0.lastLivenessTimestamp = r1
            return
    }

    public final void setLastName(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.lastName = r2
            return
    }

    public final void setLastSigninTimestamp(java.lang.Long r1) {
            r0 = this;
            r0.lastSigninTimestamp = r1
            return
    }

    public final void setMergedPrivacyAcknowledgement(boolean r1) {
            r0 = this;
            r0.mergedPrivacyAcknowledgement = r1
            return
    }

    public final void setPrivacyAcknowledgement(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.privacyAcknowledgement = r2
            return
    }

    public final void setStoreFront(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.storeFront = r2
            return
    }

    public final void setSubscriptionStatus(com.apple.android.music.storeapi.model.responses.SubscriptionStatus r1) {
            r0 = this;
            r0.subscriptionStatus = r1
            return
    }

    public final void setxToken(com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "store"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "newXToken"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.xToken = r3
            java.lang.String r3 = r1.f50578id
            java.lang.String r3 = r1.xTokenKeyName(r3)
            java.lang.String r1 = r1.xToken
            r2.setValueForKey(r3, r1)
            return
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatus subscriptionStatus() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r0 = r0.subscriptionStatus
            return r0
    }

    public java.lang.String toString() {
            r13 = this;
            java.lang.String r0 = super.toString()
            long r1 = r13.dsid
            boolean r3 = r13.active
            java.lang.String r4 = r13.creditString
            java.lang.String r5 = r13.firstName
            java.lang.String r6 = r13.lastName
            java.lang.String r7 = r13.f50578id
            int r8 = r13.imSupported
            int r9 = r13.imSubscribed
            int r10 = r13.imCanSubscribe
            java.lang.String r11 = r13.storeFront
            java.lang.String r13 = r13.accountFlagsJson
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r0)
            java.lang.String r0 = " "
            r12.append(r0)
            r12.append(r1)
            r12.append(r0)
            r12.append(r3)
            r12.append(r0)
            r12.append(r4)
            r12.append(r0)
            G4.A.c(r12, r5, r0, r6, r0)
            J3.B.e(r12, r7, r0, r8, r0)
            I3.C1283d.f(r12, r9, r0, r10, r0)
            java.lang.String r13 = F9.k.c(r12, r11, r0, r13)
            return r13
    }

    public final java.lang.String xTokenKeyName(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "Account.XToken:"
            java.lang.String r0 = r0.concat(r1)
            return r0
    }
}
