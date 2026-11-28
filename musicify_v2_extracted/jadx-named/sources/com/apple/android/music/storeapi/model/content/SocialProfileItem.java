package com.apple.android.music.storeapi.model.content;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p134G4.C1505A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001dJz\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u000eHÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u000b\u0010\u001aR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d¨\u0006/"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/content/SocialProfileItem;", "Lcom/apple/android/music/storeapi/model/content/ContentItem;", "id", "", "kind", "name", "url", "artwork", "Lcom/apple/android/music/storeapi/model/content/Artwork;", "avatarArtwork", PersonalSocialProfile.Attribute.HANDLE, "isFollowing", "", "followersCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Artwork;Lcom/apple/android/music/storeapi/model/content/Artwork;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/String;", "getKind", "getName", "getUrl", "getArtwork", "()Lcom/apple/android/music/storeapi/model/content/Artwork;", "getAvatarArtwork", "getHandle", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFollowersCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Artwork;Lcom/apple/android/music/storeapi/model/content/Artwork;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/apple/android/music/storeapi/model/content/SocialProfileItem;", "equals", "other", "", "hashCode", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SocialProfileItem extends ContentItem {
    private final Artwork artwork;
    private final Artwork avatarArtwork;
    private final Integer followersCount;
    private final String handle;
    private final String id;
    private final Boolean isFollowing;
    private final String kind;
    private final String name;
    private final String url;

    public SocialProfileItem() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ SocialProfileItem copy$default(SocialProfileItem socialProfileItem, String str, String str2, String str3, String str4, Artwork artwork, Artwork artwork2, String str5, Boolean bool, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = socialProfileItem.id;
        }
        if ((i10 & 2) != 0) {
            str2 = socialProfileItem.kind;
        }
        if ((i10 & 4) != 0) {
            str3 = socialProfileItem.name;
        }
        if ((i10 & 8) != 0) {
            str4 = socialProfileItem.url;
        }
        if ((i10 & 16) != 0) {
            artwork = socialProfileItem.artwork;
        }
        if ((i10 & 32) != 0) {
            artwork2 = socialProfileItem.avatarArtwork;
        }
        if ((i10 & 64) != 0) {
            str5 = socialProfileItem.handle;
        }
        if ((i10 & 128) != 0) {
            bool = socialProfileItem.isFollowing;
        }
        if ((i10 & 256) != 0) {
            num = socialProfileItem.followersCount;
        }
        Boolean bool2 = bool;
        Integer num2 = num;
        Artwork artwork3 = artwork2;
        String str6 = str5;
        Artwork artwork4 = artwork;
        String str7 = str3;
        return socialProfileItem.copy(str, str2, str7, str4, artwork4, artwork3, str6, bool2, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Artwork getArtwork() {
        return this.artwork;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Artwork getAvatarArtwork() {
        return this.avatarArtwork;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getHandle() {
        return this.handle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsFollowing() {
        return this.isFollowing;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getFollowersCount() {
        return this.followersCount;
    }

    public final SocialProfileItem copy(String id2, String kind, String name, String url, Artwork artwork, Artwork avatarArtwork, String handle, Boolean isFollowing, Integer followersCount) {
        return new SocialProfileItem(id2, kind, name, url, artwork, avatarArtwork, handle, isFollowing, followersCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialProfileItem)) {
            return false;
        }
        SocialProfileItem socialProfileItem = (SocialProfileItem) other;
        return C19981l.m26521c(this.id, socialProfileItem.id) && C19981l.m26521c(this.kind, socialProfileItem.kind) && C19981l.m26521c(this.name, socialProfileItem.name) && C19981l.m26521c(this.url, socialProfileItem.url) && C19981l.m26521c(this.artwork, socialProfileItem.artwork) && C19981l.m26521c(this.avatarArtwork, socialProfileItem.avatarArtwork) && C19981l.m26521c(this.handle, socialProfileItem.handle) && C19981l.m26521c(this.isFollowing, socialProfileItem.isFollowing) && C19981l.m26521c(this.followersCount, socialProfileItem.followersCount);
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public Artwork getArtwork() {
        return this.artwork;
    }

    public final Artwork getAvatarArtwork() {
        return this.avatarArtwork;
    }

    public final Integer getFollowersCount() {
        return this.followersCount;
    }

    public final String getHandle() {
        return this.handle;
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public String getId() {
        return this.id;
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public String getKind() {
        return this.kind;
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public String getName() {
        return this.name;
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.kind;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.url;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Artwork artwork = this.artwork;
        int iHashCode5 = (iHashCode4 + (artwork == null ? 0 : artwork.hashCode())) * 31;
        Artwork artwork2 = this.avatarArtwork;
        int iHashCode6 = (iHashCode5 + (artwork2 == null ? 0 : artwork2.hashCode())) * 31;
        String str5 = this.handle;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.isFollowing;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.followersCount;
        return iHashCode8 + (num != null ? num.hashCode() : 0);
    }

    public final Boolean isFollowing() {
        return this.isFollowing;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.kind;
        String str3 = this.name;
        String str4 = this.url;
        Artwork artwork = this.artwork;
        Artwork artwork2 = this.avatarArtwork;
        String str5 = this.handle;
        Boolean bool = this.isFollowing;
        Integer num = this.followersCount;
        StringBuilder sbM226b = C0087m.m226b("SocialProfileItem(id=", str, ", kind=", str2, ", name=");
        C1505A.m2596c(sbM226b, str3, ", url=", str4, ", artwork=");
        sbM226b.append(artwork);
        sbM226b.append(", avatarArtwork=");
        sbM226b.append(artwork2);
        sbM226b.append(", handle=");
        sbM226b.append(str5);
        sbM226b.append(", isFollowing=");
        sbM226b.append(bool);
        sbM226b.append(", followersCount=");
        sbM226b.append(num);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public /* synthetic */ SocialProfileItem(String str, String str2, String str3, String str4, Artwork artwork, Artwork artwork2, String str5, Boolean bool, Integer num, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? "socialProfile" : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : artwork, (i10 & 32) != 0 ? null : artwork2, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : bool, (i10 & 256) != 0 ? null : num);
    }

    public SocialProfileItem(String str, String str2, String str3, String str4, Artwork artwork, Artwork artwork2, String str5, Boolean bool, Integer num) {
        super(null);
        this.id = str;
        this.kind = str2;
        this.name = str3;
        this.url = str4;
        this.artwork = artwork;
        this.avatarArtwork = artwork2;
        this.handle = str5;
        this.isFollowing = bool;
        this.followersCount = num;
    }
}
