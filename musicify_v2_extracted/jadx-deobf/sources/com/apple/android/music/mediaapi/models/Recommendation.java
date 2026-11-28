package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Meta$$serializer;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ForYouModuleType;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18529S;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p234L0.C3408a;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p993z9.EnumC25767e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0017\u0018\u0000 \\2\u00020\u0001:\u0005]^_`\\B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B!\b\u0016\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0002\u0010\u0007B/\b\u0016\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0002\u0010\fB÷\u0001\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010 \u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\"\u001a\u0004\u0018\u00010\r\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n\u0012\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b\u0002\u0010'J'\u0010.\u001a\u00020-2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u001c¢\u0006\u0004\b0\u00101J\u0011\u00102\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b2\u00103J\u0011\u00104\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b4\u00103J\u0011\u00105\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b5\u00103J\u000f\u00106\u001a\u00020\rH\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b8\u00103J\u000f\u00109\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b9\u00103J\u000f\u0010:\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b<\u00103J\r\u0010=\u001a\u00020\b¢\u0006\u0004\b=\u0010>J\u0013\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0004\b?\u0010@J#\u0010E\u001a\u0004\u0018\u00010D2\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010C\u001a\u00020\u001cH\u0016¢\u0006\u0004\bE\u0010FR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010G\u001a\u0004\bH\u00103\"\u0004\bI\u0010JR$\u0010!\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010\"\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010ZR\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010[¨\u0006a"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Recommendation;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "", "id", "parentId", "(Ljava/lang/String;Ljava/lang/String;)V", "Lz9/e;", "offlineEntityType", "", "offlineEntities", "(Lz9/e;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "parentMeta", "index", "", "expiration", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Meta;Ljava/lang/Integer;Ljava/lang/Long;Lz9/e;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Lek/b;Ldk/e;)V", "useParentId", "()Z", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getDescription", "getContentType", "()I", "getDisplayKind", "getRecommendationKind", "hasSeeAll", "()Ljava/lang/Boolean;", "getParentRecommendationId", "getOfflineEntityType", "()Lz9/e;", "getEntities", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "Ljava/lang/String;", "getParentId", "setParentId", "(Ljava/lang/String;)V", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getParentMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "setParentMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "Ljava/lang/Integer;", "getIndex", "()Ljava/lang/Integer;", "setIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Long;", "getExpiration", "()Ljava/lang/Long;", "setExpiration", "(Ljava/lang/Long;)V", "Lz9/e;", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Companion", "DisplayKind", "DisplayDecoration", "AttributeKind", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class Recommendation extends MediaEntity {
    private Long expiration;
    private Integer index;
    private MediaEntity[] offlineEntities;
    private EnumC25767e offlineEntityType;
    private String parentId;
    private Meta parentMeta;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, C3408a.m5306k("com.apple.android.music.mediaapi.others.OfflineEntityTypes", EnumC25767e.values()), new C18554i0(C19965G.f64588a.mo26494b(MediaEntity.class), MediaEntity.INSTANCE.serializer())};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Recommendation$AttributeKind;", "", "<init>", "()V", ForYouModuleType.RECENTLY_PLAYED, "", "RECOMMENDED_FRIENDS", "CONCERTS_FOR_YOU", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class AttributeKind {
        public static final String CONCERTS_FOR_YOU = "concerts-for-you";
        public static final AttributeKind INSTANCE = new AttributeKind();
        public static final String RECENTLY_PLAYED = "recently-played";
        public static final String RECOMMENDED_FRIENDS = "recommended-friends";

        private AttributeKind() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Recommendation$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Recommendation> serializer() {
            return Recommendation$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Recommendation$DisplayDecoration;", "", "<init>", "()V", "EXPLANATION", "", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DisplayDecoration {
        public static final String EXPLANATION = "explanation";
        public static final DisplayDecoration INSTANCE = new DisplayDecoration();

        private DisplayDecoration() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Recommendation$DisplayKind;", "", "<init>", "()V", "MUSIC_NOTES_HERO_SHELF", "", "MUSIC_COVER_SHELF", "MUSIC_SUPER_HERO_SHELF", "MUSIC_COVER_GRID", "MUSIC_UPSELL_SHELF", "MUSIC_SOCIAL_CARD_SHELF", "MUSIC_CIRCLE_COVER_SHELF", "MUSIC_CIRCLE_COVER_GRID", "MUSIC_CONCERTS_EMPTY_SHELF", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DisplayKind {
        public static final DisplayKind INSTANCE = new DisplayKind();
        public static final String MUSIC_CIRCLE_COVER_GRID = "MusicCircleCoverGrid";
        public static final String MUSIC_CIRCLE_COVER_SHELF = "MusicCircleCoverShelf";
        public static final String MUSIC_CONCERTS_EMPTY_SHELF = "MusicConcertsEmptyShelf";
        public static final String MUSIC_COVER_GRID = "MusicCoverGrid";
        public static final String MUSIC_COVER_SHELF = "MusicCoverShelf";
        public static final String MUSIC_NOTES_HERO_SHELF = "MusicNotesHeroShelf";
        public static final String MUSIC_SOCIAL_CARD_SHELF = "MusicSocialCardShelf";
        public static final String MUSIC_SUPER_HERO_SHELF = "MusicSuperHeroShelf";
        public static final String MUSIC_UPSELL_SHELF = "MusicUpsellShelf";

        private DisplayKind() {
        }
    }

    public /* synthetic */ Recommendation(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, String str6, Meta meta2, Integer num2, Long l, EnumC25767e enumC25767e, MediaEntity[] mediaEntityArr, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
        if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
            this.parentId = null;
        } else {
            this.parentId = str6;
        }
        if ((i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
            this.parentMeta = null;
        } else {
            this.parentMeta = meta2;
        }
        if ((32768 & i10) == 0) {
            this.index = null;
        } else {
            this.index = num2;
        }
        if ((65536 & i10) == 0) {
            this.expiration = null;
        } else {
            this.expiration = l;
        }
        this.offlineEntityType = (131072 & i10) == 0 ? EnumC25767e.NONE : enumC25767e;
        if ((i10 & 262144) == 0) {
            this.offlineEntities = new MediaEntity[0];
        } else {
            this.offlineEntities = mediaEntityArr;
        }
    }

    public static final /* synthetic */ void write$Self(Recommendation self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        MediaEntity.write$Self(self, output, serialDesc);
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.parentId != null) {
            output.mo3434Z(serialDesc, 13, C18566o0.f59891a, self.parentId);
        }
        if (output.mo24452u0(serialDesc) || self.parentMeta != null) {
            output.mo3434Z(serialDesc, 14, Meta$$serializer.INSTANCE, self.parentMeta);
        }
        if (output.mo24452u0(serialDesc) || self.index != null) {
            output.mo3434Z(serialDesc, 15, C18521J.f59822a, self.index);
        }
        if (output.mo24452u0(serialDesc) || self.expiration != null) {
            output.mo3434Z(serialDesc, 16, C18529S.f59830a, self.expiration);
        }
        if (output.mo24452u0(serialDesc) || self.offlineEntityType != EnumC25767e.NONE) {
            output.mo3458v(serialDesc, 17, interfaceC10091cArr[17], self.offlineEntityType);
        }
        if (!output.mo24452u0(serialDesc) && C19981l.m26521c(self.offlineEntities, new MediaEntity[0])) {
            return;
        }
        output.mo3458v(serialDesc, 18, interfaceC10091cArr[18], self.offlineEntities);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 13;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        return null;
    }

    public final String getDisplayKind() {
        Display display;
        Attributes attributes = getAttributes();
        if (attributes == null || (display = attributes.getDisplay()) == null) {
            return null;
        }
        return display.getKind();
    }

    /* JADX INFO: renamed from: getEntities, reason: from getter */
    public final MediaEntity[] getOfflineEntities() {
        return this.offlineEntities;
    }

    public final Long getExpiration() {
        return this.expiration;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final EnumC25767e getOfflineEntityType() {
        return this.offlineEntityType;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public final Meta getParentMeta() {
        return this.parentMeta;
    }

    public final String getParentRecommendationId() {
        Metrics metrics;
        Meta meta = this.parentMeta;
        if (meta == null || (metrics = meta.getMetrics()) == null) {
            return null;
        }
        return metrics.getRecoId();
    }

    public final String getRecommendationKind() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getKind();
        }
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        Reason reason;
        Attributes attributes = getAttributes();
        if (attributes == null || (reason = attributes.getReason()) == null) {
            return null;
        }
        return reason.getStringForDisplay();
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getTitle() {
        Title title;
        String stringForDisplay;
        Attributes attributes = getAttributes();
        return (attributes == null || (title = attributes.getTitle()) == null || (stringForDisplay = title.getStringForDisplay()) == null) ? super.getTitle() : stringForDisplay;
    }

    public final Boolean hasSeeAll() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getHasSeeAll();
        }
        return null;
    }

    public final void setExpiration(Long l) {
        this.expiration = l;
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setParentId(String str) {
        this.parentId = str;
    }

    public final void setParentMeta(Meta meta) {
        this.parentMeta = meta;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        return new BaseCollectionItemView() { // from class: com.apple.android.music.mediaapi.models.Recommendation.toCollectionItemView.1
            @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
            public int getContentType() {
                return Recommendation.this.getContentType();
            }

            @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
            public String getId() {
                return Recommendation.this.getId();
            }

            @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
            public String getRecommendationId() {
                return Recommendation.this.getRecommendationId();
            }

            @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
            public String getTitle() {
                return Recommendation.this.getTitle();
            }

            @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
            public String getUrl() {
                return Recommendation.this.getHref();
            }
        };
    }

    public final boolean useParentId() {
        String str;
        String id2 = getId();
        return ((id2 != null && id2.length() != 0) || (str = this.parentId) == null || str.length() == 0) ? false : true;
    }

    public Recommendation() {
        this.offlineEntityType = EnumC25767e.NONE;
        this.offlineEntities = new MediaEntity[0];
    }

    public Recommendation(String str, String str2) {
        this();
        setId(str);
        this.parentId = str2;
        setType(Type.PERSONAL_RECOMMENDATIONS.getType());
    }

    public /* synthetic */ Recommendation(String str, String str2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Recommendation(EnumC25767e offlineEntityType, MediaEntity[] offlineEntities, String str) {
        this();
        C19981l.m26525g(offlineEntityType, "offlineEntityType");
        C19981l.m26525g(offlineEntities, "offlineEntities");
        this.offlineEntities = offlineEntities;
        this.offlineEntityType = offlineEntityType;
        this.parentId = str;
        setType(Type.PERSONAL_RECOMMENDATIONS.getType());
    }

    public /* synthetic */ Recommendation(EnumC25767e enumC25767e, MediaEntity[] mediaEntityArr, String str, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? EnumC25767e.NONE : enumC25767e, (i10 & 2) != 0 ? new MediaEntity[0] : mediaEntityArr, (i10 & 4) != 0 ? null : str);
    }
}
