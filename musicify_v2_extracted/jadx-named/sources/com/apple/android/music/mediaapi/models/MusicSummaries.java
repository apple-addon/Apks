package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.CollectionItemView;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18558k0;
import fk.C18566o0;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\t\b\u0017\u0018\u0000 <2\u00020\u0001:\u0002=<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B¿\u0001\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0002\u0010\u001eJ'\u0010%\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010(J#\u0010-\u001a\u0004\u0018\u00010,2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010+\u001a\u00020\u0016H\u0016¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b1\u00100J\r\u00102\u001a\u00020\u0001¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0007H\u0016¢\u0006\u0004\b4\u0010(J\u001a\u00107\u001a\u00020\u00162\b\u00106\u001a\u0004\u0018\u000105H\u0096\u0002¢\u0006\u0004\b7\u00108R$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001b\u00109\u001a\u0004\b:\u00100\"\u0004\b;\u0010\u0006¨\u0006>"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/MusicSummaries;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "keyToUnwrapEntity", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/MusicSummaries;Lek/b;Ldk/e;)V", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getSubtitle", "()Ljava/lang/String;", "getDescription", "unwrapEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getKeyToUnwrapEntity", "setKeyToUnwrapEntity", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class MusicSummaries extends MediaEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String keyToUnwrapEntity;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/MusicSummaries$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/MusicSummaries;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<MusicSummaries> serializer() {
            return MusicSummaries$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ MusicSummaries(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, String str6, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
        this.keyToUnwrapEntity = (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0 ? null : str6;
    }

    public static final /* synthetic */ void write$Self(MusicSummaries self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        MediaEntity.write$Self(self, output, serialDesc);
        if (!output.mo24452u0(serialDesc) && self.keyToUnwrapEntity == null) {
            return;
        }
        output.mo3434Z(serialDesc, 13, C18566o0.f59891a, self.keyToUnwrapEntity);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MusicSummaries) && super.equals(other) && equals(getViews(), ((MusicSummaries) other).getViews());
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 0;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        return "";
    }

    public final String getKeyToUnwrapEntity() {
        return this.keyToUnwrapEntity;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        return "";
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), getViews());
    }

    public final void setKeyToUnwrapEntity(String str) {
        this.keyToUnwrapEntity = str;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        return null;
    }

    public final MediaEntity unwrapEntity() {
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships = getRelationships();
        return (relationships == null || (relationship = relationships.get(this.keyToUnwrapEntity)) == null || (entities = relationship.getEntities()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) == null) ? this : mediaEntity;
    }

    public MusicSummaries() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicSummaries(String id2) {
        this();
        C19981l.m26525g(id2, "id");
        setId(id2);
        setType(Type.MUSIC_SUMMARIES.getType());
    }
}
