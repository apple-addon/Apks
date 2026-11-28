package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 L2\u00020\u0001:\u0002MLB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tBµ\u0001\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0002\u0010 J'\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010#2\u0006\u0010!\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b$\u0010%J1\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010#2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010#2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010'H\u0002¢\u0006\u0004\b)\u0010*J'\u00101\u001a\u0002002\u0006\u0010+\u001a\u00020\u00002\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b3\u00104J\u0011\u00105\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b5\u00104J\u0011\u00106\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b6\u00104J\u000f\u00107\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\n¢\u0006\u0004\b9\u00108J\u001b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b=\u0010>J#\u0010=\u001a\u0004\u0018\u00010<2\b\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010?\u001a\u00020\u0019H\u0016¢\u0006\u0004\b=\u0010@J\u0015\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010#¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0019H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020EH\u0004¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020EH\u0004¢\u0006\u0004\bH\u0010IJ%\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020EH\u0004¢\u0006\u0004\bJ\u0010K¨\u0006N"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Album;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "Lcom/apple/android/music/model/Album;", "album", "(Lcom/apple/android/music/model/Album;)V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "works", "tracksRelationship", "", "getWorksAndTracks", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "tracksEntities", "", "worksAndTracks", "insertAdditionalTracks", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/Album;Lek/b;Ldk/e;)V", "getSubtitle", "()Ljava/lang/String;", "getShortName", "getDescription", "getContentType", "()I", "getLibraryItemCount", "Landroid/os/Bundle;", "extras", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;", "shouldMapRelationship", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getTrackEntities", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "isAvailable", "()Z", "Lcom/apple/android/music/model/AlbumCollectionItem;", "createAttributes", "(Lcom/apple/android/music/model/AlbumCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "createLibraryAttributes", "(Lcom/apple/android/music/model/AlbumCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "createRelationships", "(Lcom/apple/android/music/model/AlbumCollectionItem;)Ljava/util/Map;", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class Album extends com.apple.android.music.mediaapi.models.MediaEntity {
    public static final com.apple.android.music.mediaapi.models.Album.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Album$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Album;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.Album> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.Album$$serializer r0 = com.apple.android.music.mediaapi.models.Album$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.Album$Companion r0 = new com.apple.android.music.mediaapi.models.Album$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Album.Companion = r0
            return
    }

    public Album() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Album(int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.internals.Attributes r6, java.util.Map r7, java.util.Map r8, com.apple.android.music.mediaapi.models.internals.Meta r9, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10, java.lang.Boolean r11, java.lang.Boolean r12, java.lang.String r13, java.lang.Integer r14, fk.k0 r15) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    public Album(com.apple.android.music.model.Album r3) {
            r2 = this;
            java.lang.String r0 = "album"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            java.lang.String r0 = r3.getId()
            r2.setId(r0)
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r0 = r0.getType()
            r2.setType(r0)
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.createAttributes(r3)
            r2.setAttributes(r0)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r2.createLibraryAttributes(r3)
            r2.setLibraryAttributes(r0)
            java.util.Map r3 = r2.createRelationships(r3)
            r2.setRelationships(r3)
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L37
            java.lang.Integer r3 = r3.getTrackCount()
        L37:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            r1 = 0
            if (r0 == 0) goto L43
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r3 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r3
            goto L44
        L43:
            r3 = r1
        L44:
            if (r3 == 0) goto L49
            r3.getLibraryItemCount()
        L49:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r0 == 0) goto L54
            r1 = r3
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
        L54:
            if (r1 == 0) goto L59
            r1.getDownloadedItemCount()
        L59:
            r2.getId()
            return
    }

    public Album(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.setId(r2)
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r2 = r2.getType()
            r1.setType(r2)
            return
    }

    private final com.apple.android.music.mediaapi.models.MediaEntity[] getWorksAndTracks(com.apple.android.music.mediaapi.models.internals.Relationship r20, com.apple.android.music.mediaapi.models.internals.Relationship r21) {
            r19 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r21 == 0) goto Lf
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r21.getEntities()
            if (r2 == 0) goto Lf
            int r2 = r2.length
            goto L10
        Lf:
            r2 = 0
        L10:
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r20.getEntities()
            if (r3 == 0) goto Lcd
            int r5 = r3.length
            r6 = 0
            r7 = 0
        L19:
            if (r6 >= r5) goto Lce
            r8 = r3[r6]
            java.util.Map r9 = r8.getRelationships()
            if (r9 == 0) goto L32
            java.lang.String r10 = "tracks"
            java.lang.Object r9 = r9.get(r10)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            if (r9 == 0) goto L32
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getEntities()
            goto L33
        L32:
            r9 = 0
        L33:
            if (r9 == 0) goto Lc1
            int r10 = r9.length
            r11 = 1
            r12 = 0
        L38:
            if (r12 >= r10) goto Lba
            r13 = r9[r12]
            boolean r14 = r13 instanceof com.apple.android.music.mediaapi.models.Song
            if (r14 == 0) goto L44
            r14 = r13
            com.apple.android.music.mediaapi.models.Song r14 = (com.apple.android.music.mediaapi.models.Song) r14
            goto L45
        L44:
            r14 = 0
        L45:
            if (r14 == 0) goto L4a
            r14.setParentEntity(r8)
        L4a:
            com.apple.android.music.mediaapi.models.internals.Attributes r14 = r8.getAttributes()
            if (r14 == 0) goto L55
            java.lang.String r14 = r14.getComposerName()
            goto L56
        L55:
            r14 = 0
        L56:
            if (r14 != 0) goto L6d
            com.apple.android.music.mediaapi.models.internals.Attributes r14 = r8.getAttributes()
            if (r14 == 0) goto L6d
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r13.getAttributes()
            if (r15 == 0) goto L69
            java.lang.String r15 = r15.getComposerName()
            goto L6a
        L69:
            r15 = 0
        L6a:
            r14.setComposerName(r15)
        L6d:
            if (r21 == 0) goto Lae
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r21.getEntities()
            if (r14 == 0) goto Lae
            int r15 = r14.length
            r4 = 0
        L77:
            if (r4 >= r15) goto Lae
            r1 = r14[r4]
            r16 = r3
            java.lang.String r3 = r1.getId()
            r17 = r4
            java.lang.String r4 = r13.getId()
            r18 = r5
            r5 = 0
            boolean r3 = Gj.w.y(r3, r4, r5)
            if (r3 == 0) goto La7
            if (r11 == 0) goto L96
            r0.add(r8)
            r11 = 0
        L96:
            boolean r3 = r1 instanceof com.apple.android.music.mediaapi.models.Song
            if (r3 == 0) goto L9e
            r3 = r1
            com.apple.android.music.mediaapi.models.Song r3 = (com.apple.android.music.mediaapi.models.Song) r3
            goto L9f
        L9e:
            r3 = 0
        L9f:
            if (r3 == 0) goto La4
            r3.setParentEntity(r8)
        La4:
            r0.add(r1)
        La7:
            int r4 = r17 + 1
            r3 = r16
            r5 = r18
            goto L77
        Lae:
            r16 = r3
            r18 = r5
            int r12 = r12 + 1
            r3 = r16
            r5 = r18
            goto L38
        Lba:
            r16 = r3
            r18 = r5
            int r1 = r9.length
            int r7 = r7 + r1
            goto Lc5
        Lc1:
            r16 = r3
            r18 = r5
        Lc5:
            int r6 = r6 + 1
            r3 = r16
            r5 = r18
            goto L19
        Lcd:
            r7 = 0
        Lce:
            if (r7 >= r2) goto Le8
            if (r21 == 0) goto Ld7
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r21.getEntities()
            goto Ld8
        Ld7:
            r4 = 0
        Ld8:
            if (r4 == 0) goto Le8
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r21.getEntities()
            kotlin.jvm.internal.l.d(r1)
            r2 = r19
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r2.insertAdditionalTracks(r1, r0)
            return r0
        Le8:
            r5 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r5]
            java.lang.Object[] r0 = r0.toArray(r1)
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r0
            return r0
    }

    private final com.apple.android.music.mediaapi.models.MediaEntity[] insertAdditionalTracks(com.apple.android.music.mediaapi.models.MediaEntity[] r11, java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r12) {
            r10 = this;
            int r10 = r11.length
            r0 = 0
            r1 = r0
        L3:
            if (r1 >= r10) goto L8d
            r2 = r11[r1]
            r2.getTitle()
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L13
            r3.getTrackNumber()
        L13:
            boolean r3 = r12.contains(r2)
            if (r3 != 0) goto L89
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L8d
            java.lang.Integer r3 = r3.getTrackNumber()
            if (r3 == 0) goto L8d
            int r3 = r3.intValue()
            r4 = r12
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
            r5 = r0
        L31:
            r6 = r5
        L32:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L7c
            int r5 = r5 + 1
            java.lang.Object r7 = r4.next()
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            int r8 = r7.getContentType()
            r9 = 35
            if (r8 != r9) goto L67
            int r7 = r12.size()
            if (r5 >= r7) goto L32
            java.lang.Object r7 = r12.get(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r7.getAttributes()
            if (r7 == 0) goto L7c
            java.lang.Integer r7 = r7.getTrackNumber()
            if (r7 == 0) goto L7c
            int r7 = r7.intValue()
            if (r3 >= r7) goto L32
            goto L7c
        L67:
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r7.getAttributes()
            if (r6 == 0) goto L7b
            java.lang.Integer r6 = r6.getTrackNumber()
            if (r6 == 0) goto L7b
            int r6 = r6.intValue()
            int r6 = r6 + 1
            if (r6 != r3) goto L31
        L7b:
            r6 = r5
        L7c:
            int r3 = r12.size()
            if (r6 < r3) goto L86
            r12.add(r2)
            goto L89
        L86:
            r12.add(r6, r2)
        L89:
            int r1 = r1 + 1
            goto L3
        L8d:
            java.util.Collection r12 = (java.util.Collection) r12
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = new com.apple.android.music.mediaapi.models.MediaEntity[r0]
            java.lang.Object[] r10 = r12.toArray(r10)
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r10
            return r10
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.mediaapi.models.Album r0, ek.b r1, p088dk.e r2) {
            com.apple.android.music.mediaapi.models.MediaEntity.write$Self(r0, r1, r2)
            return
    }

    public final com.apple.android.music.mediaapi.models.internals.Attributes createAttributes(com.apple.android.music.model.AlbumCollectionItem r195) {
            r194 = this;
            r0 = r195
            java.lang.String r1 = "album"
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
            java.lang.String r1 = r0.getArtistName()
            r2.setArtistName(r1)
            java.lang.String r1 = r0.getUrl()
            r2.setUrl(r1)
            java.util.Date r1 = r0.getReleaseDate()
            r2.setReleaseDate(r1)
            java.lang.String r1 = r0.getTitle()
            r2.setName(r1)
            java.lang.String r1 = r0.getGenreName()
            if (r1 == 0) goto L1ab
            java.lang.String r1 = r0.getGenreName()
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2.setGenreNames(r1)
        L1ab:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r2.setComplete(r1)
            int r1 = r0.getItemCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.setTrackCount(r1)
            int r1 = r0.getContentType()
            r3 = 5
            if (r1 != r3) goto L1c4
            r1 = 1
            goto L1c5
        L1c4:
            r1 = 0
        L1c5:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.setCompilation(r1)
            int r1 = r0.getAudioTraits()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.setAudioTraits(r1)
            boolean r1 = r0.getIsMasteredForItunes()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.setMasteredForItunes(r1)
            boolean r1 = r0.isPrerelease()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.setPrerelease(r1)
            boolean r1 = r0.isCountdownEnabled()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.setReleaseCountdownEnabled(r1)
            java.lang.String r1 = r0.getChannelId()
            r2.setPushNotificationChannelId(r1)
            com.apple.android.music.model.Artwork r0 = r0.artwork
            if (r0 == 0) goto L22d
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = new com.apple.android.music.mediaapi.models.internals.Artwork
            int r1 = r0.width
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            int r1 = r0.height
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            java.lang.String r6 = r0.url
            java.lang.String r7 = r0.bgColor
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
        L22d:
            return r2
    }

    public final com.apple.android.music.mediaapi.models.internals.LibraryAttributes createLibraryAttributes(com.apple.android.music.model.AlbumCollectionItem r1) {
            r0 = this;
            java.lang.String r0 = "album"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r0 = new com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            r0.<init>(r1)
            return r0
    }

    public final java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship> createRelationships(com.apple.android.music.model.AlbumCollectionItem r1) {
            r0 = this;
            java.lang.String r0 = "album"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L11
            java.lang.Boolean r1 = r1.isCompilation()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            goto L12
        L11:
            r1 = 0
        L12:
            if (r1 == 0) goto L16
            r1 = 5
            return r1
        L16:
            r1 = 3
            return r1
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
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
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

    public final com.apple.android.music.mediaapi.models.MediaEntity[] getTrackEntities() {
            r6 = this;
            java.util.Map r0 = r6.getRelationships()
            r1 = 0
            if (r0 == 0) goto L10
            java.lang.String r2 = "works"
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            goto L11
        L10:
            r0 = r1
        L11:
            java.util.Map r2 = r6.getRelationships()
            if (r2 == 0) goto L20
            java.lang.String r3 = "tracks"
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            goto L21
        L20:
            r2 = r1
        L21:
            r3 = 0
            if (r0 == 0) goto L47
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r0.getEntities()
            if (r4 == 0) goto L47
            int r4 = r4.length
            if (r4 != 0) goto L2e
            goto L47
        L2e:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r6.getAttributes()
            if (r4 == 0) goto L3f
            java.lang.Boolean r4 = r4.isClassicalAlbum()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            goto L40
        L3f:
            r4 = r3
        L40:
            if (r4 == 0) goto L47
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getWorksAndTracks(r0, r2)
            return r6
        L47:
            if (r2 == 0) goto L65
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r2.getEntities()
            if (r0 == 0) goto L65
            int r2 = r0.length
        L50:
            if (r3 >= r2) goto L64
            r4 = r0[r3]
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.Song
            if (r5 == 0) goto L5b
            com.apple.android.music.mediaapi.models.Song r4 = (com.apple.android.music.mediaapi.models.Song) r4
            goto L5c
        L5b:
            r4 = r1
        L5c:
            if (r4 == 0) goto L61
            r4.setParentEntity(r6)
        L61:
            int r3 = r3 + 1
            goto L50
        L64:
            return r0
        L65:
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean isAvailable() {
            r2 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r2.getLibraryAttributes()
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r1 == 0) goto Lb
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            r1 = 0
            if (r0 == 0) goto L14
            int r0 = r0.getLibraryItemCount()
            goto L15
        L14:
            r0 = r1
        L15:
            boolean r2 = super.isAvailable()
            if (r2 != 0) goto L1f
            if (r0 <= 0) goto L1e
            goto L1f
        L1e:
            return r1
        L1f:
            r2 = 1
            return r2
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r2) {
            r1 = this;
            r0 = 1
            com.apple.android.music.model.CollectionItemView r1 = r1.toCollectionItemView(r2, r0)
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r11, boolean r12) {
            r10 = this;
            com.apple.android.music.model.Album r0 = new com.apple.android.music.model.Album
            r0.<init>()
            java.lang.String r1 = r10.getId()
            r0.setId(r1)
            int r1 = r10.getContentType()
            r0.setContentType(r1)
            java.lang.String r1 = r10.getTitle()
            r0.setTitle(r1)
            java.lang.String r1 = r10.getSubtitle()
            r0.setArtistName(r1)
            java.lang.String r1 = r10.getUrl()
            r0.setUrl(r1)
            java.lang.String r1 = r10.getImageUrl()
            r0.setImageUrl(r1)
            boolean r1 = r10.isExplicit()
            r0.setExplicit(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r10.getAttributes()
            r2 = 0
            if (r1 == 0) goto L42
            java.lang.String r1 = r1.getArtistName()
            goto L43
        L42:
            r1 = r2
        L43:
            r0.setArtistName(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r10.getAttributes()
            if (r1 == 0) goto L51
            java.lang.String[] r1 = r1.getGenreNames()
            goto L52
        L51:
            r1 = r2
        L52:
            r3 = 0
            if (r1 == 0) goto L5c
            int r4 = r1.length
            if (r4 != 0) goto L59
            goto L5c
        L59:
            r1 = r1[r3]
            goto L5d
        L5c:
            r1 = r2
        L5d:
            r0.setGenreName(r1)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r10.getLibraryAttributes()
            if (r1 == 0) goto L6b
            java.lang.String r1 = r1.getCloudId()
            goto L6c
        L6b:
            r1 = r2
        L6c:
            r0.setCloudId(r1)
            com.apple.android.music.model.Offer r1 = new com.apple.android.music.model.Offer
            r1.<init>()
            boolean r4 = r10.isAvailable()
            r0.setAvailable(r4)
            r0.offer = r1
            if (r11 == 0) goto L9e
            java.lang.String r1 = "KEY_RECOMMENDATION_ID"
            java.lang.String r1 = r11.getString(r1)
            r0.setRecommendationId(r1)
            java.lang.String r1 = "KEY_PERSISTENT_ID"
            long r4 = r11.getLong(r1)
            r0.setPersistentId(r4)
            java.lang.String r1 = "adamId"
            java.lang.String r4 = r10.catalogId()
            java.lang.String r11 = r11.getString(r1, r4)
            r0.setId(r11)
        L9e:
            long r4 = r0.getPersistentId()
            r6 = 0
            int r11 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r11 > 0) goto Lb8
            r0.getPersistentId()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            if (r11 == 0) goto Lb8
            long r4 = r11.getPersistentId()
            r0.setPersistentId(r4)
        Lb8:
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto Lc9
            java.lang.Integer r11 = r11.getTrackCount()
            if (r11 == 0) goto Lc9
            int r11 = r11.intValue()
            goto Lca
        Lc9:
            r11 = r3
        Lca:
            r0.getId()
            r0.getCloudId()
            r10.catalogId()
            r10.getLibraryAttributes()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r10.getLibraryAttributes()
            boolean r4 = r1 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r4 == 0) goto Le1
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            goto Le2
        Le1:
            r1 = r2
        Le2:
            if (r1 == 0) goto Le9
            int r1 = r1.getLibraryItemCount()
            goto Lea
        Le9:
            r1 = r3
        Lea:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r10.getLibraryAttributes()
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r5 == 0) goto Lf5
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r4
            goto Lf6
        Lf5:
            r4 = r2
        Lf6:
            if (r4 == 0) goto Lfd
            int r4 = r4.getDownloadedItemCount()
            goto Lfe
        Lfd:
            r4 = r3
        Lfe:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r10.getLibraryAttributes()
            boolean r8 = r5 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r8 == 0) goto L109
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r5 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r5
            goto L10a
        L109:
            r5 = r2
        L10a:
            if (r5 == 0) goto L111
            int r5 = r5.getAvailableItemCount()
            goto L112
        L111:
            r5 = r3
        L112:
            r0.getId()
            r8 = 1
            if (r11 != r4) goto L11e
            if (r11 != r1) goto L11e
            if (r1 <= 0) goto L11e
        L11c:
            r4 = r8
            goto L139
        L11e:
            if (r5 <= 0) goto L125
            if (r4 <= 0) goto L125
            if (r5 > r4) goto L125
            goto L11c
        L125:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r10.getLibraryAttributes()
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r5 == 0) goto L130
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r4
            goto L131
        L130:
            r4 = r2
        L131:
            if (r4 == 0) goto L138
            boolean r4 = r4.isDownloaded()
            goto L139
        L138:
            r4 = r3
        L139:
            r0.setDownloaded(r4)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r10.getLibraryAttributes()
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r5 == 0) goto L147
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r4
            goto L148
        L147:
            r4 = r2
        L148:
            if (r4 == 0) goto L14f
            boolean r4 = r4.getInMyLibrary()
            goto L150
        L14f:
            r4 = r3
        L150:
            r0.setInLibrary(r4)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r10.getLibraryAttributes()
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r5 == 0) goto L15e
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r4
            goto L15f
        L15e:
            r4 = r2
        L15f:
            if (r4 == 0) goto L169
            boolean r4 = r4.isStrictLibraryInstance()
            if (r4 != r8) goto L169
            r4 = r8
            goto L16a
        L169:
            r4 = r3
        L16a:
            r0.setStrictLibraryInstance(r4)
            r0.getId()
            r0.isDownloaded()
            r0.isInLibrary()
            r0.isStrictLibraryInstance()
            boolean r4 = r0.isInLibrary()
            if (r4 == 0) goto L183
            if (r1 >= r11) goto L183
            r8 = 2
            goto L18c
        L183:
            boolean r4 = r0.isInLibrary()
            if (r4 == 0) goto L18c
            if (r1 != r11) goto L18c
            r8 = 3
        L18c:
            r0.setLibraryContainerState(r8)
            java.util.Map r11 = r10.getRelationships()
            java.lang.String r1 = "artists"
            if (r11 == 0) goto L1b2
            java.lang.Object r11 = r11.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r11 = (com.apple.android.music.mediaapi.models.internals.Relationship) r11
            if (r11 == 0) goto L1b2
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r11.getEntities()
            if (r11 == 0) goto L1b2
            java.lang.Object r11 = p042bi.n.S(r11)
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            if (r11 == 0) goto L1b2
            java.lang.String r11 = r11.getId()
            goto L1b3
        L1b2:
            r11 = r2
        L1b3:
            r0.setArtistId(r11)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r4 = r11 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r4 == 0) goto L1c1
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r11
            goto L1c2
        L1c1:
            r11 = r2
        L1c2:
            if (r11 == 0) goto L1c8
            long r6 = r11.getArtistsPersistentId()
        L1c8:
            r0.setArtistPersistentId(r6)
            if (r12 == 0) goto L24c
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r10.getTrackEntities()
            if (r4 == 0) goto L20f
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r6 = "KEY_COLLECTION_ID"
            java.lang.String r7 = r10.catalogId()
            r5.putString(r6, r7)
            java.lang.String r6 = "KEY_ARTIST_ID"
            java.lang.String r7 = r0.getArtistId()
            r5.putString(r6, r7)
            int r6 = r4.length
            r7 = r3
        L1f6:
            if (r7 >= r6) goto L20f
            r8 = r4[r7]
            java.lang.String r9 = r8.getId()
            if (r9 == 0) goto L20c
            r12.add(r9)
            com.apple.android.music.model.CollectionItemView r8 = r8.toCollectionItemView(r5)
            if (r8 == 0) goto L20c
            r11.put(r9, r8)
        L20c:
            int r7 = r7 + 1
            goto L1f6
        L20f:
            r0.setChildrenIds(r12)
            r0.setChildren(r11)
            java.util.List r11 = r0.getChildrenIds()
            r11.size()
            java.util.Map r11 = r0.getChildren()
            r11.size()
            java.util.Map r11 = r10.getRelationships()
            if (r11 == 0) goto L24c
            java.lang.Object r11 = r11.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r11 = (com.apple.android.music.mediaapi.models.internals.Relationship) r11
            if (r11 == 0) goto L24c
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r11.getEntities()
            if (r11 == 0) goto L24c
            java.lang.Object r11 = p042bi.n.S(r11)
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            if (r11 == 0) goto L24c
            java.lang.Long r11 = r11.getPersistentId()
            if (r11 == 0) goto L24c
            long r11 = r11.longValue()
            r0.setArtistPersistentId(r11)
        L24c:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            if (r11 == 0) goto L257
            java.lang.String r11 = r11.getFetchableArtworkToken()
            goto L258
        L257:
            r11 = r2
        L258:
            r0.setArtworkToken(r11)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            if (r11 == 0) goto L28b
            java.util.Map r11 = r11.getAllArtworkTokens()
            if (r11 == 0) goto L28b
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L26f:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L28b
            java.lang.Object r12 = r11.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r1 = r12.getKey()
            com.apple.android.music.model.ArtworkVariantType r1 = (com.apple.android.music.model.ArtworkVariantType) r1
            java.lang.Object r12 = r12.getValue()
            java.lang.String r12 = (java.lang.String) r12
            r0.setArtworkToken(r1, r12)
            goto L26f
        L28b:
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L29c
            java.lang.Integer r11 = r11.getAudioTraits()
            if (r11 == 0) goto L29c
            int r11 = r11.intValue()
            goto L2a2
        L29c:
            com.apple.android.music.model.AudioCapability r11 = com.apple.android.music.model.AudioCapability.Undefined
            int r11 = r11.getValue()
        L2a2:
            r0.setAudioTraits(r11)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L2ba
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r10.getAttributes()
            if (r12 == 0) goto L2b6
            java.lang.Boolean r12 = r12.isMasteredForItunes()
            goto L2b7
        L2b6:
            r12 = r2
        L2b7:
            r11.setMasteredForItunes(r12)
        L2ba:
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L2c5
            java.lang.String r11 = r11.getClassicalUrl()
            goto L2c6
        L2c5:
            r11 = r2
        L2c6:
            r0.setClassicalUrl(r11)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r12 = r11 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r12 == 0) goto L2d4
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r11
            goto L2d5
        L2d4:
            r11 = r2
        L2d5:
            if (r11 == 0) goto L2dc
            int r11 = r11.getLikedState()
            goto L2dd
        L2dc:
            r11 = r3
        L2dd:
            r0.setLikeState(r11)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r12 = r11 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r12 == 0) goto L2eb
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r11
            goto L2ec
        L2eb:
            r11 = r2
        L2ec:
            if (r11 == 0) goto L2f3
            int r11 = r11.getPinnedAction()
            goto L2f4
        L2f3:
            r11 = r3
        L2f4:
            r0.setPinAction(r11)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L308
            java.lang.Boolean r11 = r11.getHasCleanTracks()
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)
            goto L309
        L308:
            r11 = r3
        L309:
            r0.setHasCleanTracks(r11)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L317
            java.util.Map r11 = r11.getEditorialVideo()
            goto L318
        L317:
            r11 = r2
        L318:
            r0.setEditorialVideos(r11)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L32c
            java.lang.Boolean r11 = r11.isPrerelease()
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)
            goto L32d
        L32c:
            r11 = r3
        L32d:
            r0.setPrerelease(r11)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L340
            java.lang.Boolean r11 = r11.isReleaseCountdownEnabled()
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r11, r12)
        L340:
            r0.setCountdownEnabled(r3)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L34e
            java.lang.String r11 = r11.getPushNotificationChannelId()
            goto L34f
        L34e:
            r11 = r2
        L34f:
            r0.setChannelId(r11)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r10.getLibraryAttributes()
            boolean r11 = r10 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r11 == 0) goto L35d
            r2 = r10
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r2
        L35d:
            if (r2 == 0) goto L36c
            com.apple.android.music.model.ArtworkVariantsInfo r10 = r2.getArtworkVariants()
            if (r10 == 0) goto L36c
            java.lang.String r10 = com.apple.android.music.model.ArtworkVariantsInfoKt.toJsonString(r10)
            r0.setArtworkVariantsInfo(r10)
        L36c:
            return r0
    }
}
