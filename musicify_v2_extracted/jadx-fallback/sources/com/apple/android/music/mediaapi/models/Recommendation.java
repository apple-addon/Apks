package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0017\u0018\u0000 \\2\u00020\u0001:\u0005]^_`\\B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B!\b\u0016\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0002\u0010\u0007B/\b\u0016\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0002\u0010\fB÷\u0001\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010 \u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\"\u001a\u0004\u0018\u00010\r\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n\u0012\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b\u0002\u0010'J'\u0010.\u001a\u00020-2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u001c¢\u0006\u0004\b0\u00101J\u0011\u00102\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b2\u00103J\u0011\u00104\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b4\u00103J\u0011\u00105\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b5\u00103J\u000f\u00106\u001a\u00020\rH\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b8\u00103J\u000f\u00109\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b9\u00103J\u000f\u0010:\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b<\u00103J\r\u0010=\u001a\u00020\b¢\u0006\u0004\b=\u0010>J\u0013\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0004\b?\u0010@J#\u0010E\u001a\u0004\u0018\u00010D2\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010C\u001a\u00020\u001cH\u0016¢\u0006\u0004\bE\u0010FR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010G\u001a\u0004\bH\u00103\"\u0004\bI\u0010JR$\u0010!\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010\"\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010ZR\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010[¨\u0006a"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Recommendation;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "", "id", "parentId", "(Ljava/lang/String;Ljava/lang/String;)V", "Lz9/e;", "offlineEntityType", "", "offlineEntities", "(Lz9/e;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "parentMeta", "index", "", "expiration", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Meta;Ljava/lang/Integer;Ljava/lang/Long;Lz9/e;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Lek/b;Ldk/e;)V", "useParentId", "()Z", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getDescription", "getContentType", "()I", "getDisplayKind", "getRecommendationKind", "hasSeeAll", "()Ljava/lang/Boolean;", "getParentRecommendationId", "getOfflineEntityType", "()Lz9/e;", "getEntities", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "Ljava/lang/String;", "getParentId", "setParentId", "(Ljava/lang/String;)V", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getParentMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "setParentMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "Ljava/lang/Integer;", "getIndex", "()Ljava/lang/Integer;", "setIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Long;", "getExpiration", "()Ljava/lang/Long;", "setExpiration", "(Ljava/lang/Long;)V", "Lz9/e;", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Companion", "DisplayKind", "DisplayDecoration", "AttributeKind", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class Recommendation extends com.apple.android.music.mediaapi.models.MediaEntity {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.Recommendation.Companion Companion = null;
    private java.lang.Long expiration;
    private java.lang.Integer index;
    private com.apple.android.music.mediaapi.models.MediaEntity[] offlineEntities;
    private p515z9.e offlineEntityType;
    private java.lang.String parentId;
    private com.apple.android.music.mediaapi.models.internals.Meta parentMeta;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Recommendation$AttributeKind;", "", "<init>", "()V", "RECENTLY_PLAYED", "", "RECOMMENDED_FRIENDS", "CONCERTS_FOR_YOU", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AttributeKind {
        public static final java.lang.String CONCERTS_FOR_YOU = "concerts-for-you";
        public static final com.apple.android.music.mediaapi.models.Recommendation.AttributeKind INSTANCE = null;
        public static final java.lang.String RECENTLY_PLAYED = "recently-played";
        public static final java.lang.String RECOMMENDED_FRIENDS = "recommended-friends";

        static {
                com.apple.android.music.mediaapi.models.Recommendation$AttributeKind r0 = new com.apple.android.music.mediaapi.models.Recommendation$AttributeKind
                r0.<init>()
                com.apple.android.music.mediaapi.models.Recommendation.AttributeKind.INSTANCE = r0
                return
        }

        private AttributeKind() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Recommendation$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.Recommendation> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.Recommendation$$serializer r0 = com.apple.android.music.mediaapi.models.Recommendation$$serializer.INSTANCE
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Recommendation$DisplayDecoration;", "", "<init>", "()V", "EXPLANATION", "", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DisplayDecoration {
        public static final java.lang.String EXPLANATION = "explanation";
        public static final com.apple.android.music.mediaapi.models.Recommendation.DisplayDecoration INSTANCE = null;

        static {
                com.apple.android.music.mediaapi.models.Recommendation$DisplayDecoration r0 = new com.apple.android.music.mediaapi.models.Recommendation$DisplayDecoration
                r0.<init>()
                com.apple.android.music.mediaapi.models.Recommendation.DisplayDecoration.INSTANCE = r0
                return
        }

        private DisplayDecoration() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Recommendation$DisplayKind;", "", "<init>", "()V", "MUSIC_NOTES_HERO_SHELF", "", "MUSIC_COVER_SHELF", "MUSIC_SUPER_HERO_SHELF", "MUSIC_COVER_GRID", "MUSIC_UPSELL_SHELF", "MUSIC_SOCIAL_CARD_SHELF", "MUSIC_CIRCLE_COVER_SHELF", "MUSIC_CIRCLE_COVER_GRID", "MUSIC_CONCERTS_EMPTY_SHELF", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DisplayKind {
        public static final com.apple.android.music.mediaapi.models.Recommendation.DisplayKind INSTANCE = null;
        public static final java.lang.String MUSIC_CIRCLE_COVER_GRID = "MusicCircleCoverGrid";
        public static final java.lang.String MUSIC_CIRCLE_COVER_SHELF = "MusicCircleCoverShelf";
        public static final java.lang.String MUSIC_CONCERTS_EMPTY_SHELF = "MusicConcertsEmptyShelf";
        public static final java.lang.String MUSIC_COVER_GRID = "MusicCoverGrid";
        public static final java.lang.String MUSIC_COVER_SHELF = "MusicCoverShelf";
        public static final java.lang.String MUSIC_NOTES_HERO_SHELF = "MusicNotesHeroShelf";
        public static final java.lang.String MUSIC_SOCIAL_CARD_SHELF = "MusicSocialCardShelf";
        public static final java.lang.String MUSIC_SUPER_HERO_SHELF = "MusicSuperHeroShelf";
        public static final java.lang.String MUSIC_UPSELL_SHELF = "MusicUpsellShelf";

        static {
                com.apple.android.music.mediaapi.models.Recommendation$DisplayKind r0 = new com.apple.android.music.mediaapi.models.Recommendation$DisplayKind
                r0.<init>()
                com.apple.android.music.mediaapi.models.Recommendation.DisplayKind.INSTANCE = r0
                return
        }

        private DisplayKind() {
                r0 = this;
                r0.<init>()
                return
        }
    }


    static {
            com.apple.android.music.mediaapi.models.Recommendation$Companion r0 = new com.apple.android.music.mediaapi.models.Recommendation$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Recommendation.Companion = r0
            java.lang.String r0 = "com.apple.android.music.mediaapi.others.OfflineEntityTypes"
            z9.e[] r2 = p515z9.e.values()
            fk.y r0 = L0.a.k(r0, r2)
            fk.i0 r2 = new fk.i0
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.MediaEntity> r4 = com.apple.android.music.mediaapi.models.MediaEntity.class
            vi.d r3 = r3.b(r4)
            com.apple.android.music.mediaapi.models.MediaEntity$Companion r4 = com.apple.android.music.mediaapi.models.MediaEntity.Companion
            bk.c r4 = r4.serializer()
            r2.<init>(r3, r4)
            r3 = 19
            bk.c[] r3 = new p044bk.c[r3]
            r4 = 0
            r3[r4] = r1
            r4 = 1
            r3[r4] = r1
            r4 = 2
            r3[r4] = r1
            r4 = 3
            r3[r4] = r1
            r4 = 4
            r3[r4] = r1
            r4 = 5
            r3[r4] = r1
            r4 = 6
            r3[r4] = r1
            r4 = 7
            r3[r4] = r1
            r4 = 8
            r3[r4] = r1
            r4 = 9
            r3[r4] = r1
            r4 = 10
            r3[r4] = r1
            r4 = 11
            r3[r4] = r1
            r4 = 12
            r3[r4] = r1
            r4 = 13
            r3[r4] = r1
            r4 = 14
            r3[r4] = r1
            r4 = 15
            r3[r4] = r1
            r4 = 16
            r3[r4] = r1
            r1 = 17
            r3[r1] = r0
            r0 = 18
            r3[r0] = r2
            com.apple.android.music.mediaapi.models.Recommendation.$childSerializers = r3
            return
    }

    public Recommendation() {
            r1 = this;
            r1.<init>()
            z9.e r0 = p515z9.e.NONE
            r1.offlineEntityType = r0
            r0 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = new com.apple.android.music.mediaapi.models.MediaEntity[r0]
            r1.offlineEntities = r0
            return
    }

    public /* synthetic */ Recommendation(int r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, com.apple.android.music.mediaapi.models.internals.Attributes r22, java.util.Map r23, java.util.Map r24, com.apple.android.music.mediaapi.models.internals.Meta r25, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r26, java.lang.Boolean r27, java.lang.Boolean r28, java.lang.String r29, java.lang.Integer r30, java.lang.String r31, com.apple.android.music.mediaapi.models.internals.Meta r32, java.lang.Integer r33, java.lang.Long r34, p515z9.e r35, com.apple.android.music.mediaapi.models.MediaEntity[] r36, fk.k0 r37) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r11 = r27
            r12 = r28
            r13 = r29
            r14 = r30
            r15 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r2 = r1 & 8192(0x2000, float:1.148E-41)
            r3 = 0
            if (r2 != 0) goto L2b
            r0.parentId = r3
            goto L2f
        L2b:
            r2 = r31
            r0.parentId = r2
        L2f:
            r2 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r2 != 0) goto L36
            r0.parentMeta = r3
            goto L3a
        L36:
            r2 = r32
            r0.parentMeta = r2
        L3a:
            r2 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 & r1
            if (r2 != 0) goto L43
            r0.index = r3
            goto L47
        L43:
            r2 = r33
            r0.index = r2
        L47:
            r2 = 65536(0x10000, float:9.1835E-41)
            r2 = r2 & r1
            if (r2 != 0) goto L4f
            r0.expiration = r3
            goto L53
        L4f:
            r2 = r34
            r0.expiration = r2
        L53:
            r2 = 131072(0x20000, float:1.83671E-40)
            r2 = r2 & r1
            if (r2 != 0) goto L5d
            z9.e r2 = p515z9.e.NONE
        L5a:
            r0.offlineEntityType = r2
            goto L60
        L5d:
            r2 = r35
            goto L5a
        L60:
            r2 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r2
            if (r1 != 0) goto L6b
            r1 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r1]
            r0.offlineEntities = r1
            return
        L6b:
            r1 = r36
            r0.offlineEntities = r1
            return
    }

    public Recommendation(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.setId(r1)
            r0.parentId = r2
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.PERSONAL_RECOMMENDATIONS
            java.lang.String r1 = r1.getType()
            r0.setType(r1)
            return
    }

    public /* synthetic */ Recommendation(java.lang.String r2, java.lang.String r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    public Recommendation(p515z9.e r2, com.apple.android.music.mediaapi.models.MediaEntity[] r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "offlineEntityType"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "offlineEntities"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.offlineEntities = r3
            r1.offlineEntityType = r2
            r1.parentId = r4
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.PERSONAL_RECOMMENDATIONS
            java.lang.String r2 = r2.getType()
            r1.setType(r2)
            return
    }

    public /* synthetic */ Recommendation(p515z9.e r1, com.apple.android.music.mediaapi.models.MediaEntity[] r2, java.lang.String r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto L6
            z9.e r1 = p515z9.e.NONE
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Ld
            r2 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = new com.apple.android.music.mediaapi.models.MediaEntity[r2]
        Ld:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            r3 = 0
        L12:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.Recommendation.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.mediaapi.models.Recommendation r4, ek.b r5, p088dk.e r6) {
            com.apple.android.music.mediaapi.models.MediaEntity.write$Self(r4, r5, r6)
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.Recommendation.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lc
            goto L10
        Lc:
            java.lang.String r1 = r4.parentId
            if (r1 == 0) goto L19
        L10:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.parentId
            r3 = 13
            r5.Z(r6, r3, r1, r2)
        L19:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L20
            goto L24
        L20:
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r4.parentMeta
            if (r1 == 0) goto L2d
        L24:
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r4.parentMeta
            r3 = 14
            r5.Z(r6, r3, r1, r2)
        L2d:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L34
            goto L38
        L34:
            java.lang.Integer r1 = r4.index
            if (r1 == 0) goto L41
        L38:
            fk.J r1 = fk.J.f58272a
            java.lang.Integer r2 = r4.index
            r3 = 15
            r5.Z(r6, r3, r1, r2)
        L41:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L48
            goto L4c
        L48:
            java.lang.Long r1 = r4.expiration
            if (r1 == 0) goto L55
        L4c:
            fk.S r1 = fk.S.f58280a
            java.lang.Long r2 = r4.expiration
            r3 = 16
            r5.Z(r6, r3, r1, r2)
        L55:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L5c
            goto L62
        L5c:
            z9.e r1 = r4.offlineEntityType
            z9.e r2 = p515z9.e.NONE
            if (r1 == r2) goto L6b
        L62:
            r1 = 17
            r2 = r0[r1]
            z9.e r3 = r4.offlineEntityType
            r5.v(r6, r1, r2, r3)
        L6b:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L72
            goto L7d
        L72:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r4.offlineEntities
            r2 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = new com.apple.android.music.mediaapi.models.MediaEntity[r2]
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L86
        L7d:
            r1 = 18
            r0 = r0[r1]
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.offlineEntities
            r5.v(r6, r1, r0, r4)
        L86:
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 13
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getDescription() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String getDisplayKind() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L11
            com.apple.android.music.mediaapi.models.internals.Display r0 = r0.getDisplay()
            if (r0 == 0) goto L11
            java.lang.String r0 = r0.getKind()
            return r0
        L11:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity[] getEntities() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.offlineEntities
            return r0
    }

    public final java.lang.Long getExpiration() {
            r0 = this;
            java.lang.Long r0 = r0.expiration
            return r0
    }

    public final java.lang.Integer getIndex() {
            r0 = this;
            java.lang.Integer r0 = r0.index
            return r0
    }

    public final p515z9.e getOfflineEntityType() {
            r0 = this;
            z9.e r0 = r0.offlineEntityType
            return r0
    }

    public final java.lang.String getParentId() {
            r0 = this;
            java.lang.String r0 = r0.parentId
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Meta getParentMeta() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r0.parentMeta
            return r0
    }

    public final java.lang.String getParentRecommendationId() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r0.parentMeta
            if (r0 == 0) goto Lf
            com.apple.android.music.mediaapi.models.internals.Metrics r0 = r0.getMetrics()
            if (r0 == 0) goto Lf
            java.lang.String r0 = r0.getRecoId()
            return r0
        Lf:
            r0 = 0
            return r0
    }

    public final java.lang.String getRecommendationKind() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.getKind()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getSubtitle() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L11
            com.apple.android.music.mediaapi.models.internals.Reason r0 = r0.getReason()
            if (r0 == 0) goto L11
            java.lang.String r0 = r0.getStringForDisplay()
            return r0
        L11:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getTitle() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.getAttributes()
            if (r0 == 0) goto L14
            com.apple.android.music.mediaapi.models.internals.Title r0 = r0.getTitle()
            if (r0 == 0) goto L14
            java.lang.String r0 = r0.getStringForDisplay()
            if (r0 != 0) goto L13
            goto L14
        L13:
            return r0
        L14:
            java.lang.String r1 = super.getTitle()
            return r1
    }

    public final java.lang.Boolean hasSeeAll() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            java.lang.Boolean r0 = r0.getHasSeeAll()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final void setExpiration(java.lang.Long r1) {
            r0 = this;
            r0.expiration = r1
            return
    }

    public final void setIndex(java.lang.Integer r1) {
            r0 = this;
            r0.index = r1
            return
    }

    public final void setParentId(java.lang.String r1) {
            r0 = this;
            r0.parentId = r1
            return
    }

    public final void setParentMeta(com.apple.android.music.mediaapi.models.internals.Meta r1) {
            r0 = this;
            r0.parentMeta = r1
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r1, boolean r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.Recommendation$toCollectionItemView$1 r1 = new com.apple.android.music.mediaapi.models.Recommendation$toCollectionItemView$1
            r1.<init>(r0)
            return r1
    }

    public final boolean useParentId() {
            r1 = this;
            java.lang.String r0 = r1.getId()
            if (r0 == 0) goto Lc
            int r0 = r0.length()
            if (r0 != 0) goto L19
        Lc:
            java.lang.String r1 = r1.parentId
            if (r1 == 0) goto L19
            int r1 = r1.length()
            if (r1 != 0) goto L17
            goto L19
        L17:
            r1 = 1
            return r1
        L19:
            r1 = 0
            return r1
    }
}
