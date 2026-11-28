package com.apple.android.music.mediaapi.models;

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
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.MovieClip;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.CollectionItemView;
import fk.C18558k0;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\b\u0007\u0018\u0000 >2\u00020\u0001:\u0002?>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0002\u0010\bBµ\u0001\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0002\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0000H\u0002¢\u0006\u0004\b \u0010!J'\u0010*\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)J\u0011\u0010+\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b+\u0010,J\u0011\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010/J!\u00104\u001a\u0002032\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00102\u001a\u00020\u0018H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u0010/J\u001a\u00109\u001a\u00020\u00182\b\u00108\u001a\u0004\u0018\u000107H\u0096\u0002¢\u0006\u0004\b9\u0010:J%\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010;\u001a\u00020\u0000H\u0004¢\u0006\u0004\b<\u0010=¨\u0006@"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Work;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "work", "(Lcom/apple/android/music/mediaapi/models/Work;)V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "createAttributes", "(Lcom/apple/android/music/mediaapi/models/Work;)Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/Work;Lek/b;Ldk/e;)V", "write$Self", "getSubtitle", "()Ljava/lang/String;", "getDescription", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", Relationship.ALBUM_RELATIONSHIP_KEY, "createRelationships", "(Lcom/apple/android/music/mediaapi/models/Work;)Ljava/util/Map;", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Work extends MediaEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Work$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Work;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Work> serializer() {
            return Work$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ Work(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    private final Attributes createAttributes(Work work) {
        return new Attributes((String) null, (String) null, (Date) null, (String) null, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -1, -1, -1, -1, -1, 16777215, (C19976g) null);
    }

    public final Map<String, Relationship> createRelationships(Work album) {
        C19981l.m26525g(album, "album");
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean equals(Object other) {
        if (other != null && (other instanceof Work) && super.equals(other)) {
            Attributes attributes = ((Work) other).getAttributes();
            Title title = attributes != null ? attributes.getTitle() : null;
            Attributes attributes2 = getAttributes();
            if (C19981l.m26521c(title, attributes2 != null ? attributes2.getTitle() : null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 35;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public int hashCode() {
        Integer numValueOf = Integer.valueOf(super.hashCode());
        Attributes attributes = getAttributes();
        return Objects.hash(numValueOf, attributes != null ? attributes.getTitle() : null);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        com.apple.android.music.model.Work work = new com.apple.android.music.model.Work();
        work.setId(getId());
        work.setTitle(getTitle());
        return work;
    }

    public Work() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Work(Work work) {
        this();
        C19981l.m26525g(work, "work");
        String id2 = getId();
        if (id2 == null || id2.length() == 0) {
            setId(work.getId());
        }
        setType(Type.WORKS.getType());
        setAttributes(createAttributes(work));
        setRelationships(createRelationships(work));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Work(String id2) {
        this();
        C19981l.m26525g(id2, "id");
        setId(id2);
        setType(Type.WORKS.getType());
    }
}
