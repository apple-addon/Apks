package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 @2\u00020\u0001:\u0004ABC@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bµ\u0001\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0002\u0010\u001cJ'\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b)\u0010(J#\u0010.\u001a\u0004\u0018\u00010-2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020\u0015H\u0016¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b0\u0010(J\u0011\u00101\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b1\u0010(J\u0011\u00102\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b2\u0010(J\u000f\u00103\u001a\u00020\u0004H\u0016¢\u0006\u0004\b3\u0010&J\u001a\u00106\u001a\u00020\u00152\b\u00105\u001a\u0004\u0018\u000104H\u0096\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b8\u0010(J\r\u00109\u001a\u00020\u0015¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0015¢\u0006\u0004\b;\u0010:J\u0015\u0010>\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010<¢\u0006\u0004\b>\u0010?¨\u0006D"}, d2 = {"Lcom/apple/android/music/mediaapi/models/EditorialElement;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "", "seen0", "", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lek/b;Ldk/e;)V", "getContentType", "()I", "getUrl", "()Ljava/lang/String;", "getRecommendationId", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getSubtitle", "getDescription", "getKind", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "getDisplayStyle", "shouldExclude", "()Z", "hasUnresolvedContents", "", "Lcom/apple/android/music/mediaapi/models/Link;", "getLinks", "()[Lcom/apple/android/music/mediaapi/models/Link;", "Companion", "DisplayStyle", "Relationship", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class EditorialElement extends com.apple.android.music.mediaapi.models.MediaEntity {
    public static final com.apple.android.music.mediaapi.models.EditorialElement.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/EditorialElement$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.EditorialElement> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.EditorialElement$$serializer r0 = com.apple.android.music.mediaapi.models.EditorialElement$$serializer.INSTANCE
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/mediaapi/models/EditorialElement$DisplayStyle;", "", "<init>", "()V", "COMPACT", "", "EXPANDED", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DisplayStyle {
        public static final java.lang.String COMPACT = "compact";
        public static final java.lang.String EXPANDED = "expanded";
        public static final com.apple.android.music.mediaapi.models.EditorialElement.DisplayStyle INSTANCE = null;

        static {
                com.apple.android.music.mediaapi.models.EditorialElement$DisplayStyle r0 = new com.apple.android.music.mediaapi.models.EditorialElement$DisplayStyle
                r0.<init>()
                com.apple.android.music.mediaapi.models.EditorialElement.DisplayStyle.INSTANCE = r0
                return
        }

        private DisplayStyle() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/EditorialElement$Relationship;", "", "<init>", "()V", "CHILDREN", "", "CONTENTS", "ROOM", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Relationship {
        public static final java.lang.String CHILDREN = "children";
        public static final java.lang.String CONTENTS = "contents";
        public static final com.apple.android.music.mediaapi.models.EditorialElement.Relationship INSTANCE = null;
        public static final java.lang.String ROOM = "room";

        static {
                com.apple.android.music.mediaapi.models.EditorialElement$Relationship r0 = new com.apple.android.music.mediaapi.models.EditorialElement$Relationship
                r0.<init>()
                com.apple.android.music.mediaapi.models.EditorialElement.Relationship.INSTANCE = r0
                return
        }

        private Relationship() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.mediaapi.models.EditorialElement$Companion r0 = new com.apple.android.music.mediaapi.models.EditorialElement$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.EditorialElement.Companion = r0
            return
    }

    public EditorialElement() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ EditorialElement(int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.internals.Attributes r6, java.util.Map r7, java.util.Map r8, com.apple.android.music.mediaapi.models.internals.Meta r9, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10, java.lang.Boolean r11, java.lang.Boolean r12, java.lang.String r13, java.lang.Integer r14, fk.k0 r15) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.mediaapi.models.EditorialElement r0, ek.b r1, p088dk.e r2) {
            com.apple.android.music.mediaapi.models.MediaEntity.write$Self(r0, r1, r2)
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            r2 = 0
            if (r1 == 0) goto L20
            boolean r1 = super.equals(r4)
            if (r1 == 0) goto L20
            java.util.Map r1 = r3.getRelationships()
            com.apple.android.music.mediaapi.models.EditorialElement r4 = (com.apple.android.music.mediaapi.models.EditorialElement) r4
            java.util.Map r4 = r4.getRelationships()
            boolean r3 = r3.equals(r1, r4)
            if (r3 == 0) goto L20
            return r0
        L20:
            return r2
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 48
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getDescription() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String getDisplayStyle() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.getDisplayStyle()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getKind() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.getEditorialElementKind()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.Link[] getLinks() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            com.apple.android.music.mediaapi.models.Link[] r0 = r0.getLinks()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getRecommendationId() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r1.getMeta()
            if (r0 == 0) goto L14
            com.apple.android.music.mediaapi.models.internals.Metrics r0 = r0.getMetrics()
            if (r0 == 0) goto L14
            java.lang.String r0 = r0.getRecoId()
            if (r0 != 0) goto L13
            goto L14
        L13:
            return r0
        L14:
            java.lang.String r1 = super.getRecommendationId()
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getSubtitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getUrl() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.getAttributes()
            if (r0 == 0) goto L14
            com.apple.android.music.mediaapi.models.Link r0 = r0.getLink()
            if (r0 == 0) goto L14
            java.lang.String r0 = r0.getUrl()
            if (r0 != 0) goto L13
            goto L14
        L13:
            return r0
        L14:
            java.lang.String r1 = super.getUrl()
            return r1
    }

    public final boolean hasUnresolvedContents() {
            r2 = this;
            java.util.Map r2 = r2.getRelationships()
            r0 = 0
            if (r2 == 0) goto L1f
            java.lang.String r1 = "contents"
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 != 0) goto L12
            goto L1f
        L12:
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L1d
            int r2 = r2.length
            if (r2 != 0) goto L1c
            goto L1d
        L1c:
            return r0
        L1d:
            r2 = 1
            return r2
        L1f:
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public int hashCode() {
            r1 = this;
            int r0 = super.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.Map r1 = r1.getRelationships()
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    public final boolean shouldExclude() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L11
            java.lang.Boolean r1 = r1.getDoNotFilter()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            return r1
        L11:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r4, boolean r5) {
            r3 = this;
            com.apple.android.music.model.Link r5 = new com.apple.android.music.model.Link
            r5.<init>()
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r3.getAttributes()
            r1 = 0
            if (r0 == 0) goto L17
            com.apple.android.music.mediaapi.models.Link r0 = r0.getLink()
            if (r0 == 0) goto L17
            java.lang.String r0 = r0.getTarget()
            goto L18
        L17:
            r0 = r1
        L18:
            java.lang.String r2 = "external"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            r5.setExternal(r0)
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r3.getAttributes()
            if (r0 == 0) goto L32
            com.apple.android.music.mediaapi.models.Link r0 = r0.getLink()
            if (r0 == 0) goto L32
            java.lang.String r0 = r0.getFeature()
            goto L33
        L32:
            r0 = r1
        L33:
            r5.setFeature(r0)
            java.lang.String r0 = r3.getId()
            r5.setId(r0)
            java.lang.String r0 = r3.getTitle()
            r5.setTitle(r0)
            java.lang.String r0 = r3.getUrl()
            r5.setUrl(r0)
            java.lang.String r3 = r3.getImageUrl()
            r5.setImageUrl(r3)
            if (r4 == 0) goto L5a
            java.lang.String r3 = "KEY_RECOMMENDATION_ID"
            java.lang.String r1 = r4.getString(r3)
        L5a:
            r5.setRecommendationId(r1)
            return r5
    }
}
