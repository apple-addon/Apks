package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0017\u0018\u0000 B2\u00020\u0001:\u0002CBB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tBµ\u0001\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0002\u0010 J\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J%\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J'\u0010-\u001a\u00020,2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\n¢\u0006\u0004\b4\u00103J#\u00109\u001a\u0004\u0018\u0001082\b\u00106\u001a\u0004\u0018\u0001052\u0006\u00107\u001a\u00020\u0019H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0019H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\nH\u0016¢\u0006\u0004\b=\u00103J\u001a\u0010@\u001a\u00020\u00192\b\u0010?\u001a\u0004\u0018\u00010>H\u0096\u0002¢\u0006\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Artist;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "Lcom/apple/android/music/model/ArtistCollectionItem;", "artist", "(Lcom/apple/android/music/model/ArtistCollectionItem;)V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "createAttributes", "(Lcom/apple/android/music/model/ArtistCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "createRelationships", "(Lcom/apple/android/music/model/ArtistCollectionItem;)Ljava/util/Map;", "createLibraryAttributes", "(Lcom/apple/android/music/model/ArtistCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/Artist;Lek/b;Ldk/e;)V", "getSubtitle", "()Ljava/lang/String;", "getDescription", "getContentType", "()I", "getLibraryItemCount", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "isAvailable", "()Z", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class Artist extends com.apple.android.music.mediaapi.models.MediaEntity {
    public static final com.apple.android.music.mediaapi.models.Artist.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Artist$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Artist;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.Artist> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.Artist$$serializer r0 = com.apple.android.music.mediaapi.models.Artist$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.Artist$Companion r0 = new com.apple.android.music.mediaapi.models.Artist$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Artist.Companion = r0
            return
    }

    public Artist() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Artist(int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.internals.Attributes r6, java.util.Map r7, java.util.Map r8, com.apple.android.music.mediaapi.models.internals.Meta r9, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10, java.lang.Boolean r11, java.lang.Boolean r12, java.lang.String r13, java.lang.Integer r14, fk.k0 r15) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    public Artist(com.apple.android.music.model.ArtistCollectionItem r2) {
            r1 = this;
            java.lang.String r0 = "artist"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            java.lang.String r0 = r2.getId()
            r1.setId(r0)
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r0 = r0.getType()
            r1.setType(r0)
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.createAttributes(r2)
            r1.setAttributes(r0)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r1.createLibraryAttributes(r2)
            r1.setLibraryAttributes(r0)
            java.util.Map r2 = r1.createRelationships(r2)
            r1.setRelationships(r2)
            return
    }

    public Artist(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.setId(r2)
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r2 = r2.getType()
            r1.setType(r2)
            return
    }

    private final com.apple.android.music.mediaapi.models.internals.Attributes createAttributes(com.apple.android.music.model.ArtistCollectionItem r193) {
            r192 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = new com.apple.android.music.mediaapi.models.internals.Attributes
            r190 = 16777215(0xffffff, float:2.3509886E-38)
            r191 = 0
            r1 = 0
            r2 = 0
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
            r185 = -1
            r186 = -1
            r187 = -1
            r188 = -1
            r189 = -1
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r131, r132, r133, r134, r135, r136, r137, r138, r139, r140, r141, r142, r143, r144, r145, r146, r147, r148, r149, r150, r151, r152, r153, r154, r155, r156, r157, r158, r159, r160, r161, r162, r163, r164, r165, r166, r167, r168, r169, r170, r171, r172, r173, r174, r175, r176, r177, r178, r179, r180, r181, r182, r183, r184, r185, r186, r187, r188, r189, r190, r191)
            com.apple.android.music.mediaapi.models.internals.Description r1 = new com.apple.android.music.mediaapi.models.internals.Description
            java.lang.String r2 = r193.getShortDescription()
            r4 = 2
            r1.<init>(r2, r3, r4, r3)
            r0.setDescription(r1)
            java.lang.String r1 = r193.getTitle()
            r0.setName(r1)
            return r0
    }

    private final com.apple.android.music.mediaapi.models.internals.LibraryAttributes createLibraryAttributes(com.apple.android.music.model.ArtistCollectionItem r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r0 = new com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes
            r0.<init>(r1)
            return r0
    }

    private final java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship> createRelationships(com.apple.android.music.model.ArtistCollectionItem r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.mediaapi.models.Artist r0, ek.b r1, p088dk.e r2) {
            com.apple.android.music.mediaapi.models.MediaEntity.write$Self(r0, r1, r2)
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof com.apple.android.music.mediaapi.models.Artist
            r1 = 0
            if (r0 == 0) goto L44
            boolean r0 = super.equals(r4)
            if (r0 == 0) goto L44
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r3.getLibraryAttributes()
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes
            r2 = 0
            if (r0 == 0) goto L17
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r3 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r3
            goto L18
        L17:
            r3 = r2
        L18:
            if (r3 == 0) goto L23
            int r3 = r3.getLibraryItemCount()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L24
        L23:
            r3 = r2
        L24:
            com.apple.android.music.mediaapi.models.Artist r4 = (com.apple.android.music.mediaapi.models.Artist) r4
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r4.getLibraryAttributes()
            boolean r0 = r4 instanceof com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes
            if (r0 == 0) goto L31
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r4
            goto L32
        L31:
            r4 = r2
        L32:
            if (r4 == 0) goto L3c
            int r4 = r4.getLibraryItemCount()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
        L3c:
            boolean r3 = kotlin.jvm.internal.l.c(r3, r2)
            if (r3 == 0) goto L44
            r3 = 1
            return r3
        L44:
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 6
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getDescription() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final int getLibraryItemCount() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L13
            int r1 = r1.getLibraryItemCount()
            return r1
        L13:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getSubtitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public int hashCode() {
            r3 = this;
            int r0 = super.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r3.getLibraryAttributes()
            boolean r1 = r3 instanceof com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes
            r2 = 0
            if (r1 == 0) goto L14
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r3 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r3
            goto L15
        L14:
            r3 = r2
        L15:
            if (r3 == 0) goto L1f
            int r3 = r3.getLibraryItemCount()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
        L1f:
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r2}
            int r3 = java.util.Objects.hash(r3)
            return r3
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean isAvailable() {
            r1 = this;
            java.lang.String r1 = r1.getId()
            r0 = 1
            if (r1 == 0) goto L10
            int r1 = r1.length()
            if (r1 != 0) goto Le
            goto L10
        Le:
            r1 = 0
            goto L11
        L10:
            r1 = r0
        L11:
            r1 = r1 ^ r0
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r7, boolean r8) {
            r6 = this;
            com.apple.android.music.model.ArtistCollectionItem r8 = new com.apple.android.music.model.ArtistCollectionItem
            r8.<init>()
            java.lang.String r0 = r6.getId()
            r8.setId(r0)
            java.lang.String r0 = r6.getId()
            r8.setArtistId(r0)
            java.lang.Long r0 = r6.getPersistentId()
            r1 = 0
            if (r0 == 0) goto L20
            long r3 = r0.longValue()
            goto L21
        L20:
            r3 = r1
        L21:
            r8.setPersistentId(r3)
            java.lang.Long r0 = r6.getCollectionPersistentId()
            if (r0 == 0) goto L2f
            long r3 = r0.longValue()
            goto L30
        L2f:
            r3 = r1
        L30:
            r8.setCollectionPersistentId(r3)
            java.lang.String r0 = r6.getTitle()
            r8.setTitle(r0)
            java.lang.String r0 = r6.getUrl()
            r8.setUrl(r0)
            java.lang.String r0 = r6.getImageUrl()
            r8.setImageUrl(r0)
            r0 = 0
            if (r7 == 0) goto L52
            java.lang.String r3 = "KEY_RECOMMENDATION_ID"
            java.lang.String r3 = r7.getString(r3)
            goto L53
        L52:
            r3 = r0
        L53:
            r8.setRecommendationId(r3)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r6.getLibraryAttributes()
            if (r3 == 0) goto L61
            java.lang.String r3 = r3.getFetchableArtworkToken()
            goto L62
        L61:
            r3 = r0
        L62:
            r8.setArtworkToken(r3)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r6.getLibraryAttributes()
            if (r3 == 0) goto L95
            java.util.Map r3 = r3.getAllArtworkTokens()
            if (r3 == 0) goto L95
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L79:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L95
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            com.apple.android.music.model.ArtworkVariantType r5 = (com.apple.android.music.model.ArtworkVariantType) r5
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = (java.lang.String) r4
            r8.setArtworkToken(r5, r4)
            goto L79
        L95:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r6.getLibraryAttributes()
            r4 = 0
            if (r3 == 0) goto La4
            boolean r3 = r3.getInMyLibrary()
            r5 = 1
            if (r3 != r5) goto La4
            goto La5
        La4:
            r5 = r4
        La5:
            r8.setStrictLibraryInstance(r5)
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r6.getAttributes()
            if (r3 == 0) goto Lb3
            java.lang.String r3 = r3.getClassicalUrl()
            goto Lb4
        Lb3:
            r3 = r0
        Lb4:
            r8.setClassicalUrl(r3)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r6.getLibraryAttributes()
            if (r3 == 0) goto Lc2
            int r3 = r3.getLikeState()
            goto Lc3
        Lc2:
            r3 = r4
        Lc3:
            r8.setLikeState(r3)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r6.getLibraryAttributes()
            if (r3 == 0) goto Ld1
            int r3 = r3.getPinAction()
            goto Ld2
        Ld1:
            r3 = r4
        Ld2:
            r8.setPinAction(r3)
            if (r7 == 0) goto Lde
            java.lang.String r3 = "CREDITS_SONG_ID_KEY"
            java.lang.String r7 = r7.getString(r3)
            goto Ldf
        Lde:
            r7 = r0
        Ldf:
            r8.setCreditSongId(r7)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            boolean r3 = r7 instanceof com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes
            if (r3 == 0) goto Led
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r7 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r7
            goto Lee
        Led:
            r7 = r0
        Lee:
            if (r7 == 0) goto Lf5
            int r7 = r7.getItemCount()
            goto Lf6
        Lf5:
            r7 = r4
        Lf6:
            r8.setItemCount(r7)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            boolean r3 = r7 instanceof com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes
            if (r3 == 0) goto L104
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r7 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r7
            goto L105
        L104:
            r7 = r0
        L105:
            if (r7 == 0) goto L10b
            long r1 = r7.getItemPlayCount()
        L10b:
            r8.setItemPlayCount(r1)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            boolean r1 = r7 instanceof com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes
            if (r1 == 0) goto L119
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r7 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r7
            goto L11a
        L119:
            r7 = r0
        L11a:
            if (r7 == 0) goto L121
            int r7 = r7.getLibraryItemCount()
            goto L122
        L121:
            r7 = r4
        L122:
            r8.setLibraryItemCount(r7)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            boolean r1 = r7 instanceof com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes
            if (r1 == 0) goto L130
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r7 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r7
            goto L131
        L130:
            r7 = r0
        L131:
            if (r7 == 0) goto L137
            boolean r4 = r7.getInMyLibrary()
        L137:
            r8.setInLibrary(r4)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r6.getLibraryAttributes()
            boolean r7 = r6 instanceof com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes
            if (r7 == 0) goto L145
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r6 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r6
            goto L146
        L145:
            r6 = r0
        L146:
            if (r6 == 0) goto L14c
            java.lang.String r0 = r6.getCloudId()
        L14c:
            r8.setCloudId(r0)
            return r8
    }
}
