package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.CollectionItemView;
import fk.C18558k0;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\b\b\u0007\u0018\u0000 >2\u00020\u0001:\u0003>?@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bµ\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0002\u0010\u001cJ'\u0010%\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b(\u0010)J#\u0010.\u001a\u0004\u0018\u00010-2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020\u0015H\u0016¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0015¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0015¢\u0006\u0004\b4\u00103J\r\u00105\u001a\u00020\u0015¢\u0006\u0004\b5\u00103J\r\u00106\u001a\u00020\u0015¢\u0006\u0004\b6\u00103J\r\u00107\u001a\u00020\u0015¢\u0006\u0004\b7\u00103J\r\u00108\u001a\u00020\u0004¢\u0006\u0004\b8\u0010'J\u001a\u0010;\u001a\u00020\u00152\b\u0010:\u001a\u0004\u0018\u000109H\u0096\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0004H\u0016¢\u0006\u0004\b=\u0010'¨\u0006A"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "<init>", "()V", "", "seen0", "", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;Lek/b;Ldk/e;)V", "write$Self", "getContentType", "()I", "getSocialProfile", "()Lcom/apple/android/music/mediaapi/models/SocialProfile;", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getDescription", "()Ljava/lang/String;", "isOnboarded", "()Z", Attribute.IS_PRIVATE, Attribute.IS_DISCOVERABLE_BY_CONTACT, Attribute.IS_CONTACT_CHECK_ALLOWED, Attribute.HIDE_LISTENING_TO, "pendingFollowersCount", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "Companion", "Attribute", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class PersonalSocialProfile extends SocialProfile {
    public static final String ACCEPTED_TERMS_COLLABORATION = "collaboration";
    public static final String ACCEPTED_TERMS_DISPLAY_NAME = "displayName";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Attribute;", "", "<init>", "()V", "NAME", "", "HANDLE", "ARTWORK_TOKEN", "IS_PRIVATE", "HIDE_LISTENING_TO", "IS_DISCOVERABLE_BY_CONTACT", "IS_CONTACT_CHECK_ALLOWED", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Attribute {
        public static final String ARTWORK_TOKEN = "artworkToken";
        public static final String HANDLE = "handle";
        public static final String HIDE_LISTENING_TO = "hideListeningTo";
        public static final Attribute INSTANCE = new Attribute();
        public static final String IS_CONTACT_CHECK_ALLOWED = "isContactCheckAllowed";
        public static final String IS_DISCOVERABLE_BY_CONTACT = "isDiscoverableByContact";
        public static final String IS_PRIVATE = "isPrivate";
        public static final String NAME = "name";

        private Attribute() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;", "serializer", "()Lbk/c;", "", "ACCEPTED_TERMS_DISPLAY_NAME", "Ljava/lang/String;", "ACCEPTED_TERMS_COLLABORATION", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<PersonalSocialProfile> serializer() {
            return PersonalSocialProfile$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PersonalSocialProfile(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalSocialProfile)) {
            return false;
        }
        Attributes attributes = getAttributes();
        PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) other;
        Attributes attributes2 = personalSocialProfile.getAttributes();
        if (C19981l.m26521c(attributes != null ? attributes.getIsOnboarded() : null, attributes2 != null ? attributes2.getIsOnboarded() : null)) {
            if (C19981l.m26521c(attributes != null ? attributes.getName() : null, attributes2 != null ? attributes2.getName() : null)) {
                if (C19981l.m26521c(attributes != null ? attributes.getHandle() : null, attributes2 != null ? attributes2.getHandle() : null)) {
                    if (C19981l.m26521c(attributes != null ? attributes.getIsPrivate() : null, attributes2 != null ? attributes2.getIsPrivate() : null)) {
                        if (C19981l.m26521c(attributes != null ? attributes.getIsVerified() : null, attributes2 != null ? attributes2.getIsVerified() : null)) {
                            if (C19981l.m26521c(attributes != null ? attributes.getHideListeningTo() : null, attributes2 != null ? attributes2.getHideListeningTo() : null)) {
                                if (C19981l.m26521c(attributes != null ? attributes.getIsContactCheckAllowed() : null, attributes2 != null ? attributes2.getIsContactCheckAllowed() : null)) {
                                    if (C19981l.m26521c(attributes != null ? attributes.getIsDiscoverableByContact() : null, attributes2 != null ? attributes2.getIsDiscoverableByContact() : null)) {
                                        if (C19981l.m26521c(attributes != null ? attributes.getPendingFollowersCount() : null, attributes2 != null ? attributes2.getPendingFollowersCount() : null)) {
                                            if (Arrays.equals(attributes != null ? attributes.getAcceptedTerms() : null, attributes2 != null ? attributes2.getAcceptedTerms() : null)) {
                                                if (C19981l.m26521c(attributes != null ? attributes.getCollaborationAllowed() : null, attributes2 != null ? attributes2.getCollaborationAllowed() : null)) {
                                                    if (C19981l.m26521c(attributes != null ? attributes.getUrl() : null, attributes2 != null ? attributes2.getUrl() : null) && C19981l.m26521c(getImageUrl(), personalSocialProfile.getImageUrl())) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.apple.android.music.mediaapi.models.SocialProfile, com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 54;
    }

    @Override // com.apple.android.music.mediaapi.models.SocialProfile, com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        return "";
    }

    public final SocialProfile getSocialProfile() {
        Relationship relationship;
        MediaEntity[] entities;
        Map<String, Relationship> relationships = getRelationships();
        MediaEntity mediaEntity = (relationships == null || (relationship = relationships.get("social-profile")) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
        if (mediaEntity instanceof SocialProfile) {
            return (SocialProfile) mediaEntity;
        }
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public int hashCode() {
        String[] acceptedTerms;
        Attributes attributes = getAttributes();
        return Objects.hash(attributes != null ? attributes.getIsOnboarded() : null, attributes != null ? attributes.getName() : null, attributes != null ? attributes.getHandle() : null, attributes != null ? attributes.getIsPrivate() : null, attributes != null ? attributes.getIsVerified() : null, attributes != null ? attributes.getHideListeningTo() : null, attributes != null ? attributes.getIsContactCheckAllowed() : null, attributes != null ? attributes.getIsDiscoverableByContact() : null, attributes != null ? attributes.getPendingFollowersCount() : null, (attributes == null || (acceptedTerms = attributes.getAcceptedTerms()) == null) ? null : Integer.valueOf(Arrays.hashCode(acceptedTerms)), attributes != null ? attributes.getCollaborationAllowed() : null, attributes != null ? attributes.getUrl() : null, getImageUrl());
    }

    public final boolean hideListeningTo() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return C19981l.m26521c(attributes.getHideListeningTo(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean isContactCheckAllowed() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return C19981l.m26521c(attributes.getIsContactCheckAllowed(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean isDiscoverableByContact() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return C19981l.m26521c(attributes.getIsDiscoverableByContact(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean isOnboarded() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return C19981l.m26521c(attributes.getIsOnboarded(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean isPrivate() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return C19981l.m26521c(attributes.getIsPrivate(), Boolean.TRUE);
        }
        return false;
    }

    public final int pendingFollowersCount() {
        Integer pendingFollowersCount;
        Attributes attributes = getAttributes();
        if (attributes == null || (pendingFollowersCount = attributes.getPendingFollowersCount()) == null) {
            return 0;
        }
        return pendingFollowersCount.intValue();
    }

    @Override // com.apple.android.music.mediaapi.models.SocialProfile, com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        return null;
    }

    public PersonalSocialProfile() {
    }
}
