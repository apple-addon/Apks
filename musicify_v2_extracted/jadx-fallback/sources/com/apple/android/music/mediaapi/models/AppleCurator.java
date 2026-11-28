package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 32\u00020\u0001:\u000243B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bµ\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0002\u0010\u001cJ'\u0010%\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b#\u0010$J\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b+\u0010,J#\u00101\u001a\u0004\u0018\u0001002\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u0015H\u0016¢\u0006\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/apple/android/music/mediaapi/models/AppleCurator;", "Lcom/apple/android/music/mediaapi/models/Curator;", "<init>", "()V", "", "seen0", "", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/AppleCurator;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/model/Editor$BrandType;", "getAppleCuratorKind", "()Lcom/apple/android/music/model/Editor$BrandType;", "getSubtitle", "()Ljava/lang/String;", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class AppleCurator extends com.apple.android.music.mediaapi.models.Curator {
    public static final com.apple.android.music.mediaapi.models.AppleCurator.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/AppleCurator$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/AppleCurator;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.AppleCurator> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.AppleCurator$$serializer r0 = com.apple.android.music.mediaapi.models.AppleCurator$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.AppleCurator$Companion r0 = new com.apple.android.music.mediaapi.models.AppleCurator$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.AppleCurator.Companion = r0
            return
    }

    public AppleCurator() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ AppleCurator(int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.internals.Attributes r6, java.util.Map r7, java.util.Map r8, com.apple.android.music.mediaapi.models.internals.Meta r9, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10, java.lang.Boolean r11, java.lang.Boolean r12, java.lang.String r13, java.lang.Integer r14, fk.k0 r15) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.AppleCurator r0, ek.b r1, p088dk.e r2) {
            com.apple.android.music.mediaapi.models.Curator.write$Self(r0, r1, r2)
            return
    }

    public final com.apple.android.music.model.Editor.BrandType getAppleCuratorKind() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto Lb
            java.lang.String r1 = r1.getKind()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            com.apple.android.music.model.Editor$BrandType r1 = com.apple.android.music.model.Editor.BrandType.getBrandTypeByDisplayType(r1)
            java.lang.String r0 = "getBrandTypeByDisplayType(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.Curator, com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 12
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.Curator, com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getSubtitle() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.getAttributes()
            if (r0 == 0) goto Le
            java.lang.String r0 = r0.getShowHostName()
            if (r0 != 0) goto Ld
            goto Le
        Ld:
            return r0
        Le:
            java.lang.String r1 = super.getSubtitle()
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.Curator, com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r6, boolean r7) {
            r5 = this;
            com.apple.android.music.model.Editor r7 = new com.apple.android.music.model.Editor
            r7.<init>()
            java.lang.String r0 = r5.getId()
            r7.setId(r0)
            java.lang.Long r0 = r5.getPersistentId()
            r1 = 0
            if (r0 == 0) goto L19
            long r3 = r0.longValue()
            goto L1a
        L19:
            r3 = r1
        L1a:
            r7.setPersistentId(r3)
            java.lang.Long r0 = r5.getCollectionPersistentId()
            if (r0 == 0) goto L27
            long r1 = r0.longValue()
        L27:
            r7.setCollectionPersistentId(r1)
            java.lang.String r0 = r5.getTitle()
            r7.setTitle(r0)
            java.lang.String r0 = r5.getUrl()
            r7.setUrl(r0)
            java.lang.String r0 = r5.getImageUrl()
            r7.setImageUrl(r0)
            r0 = 0
            if (r6 == 0) goto L49
            java.lang.String r1 = "KEY_RECOMMENDATION_ID"
            java.lang.String r6 = r6.getString(r1)
            goto L4a
        L49:
            r6 = r0
        L4a:
            r7.setRecommendationId(r6)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r5.getLibraryAttributes()
            if (r6 == 0) goto L57
            java.lang.String r0 = r6.getFetchableArtworkToken()
        L57:
            r7.setArtworkToken(r0)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
            if (r5 == 0) goto L8a
            java.util.Map r5 = r5.getAllArtworkTokens()
            if (r5 == 0) goto L8a
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L6e:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L8a
            java.lang.Object r6 = r5.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r0 = r6.getKey()
            com.apple.android.music.model.ArtworkVariantType r0 = (com.apple.android.music.model.ArtworkVariantType) r0
            java.lang.Object r6 = r6.getValue()
            java.lang.String r6 = (java.lang.String) r6
            r7.setArtworkToken(r0, r6)
            goto L6e
        L8a:
            return r7
    }
}
