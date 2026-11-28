package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0017\u0018\u0000 O2\u00020\u0001:\u0002POB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tBµ\u0001\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0002\u0010 J'\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\n¢\u0006\u0004\b0\u0010-J\u001b\u00104\u001a\u0004\u0018\u0001032\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b4\u00105J#\u00104\u001a\u0004\u0018\u0001032\b\u00102\u001a\u0004\u0018\u0001012\u0006\u00106\u001a\u00020\u0019H\u0016¢\u0006\u0004\b4\u00107J\u000f\u00108\u001a\u00020\u0019H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020:H\u0004¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020:H\u0004¢\u0006\u0004\b=\u0010>J%\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020:H\u0004¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\nH\u0016¢\u0006\u0004\bA\u0010-J\u001a\u0010D\u001a\u00020\u00192\b\u0010C\u001a\u0004\u0018\u00010BH\u0096\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0019H\u0016¢\u0006\u0004\bF\u00109J\r\u0010G\u001a\u00020\u0019¢\u0006\u0004\bG\u00109J\r\u0010H\u001a\u00020\u0019¢\u0006\u0004\bH\u00109J\r\u0010I\u001a\u00020\u0019¢\u0006\u0004\bI\u00109J\r\u0010J\u001a\u00020\u0019¢\u0006\u0004\bJ\u00109J\r\u0010K\u001a\u00020\u0019¢\u0006\u0004\bK\u00109J\r\u0010L\u001a\u00020\u0019¢\u0006\u0004\bL\u00109J\r\u0010M\u001a\u00020\u0019¢\u0006\u0004\bM\u00109J\r\u0010N\u001a\u00020\u0019¢\u0006\u0004\bN\u00109¨\u0006Q"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Playlist;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "Lcom/apple/android/music/model/Playlist;", "playlist", "(Lcom/apple/android/music/model/Playlist;)V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/Playlist;Lek/b;Ldk/e;)V", "getSubtitle", "()Ljava/lang/String;", "getDescription", "getContentType", "()I", "shouldMergeRelationship", "(Ljava/lang/String;)Z", "getItemCount", "Landroid/os/Bundle;", "extras", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;", "shouldMapRelationship", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "isAvailable", "()Z", "Lcom/apple/android/music/model/PlaylistCollectionItem;", "createAttributes", "(Lcom/apple/android/music/model/PlaylistCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "createLibraryAttributes", "(Lcom/apple/android/music/model/PlaylistCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "createRelationships", "(Lcom/apple/android/music/model/PlaylistCollectionItem;)Ljava/util/Map;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "adjustLibrarySource", "isCollaborated", "isHost", "isPending", "hasValidCollaboration", "isOwner", "isCollaborator", "canRemoveItems", "isFavoritePlaylist", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class Playlist extends com.apple.android.music.mediaapi.models.MediaEntity {
    public static final com.apple.android.music.mediaapi.models.Playlist.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Playlist$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Playlist;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.Playlist> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.Playlist$$serializer r0 = com.apple.android.music.mediaapi.models.Playlist$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.Playlist$Companion r0 = new com.apple.android.music.mediaapi.models.Playlist$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Playlist.Companion = r0
            return
    }

    public Playlist() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Playlist(int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.internals.Attributes r6, java.util.Map r7, java.util.Map r8, com.apple.android.music.mediaapi.models.internals.Meta r9, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10, java.lang.Boolean r11, java.lang.Boolean r12, java.lang.String r13, java.lang.Integer r14, fk.k0 r15) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    public Playlist(com.apple.android.music.model.Playlist r2) {
            r1 = this;
            java.lang.String r0 = "playlist"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            java.lang.String r0 = r2.getId()
            r1.setId(r0)
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r0 = r0.getType()
            r1.setType(r0)
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.createAttributes(r2)
            r1.setAttributes(r0)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.createLibraryAttributes(r2)
            r1.setLibraryAttributes(r0)
            java.util.Map r2 = r1.createRelationships(r2)
            r1.setRelationships(r2)
            r1.getId()
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L3b
            com.apple.android.music.mediaapi.models.internals.Title r1 = r1.getTitle()
            goto L3c
        L3b:
            r1 = 0
        L3c:
            java.util.Objects.toString(r1)
            return
    }

    public Playlist(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.setId(r2)
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r2 = r2.getType()
            r1.setType(r2)
            return
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.mediaapi.models.Playlist r0, ek.b r1, p088dk.e r2) {
            com.apple.android.music.mediaapi.models.MediaEntity.write$Self(r0, r1, r2)
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean adjustLibrarySource() {
            r5 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r5.getLibraryAttributes()
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            r2 = 0
            if (r1 == 0) goto Lc
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r0
            goto Ld
        Lc:
            r0 = r2
        Ld:
            r1 = 1
            r3 = 0
            if (r0 == 0) goto L19
            int r0 = r0.getSortDescriptor()
            if (r0 != 0) goto L19
            r0 = r1
            goto L1a
        L19:
            r0 = r3
        L1a:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
            boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r4 == 0) goto L25
            r2 = r5
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r2
        L25:
            if (r2 == 0) goto L35
            int r5 = r2.getSortOrder()
            N6.l$b r2 = N6.l.b.ASCENDING_ORDER
            int r2 = r2.a()
            if (r5 != r2) goto L35
            r5 = r1
            goto L36
        L35:
            r5 = r3
        L36:
            if (r0 == 0) goto L3c
            if (r5 != 0) goto L3b
            goto L3c
        L3b:
            return r3
        L3c:
            return r1
    }

    public final boolean canRemoveItems() {
            r2 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r2.getLibraryAttributes()
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r0 = 0
            if (r2 == 0) goto L17
            boolean r2 = r2.getCanRemoveItems()
            r1 = 1
            if (r2 != r1) goto L17
            return r1
        L17:
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Attributes createAttributes(com.apple.android.music.model.PlaylistCollectionItem r195) {
            r194 = this;
            r0 = r195
            java.lang.String r1 = "playlist"
            kotlin.jvm.internal.l.g(r0, r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = new com.apple.android.music.mediaapi.models.internals.Attributes
            r192 = 16777215(0xffffff, float:2.3509886E-38)
            r193 = 0
            r3 = 0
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
            r187 = -1
            r188 = -1
            r189 = -1
            r190 = -1
            r191 = -1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r131, r132, r133, r134, r135, r136, r137, r138, r139, r140, r141, r142, r143, r144, r145, r146, r147, r148, r149, r150, r151, r152, r153, r154, r155, r156, r157, r158, r159, r160, r161, r162, r163, r164, r165, r166, r167, r168, r169, r170, r171, r172, r173, r174, r175, r176, r177, r178, r179, r180, r181, r182, r183, r184, r185, r186, r187, r188, r189, r190, r191, r192, r193)
            boolean r1 = r0.isChart()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.setChart(r1)
            java.util.Date r1 = r0.getLastModifiedDate()
            if (r1 == 0) goto L1a1
            java.time.format.DateTimeFormatter r3 = java.time.format.DateTimeFormatter.ISO_INSTANT
            java.time.Instant r1 = r1.toInstant()
            java.lang.String r1 = r3.format(r1)
            java.lang.String r3 = "format(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            r2.setLastModifiedDate(r1)
        L1a1:
            com.apple.android.music.model.Artwork r1 = r0.artwork
            if (r1 == 0) goto L1cf
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = new com.apple.android.music.mediaapi.models.internals.Artwork
            int r4 = r1.width
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r5 = r1.height
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.String r6 = r1.url
            java.lang.String r7 = r1.bgColor
            r19 = 32512(0x7f00, float:4.5559E-41)
            r20 = 0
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
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r2.setArtwork(r3)
        L1cf:
            boolean r1 = r0.isOwner()
            r3 = 1
            if (r1 != r3) goto L1d9
            java.lang.String r1 = "library-playlists"
            goto L1db
        L1d9:
            java.lang.String r1 = "editorial"
        L1db:
            r2.setPlaylistType(r1)
            java.lang.String r1 = r0.getCuratorName()
            r2.setCuratorName(r1)
            com.apple.android.music.mediaapi.models.internals.Description r1 = new com.apple.android.music.mediaapi.models.internals.Description
            java.lang.String r3 = r0.getDescription()
            r4 = 2
            r5 = 0
            r1.<init>(r3, r5, r4, r5)
            r2.setDescription(r1)
            java.lang.String r0 = r0.getTitle()
            r2.setName(r0)
            return r2
    }

    public final com.apple.android.music.mediaapi.models.internals.LibraryAttributes createLibraryAttributes(com.apple.android.music.model.PlaylistCollectionItem r1) {
            r0 = this;
            java.lang.String r0 = "playlist"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r0 = new com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            r0.<init>(r1)
            return r0
    }

    public final java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship> createRelationships(com.apple.android.music.model.PlaylistCollectionItem r1) {
            r0 = this;
            java.lang.String r0 = "playlist"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L72
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r1 == 0) goto L72
            boolean r1 = super.equals(r5)
            if (r1 == 0) goto L72
            java.lang.String r1 = r4.getTitle()
            com.apple.android.music.mediaapi.models.Playlist r5 = (com.apple.android.music.mediaapi.models.Playlist) r5
            java.lang.String r2 = r5.getTitle()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L72
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r4.getAttributes()
            r2 = 0
            if (r1 == 0) goto L29
            com.apple.android.music.mediaapi.models.internals.Description r1 = r1.getDescription()
            goto L2a
        L29:
            r1 = r2
        L2a:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r5.getAttributes()
            if (r3 == 0) goto L35
            com.apple.android.music.mediaapi.models.internals.Description r3 = r3.getDescription()
            goto L36
        L35:
            r3 = r2
        L36:
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L72
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r4.getLibraryAttributes()
            boolean r1 = r4 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r1 == 0) goto L47
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r4
            goto L48
        L47:
            r4 = r2
        L48:
            if (r4 == 0) goto L53
            int r4 = r4.getItemCount()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L54
        L53:
            r4 = r2
        L54:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r1 == 0) goto L5f
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r5 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r5
            goto L60
        L5f:
            r5 = r2
        L60:
            if (r5 == 0) goto L6a
            int r5 = r5.getItemCount()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
        L6a:
            boolean r4 = kotlin.jvm.internal.l.c(r4, r2)
            if (r4 == 0) goto L72
            r4 = 1
            return r4
        L72:
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 4
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getDescription() {
            r6 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r6.getAttributes()
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.String r0 = r0.getPlaylistType()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            java.lang.String r2 = "personal-mix"
            boolean r0 = r2.equals(r0)
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L42
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r6.getAttributes()
            if (r0 == 0) goto L22
            java.lang.String r0 = r0.getPlaylistType()
            goto L23
        L22:
            r0 = r1
        L23:
            java.lang.String r4 = "replay"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L42
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r6.getAttributes()
            if (r0 == 0) goto L3c
            java.lang.Boolean r0 = r0.isChart()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
            goto L3d
        L3c:
            r0 = r3
        L3d:
            if (r0 == 0) goto L40
            goto L42
        L40:
            r0 = r3
            goto L43
        L42:
            r0 = r2
        L43:
            if (r0 == 0) goto L50
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r6.getAttributes()
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.getArtistNames()
            goto L51
        L50:
            r0 = r1
        L51:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r6.getAttributes()
            if (r4 == 0) goto L62
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r4 = r4.getEditorialNotes()
            if (r4 == 0) goto L62
            java.lang.String r4 = r4.getShort()
            goto L63
        L62:
            r4 = r1
        L63:
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r6.getAttributes()
            if (r5 == 0) goto L74
            com.apple.android.music.mediaapi.models.internals.Description r5 = r5.getDescription()
            if (r5 == 0) goto L74
            java.lang.String r5 = r5.getShort()
            goto L75
        L74:
            r5 = r1
        L75:
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto L80
            java.lang.String r6 = r6.getCuratorName()
            goto L81
        L80:
            r6 = r1
        L81:
            java.lang.String[] r6 = new java.lang.String[]{r0, r4, r5, r6}
            r0 = r3
        L86:
            r4 = 4
            if (r0 >= r4) goto L96
            r4 = r6[r0]
            if (r4 == 0) goto L8f
            r5 = r2
            goto L90
        L8f:
            r5 = r3
        L90:
            if (r5 == 0) goto L93
            return r4
        L93:
            int r0 = r0 + 1
            goto L86
        L96:
            return r1
    }

    public final int getItemCount() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L13
            int r1 = r1.getItemCount()
            return r1
        L13:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getSubtitle() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.getCuratorName()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final boolean hasValidCollaboration() {
            r1 = this;
            boolean r0 = r1.isCollaborated()
            if (r0 == 0) goto L1a
            boolean r0 = r1.isCollaborator()
            if (r0 != 0) goto L18
            boolean r0 = r1.isPending()
            if (r0 != 0) goto L18
            boolean r1 = r1.isHost()
            if (r1 == 0) goto L1a
        L18:
            r1 = 1
            return r1
        L1a:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public int hashCode() {
            r5 = this;
            int r0 = super.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r5.getTitle()
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r5.getAttributes()
            r3 = 0
            if (r2 == 0) goto L18
            com.apple.android.music.mediaapi.models.internals.Description r2 = r2.getDescription()
            goto L19
        L18:
            r2 = r3
        L19:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
            boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r4 == 0) goto L24
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r5 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r5
            goto L25
        L24:
            r5 = r3
        L25:
            if (r5 == 0) goto L2f
            int r5 = r5.getItemCount()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
        L2f:
            java.lang.Object[] r5 = new java.lang.Object[]{r0, r1, r2, r3}
            int r5 = java.util.Objects.hash(r5)
            return r5
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean isAvailable() {
            r2 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r2.getLibraryAttributes()
            r1 = 0
            if (r0 == 0) goto Lc
            boolean r0 = r0.getInMyLibrary()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            boolean r2 = super.isAvailable()
            if (r2 != 0) goto L17
            if (r0 == 0) goto L16
            goto L17
        L16:
            return r1
        L17:
            r2 = 1
            return r2
    }

    public final boolean isCollaborated() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L13
            boolean r1 = r1.isCollaborative()
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final boolean isCollaborator() {
            r2 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r2.getLibraryAttributes()
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r0 = 0
            if (r2 == 0) goto L23
            boolean r1 = r2.isCollaborative()
            if (r1 == 0) goto L23
            int r2 = r2.getContainerCollaboratorStatus()
            B6.a r1 = B6.a.ActiveCollaborator
            int r1 = r1.a()
            if (r2 != r1) goto L23
            r2 = 1
            return r2
        L23:
            return r0
    }

    public final boolean isFavoritePlaylist() {
            r2 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r2.getLibraryAttributes()
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r0 = 0
            if (r2 == 0) goto L17
            boolean r2 = r2.isFavoritePlaylist()
            r1 = 1
            if (r2 != r1) goto L17
            return r1
        L17:
            return r0
    }

    public final boolean isHost() {
            r2 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r2.getLibraryAttributes()
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r0 = 0
            if (r2 == 0) goto L23
            boolean r1 = r2.isCollaborative()
            if (r1 == 0) goto L23
            int r2 = r2.getContainerCollaboratorStatus()
            B6.a r1 = B6.a.Host
            int r1 = r1.a()
            if (r2 != r1) goto L23
            r2 = 1
            return r2
        L23:
            return r0
    }

    public final boolean isOwner() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L13
            boolean r1 = r1.isOwner()
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final boolean isPending() {
            r2 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r2.getLibraryAttributes()
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r0 = 0
            if (r2 == 0) goto L23
            boolean r1 = r2.isCollaborative()
            if (r1 == 0) goto L23
            int r2 = r2.getContainerCollaboratorStatus()
            B6.a r1 = B6.a.PendingApproval
            int r1 = r1.a()
            if (r2 != r1) goto L23
            r2 = 1
            return r2
        L23:
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean shouldMergeRelationship(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "tracks"
            boolean r2 = r2.equals(r0)
            r0 = 1
            if (r2 == 0) goto L24
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r2 == 0) goto L19
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            goto L1a
        L19:
            r1 = 0
        L1a:
            if (r1 == 0) goto L24
            boolean r1 = r1.isCollaborative()
            if (r1 != r0) goto L24
            r1 = 0
            return r1
        L24:
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r2) {
            r1 = this;
            r0 = 1
            com.apple.android.music.model.CollectionItemView r1 = r1.toCollectionItemView(r2, r0)
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r12, boolean r13) {
            r11 = this;
            com.apple.android.music.model.Playlist r0 = new com.apple.android.music.model.Playlist
            r0.<init>()
            java.lang.String r1 = r11.getId()
            r0.setId(r1)
            java.lang.String r1 = r11.catalogId()
            r0.playlistId = r1
            java.lang.String r1 = r11.getTitle()
            r0.setTitle(r1)
            r0.getId()
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r11.getAttributes()
            r2 = 0
            if (r1 == 0) goto L28
            com.apple.android.music.mediaapi.models.internals.Title r1 = r1.getTitle()
            goto L29
        L28:
            r1 = r2
        L29:
            java.util.Objects.toString(r1)
            java.lang.String r1 = r11.getSubtitle()
            r0.setCuratorName(r1)
            java.lang.String r1 = r11.getUrl()
            r0.setUrl(r1)
            java.lang.String r1 = r11.getImageUrl()
            r0.setImageUrl(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r11.getAttributes()
            if (r1 == 0) goto L4c
            java.lang.String r1 = r1.getPlaylistType()
            goto L4d
        L4c:
            r1 = r2
        L4d:
            r0.setPlaylistCuratorType(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r11.getAttributes()
            r3 = 1
            if (r1 == 0) goto L62
            java.lang.Boolean r1 = r1.getHasCollaboration()
            if (r1 == 0) goto L62
            boolean r1 = r1.booleanValue()
            goto L63
        L62:
            r1 = r3
        L63:
            r0.setIsCollaborativeInCatalog(r1)
            if (r12 == 0) goto L87
            java.lang.String r1 = "KEY_RECOMMENDATION_ID"
            java.lang.String r1 = r12.getString(r1)
            r0.setRecommendationId(r1)
            java.lang.String r1 = "KEY_PERSISTENT_ID"
            long r4 = r12.getLong(r1)
            r0.setPersistentId(r4)
            java.lang.String r1 = "adamId"
            java.lang.String r4 = r11.getId()
            java.lang.String r12 = r12.getString(r1, r4)
            r0.setId(r12)
        L87:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            r1 = 0
            if (r12 == 0) goto L223
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            r4 = 0
            if (r12 == 0) goto L9b
            long r6 = r12.getPersistentId()
            goto L9c
        L9b:
            r6 = r4
        L9c:
            r0.setPersistentId(r6)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            if (r12 == 0) goto Laa
            boolean r12 = r12.isDownloaded()
            goto Lab
        Laa:
            r12 = r1
        Lab:
            r0.setDownloaded(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            if (r12 == 0) goto Lb9
            boolean r12 = r12.getInMyLibrary()
            goto Lba
        Lb9:
            r12 = r1
        Lba:
            r0.setInLibrary(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            if (r12 == 0) goto Lc8
            java.lang.String r12 = r12.getCloudId()
            goto Lc9
        Lc8:
            r12 = r2
        Lc9:
            r0.setCloudId(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r6 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r6 == 0) goto Ld7
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto Ld8
        Ld7:
            r12 = r2
        Ld8:
            if (r12 == 0) goto Ldf
            boolean r12 = r12.isOwner()
            goto Le0
        Ldf:
            r12 = r1
        Le0:
            r0.setOwner(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r6 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r6 == 0) goto Lee
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto Lef
        Lee:
            r12 = r2
        Lef:
            if (r12 == 0) goto Lf6
            int r12 = r12.getSortDescriptor()
            goto Lf7
        Lf6:
            r12 = r1
        Lf7:
            r0.setSortDescriptor(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r6 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r6 == 0) goto L105
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L106
        L105:
            r12 = r2
        L106:
            if (r12 == 0) goto L10d
            int r12 = r12.getSortOrder()
            goto L10e
        L10d:
            r12 = r1
        L10e:
            r0.setSortOrder(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r6 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r6 == 0) goto L11c
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L11d
        L11c:
            r12 = r2
        L11d:
            if (r12 == 0) goto L124
            int[] r12 = r12.getAvailableSortDescriptors()
            goto L125
        L124:
            r12 = r2
        L125:
            r0.setAvailableSortDescriptors(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r6 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r6 == 0) goto L133
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L134
        L133:
            r12 = r2
        L134:
            if (r12 == 0) goto L13b
            boolean r12 = r12.isFolder()
            goto L13c
        L13b:
            r12 = r1
        L13c:
            r0.setIsFolder(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r6 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r6 == 0) goto L14a
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L14b
        L14a:
            r12 = r2
        L14b:
            if (r12 == 0) goto L152
            boolean r12 = r12.isSmart()
            goto L153
        L152:
            r12 = r1
        L153:
            r0.setSmart(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r6 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r6 == 0) goto L161
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L162
        L161:
            r12 = r2
        L162:
            if (r12 == 0) goto L169
            boolean r12 = r12.isSmartGenius()
            goto L16a
        L169:
            r12 = r1
        L16a:
            r0.setIsSmartGenius(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r6 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r6 == 0) goto L178
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L179
        L178:
            r12 = r2
        L179:
            if (r12 == 0) goto L180
            boolean r12 = r12.isPersonalMix()
            goto L181
        L180:
            r12 = r1
        L181:
            r0.setPersonalMix(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r6 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r6 == 0) goto L18f
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L190
        L18f:
            r12 = r2
        L190:
            if (r12 == 0) goto L197
            boolean r12 = r12.isCollaborative()
            goto L198
        L197:
            r12 = r1
        L198:
            r0.setIsCollaborative(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r6 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r6 == 0) goto L1a6
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L1a7
        L1a6:
            r12 = r2
        L1a7:
            if (r12 == 0) goto L1ad
            long r4 = r12.getNonCollaborativeTracksCount()
        L1ad:
            r0.setNonCollaborativeTracksCount(r4)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r4 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r4 == 0) goto L1bb
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L1bc
        L1bb:
            r12 = r2
        L1bc:
            if (r12 == 0) goto L1c3
            com.apple.android.music.model.CoverArtworkRecipe r12 = r12.getCoverArtworkRecipe()
            goto L1c4
        L1c3:
            r12 = r2
        L1c4:
            r0.setCoverArtworkRecipe(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r4 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r4 == 0) goto L1d2
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L1d3
        L1d2:
            r12 = r2
        L1d3:
            if (r12 == 0) goto L1da
            boolean r12 = r12.isFavoritePlaylist()
            goto L1db
        L1da:
            r12 = r1
        L1db:
            r0.setFavoritesPlaylist(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r4 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r4 == 0) goto L1e9
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L1ea
        L1e9:
            r12 = r2
        L1ea:
            if (r12 == 0) goto L1f1
            java.lang.String r12 = r12.getCollaborationInviteUrl()
            goto L1f2
        L1f1:
            r12 = r2
        L1f2:
            r0.setCollaborationInviteUrl(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r4 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r4 == 0) goto L200
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L201
        L200:
            r12 = r2
        L201:
            if (r12 == 0) goto L208
            int r12 = r12.getItemCount()
            goto L209
        L208:
            r12 = r1
        L209:
            r0.setItemCount(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r4 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r4 == 0) goto L217
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L218
        L217:
            r12 = r2
        L218:
            if (r12 == 0) goto L21f
            int r12 = r12.getTrackCount()
            goto L220
        L21f:
            r12 = r1
        L220:
            r0.setLibraryTrackCount(r12)
        L223:
            if (r13 == 0) goto L28f
            java.util.Map r12 = r11.getRelationships()
            if (r12 == 0) goto L234
            java.lang.String r13 = "tracks"
            java.lang.Object r12 = r12.get(r13)
            com.apple.android.music.mediaapi.models.internals.Relationship r12 = (com.apple.android.music.mediaapi.models.internals.Relationship) r12
            goto L235
        L234:
            r12 = r2
        L235:
            if (r12 == 0) goto L28f
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r6 = "KEY_CONTAINER_ID"
            java.lang.String r7 = r11.catalogId()
            r5.putString(r6, r7)
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r12.getEntities()
            if (r6 == 0) goto L270
            int r7 = r6.length
            r8 = r1
        L257:
            if (r8 >= r7) goto L270
            r9 = r6[r8]
            java.lang.String r10 = r9.getId()
            if (r10 == 0) goto L26d
            r4.add(r10)
            com.apple.android.music.model.CollectionItemView r9 = r9.toCollectionItemView(r5)
            if (r9 == 0) goto L26d
            r13.put(r10, r9)
        L26d:
            int r8 = r8 + 1
            goto L257
        L270:
            java.lang.String r12 = r12.getNext()
            if (r12 == 0) goto L277
            goto L278
        L277:
            r3 = r1
        L278:
            r0.setIsPartial(r3)
            r0.setChildrenIds(r4)
            r0.setChildren(r13)
            java.util.List r12 = r0.getChildrenIds()
            r12.size()
            java.util.Map r12 = r0.getChildren()
            r12.size()
        L28f:
            java.util.Map r12 = r11.getRelationships()
            if (r12 == 0) goto L2b6
            java.lang.String r13 = "curator"
            java.lang.Object r12 = r12.get(r13)
            com.apple.android.music.mediaapi.models.internals.Relationship r12 = (com.apple.android.music.mediaapi.models.internals.Relationship) r12
            if (r12 == 0) goto L2b6
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r12.getEntities()
            if (r12 == 0) goto L2b2
            java.lang.Object r12 = p042bi.n.S(r12)
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            if (r12 == 0) goto L2b2
            java.lang.String r12 = r12.getId()
            goto L2b3
        L2b2:
            r12 = r2
        L2b3:
            r0.setCuratorId(r12)
        L2b6:
            java.util.Map r12 = r11.getRelationships()
            if (r12 == 0) goto L2dd
            java.lang.String r13 = "editorial"
            java.lang.Object r12 = r12.get(r13)
            com.apple.android.music.mediaapi.models.internals.Relationship r12 = (com.apple.android.music.mediaapi.models.internals.Relationship) r12
            if (r12 == 0) goto L2dd
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r12.getEntities()
            if (r12 == 0) goto L2d9
            java.lang.Object r12 = p042bi.n.S(r12)
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            if (r12 == 0) goto L2d9
            java.lang.String r12 = r12.getId()
            goto L2da
        L2d9:
            r12 = r2
        L2da:
            r0.setCuratorId(r12)
        L2dd:
            r0.getId()
            r0.getTitle()
            r11.catalogId()
            r0.getCloudId()
            java.util.Map r12 = r0.getChildren()
            r12.size()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            if (r12 == 0) goto L2fb
            java.lang.String r12 = r12.getFetchableArtworkToken()
            goto L2fc
        L2fb:
            r12 = r2
        L2fc:
            r0.setArtworkToken(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            if (r12 == 0) goto L32f
            java.util.Map r12 = r12.getAllArtworkTokens()
            if (r12 == 0) goto L32f
            java.util.Set r12 = r12.entrySet()
            java.util.Iterator r12 = r12.iterator()
        L313:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L32f
            java.lang.Object r13 = r12.next()
            java.util.Map$Entry r13 = (java.util.Map.Entry) r13
            java.lang.Object r3 = r13.getKey()
            com.apple.android.music.model.ArtworkVariantType r3 = (com.apple.android.music.model.ArtworkVariantType) r3
            java.lang.Object r13 = r13.getValue()
            java.lang.String r13 = (java.lang.String) r13
            r0.setArtworkToken(r3, r13)
            goto L313
        L32f:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            if (r12 == 0) goto L33a
            java.lang.String r12 = r12.getUniversalCloudId()
            goto L33b
        L33a:
            r12 = r2
        L33b:
            r0.setCloudLibraryUniversalId(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            if (r12 == 0) goto L34b
            boolean r12 = r12.isPublic()
            r0.setIsPublic(r12)
        L34b:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            if (r12 == 0) goto L358
            boolean r12 = r12.isSubscribed()
            r0.setSubscribed(r12)
        L358:
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r11.getAttributes()
            if (r12 == 0) goto L369
            com.apple.android.music.mediaapi.models.internals.PlayParams r12 = r12.getPlayParams()
            if (r12 == 0) goto L369
            java.lang.String r12 = r12.getVersionHash()
            goto L36a
        L369:
            r12 = r2
        L36a:
            r0.setVersionHash(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r12 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r12 == 0) goto L46b
            java.lang.String r12 = r0.getVersionHash()
            java.lang.String r13 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes"
            if (r12 != 0) goto L38d
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r12, r13)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            java.lang.String r12 = r12.getCloudVersionHash()
            r0.setVersionHash(r12)
        L38d:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r12, r13)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            boolean r12 = r12.isFolder()
            r0.setIsFolder(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r12, r13)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            boolean r12 = r12.isSmart()
            r0.setSmart(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r12, r13)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            boolean r12 = r12.isPersonalMix()
            r0.setPersonalMix(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r12, r13)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            boolean r12 = r12.isSmartGenius()
            r0.setIsSmartGenius(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r12, r13)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            boolean r12 = r12.isSharedPlaylist()
            r0.setSharedPlaylist(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r12, r13)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            boolean r12 = r12.isShareable()
            r0.setShareable(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r12, r13)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            long r3 = r12.getParentPersistentId()
            r0.setParentPersistentId(r3)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r12, r13)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            boolean r12 = r12.isEditable()
            r0.setEditable(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r12, r13)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            int r12 = r12.getContainerCollaboratorStatus()
            r0.setContainerCollaboratorStatus(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r12, r13)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            long r3 = r12.getCollaborationInviteExpiry()
            r0.setCollaborationInviteExpiry(r3)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r12, r13)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            int r12 = r12.getCollaborationInviteType()
            r0.setCollaborationInviteType(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r13 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r13 == 0) goto L448
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L449
        L448:
            r12 = r2
        L449:
            if (r12 == 0) goto L450
            int r12 = r12.getTrackCount()
            goto L451
        L450:
            r12 = r1
        L451:
            r0.setLibraryTrackCount(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r13 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r13 == 0) goto L45f
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
            goto L460
        L45f:
            r12 = r2
        L460:
            if (r12 == 0) goto L467
            int r12 = r12.getItemCount()
            goto L468
        L467:
            r12 = r1
        L468:
            r0.setItemCount(r12)
        L46b:
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r11.getAttributes()
            if (r12 == 0) goto L47c
            java.lang.Integer r12 = r12.getAudioTraits()
            if (r12 == 0) goto L47c
            int r12 = r12.intValue()
            goto L482
        L47c:
            com.apple.android.music.model.AudioCapability r12 = com.apple.android.music.model.AudioCapability.Undefined
            int r12 = r12.getValue()
        L482:
            r0.setAudioTraits(r12)
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r11.getAttributes()
            if (r12 == 0) goto L490
            java.util.Map r12 = r12.getEditorialVideo()
            goto L491
        L490:
            r12 = r2
        L491:
            r0.setEditorialVideos(r12)
            boolean r12 = r11.isFavoritePlaylist()
            r0.setFavoritesPlaylist(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            if (r12 == 0) goto L4a6
            int r12 = r12.getLikeState()
            goto L4a7
        L4a6:
            r12 = r1
        L4a7:
            r0.setLikeState(r12)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            if (r12 == 0) goto L4b4
            int r1 = r12.getPinAction()
        L4b4:
            r0.setPinAction(r1)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r11.getLibraryAttributes()
            boolean r12 = r11 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r12 == 0) goto L4c2
            r2 = r11
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r2
        L4c2:
            if (r2 == 0) goto L4d1
            com.apple.android.music.model.ArtworkVariantsInfo r11 = r2.getArtworkVariants()
            if (r11 == 0) goto L4d1
            java.lang.String r11 = com.apple.android.music.model.ArtworkVariantsInfoKt.toJsonString(r11)
            r0.setArtworkVariantsInfo(r11)
        L4d1:
            return r0
    }
}
