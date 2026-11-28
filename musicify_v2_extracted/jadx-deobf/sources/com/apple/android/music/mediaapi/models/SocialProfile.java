package com.apple.android.music.mediaapi.models;

import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Key;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding;
import com.apple.android.music.mediaapi.models.internals.AiTrait;
import com.apple.android.music.mediaapi.models.internals.AirTime;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Comparison;
import com.apple.android.music.mediaapi.models.internals.Containers;
import com.apple.android.music.mediaapi.models.internals.Contributors;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import com.apple.android.music.mediaapi.models.internals.HighlightReel;
import com.apple.android.music.mediaapi.models.internals.InflectionPoints;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.MovieClip;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.Results;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.mediaapi.models.internals.Subtitle;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.model.Collaborator;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter;
import fk.C18558k0;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p150H.C1787a;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0017\u0018\u0000 R2\u00020\u0001:\u0002RSB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u001d\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\u000bBµ\u0001\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010 \u001a\u0004\u0018\u00010\f\u0012\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u0002\u0010#JK\u0010+\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010\u00062\b\u0010%\u001a\u0004\u0018\u00010\u00062\b\u0010&\u001a\u0004\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010\u001c2\b\u0010*\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b+\u0010,J7\u00100\u001a\u00020'2\b\u0010-\u001a\u0004\u0018\u00010\f2\b\u0010.\u001a\u0004\u0018\u00010\f2\b\u0010&\u001a\u0004\u0018\u00010\u00062\b\u0010/\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u0002022\u0006\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u00104J'\u0010;\u001a\u00020:2\u0006\u00105\u001a\u00020\u00002\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0007¢\u0006\u0004\b;\u0010<J\u0011\u0010=\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b=\u0010>J\u0011\u0010?\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b?\u0010>J\u0011\u0010@\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b@\u0010>J\u000f\u0010A\u001a\u00020\fH\u0016¢\u0006\u0004\bA\u0010BJ#\u0010G\u001a\u0004\u0018\u00010F2\b\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010E\u001a\u00020\u001cH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u001cH\u0016¢\u0006\u0004\bI\u0010JR*\u0010K\u001a\u0004\u0018\u0001028\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\bK\u0010L\u0012\u0004\bQ\u0010\u0003\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006T"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/SocialProfile;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "Lcom/apple/android/music/model/SocialProfile;", "social", "", "role", "(Lcom/apple/android/music/model/SocialProfile;Ljava/lang/String;)V", "Lcom/apple/android/music/model/Collaborator;", "collaborator", "(Lcom/apple/android/music/model/Collaborator;)V", "", "seen0", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", PersonalSocialProfile.Attribute.HANDLE, "name", "url", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "artwork", "isLightProfile", SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE, "createAttributes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "width", "height", ArtworkUrlBgColorTypeAdapter.FIELD_NAME_BACKGROUND_COLOR, "createArtwork", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "Lcom/apple/android/music/model/SocialProfileStatus;", "getFollowStatus", "(Ljava/lang/String;)Lcom/apple/android/music/model/SocialProfileStatus;", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/SocialProfile;Lek/b;Ldk/e;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getDescription", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "isAvailable", "()Z", "socialProfileFollowStatus", "Lcom/apple/android/music/model/SocialProfileStatus;", "getSocialProfileFollowStatus", "()Lcom/apple/android/music/model/SocialProfileStatus;", "setSocialProfileFollowStatus", "(Lcom/apple/android/music/model/SocialProfileStatus;)V", "getSocialProfileFollowStatus$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class SocialProfile extends MediaEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG;
    private static final String baseUrl;
    private SocialProfileStatus socialProfileFollowStatus;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\n¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/SocialProfile$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "serializer", "()Lbk/c;", "", "baseUrl", "Ljava/lang/String;", "getBaseUrl", "()Ljava/lang/String;", "kotlin.jvm.PlatformType", "TAG", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final String getBaseUrl() {
            return SocialProfile.baseUrl;
        }

        public final InterfaceC10091c<SocialProfile> serializer() {
            return SocialProfile$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        String mediaApiDefaultDomain;
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b == null || (mediaApiDefaultDomain = bagConfigM3016b.getMediaApiDefaultDomain()) == null) {
            mediaApiDefaultDomain = "amp-api.music.apple.com";
        }
        String string = new Uri.Builder().scheme("https").authority(mediaApiDefaultDomain).build().toString();
        C19981l.m26524f(string, "toString(...)");
        baseUrl = string;
        TAG = "SocialProfile";
    }

    public /* synthetic */ SocialProfile(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
        this.socialProfileFollowStatus = SocialProfileStatus.PROFILE_NOT_FOLLOWING;
    }

    private final Artwork createArtwork(Integer width, Integer height, String url, String bgColor) {
        return new Artwork(width, height, url, bgColor, (String) null, (String) null, (String) null, (String) null, (String[]) null, (String[]) null, (Gradient) null, (Artwork) null, (Artwork) null, (Boolean) null, (String[]) null, 32512, (C19976g) null);
    }

    private final Attributes createAttributes(String handle, String name, String url, Artwork artwork, Boolean isLightProfile, String followState) {
        Attributes attributes = new Attributes((String) null, (String) null, (Date) null, (String) null, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -1, -1, -1, -1, -1, 16777215, (C19976g) null);
        attributes.setHandle(handle);
        attributes.setName(name);
        attributes.setUrl(url);
        attributes.setArtwork(artwork);
        attributes.setLightProfile(isLightProfile);
        attributes.setFollowState(followState);
        return attributes;
    }

    private final SocialProfileStatus getFollowStatus(String followState) {
        try {
            SocialProfileStatus socialProfileStatusFromString = SocialProfileStatus.fromString(followState);
            C19981l.m26522d(socialProfileStatusFromString);
            return socialProfileStatusFromString;
        } catch (IllegalArgumentException e10) {
            e10.getMessage();
            return SocialProfileStatus.PROFILE_NOT_FOLLOWING;
        }
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 37;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public SocialProfileStatus getSocialProfileFollowStatus() {
        return this.socialProfileFollowStatus;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        String handle;
        Attributes attributes = getAttributes();
        String handle2 = attributes != null ? attributes.getHandle() : null;
        if (handle2 != null && !C1708A.m2860Q(handle2)) {
            Attributes attributes2 = getAttributes();
            if (attributes2 == null || (handle = attributes2.getHandle()) == null || !C1732w.m2973E(handle, "@", false)) {
                Attributes attributes3 = getAttributes();
                return C0001b.m5e("@", attributes3 != null ? attributes3.getHandle() : null);
            }
            Attributes attributes4 = getAttributes();
            if (attributes4 != null) {
                return attributes4.getHandle();
            }
        }
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getTitle() {
        String title = super.getTitle();
        if (C1732w.m2980y(title, "null", false)) {
            return null;
        }
        return title;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean isAvailable() {
        if (super.isAvailable()) {
            return true;
        }
        String id2 = getId();
        return (id2 == null || id2.length() == 0) ? false : true;
    }

    public void setSocialProfileFollowStatus(SocialProfileStatus socialProfileStatus) {
        this.socialProfileFollowStatus = socialProfileStatus;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        com.apple.android.music.model.SocialProfile socialProfile = new com.apple.android.music.model.SocialProfile();
        socialProfile.setId(getId());
        socialProfile.socialProfileId = getId();
        socialProfile.setTitle(getTitle());
        socialProfile.setUrl(getUrl());
        socialProfile.setImageUrl(getImageUrl());
        socialProfile.setRecommendationId(extras != null ? extras.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null);
        Boolean bool = Boolean.TRUE;
        Attributes attributes = getAttributes();
        socialProfile.isPrivate = bool.equals(attributes != null ? attributes.getIsPrivate() : null);
        Attributes attributes2 = getAttributes();
        socialProfile.setHandle(attributes2 != null ? attributes2.getHandle() : null);
        Attributes attributes3 = getAttributes();
        socialProfile.isVerified = bool.equals(attributes3 != null ? attributes3.getIsVerified() : null);
        Attributes attributes4 = getAttributes();
        if ((attributes4 != null ? attributes4.getFollowState() : null) != null) {
            Attributes attributes5 = getAttributes();
            String followState = attributes5 != null ? attributes5.getFollowState() : null;
            C19981l.m26522d(followState);
            socialProfile.setSocialProfileFollowStatus(getFollowStatus(followState));
        }
        Attributes attributes6 = getAttributes();
        socialProfile.isLightProfile = attributes6 != null ? attributes6.isLightSocialProfile() : false;
        return socialProfile;
    }

    public SocialProfile() {
        this.socialProfileFollowStatus = SocialProfileStatus.PROFILE_NOT_FOLLOWING;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SocialProfile(com.apple.android.music.model.SocialProfile social, String str) {
        this();
        C19981l.m26525g(social, "social");
        setId(social.getId());
        String string = new Uri.Builder().path(baseUrl).appendPath(social.getHandle()).build().toString();
        C19981l.m26524f(string, "toString(...)");
        String id2 = getId();
        if (id2 != null) {
            id2.length();
        }
        social.getId();
        social.getHandle();
        setType(Type.SOCIAL_PROFILES.getType());
        Integer numValueOf = Integer.valueOf(social.artwork.width);
        Integer numValueOf2 = Integer.valueOf(social.artwork.height);
        com.apple.android.music.model.Artwork artwork = social.artwork;
        Attributes attributesCreateAttributes = createAttributes(social.getHandle(), social.getName(), social.getUrl(), createArtwork(numValueOf, numValueOf2, artwork.url, artwork.bgColor), null, social.getSocialProfileFollowStatus().toString());
        attributesCreateAttributes.setSocialProfileUrl(string);
        setAttributes(attributesCreateAttributes);
        if (str != null) {
            setMeta(new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, str, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33546239, (C19976g) null));
        }
    }

    public static /* synthetic */ void getSocialProfileFollowStatus$annotations() {
    }

    public /* synthetic */ SocialProfile(com.apple.android.music.model.SocialProfile socialProfile, String str, int i10, C19976g c19976g) {
        this(socialProfile, (i10 & 2) != 0 ? null : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SocialProfile(Collaborator collaborator) {
        String str;
        this();
        C19981l.m26525g(collaborator, "collaborator");
        setId(collaborator.getSocialProfileId());
        setType(Type.SOCIAL_PROFILES.getType());
        String string = new Uri.Builder().path(baseUrl).appendPath(collaborator.getHandle()).build().toString();
        C19981l.m26524f(string, "toString(...)");
        com.apple.android.music.model.Artwork artwork = collaborator.getArtwork();
        Attributes attributesCreateAttributes = createAttributes(collaborator.getHandle(), collaborator.getName(), collaborator.getUrl(), createArtwork(null, null, artwork != null ? artwork.url : null, null), Boolean.valueOf(collaborator.isLightSocialProfile()), null);
        attributesCreateAttributes.setSocialProfileUrl(string);
        setAttributes(attributesCreateAttributes);
        if (collaborator.isHost()) {
            str = "Host";
        } else if (collaborator.isCollaborator()) {
            str = "Collaborator";
        } else {
            str = "Pending";
        }
        setMeta(new Meta((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, str, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33546239, (C19976g) null));
    }
}
