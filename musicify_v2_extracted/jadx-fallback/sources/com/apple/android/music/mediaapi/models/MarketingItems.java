package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 H2\u00020\u0001:\u0002IHB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B!\b\u0016\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0002\u0010\u0007BÓ\u0001\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u0002\u0010!J'\u0010*\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)J\r\u0010+\u001a\u00020\u0017¢\u0006\u0004\b+\u0010,J\u0011\u0010-\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b/\u0010.J\u0011\u00100\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b0\u0010.J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b3\u0010.J#\u00108\u001a\u0004\u0018\u0001072\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00106\u001a\u00020\u0017H\u0016¢\u0006\u0004\b8\u00109R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010:\u001a\u0004\b;\u0010.\"\u0004\b<\u0010=R$\u0010\u001c\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006J"}, d2 = {"Lcom/apple/android/music/mediaapi/models/MarketingItems;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "", "id", "parentId", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "parentMeta", "Lcom/apple/android/music/mediaapi/models/internals/Display;", "display", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Display;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/MarketingItems;Lek/b;Ldk/e;)V", "write$Self", "useParentId", "()Z", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getDescription", "getContentType", "()I", "getParentRecommendationId", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "Ljava/lang/String;", "getParentId", "setParentId", "(Ljava/lang/String;)V", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getParentMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "setParentMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "Lcom/apple/android/music/mediaapi/models/internals/Display;", "getDisplay", "()Lcom/apple/android/music/mediaapi/models/internals/Display;", "setDisplay", "(Lcom/apple/android/music/mediaapi/models/internals/Display;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class MarketingItems extends com.apple.android.music.mediaapi.models.MediaEntity {
    public static final com.apple.android.music.mediaapi.models.MarketingItems.Companion Companion = null;
    private com.apple.android.music.mediaapi.models.internals.Display display;
    private java.lang.String parentId;
    private com.apple.android.music.mediaapi.models.internals.Meta parentMeta;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/MarketingItems$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/MarketingItems;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.MarketingItems> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.MarketingItems$$serializer r0 = com.apple.android.music.mediaapi.models.MarketingItems$$serializer.INSTANCE
                return r0
        }
    }


    static {
            com.apple.android.music.mediaapi.models.MarketingItems$Companion r0 = new com.apple.android.music.mediaapi.models.MarketingItems$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.MarketingItems.Companion = r0
            return
    }

    public MarketingItems() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ MarketingItems(int r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, com.apple.android.music.mediaapi.models.internals.Attributes r22, java.util.Map r23, java.util.Map r24, com.apple.android.music.mediaapi.models.internals.Meta r25, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r26, java.lang.Boolean r27, java.lang.Boolean r28, java.lang.String r29, java.lang.Integer r30, java.lang.String r31, com.apple.android.music.mediaapi.models.internals.Meta r32, com.apple.android.music.mediaapi.models.internals.Display r33, fk.k0 r34) {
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
            r15 = r34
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
            r1 = r1 & r2
            if (r1 != 0) goto L43
            r0.display = r3
            return
        L43:
            r1 = r33
            r0.display = r1
            return
    }

    public MarketingItems(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.setId(r1)
            r0.parentId = r2
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.MARKETING_ITEMS
            java.lang.String r1 = r1.getType()
            r0.setType(r1)
            return
    }

    public /* synthetic */ MarketingItems(java.lang.String r2, java.lang.String r3, int r4, kotlin.jvm.internal.C5263g r5) {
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

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.MarketingItems r3, ek.b r4, p088dk.e r5) {
            com.apple.android.music.mediaapi.models.MediaEntity.write$Self(r3, r4, r5)
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto La
            goto Le
        La:
            java.lang.String r0 = r3.parentId
            if (r0 == 0) goto L17
        Le:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.parentId
            r2 = 13
            r4.Z(r5, r2, r0, r1)
        L17:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1e
            goto L22
        L1e:
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r3.parentMeta
            if (r0 == 0) goto L2b
        L22:
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r3.parentMeta
            r2 = 14
            r4.Z(r5, r2, r0, r1)
        L2b:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L32
            goto L36
        L32:
            com.apple.android.music.mediaapi.models.internals.Display r0 = r3.display
            if (r0 == 0) goto L3f
        L36:
            com.apple.android.music.mediaapi.models.internals.Display$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Display$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Display r3 = r3.display
            r1 = 15
            r4.Z(r5, r1, r0, r3)
        L3f:
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getDescription() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Display getDisplay() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Display r0 = r0.display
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

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getSubtitle() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.getSubtitle()
            return r0
        Lb:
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
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.getAttributes()
            if (r0 == 0) goto L1f
            java.lang.String r0 = r0.getHeader()
            goto L20
        L1f:
            r0 = 0
        L20:
            if (r0 != 0) goto L27
            java.lang.String r1 = super.getTitle()
            return r1
        L27:
            return r0
    }

    public final void setDisplay(com.apple.android.music.mediaapi.models.internals.Display r1) {
            r0 = this;
            r0.display = r1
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
            com.apple.android.music.mediaapi.models.MarketingItems$toCollectionItemView$1 r1 = new com.apple.android.music.mediaapi.models.MarketingItems$toCollectionItemView$1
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
