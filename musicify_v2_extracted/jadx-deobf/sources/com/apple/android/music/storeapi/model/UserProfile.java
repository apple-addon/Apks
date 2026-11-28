package com.apple.android.music.storeapi.model;

import bi.C10086y;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u0000 D2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0007\"\u0004\b,\u0010\tR\u001a\u0010-\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0007\"\u0004\b.\u0010\tR\u001a\u0010/\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\r\"\u0004\b1\u0010\u000fR\u001a\u00102\u001a\u000203X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u00109\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0007\"\u0004\b:\u0010\tR$\u0010;\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR$\u0010=\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0007\"\u0004\b>\u0010\tR\u001a\u0010?\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0007\"\u0004\b@\u0010\tR\u001a\u0010A\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001f\"\u0004\bC\u0010!¨\u0006E"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/UserProfile;", "", "<init>", "()V", "autoFollowEnabled", "", "getAutoFollowEnabled", "()Z", "setAutoFollowEnabled", "(Z)V", "entityType", "", "getEntityType", "()Ljava/lang/String;", "setEntityType", "(Ljava/lang/String;)V", "followable", "getFollowable", "()Ljava/lang/Boolean;", "setFollowable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", PersonalSocialProfile.Attribute.HANDLE, "getHandle", "setHandle", "name", "getName", "setName", "profileDSID", "", "getProfileDSID", "()J", "setProfileDSID", "(J)V", "profileImage", "Lcom/apple/android/music/storeapi/model/UserProfileImage;", "getProfileImage", "()Lcom/apple/android/music/storeapi/model/UserProfileImage;", "setProfileImage", "(Lcom/apple/android/music/storeapi/model/UserProfileImage;)V", "backgroundImage", "getBackgroundImage", "setBackgroundImage", "isVerified", "setVerified", "isOnBoarded", "setOnBoarded", "socialProfileId", "getSocialProfileId", "setSocialProfileId", "modifiedFlags", "", "getModifiedFlags", "()I", "setModifiedFlags", "(I)V", "value", PersonalSocialProfile.Attribute.IS_PRIVATE, "setPrivate", PersonalSocialProfile.Attribute.IS_DISCOVERABLE_BY_CONTACT, "setDiscoverableByContact", "isContactsCheckAllowed", "setContactsCheckAllowed", "isOnboardingBlocked", "setOnboardingBlocked", "discoverabilityConsentVersion", "getDiscoverabilityConsentVersion", "setDiscoverabilityConsentVersion", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UserProfile {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String TAG;
    public static final int isContactsCheckAllowedFlag = 3;
    public static final int isDiscoverableByContactFlag = 2;
    public static final int isPrivateFlag = 1;
    private boolean autoFollowEnabled;
    private UserProfileImage backgroundImage;
    private String entityType;
    private String handle;
    private boolean isContactsCheckAllowed;
    private boolean isDiscoverableByContact;
    private boolean isOnBoarded;
    private boolean isOnboardingBlocked;
    private boolean isPrivate;
    private boolean isVerified;
    private int modifiedFlags;
    private String name;

    @SerializedName(alternate = {"profileDSID"}, value = "entityId")
    private long profileDSID;
    private UserProfileImage profileImage;

    @SerializedName("isFollowable")
    private Boolean followable = Boolean.FALSE;
    private String socialProfileId = "";
    private long discoverabilityConsentVersion = 1;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/UserProfile$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/UserProfile;", "toUserProfile", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/UserProfile;", "", "jsonString", "fromJson", "(Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/UserProfile;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "", "isPrivateFlag", "I", "isDiscoverableByContactFlag", "isContactsCheckAllowedFlag", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final UserProfile fromJson(String jsonString) {
            C19981l.m26525g(jsonString, "jsonString");
            try {
                UserProfile userProfile = new UserProfile();
                Object obj = ((Map) new Gson().fromJson(jsonString, (Type) Map.class)).get("profile");
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                Map map = (Map) obj;
                userProfile.setProfileDSID(Long.parseLong((String) UserProfileKt.valueForKey(map, "entityId", "")));
                userProfile.setEntityType((String) UserProfileKt.valueForKey(map, "entityType", ""));
                userProfile.setName((String) UserProfileKt.valueForKey(map, "name", ""));
                userProfile.setHandle((String) UserProfileKt.valueForKey(map, PersonalSocialProfile.Attribute.HANDLE, ""));
                UserProfileImage.Companion companion = UserProfileImage.INSTANCE;
                C10086y c10086y = C10086y.f36820a;
                userProfile.setProfileImage(companion.from((Map<String, ? extends Object>) UserProfileKt.valueForKey(map, "profileImage", c10086y)));
                userProfile.setBackgroundImage(companion.from((Map<String, ? extends Object>) UserProfileKt.valueForKey(map, "backgroundImage", c10086y)));
                Boolean bool = Boolean.FALSE;
                userProfile.setVerified(((Boolean) UserProfileKt.valueForKey(map, "isVerified", bool)).booleanValue());
                userProfile.setFollowable((Boolean) UserProfileKt.valueForKey(map, "isFollowable", bool));
                userProfile.setAutoFollowEnabled(((Boolean) UserProfileKt.valueForKey(map, "autoFollowEnabled", bool)).booleanValue());
                userProfile.setOnBoarded(((Boolean) UserProfileKt.valueForKey(map, "isOnBoarded", bool)).booleanValue());
                userProfile.setPrivate(((Boolean) UserProfileKt.valueForKey(map, PersonalSocialProfile.Attribute.IS_PRIVATE, bool)).booleanValue());
                userProfile.setDiscoverableByContact(((Boolean) UserProfileKt.valueForKey(map, PersonalSocialProfile.Attribute.IS_DISCOVERABLE_BY_CONTACT, bool)).booleanValue());
                userProfile.setContactsCheckAllowed(((Boolean) UserProfileKt.valueForKey(map, "isContactsCheckAllowed", bool)).booleanValue());
                userProfile.setDiscoverabilityConsentVersion(((Number) UserProfileKt.valueForKey(map, "discoverabilityConsentVersion", 1)).intValue());
                userProfile.setSocialProfileId((String) UserProfileKt.valueForKey(map, "socialProfileId", ""));
                userProfile.setOnboardingBlocked(((Boolean) UserProfileKt.valueForKey(map, "isOnboardingBlocked", bool)).booleanValue());
                return userProfile;
            } catch (Exception unused) {
                String unused2 = UserProfile.TAG;
                return null;
            }
        }

        public final UserProfile toUserProfile(C23313f<? extends Response> c23313f) {
            UserProfileStatus userProfileStatus = (UserProfileStatus) C1938a.m3232b(c23313f, "<this>").fromJson(c23313f.f77956b.bodyAsString(), UserProfileStatus.class);
            if (userProfileStatus != null) {
                return userProfileStatus.getProfile();
            }
            return null;
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        TAG = companion.getClass().getSimpleName();
    }

    public final boolean getAutoFollowEnabled() {
        return this.autoFollowEnabled;
    }

    public final UserProfileImage getBackgroundImage() {
        return this.backgroundImage;
    }

    public final long getDiscoverabilityConsentVersion() {
        return this.discoverabilityConsentVersion;
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final Boolean getFollowable() {
        return this.followable;
    }

    public final String getHandle() {
        return this.handle;
    }

    public final int getModifiedFlags() {
        return this.modifiedFlags;
    }

    public final String getName() {
        return this.name;
    }

    public final long getProfileDSID() {
        return this.profileDSID;
    }

    public final UserProfileImage getProfileImage() {
        return this.profileImage;
    }

    public final String getSocialProfileId() {
        return this.socialProfileId;
    }

    /* JADX INFO: renamed from: isContactsCheckAllowed, reason: from getter */
    public final boolean getIsContactsCheckAllowed() {
        return this.isContactsCheckAllowed;
    }

    /* JADX INFO: renamed from: isDiscoverableByContact, reason: from getter */
    public final boolean getIsDiscoverableByContact() {
        return this.isDiscoverableByContact;
    }

    /* JADX INFO: renamed from: isOnBoarded, reason: from getter */
    public final boolean getIsOnBoarded() {
        return this.isOnBoarded;
    }

    /* JADX INFO: renamed from: isOnboardingBlocked, reason: from getter */
    public final boolean getIsOnboardingBlocked() {
        return this.isOnboardingBlocked;
    }

    /* JADX INFO: renamed from: isPrivate, reason: from getter */
    public final boolean getIsPrivate() {
        return this.isPrivate;
    }

    /* JADX INFO: renamed from: isVerified, reason: from getter */
    public final boolean getIsVerified() {
        return this.isVerified;
    }

    public final void setAutoFollowEnabled(boolean z10) {
        this.autoFollowEnabled = z10;
    }

    public final void setBackgroundImage(UserProfileImage userProfileImage) {
        this.backgroundImage = userProfileImage;
    }

    public final void setContactsCheckAllowed(boolean z10) {
        this.modifiedFlags |= 3;
        this.isContactsCheckAllowed = z10;
    }

    public final void setDiscoverabilityConsentVersion(long j10) {
        this.discoverabilityConsentVersion = j10;
    }

    public final void setDiscoverableByContact(boolean z10) {
        this.modifiedFlags |= 2;
        this.isDiscoverableByContact = z10;
    }

    public final void setEntityType(String str) {
        this.entityType = str;
    }

    public final void setFollowable(Boolean bool) {
        this.followable = bool;
    }

    public final void setHandle(String str) {
        this.handle = str;
    }

    public final void setModifiedFlags(int i10) {
        this.modifiedFlags = i10;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOnBoarded(boolean z10) {
        this.isOnBoarded = z10;
    }

    public final void setOnboardingBlocked(boolean z10) {
        this.isOnboardingBlocked = z10;
    }

    public final void setPrivate(boolean z10) {
        this.modifiedFlags |= 1;
        this.isPrivate = z10;
    }

    public final void setProfileDSID(long j10) {
        this.profileDSID = j10;
    }

    public final void setProfileImage(UserProfileImage userProfileImage) {
        this.profileImage = userProfileImage;
    }

    public final void setSocialProfileId(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.socialProfileId = str;
    }

    public final void setVerified(boolean z10) {
        this.isVerified = z10;
    }
}
