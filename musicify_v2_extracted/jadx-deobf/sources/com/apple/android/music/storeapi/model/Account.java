package com.apple.android.music.storeapi.model;

import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.modelprivate.DeviceStoreKeys;
import com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1365k;
import p134G4.C1505A;
import p174I3.C2212d;
import p195J3.C2446B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b7\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b!\u0010\"R\u001c\u0010$\u001a\n #*\u0004\u0018\u00010\u00070\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010\u0006R\"\u0010*\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00100\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010%\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u00103R\"\u00104\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010%\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u00103R\"\u00107\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010%\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u00103R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010%\u001a\u0004\b:\u0010\u001a\"\u0004\b;\u00103R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010>\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR\"\u0010F\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010>\u001a\u0004\bG\u0010@\"\u0004\bH\u0010BR\"\u0010I\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010%\u001a\u0004\bJ\u0010\u001a\"\u0004\bK\u00103R\"\u0010L\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010%\u001a\u0004\bM\u0010\u001a\"\u0004\bN\u00103R*\u0010P\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010%\u001a\u0004\bQ\u0010\u001a\"\u0004\bR\u00103R\"\u0010S\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010%\u001a\u0004\bT\u0010\u001a\"\u0004\bU\u00103R$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010V\u001a\u0004\bW\u0010 \"\u0004\bX\u0010YR$\u0010Z\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010\"\"\u0004\b]\u0010^R\"\u0010_\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010+\u001a\u0004\b`\u0010-\"\u0004\ba\u0010/R$\u0010b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010%\u001a\u0004\bc\u0010\u001a\"\u0004\bd\u00103R\"\u0010e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010%\u001a\u0004\bf\u0010\u001a\"\u0004\bg\u00103R\"\u0010h\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010%\u001a\u0004\bi\u0010\u001a\"\u0004\bj\u00103R\"\u0010k\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010%\u001a\u0004\bl\u0010\u001a\"\u0004\bm\u00103R\"\u0010n\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010%\u001a\u0004\bo\u0010\u001a\"\u0004\bp\u00103R\u0016\u0010q\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010%R\u0018\u0010r\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010&\u001a\u0004\bv\u0010(\"\u0004\bw\u0010\u0006¨\u0006x"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/Account;", "", "<init>", "()V", "", AccountProperties.DSID, "(J)V", "", "id", "xTokenKeyName", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;", "store", "getxToken", "(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;)Ljava/lang/String;", "newXToken", "", "setxToken", "(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;Ljava/lang/String;)V", "clearxToken", "(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "Lcom/apple/android/music/storeapi/model/AccountFlags;", "flags", "()Lcom/apple/android/music/storeapi/model/AccountFlags;", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "subscriptionStatus", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "getLastSignedInTimestamp", "()Ljava/lang/Long;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "J", "getDsid", "()J", "setDsid", "active", "Z", "getActive", "()Z", "setActive", "(Z)V", "creditString", "getCreditString", "setCreditString", "(Ljava/lang/String;)V", AccountProperties.FirstName, "getFirstName", "setFirstName", AccountProperties.LastName, "getLastName", "setLastName", "getId", "setId", "", "imCanSubscribe", "I", "getImCanSubscribe", "()I", "setImCanSubscribe", "(I)V", "imSubscribed", "getImSubscribed", "setImSubscribed", "imSupported", "getImSupported", "setImSupported", "storeFront", "getStoreFront", "setStoreFront", AccountProperties.PrivacyAcknowledgement, "getPrivacyAcknowledgement", "setPrivacyAcknowledgement", "value", "accountFlagsJson", "getAccountFlagsJson", "setAccountFlagsJson", "guid", "getGuid", "setGuid", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "getSubscriptionStatus", "setSubscriptionStatus", "(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V", "lastSigninTimestamp", "Ljava/lang/Long;", "getLastSigninTimestamp", "setLastSigninTimestamp", "(Ljava/lang/Long;)V", "mergedPrivacyAcknowledgement", "getMergedPrivacyAcknowledgement", "setMergedPrivacyAcknowledgement", "altDsid", "getAltDsid", "setAltDsid", "continuationKeyToken", "getContinuationKeyToken", "setContinuationKeyToken", "idmsAuthToken", "getIdmsAuthToken", "setIdmsAuthToken", "idmsHeartbeatToken", "getIdmsHeartbeatToken", "setIdmsHeartbeatToken", "idmsPersonalEmailToken", "getIdmsPersonalEmailToken", "setIdmsPersonalEmailToken", "xToken", AccountProperties.Flags, "Lcom/apple/android/music/storeapi/model/AccountFlags;", "Lai/z;", AccountProperties.LastLivenessTimestamp, "getLastLivenessTimestamp-s-VKNKU", "setLastLivenessTimestamp-VKZWuLQ", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Account {
    private AccountFlags accountFlags;
    private boolean active;
    private String altDsid;
    private String continuationKeyToken;
    private long dsid;
    private String guid;
    private String idmsAuthToken;
    private String idmsHeartbeatToken;
    private String idmsPersonalEmailToken;
    private int imCanSubscribe;
    private int imSubscribed;
    private int imSupported;
    private long lastLivenessTimestamp;
    private Long lastSigninTimestamp;
    private boolean mergedPrivacyAcknowledgement;
    private SubscriptionStatus subscriptionStatus;
    private transient String xToken;
    private final transient String TAG = "Account";
    private String creditString = "";
    private String firstName = "";
    private String lastName = "";
    private String id = "";
    private String storeFront = "";
    private String privacyAcknowledgement = "";
    private String accountFlagsJson = "";

    public Account() {
        String string = UUID.randomUUID().toString();
        C19981l.m26524f(string, "toString(...)");
        this.guid = string;
        this.continuationKeyToken = "";
        this.idmsAuthToken = "";
        this.idmsHeartbeatToken = "";
        this.idmsPersonalEmailToken = "";
        this.xToken = "";
    }

    public final void clearxToken(DeviceStoreInterface store) {
        C19981l.m26525g(store, "store");
        this.xToken = "";
        store.removeKey(xTokenKeyName(this.id));
    }

    public boolean equals(Object other) {
        return (other instanceof Account) && ((Account) other).dsid == this.dsid;
    }

    public final AccountFlags flags() {
        AccountFlags accountFlags;
        Objects.toString(this.accountFlags);
        if (this.accountFlags == null) {
            try {
                Object objFromJson = new Gson().fromJson(this.accountFlagsJson, new TypeToken<Map<String, ? extends Object>>() { // from class: com.apple.android.music.storeapi.model.Account$flags$flagsMap$1
                }.getType());
                C19981l.m26524f(objFromJson, "fromJson(...)");
                accountFlags = new AccountFlags((Map) objFromJson);
            } catch (Exception e10) {
                e10.toString();
                accountFlags = new AccountFlags(new HashMap());
            }
            this.accountFlags = accountFlags;
        }
        AccountFlags accountFlags2 = this.accountFlags;
        return accountFlags2 == null ? new AccountFlags(new HashMap()) : accountFlags2;
    }

    public final String getAccountFlagsJson() {
        return this.accountFlagsJson;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final String getAltDsid() {
        return this.altDsid;
    }

    public final String getContinuationKeyToken() {
        return this.continuationKeyToken;
    }

    public final String getCreditString() {
        return this.creditString;
    }

    public final long getDsid() {
        return this.dsid;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getGuid() {
        return this.guid;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIdmsAuthToken() {
        return this.idmsAuthToken;
    }

    public final String getIdmsHeartbeatToken() {
        return this.idmsHeartbeatToken;
    }

    public final String getIdmsPersonalEmailToken() {
        return this.idmsPersonalEmailToken;
    }

    public final int getImCanSubscribe() {
        return this.imCanSubscribe;
    }

    public final int getImSubscribed() {
        return this.imSubscribed;
    }

    public final int getImSupported() {
        return this.imSupported;
    }

    /* JADX INFO: renamed from: getLastLivenessTimestamp-s-VKNKU, reason: not valid java name and from getter */
    public final long getLastLivenessTimestamp() {
        return this.lastLivenessTimestamp;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final Long getLastSignedInTimestamp() {
        if (this.active && this.lastSigninTimestamp == null) {
            this.lastSigninTimestamp = Long.valueOf(System.currentTimeMillis());
        }
        return this.lastSigninTimestamp;
    }

    public final Long getLastSigninTimestamp() {
        return this.lastSigninTimestamp;
    }

    public final boolean getMergedPrivacyAcknowledgement() {
        return this.mergedPrivacyAcknowledgement;
    }

    public final String getPrivacyAcknowledgement() {
        return this.privacyAcknowledgement;
    }

    public final String getStoreFront() {
        return this.storeFront;
    }

    public final SubscriptionStatus getSubscriptionStatus() {
        return this.subscriptionStatus;
    }

    public final String getxToken(DeviceStoreInterface store) {
        C19981l.m26525g(store, "store");
        if (this.xToken.length() != 0) {
            return this.xToken;
        }
        String strValueForKey = store.valueForKey(xTokenKeyName(this.id));
        return strValueForKey == null ? "" : strValueForKey;
    }

    public final void setAccountFlagsJson(String value) {
        C19981l.m26525g(value, "value");
        this.accountFlagsJson = value;
        this.accountFlags = null;
    }

    public final void setActive(boolean z10) {
        this.active = z10;
    }

    public final void setAltDsid(String str) {
        this.altDsid = str;
    }

    public final void setContinuationKeyToken(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.continuationKeyToken = str;
    }

    public final void setCreditString(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.creditString = str;
    }

    public final void setDsid(long j10) {
        this.dsid = j10;
    }

    public final void setFirstName(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.firstName = str;
    }

    public final void setGuid(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.guid = str;
    }

    public final void setId(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.id = str;
    }

    public final void setIdmsAuthToken(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.idmsAuthToken = str;
    }

    public final void setIdmsHeartbeatToken(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.idmsHeartbeatToken = str;
    }

    public final void setIdmsPersonalEmailToken(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.idmsPersonalEmailToken = str;
    }

    public final void setImCanSubscribe(int i10) {
        this.imCanSubscribe = i10;
    }

    public final void setImSubscribed(int i10) {
        this.imSubscribed = i10;
    }

    public final void setImSupported(int i10) {
        this.imSupported = i10;
    }

    /* JADX INFO: renamed from: setLastLivenessTimestamp-VKZWuLQ, reason: not valid java name */
    public final void m32468setLastLivenessTimestampVKZWuLQ(long j10) {
        this.lastLivenessTimestamp = j10;
    }

    public final void setLastName(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.lastName = str;
    }

    public final void setLastSigninTimestamp(Long l) {
        this.lastSigninTimestamp = l;
    }

    public final void setMergedPrivacyAcknowledgement(boolean z10) {
        this.mergedPrivacyAcknowledgement = z10;
    }

    public final void setPrivacyAcknowledgement(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.privacyAcknowledgement = str;
    }

    public final void setStoreFront(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.storeFront = str;
    }

    public final void setSubscriptionStatus(SubscriptionStatus subscriptionStatus) {
        this.subscriptionStatus = subscriptionStatus;
    }

    public final void setxToken(DeviceStoreInterface store, String newXToken) {
        C19981l.m26525g(store, "store");
        C19981l.m26525g(newXToken, "newXToken");
        this.xToken = newXToken;
        store.setValueForKey(xTokenKeyName(this.id), this.xToken);
    }

    public final SubscriptionStatus subscriptionStatus() {
        return this.subscriptionStatus;
    }

    public String toString() {
        String string = super.toString();
        long j10 = this.dsid;
        boolean z10 = this.active;
        String str = this.creditString;
        String str2 = this.firstName;
        String str3 = this.lastName;
        String str4 = this.id;
        int i10 = this.imSupported;
        int i11 = this.imSubscribed;
        int i12 = this.imCanSubscribe;
        String str5 = this.storeFront;
        String str6 = this.accountFlagsJson;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append(" ");
        sb2.append(j10);
        sb2.append(" ");
        sb2.append(z10);
        sb2.append(" ");
        sb2.append(str);
        sb2.append(" ");
        C1505A.m2596c(sb2, str2, " ", str3, " ");
        C2446B.m3850e(sb2, str4, " ", i10, " ");
        C2212d.m3579f(sb2, i11, " ", i12, " ");
        return C1365k.m2299c(sb2, str5, " ", str6);
    }

    public final String xTokenKeyName(String id2) {
        C19981l.m26525g(id2, "id");
        return DeviceStoreKeys.AccountXTokenPrefix.concat(id2);
    }

    public Account(long j10) {
        String string = UUID.randomUUID().toString();
        C19981l.m26524f(string, "toString(...)");
        this.guid = string;
        this.continuationKeyToken = "";
        this.idmsAuthToken = "";
        this.idmsHeartbeatToken = "";
        this.idmsPersonalEmailToken = "";
        this.xToken = "";
        this.dsid = j10;
    }
}
