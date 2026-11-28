package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 I2\u00020\u0001:\u0002IJB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Bç\u0001\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u0004\u0010!J'\u0010*\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020\u00162\b\u0010.\u001a\u0004\u0018\u00010-H\u0096\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010,J#\u00106\u001a\u0004\u0018\u0001052\b\u00103\u001a\u0004\u0018\u0001022\u0006\u00104\u001a\u00020\u0016H\u0016¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b8\u00109J\u0011\u0010:\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b:\u00109R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u00109\"\u0004\b=\u0010\u0005R\"\u0010\u001b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010;\u001a\u0004\b>\u00109\"\u0004\b?\u0010\u0005R\"\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010;\u001a\u0004\b@\u00109\"\u0004\bA\u0010\u0005R$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010;\u001a\u0004\bB\u00109\"\u0004\bC\u0010\u0005R$\u0010\u001e\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006K"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Search2Hint;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "term", "<init>", "(Ljava/lang/String;)V", "", "seen0", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "searchTerm", "displayTerm", "source", "content", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/Search2Hint;Lek/b;Ldk/e;)V", "write$Self", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "getContentType", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getSubtitle", "()Ljava/lang/String;", "getDescription", "Ljava/lang/String;", "getTerm", "setTerm", "getSearchTerm", "setSearchTerm", "getDisplayTerm", "setDisplayTerm", "getSource", "setSource", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getContent", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setContent", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Search2Hint extends com.apple.android.music.mediaapi.models.MediaEntity {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.Search2Hint.Companion Companion = null;
    public static final java.lang.String SEARCH_HINT_LIST_ITEM_ID = "hint";
    private com.apple.android.music.mediaapi.models.MediaEntity content;
    private java.lang.String displayTerm;
    private java.lang.String searchTerm;
    private java.lang.String source;
    private java.lang.String term;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Search2Hint$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Search2Hint;", "serializer", "()Lbk/c;", "", "SEARCH_HINT_LIST_ITEM_ID", "Ljava/lang/String;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.Search2Hint> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.Search2Hint$$serializer r0 = com.apple.android.music.mediaapi.models.Search2Hint$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.Search2Hint$Companion r0 = new com.apple.android.music.mediaapi.models.Search2Hint$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Search2Hint.Companion = r0
            com.apple.android.music.mediaapi.models.MediaEntity$Companion r0 = com.apple.android.music.mediaapi.models.MediaEntity.Companion
            bk.c r0 = r0.serializer()
            r2 = 18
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
            r3 = 13
            r2[r3] = r1
            r3 = 14
            r2[r3] = r1
            r3 = 15
            r2[r3] = r1
            r3 = 16
            r2[r3] = r1
            r1 = 17
            r2[r1] = r0
            com.apple.android.music.mediaapi.models.Search2Hint.$childSerializers = r2
            return
    }

    public /* synthetic */ Search2Hint(int r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, com.apple.android.music.mediaapi.models.internals.Attributes r22, java.util.Map r23, java.util.Map r24, com.apple.android.music.mediaapi.models.internals.Meta r25, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r26, java.lang.Boolean r27, java.lang.Boolean r28, java.lang.String r29, java.lang.Integer r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, com.apple.android.music.mediaapi.models.MediaEntity r35, fk.k0 r36) {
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
            r15 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r2 = r1 & 8192(0x2000, float:1.148E-41)
            r3 = 0
            if (r2 != 0) goto L2b
            r0.term = r3
            goto L2f
        L2b:
            r2 = r31
            r0.term = r2
        L2f:
            r2 = r1 & 16384(0x4000, float:2.2959E-41)
            java.lang.String r4 = ""
            if (r2 != 0) goto L38
            r0.searchTerm = r4
            goto L3c
        L38:
            r2 = r32
            r0.searchTerm = r2
        L3c:
            r2 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 & r1
            if (r2 != 0) goto L45
            r0.displayTerm = r4
            goto L49
        L45:
            r2 = r33
            r0.displayTerm = r2
        L49:
            r2 = 65536(0x10000, float:9.1835E-41)
            r2 = r2 & r1
            if (r2 != 0) goto L51
            r0.source = r3
            goto L55
        L51:
            r2 = r34
            r0.source = r2
        L55:
            r2 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r2
            if (r1 != 0) goto L5d
            r0.content = r3
            return
        L5d:
            r1 = r35
            r0.content = r1
            return
    }

    public Search2Hint(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "term"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            java.lang.String r0 = ""
            r1.searchTerm = r0
            r1.term = r2
            r1.displayTerm = r2
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.Search2Hint.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.Search2Hint r4, ek.b r5, p088dk.e r6) {
            com.apple.android.music.mediaapi.models.MediaEntity.write$Self(r4, r5, r6)
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.Search2Hint.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lc
            goto L10
        Lc:
            java.lang.String r1 = r4.term
            if (r1 == 0) goto L19
        L10:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.term
            r3 = 13
            r5.Z(r6, r3, r1, r2)
        L19:
            boolean r1 = r5.u0(r6)
            java.lang.String r2 = ""
            if (r1 == 0) goto L22
            goto L2a
        L22:
            java.lang.String r1 = r4.searchTerm
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L31
        L2a:
            java.lang.String r1 = r4.searchTerm
            r3 = 14
            r5.w0(r6, r3, r1)
        L31:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L38
            goto L40
        L38:
            java.lang.String r1 = r4.displayTerm
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L47
        L40:
            java.lang.String r1 = r4.displayTerm
            r2 = 15
            r5.w0(r6, r2, r1)
        L47:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L4e
            goto L52
        L4e:
            java.lang.String r1 = r4.source
            if (r1 == 0) goto L5b
        L52:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.source
            r3 = 16
            r5.Z(r6, r3, r1, r2)
        L5b:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L62
            goto L66
        L62:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r4.content
            if (r1 == 0) goto L6f
        L66:
            r1 = 17
            r0 = r0[r1]
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.content
            r5.Z(r6, r1, r0, r4)
        L6f:
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof com.apple.android.music.mediaapi.models.Search2Hint
            if (r1 != 0) goto L9
            return r0
        L9:
            com.apple.android.music.mediaapi.models.Search2Hint r3 = (com.apple.android.music.mediaapi.models.Search2Hint) r3
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.content
            if (r0 == 0) goto L14
            boolean r2 = r2.equals(r0)
            return r2
        L14:
            java.lang.String r0 = r2.searchTerm
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L1f
            java.lang.String r2 = r2.displayTerm
            goto L21
        L1f:
            java.lang.String r2 = r2.searchTerm
        L21:
            java.lang.String r0 = r3.searchTerm
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L2c
            java.lang.String r3 = r3.displayTerm
            goto L2e
        L2c:
            java.lang.String r3 = r3.searchTerm
        L2e:
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            return r2
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getContent() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.content
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 22
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getDescription() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String getDisplayTerm() {
            r0 = this;
            java.lang.String r0 = r0.displayTerm
            return r0
    }

    public final java.lang.String getSearchTerm() {
            r0 = this;
            java.lang.String r0 = r0.searchTerm
            return r0
    }

    public final java.lang.String getSource() {
            r0 = this;
            java.lang.String r0 = r0.source
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getSubtitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String getTerm() {
            r0 = this;
            java.lang.String r0 = r0.term
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public int hashCode() {
            r1 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.content
            if (r0 == 0) goto Ld
            if (r0 == 0) goto Lb
            int r1 = r0.hashCode()
            return r1
        Lb:
            r1 = 0
            return r1
        Ld:
            java.lang.String r0 = r1.searchTerm
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L18
            java.lang.String r1 = r1.displayTerm
            goto L1a
        L18:
            java.lang.String r1 = r1.searchTerm
        L1a:
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    public final void setContent(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.content = r1
            return
    }

    public final void setDisplayTerm(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.displayTerm = r2
            return
    }

    public final void setSearchTerm(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.searchTerm = r2
            return
    }

    public final void setSource(java.lang.String r1) {
            r0 = this;
            r0.source = r1
            return
    }

    public final void setTerm(java.lang.String r1) {
            r0 = this;
            r0.term = r1
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r1, boolean r2) {
            r0 = this;
            com.apple.android.music.model.SearchHint r1 = new com.apple.android.music.model.SearchHint
            r1.<init>()
            java.lang.String r2 = r0.displayTerm
            r1.setTitle(r2)
            java.lang.String r2 = r0.searchTerm
            r1.setSubTitle(r2)
            java.lang.String r0 = r0.displayTerm
            r1.setDisplayTerm(r0)
            return r1
    }
}
