package com.apple.android.music.storeapi.model;

import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.google.android.gms.internal.measurement.C17167h0;
import com.google.firebase.messaging.Constants;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0002%&BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0017\u001a\u00020\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003JV\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/UserProfileImage;", "", "url", "", "width", "", "height", MVPDLinkQueryParameters.TOKEN, "tokenType", "imageType", "Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;)V", "getUrl", "()Ljava/lang/String;", "getWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHeight", "getToken", "getTokenType", "getImageType", "()Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;", "key", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;)Lcom/apple/android/music/storeapi/model/UserProfileImage;", "equals", "", "other", "hashCode", "toString", "ImageType", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class UserProfileImage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String TAG;
    private final Integer height;
    private final ImageType imageType;
    private final String token;
    private final String tokenType;
    private final String url;
    private final Integer width;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0005J\u001c\u0010\b\u001a\u0004\u0018\u00010\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\fJ\"\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/UserProfileImage$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", Constants.MessagePayloadKeys.FROM, "Lcom/apple/android/music/storeapi/model/UserProfileImage;", "jsonString", "map", "", "fromUpdateUser", "imageType", "Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;", MVPDLinkQueryParameters.TOKEN, "tokenType", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final UserProfileImage from(String jsonString) {
            String str;
            Integer num;
            Integer num2;
            C19981l.m26525g(jsonString, "jsonString");
            if (jsonString.length() == 0) {
                return null;
            }
            try {
                Map map = (Map) new Gson().fromJson(jsonString, (Type) Map.class);
                if (map != null) {
                    Object obj = map.get("url");
                    String str2 = obj instanceof String ? (String) obj : null;
                    str = str2 == null ? null : str2;
                }
                if (map != null) {
                    Object obj2 = map.get("width");
                    Double d10 = obj2 instanceof Double ? (Double) obj2 : null;
                    Integer numValueOf = d10 != null ? Integer.valueOf((int) d10.doubleValue()) : null;
                    num = numValueOf == null ? null : numValueOf;
                }
                if (map != null) {
                    Object obj3 = map.get("height");
                    Double d11 = obj3 instanceof Double ? (Double) obj3 : null;
                    Integer numValueOf2 = d11 != null ? Integer.valueOf((int) d11.doubleValue()) : null;
                    num2 = numValueOf2 == null ? null : numValueOf2;
                }
                return new UserProfileImage(str, num, num2, null, null, null);
            } catch (Exception unused) {
                String unused2 = UserProfileImage.TAG;
                return null;
            }
        }

        public final UserProfileImage fromUpdateUser(ImageType imageType, String token, String tokenType) {
            C19981l.m26525g(imageType, "imageType");
            return new UserProfileImage(null, null, null, token, tokenType, imageType);
        }

        private Companion() {
        }

        public final UserProfileImage from(Map<String, ? extends Object> map) {
            C19981l.m26525g(map, "map");
            try {
                Object obj = map.get("url");
                String str = obj instanceof String ? (String) obj : null;
                Object obj2 = map.get("width");
                Double d10 = obj2 instanceof Double ? (Double) obj2 : null;
                Integer numValueOf = d10 != null ? Integer.valueOf((int) d10.doubleValue()) : null;
                Object obj3 = map.get("height");
                Double d11 = obj3 instanceof Double ? (Double) obj3 : null;
                return new UserProfileImage(str, numValueOf, d11 != null ? Integer.valueOf((int) d11.doubleValue()) : null, null, null, null);
            } catch (Exception unused) {
                String unused2 = UserProfileImage.TAG;
                map.toString();
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;", "", "<init>", "(Ljava/lang/String;I)V", "ProfileImage", "BackgroundImage", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum ImageType {
        ProfileImage,
        BackgroundImage;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<ImageType> getEntries() {
            return $ENTRIES;
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        TAG = companion.getClass().getSimpleName();
    }

    public UserProfileImage(String str, Integer num, Integer num2, String str2, String str3, ImageType imageType) {
        this.url = str;
        this.width = num;
        this.height = num2;
        this.token = str2;
        this.tokenType = str3;
        this.imageType = imageType;
    }

    public static /* synthetic */ UserProfileImage copy$default(UserProfileImage userProfileImage, String str, Integer num, Integer num2, String str2, String str3, ImageType imageType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userProfileImage.url;
        }
        if ((i10 & 2) != 0) {
            num = userProfileImage.width;
        }
        if ((i10 & 4) != 0) {
            num2 = userProfileImage.height;
        }
        if ((i10 & 8) != 0) {
            str2 = userProfileImage.token;
        }
        if ((i10 & 16) != 0) {
            str3 = userProfileImage.tokenType;
        }
        if ((i10 & 32) != 0) {
            imageType = userProfileImage.imageType;
        }
        String str4 = str3;
        ImageType imageType2 = imageType;
        return userProfileImage.copy(str, num, num2, str2, str4, imageType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTokenType() {
        return this.tokenType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ImageType getImageType() {
        return this.imageType;
    }

    public final UserProfileImage copy(String url, Integer width, Integer height, String token, String tokenType, ImageType imageType) {
        return new UserProfileImage(url, width, height, token, tokenType, imageType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserProfileImage)) {
            return false;
        }
        UserProfileImage userProfileImage = (UserProfileImage) other;
        return C19981l.m26521c(this.url, userProfileImage.url) && C19981l.m26521c(this.width, userProfileImage.width) && C19981l.m26521c(this.height, userProfileImage.height) && C19981l.m26521c(this.token, userProfileImage.token) && C19981l.m26521c(this.tokenType, userProfileImage.tokenType) && this.imageType == userProfileImage.imageType;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final ImageType getImageType() {
        return this.imageType;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getTokenType() {
        return this.tokenType;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.width;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.token;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tokenType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ImageType imageType = this.imageType;
        return iHashCode5 + (imageType != null ? imageType.hashCode() : 0);
    }

    public final String key() {
        return this.imageType == ImageType.ProfileImage ? "profileImage" : "backgroundImage";
    }

    public String toString() {
        return "UserProfileImage(url=" + this.url + ", width=" + this.width + ", height=" + this.height + ", token=" + this.token + ", tokenType=" + this.tokenType + ", imageType=" + this.imageType + ")";
    }
}
