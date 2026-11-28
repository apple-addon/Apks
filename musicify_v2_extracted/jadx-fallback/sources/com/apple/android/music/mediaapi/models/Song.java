package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\b\u0017\u0018\u0000 A2\u00020\u0001:\u0002BAB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tB¿\u0001\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u0002\u0010!J'\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0001H\u0016¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b,\u0010-J\u0011\u0010.\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b.\u0010-J\u0011\u0010/\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b/\u0010-J\u000f\u00100\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u00101J#\u00106\u001a\u0004\u0018\u0001052\b\u00103\u001a\u0004\u0018\u0001022\u0006\u00104\u001a\u00020\u0019H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u00101J\u001a\u0010;\u001a\u00020\u00192\b\u0010:\u001a\u0004\u0018\u000109H\u0096\u0002¢\u0006\u0004\b;\u0010<R$\u0010\u001e\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010=\u001a\u0004\b>\u0010+\"\u0004\b?\u0010@¨\u0006C"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Song;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "Lcom/apple/android/music/model/Song;", "song", "(Lcom/apple/android/music/model/Song;)V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "parentEntity", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/Song;Lek/b;Ldk/e;)V", "shallowCopy", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSubtitle", "()Ljava/lang/String;", "getShortName", "getDescription", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getParentEntity", "setParentEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class Song extends com.apple.android.music.mediaapi.models.MediaEntity {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.Song.Companion Companion = null;
    private com.apple.android.music.mediaapi.models.MediaEntity parentEntity;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Song$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Song;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.Song> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.Song$$serializer r0 = com.apple.android.music.mediaapi.models.Song$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.Song$Companion r0 = new com.apple.android.music.mediaapi.models.Song$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Song.Companion = r0
            com.apple.android.music.mediaapi.models.MediaEntity$Companion r0 = com.apple.android.music.mediaapi.models.MediaEntity.Companion
            bk.c r0 = r0.serializer()
            r2 = 14
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r3 = 1
            r2[r3] = r1
            r3 = 2
            r2[r3] = r1
            r3 = 3
            r2[r3] = r1
            r3 = 4
            r2[r3] = r1
            r3 = 5
            r2[r3] = r1
            r3 = 6
            r2[r3] = r1
            r3 = 7
            r2[r3] = r1
            r3 = 8
            r2[r3] = r1
            r3 = 9
            r2[r3] = r1
            r3 = 10
            r2[r3] = r1
            r3 = 11
            r2[r3] = r1
            r3 = 12
            r2[r3] = r1
            r1 = 13
            r2[r1] = r0
            com.apple.android.music.mediaapi.models.Song.$childSerializers = r2
            return
    }

    public Song() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Song(int r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, com.apple.android.music.mediaapi.models.internals.Attributes r22, java.util.Map r23, java.util.Map r24, com.apple.android.music.mediaapi.models.internals.Meta r25, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r26, java.lang.Boolean r27, java.lang.Boolean r28, java.lang.String r29, java.lang.Integer r30, com.apple.android.music.mediaapi.models.MediaEntity r31, fk.k0 r32) {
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
            r15 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = r17
            r1 = r1 & 8192(0x2000, float:1.148E-41)
            if (r1 != 0) goto L2d
            r1 = 0
        L2a:
            r0.parentEntity = r1
            return
        L2d:
            r1 = r31
            goto L2a
    }

    public Song(com.apple.android.music.model.Song r196) {
            r195 = this;
            r0 = r195
            r1 = r196
            java.lang.String r2 = "song"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.<init>()
            java.lang.String r2 = r1.getId()
            r0.setId(r2)
            java.lang.String r2 = r0.getId()
            if (r2 == 0) goto L1f
            int r2 = r2.length()
            if (r2 != 0) goto L22
        L1f:
            r1.getTitle()
        L22:
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r2 = r2.getType()
            r0.setType(r2)
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = new com.apple.android.music.mediaapi.models.internals.Attributes
            r189 = -1
            r190 = -1
            r191 = -1
            r192 = -1
            r193 = 16777215(0xffffff, float:2.3509886E-38)
            r194 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 0
            r58 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r64 = 0
            r65 = 0
            r66 = 0
            r67 = 0
            r68 = 0
            r69 = 0
            r70 = 0
            r71 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r76 = 0
            r77 = 0
            r78 = 0
            r79 = 0
            r80 = 0
            r81 = 0
            r82 = 0
            r83 = 0
            r84 = 0
            r85 = 0
            r86 = 0
            r87 = 0
            r88 = 0
            r89 = 0
            r90 = 0
            r91 = 0
            r92 = 0
            r93 = 0
            r94 = 0
            r95 = 0
            r96 = 0
            r97 = 0
            r98 = 0
            r99 = 0
            r100 = 0
            r101 = 0
            r102 = 0
            r103 = 0
            r104 = 0
            r105 = 0
            r106 = 0
            r107 = 0
            r108 = 0
            r109 = 0
            r110 = 0
            r111 = 0
            r112 = 0
            r113 = 0
            r114 = 0
            r115 = 0
            r116 = 0
            r117 = 0
            r118 = 0
            r119 = 0
            r120 = 0
            r121 = 0
            r122 = 0
            r123 = 0
            r124 = 0
            r125 = 0
            r126 = 0
            r127 = 0
            r128 = 0
            r129 = 0
            r130 = 0
            r131 = 0
            r132 = 0
            r133 = 0
            r134 = 0
            r135 = 0
            r136 = 0
            r137 = 0
            r138 = 0
            r139 = 0
            r140 = 0
            r141 = 0
            r142 = 0
            r143 = 0
            r144 = 0
            r145 = 0
            r146 = 0
            r147 = 0
            r148 = 0
            r149 = 0
            r150 = 0
            r151 = 0
            r152 = 0
            r153 = 0
            r154 = 0
            r155 = 0
            r156 = 0
            r157 = 0
            r158 = 0
            r159 = 0
            r160 = 0
            r161 = 0
            r162 = 0
            r163 = 0
            r164 = 0
            r165 = 0
            r166 = 0
            r167 = 0
            r168 = 0
            r169 = 0
            r170 = 0
            r171 = 0
            r172 = 0
            r173 = 0
            r174 = 0
            r175 = 0
            r176 = 0
            r177 = 0
            r178 = 0
            r179 = 0
            r180 = 0
            r181 = 0
            r182 = 0
            r183 = 0
            r184 = 0
            r185 = 0
            r186 = 0
            r187 = 0
            r188 = -1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r131, r132, r133, r134, r135, r136, r137, r138, r139, r140, r141, r142, r143, r144, r145, r146, r147, r148, r149, r150, r151, r152, r153, r154, r155, r156, r157, r158, r159, r160, r161, r162, r163, r164, r165, r166, r167, r168, r169, r170, r171, r172, r173, r174, r175, r176, r177, r178, r179, r180, r181, r182, r183, r184, r185, r186, r187, r188, r189, r190, r191, r192, r193, r194)
            java.lang.String r2 = r1.getArtistName()
            r3.setArtistName(r2)
            java.lang.String r2 = r1.getUrl()
            r3.setUrl(r2)
            java.lang.String r2 = r1.getTitle()
            r3.setName(r2)
            int r2 = r1.discNumber
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.setDiscNumber(r2)
            long r4 = r1.getPlaybackDuration()
            r2 = 1000(0x3e8, float:1.401E-42)
            long r6 = (long) r2
            long r4 = r4 * r6
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            r3.setDurationInMillis(r2)
            boolean r2 = r1.hasLyrics()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3.setHasLyrics(r2)
            boolean r2 = r1.hasTimeSyncedLyrics()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3.setHasTimeSyncedLyrics(r2)
            java.lang.String r2 = r1.getCollectionName()
            if (r2 != 0) goto L1ee
            java.lang.String r2 = ""
        L1ee:
            r3.setAlbumName(r2)
            int r2 = r1.trackNumber
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.setTrackNumber(r2)
            java.lang.String r2 = r1.getComposerName()
            r3.setComposerName(r2)
            boolean r2 = r1.isVocalAttenuationAllowed
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3.setVocalAttenuationAllowed(r2)
            com.apple.android.music.model.Artwork r2 = r1.artwork
            if (r2 == 0) goto L243
            com.apple.android.music.mediaapi.models.internals.Artwork r4 = new com.apple.android.music.mediaapi.models.internals.Artwork
            com.apple.android.music.model.Artwork r2 = r1.artwork
            int r2 = r2.width
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            com.apple.android.music.model.Artwork r2 = r1.artwork
            int r2 = r2.height
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            com.apple.android.music.model.Artwork r2 = r1.artwork
            java.lang.String r7 = r2.url
            java.lang.String r8 = r2.bgColor
            java.lang.String r9 = r2.textColor1
            java.lang.String r10 = r2.textColor2
            java.lang.String r11 = r2.textColor3
            java.lang.String r12 = r2.textColor4
            r20 = 32512(0x7f00, float:4.5559E-41)
            r21 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r3.setArtwork(r4)
        L243:
            boolean r2 = r1.isExplicit()
            r4 = 1
            if (r2 != 0) goto L26e
            com.apple.android.music.model.ContentRating r2 = r1.getContentRating()
            if (r2 == 0) goto L257
            boolean r2 = r2.isExplicit()
            if (r2 != r4) goto L257
            goto L26e
        L257:
            com.apple.android.music.model.ContentRating r2 = r1.getContentRating()
            if (r2 == 0) goto L26c
            java.lang.Integer r2 = r2.getValue()
            if (r2 == 0) goto L26c
            int r2 = r2.intValue()
            r5 = 500(0x1f4, float:7.0E-43)
            if (r2 < r5) goto L26c
            goto L26e
        L26c:
            r2 = 0
            goto L270
        L26e:
            java.lang.String r2 = "explicit"
        L270:
            r3.setContentRating(r2)
            int r2 = r1.getAudioTraits()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.setAudioTraits(r2)
            boolean r2 = r1.isPlaylistEditorialSpatial()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3.setPlaylistEditorialSpatial(r2)
            float r2 = r1.getProgress()
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r3.setDownloadProgress(r2)
            int r2 = r1.getMovementNumber()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.setMovementNumber(r2)
            java.lang.String r2 = r1.movementName
            r3.setMovementName(r2)
            int r2 = r1.getMovementCount()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.setMovementCount(r2)
            java.lang.String r2 = r1.workName
            r3.setWorkName(r2)
            int r2 = r1.getCachedAudioTraits()
            if (r2 == 0) goto L2bb
            goto L2bc
        L2bb:
            r4 = 0
        L2bc:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)
            r3.setCachedAssetFile(r2)
            r0.setAttributes(r3)
            com.apple.android.music.mediaapi.models.internals.SongLibraryAttributes r2 = new com.apple.android.music.mediaapi.models.internals.SongLibraryAttributes
            r2.<init>(r1)
            r0.setLibraryAttributes(r2)
            com.apple.android.music.mediaapi.models.internals.Meta r3 = new com.apple.android.music.mediaapi.models.internals.Meta
            java.lang.String[] r11 = r1.getFormerIds()
            java.util.Map r18 = C9.F.a(r1)
            r27 = 0
            r28 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r29 = 33537919(0x1ffbf7f, float:9.394699E-38)
            r30 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r0.setMeta(r3)
            r1.getSubscriptionStoreId()
            r1.getTitle()
            r1.getPlaybackDuration()
            r1.getId()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            if (r0 == 0) goto L31b
            r0.isDownloaded()
        L31b:
            r1.getCollectionId()
            r1.getContainerId()
            r1.getComposerName()
            r1.getCloudId()
            r1.getArtworkToken()
            return
    }

    public Song(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.setId(r2)
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r2 = r2.getType()
            r1.setType(r2)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.Song.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.mediaapi.models.Song r2, ek.b r3, p088dk.e r4) {
            com.apple.android.music.mediaapi.models.MediaEntity.write$Self(r2, r3, r4)
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.Song.$childSerializers
            boolean r1 = r3.u0(r4)
            if (r1 == 0) goto Lc
            goto L10
        Lc:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.parentEntity
            if (r1 == 0) goto L19
        L10:
            r1 = 13
            r0 = r0[r1]
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.parentEntity
            r3.Z(r4, r1, r0, r2)
        L19:
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 0
            if (r6 == 0) goto Lbd
            boolean r1 = r6 instanceof com.apple.android.music.mediaapi.models.Song
            if (r1 == 0) goto Lbd
            boolean r1 = super.equals(r6)
            if (r1 == 0) goto Lbd
            com.apple.android.music.mediaapi.models.Song r6 = (com.apple.android.music.mediaapi.models.Song) r6
            java.lang.Long r1 = r6.getPersistentId()
            if (r1 == 0) goto Lbd
            java.lang.Long r1 = r6.getPersistentId()
            if (r1 != 0) goto L1c
            goto L26
        L1c:
            long r1 = r1.longValue()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto Lbd
        L26:
            java.lang.Long r1 = r6.getPersistentId()
            java.lang.Long r2 = r5.getPersistentId()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto Lbd
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r6.getAttributes()
            r2 = 0
            if (r1 == 0) goto L40
            java.lang.Boolean r1 = r1.isPlaying()
            goto L41
        L40:
            r1 = r2
        L41:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r5.getAttributes()
            if (r3 == 0) goto L4c
            java.lang.Boolean r3 = r3.isPlaying()
            goto L4d
        L4c:
            r3 = r2
        L4d:
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto Lbd
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r6.getLibraryAttributes()
            if (r1 == 0) goto L62
            boolean r1 = r1.isDownloaded()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L63
        L62:
            r1 = r2
        L63:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r5.getLibraryAttributes()
            if (r3 == 0) goto L72
            boolean r3 = r3.isDownloaded()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto L73
        L72:
            r3 = r2
        L73:
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto Lbd
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r6.getLibraryAttributes()
            if (r1 == 0) goto L88
            boolean r1 = r1.getInMyLibrary()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L89
        L88:
            r1 = r2
        L89:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r5.getLibraryAttributes()
            if (r3 == 0) goto L98
            boolean r3 = r3.getInMyLibrary()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto L99
        L98:
            r3 = r2
        L99:
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto Lbd
            com.apple.android.music.mediaapi.models.internals.Meta r6 = r6.getMeta()
            if (r6 == 0) goto Laa
            java.util.Map r6 = r6.getAssociations()
            goto Lab
        Laa:
            r6 = r2
        Lab:
            com.apple.android.music.mediaapi.models.internals.Meta r5 = r5.getMeta()
            if (r5 == 0) goto Lb5
            java.util.Map r2 = r5.getAssociations()
        Lb5:
            boolean r5 = kotlin.jvm.internal.l.c(r6, r2)
            if (r5 == 0) goto Lbd
            r5 = 1
            return r5
        Lbd:
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getDescription() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getParentEntity() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.parentEntity
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getShortName() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.getAttributes()
            if (r0 == 0) goto L14
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.getEditorialNotes()
            if (r0 == 0) goto L14
            java.lang.String r0 = r0.getShort()
            if (r0 != 0) goto L13
            goto L14
        L13:
            return r0
        L14:
            java.lang.String r1 = super.getShortName()
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getSubtitle() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.getArtistName()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public int hashCode() {
            r7 = this;
            int r0 = super.hashCode()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Long r2 = r7.getPersistentId()
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r7.getAttributes()
            r3 = 0
            if (r0 == 0) goto L18
            java.lang.Boolean r0 = r0.isPlaying()
            goto L19
        L18:
            r0 = r3
        L19:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r7.getLibraryAttributes()
            if (r4 == 0) goto L28
            boolean r4 = r4.isDownloaded()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto L29
        L28:
            r4 = r3
        L29:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r7.getLibraryAttributes()
            if (r5 == 0) goto L38
            boolean r5 = r5.getInMyLibrary()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            goto L39
        L38:
            r5 = r3
        L39:
            com.apple.android.music.mediaapi.models.internals.Meta r7 = r7.getMeta()
            if (r7 == 0) goto L43
            java.util.Map r3 = r7.getAssociations()
        L43:
            r6 = r3
            r3 = r0
            java.lang.Object[] r7 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6}
            int r7 = java.util.Objects.hash(r7)
            return r7
    }

    public final void setParentEntity(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.parentEntity = r1
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.mediaapi.models.MediaEntity shallowCopy() {
            r2 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = super.shallowCopy()
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.Song
            if (r1 == 0) goto Lf
            r1 = r0
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.parentEntity
            r1.parentEntity = r2
        Lf:
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r1, boolean r2) {
            r0 = this;
            com.apple.android.music.model.Song r0 = C9.F.b(r0, r1)
            return r0
    }
}
