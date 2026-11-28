package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.model.CollectionItemView;
import fk.C18558k0;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 @2\u00020\u0001:\u0004ABC@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bµ\u0001\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0002\u0010\u001cJ'\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b)\u0010(J#\u0010.\u001a\u0004\u0018\u00010-2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020\u0015H\u0016¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b0\u0010(J\u0011\u00101\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b1\u0010(J\u0011\u00102\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b2\u0010(J\u000f\u00103\u001a\u00020\u0004H\u0016¢\u0006\u0004\b3\u0010&J\u001a\u00106\u001a\u00020\u00152\b\u00105\u001a\u0004\u0018\u000104H\u0096\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b8\u0010(J\r\u00109\u001a\u00020\u0015¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0015¢\u0006\u0004\b;\u0010:J\u0015\u0010>\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010<¢\u0006\u0004\b>\u0010?¨\u0006D"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/EditorialElement;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "", "seen0", "", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lek/b;Ldk/e;)V", "getContentType", "()I", "getUrl", "()Ljava/lang/String;", "getRecommendationId", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getSubtitle", "getDescription", "getKind", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "getDisplayStyle", "shouldExclude", "()Z", "hasUnresolvedContents", "", "Lcom/apple/android/music/mediaapi/models/Link;", "getLinks", "()[Lcom/apple/android/music/mediaapi/models/Link;", "Companion", "DisplayStyle", "Relationship", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class EditorialElement extends MediaEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/EditorialElement$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<EditorialElement> serializer() {
            return EditorialElement$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/EditorialElement$DisplayStyle;", "", "<init>", "()V", "COMPACT", "", "EXPANDED", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DisplayStyle {
        public static final String COMPACT = "compact";
        public static final String EXPANDED = "expanded";
        public static final DisplayStyle INSTANCE = new DisplayStyle();

        private DisplayStyle() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/EditorialElement$Relationship;", "", "<init>", "()V", "CHILDREN", "", "CONTENTS", "ROOM", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Relationship {
        public static final String CHILDREN = "children";
        public static final String CONTENTS = "contents";
        public static final Relationship INSTANCE = new Relationship();
        public static final String ROOM = "room";

        private Relationship() {
        }
    }

    public /* synthetic */ EditorialElement(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EditorialElement) && super.equals(other) && equals(getRelationships(), ((EditorialElement) other).getRelationships());
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 48;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        return null;
    }

    public final String getDisplayStyle() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getDisplayStyle();
        }
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getKind() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getEditorialElementKind();
        }
        return null;
    }

    public final Link[] getLinks() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getLinks();
        }
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getRecommendationId() {
        Metrics metrics;
        String recoId;
        Meta meta = getMeta();
        return (meta == null || (metrics = meta.getMetrics()) == null || (recoId = metrics.getRecoId()) == null) ? super.getRecommendationId() : recoId;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getUrl() {
        Link link;
        String url;
        Attributes attributes = getAttributes();
        return (attributes == null || (link = attributes.getLink()) == null || (url = link.getUrl()) == null) ? super.getUrl() : url;
    }

    public final boolean hasUnresolvedContents() {
        com.apple.android.music.mediaapi.models.internals.Relationship relationship;
        Map<String, com.apple.android.music.mediaapi.models.internals.Relationship> relationships = getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null) {
            return false;
        }
        MediaEntity[] entities = relationship.getEntities();
        return entities == null || entities.length == 0;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), getRelationships());
    }

    public final boolean shouldExclude() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return C19981l.m26521c(attributes.getDoNotFilter(), Boolean.TRUE);
        }
        return false;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        Link link;
        Link link2;
        com.apple.android.music.model.Link link3 = new com.apple.android.music.model.Link();
        Attributes attributes = getAttributes();
        link3.setExternal(C19981l.m26521c((attributes == null || (link2 = attributes.getLink()) == null) ? null : link2.getTarget(), "external"));
        Attributes attributes2 = getAttributes();
        link3.setFeature((attributes2 == null || (link = attributes2.getLink()) == null) ? null : link.getFeature());
        link3.setId(getId());
        link3.setTitle(getTitle());
        link3.setUrl(getUrl());
        link3.setImageUrl(getImageUrl());
        link3.setRecommendationId(extras != null ? extras.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null);
        return link3;
    }

    public EditorialElement() {
    }
}
