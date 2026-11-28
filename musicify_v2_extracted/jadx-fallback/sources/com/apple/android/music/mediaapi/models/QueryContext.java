package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0007\u0018\u0000 O2\u00020\u0001:\u0002POB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0087\u0002\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001c\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b\u0002\u0010&J'\u0010/\u001a\u00020,2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0001¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u00101J#\u00106\u001a\u0004\u0018\u0001052\b\u00103\u001a\u0004\u0018\u0001022\u0006\u00104\u001a\u00020\u0015H\u0016¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b8\u00109J\u0011\u0010:\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b:\u00109R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010;\u001a\u0004\b<\u00109R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010;\u001a\u0004\b=\u00109R*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR*\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010!\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010;\u001a\u0004\bH\u00109\"\u0004\bI\u0010JR$\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010;\u001a\u0004\bK\u00109\"\u0004\bL\u0010JR$\u0010#\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010;\u001a\u0004\bM\u00109\"\u0004\bN\u0010J¨\u0006Q"}, d2 = {"Lcom/apple/android/music/mediaapi/models/QueryContext;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "", "seen0", "", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "answer", "text", "", "Lcom/apple/android/music/mediaapi/models/internals/Citation;", "citations", "Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;", "links", "disclaimer", "dataSetId", "searchTerm", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/internals/Citation;[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/QueryContext;Lek/b;Ldk/e;)V", "write$Self", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getSubtitle", "()Ljava/lang/String;", "getDescription", "Ljava/lang/String;", "getAnswer", "getText", "[Lcom/apple/android/music/mediaapi/models/internals/Citation;", "getCitations", "()[Lcom/apple/android/music/mediaapi/models/internals/Citation;", "setCitations", "([Lcom/apple/android/music/mediaapi/models/internals/Citation;)V", "[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;", "getLinks", "()[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;", "setLinks", "([Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;)V", "getDisclaimer", "setDisclaimer", "(Ljava/lang/String;)V", "getDataSetId", "setDataSetId", "getSearchTerm", "setSearchTerm", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class QueryContext extends com.apple.android.music.mediaapi.models.MediaEntity {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.QueryContext.Companion Companion = null;
    private final java.lang.String answer;
    private com.apple.android.music.mediaapi.models.internals.Citation[] citations;
    private java.lang.String dataSetId;
    private java.lang.String disclaimer;
    private com.apple.android.music.mediaapi.models.internals.QueryContextLink[] links;
    private java.lang.String searchTerm;
    private final java.lang.String text;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/QueryContext$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/QueryContext;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.QueryContext> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.QueryContext$$serializer r0 = com.apple.android.music.mediaapi.models.QueryContext$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.QueryContext$Companion r0 = new com.apple.android.music.mediaapi.models.QueryContext$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.QueryContext.Companion = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.internals.Citation> r3 = com.apple.android.music.mediaapi.models.internals.Citation.class
            vi.d r3 = r2.b(r3)
            com.apple.android.music.mediaapi.models.internals.Citation$$serializer r4 = com.apple.android.music.mediaapi.models.internals.Citation$$serializer.INSTANCE
            r0.<init>(r3, r4)
            fk.i0 r3 = new fk.i0
            java.lang.Class<com.apple.android.music.mediaapi.models.internals.QueryContextLink> r4 = com.apple.android.music.mediaapi.models.internals.QueryContextLink.class
            vi.d r2 = r2.b(r4)
            com.apple.android.music.mediaapi.models.internals.QueryContextLink$$serializer r4 = com.apple.android.music.mediaapi.models.internals.QueryContextLink$$serializer.INSTANCE
            r3.<init>(r2, r4)
            r2 = 20
            bk.c[] r2 = new p044bk.c[r2]
            r4 = 0
            r2[r4] = r1
            r4 = 1
            r2[r4] = r1
            r4 = 2
            r2[r4] = r1
            r4 = 3
            r2[r4] = r1
            r4 = 4
            r2[r4] = r1
            r4 = 5
            r2[r4] = r1
            r4 = 6
            r2[r4] = r1
            r4 = 7
            r2[r4] = r1
            r4 = 8
            r2[r4] = r1
            r4 = 9
            r2[r4] = r1
            r4 = 10
            r2[r4] = r1
            r4 = 11
            r2[r4] = r1
            r4 = 12
            r2[r4] = r1
            r4 = 13
            r2[r4] = r1
            r4 = 14
            r2[r4] = r1
            r4 = 15
            r2[r4] = r0
            r0 = 16
            r2[r0] = r3
            r0 = 17
            r2[r0] = r1
            r0 = 18
            r2[r0] = r1
            r0 = 19
            r2[r0] = r1
            com.apple.android.music.mediaapi.models.QueryContext.$childSerializers = r2
            return
    }

    public QueryContext() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ QueryContext(int r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, com.apple.android.music.mediaapi.models.internals.Attributes r22, java.util.Map r23, java.util.Map r24, com.apple.android.music.mediaapi.models.internals.Meta r25, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r26, java.lang.Boolean r27, java.lang.Boolean r28, java.lang.String r29, java.lang.Integer r30, java.lang.String r31, java.lang.String r32, com.apple.android.music.mediaapi.models.internals.Citation[] r33, com.apple.android.music.mediaapi.models.internals.QueryContextLink[] r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, fk.k0 r38) {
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
            r15 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r2 = r1 & 8192(0x2000, float:1.148E-41)
            r3 = 0
            if (r2 != 0) goto L2b
            r0.answer = r3
            goto L2f
        L2b:
            r2 = r31
            r0.answer = r2
        L2f:
            r2 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r2 != 0) goto L36
            r0.text = r3
            goto L3a
        L36:
            r2 = r32
            r0.text = r2
        L3a:
            r2 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 & r1
            if (r2 != 0) goto L43
            r0.citations = r3
            goto L47
        L43:
            r2 = r33
            r0.citations = r2
        L47:
            r2 = 65536(0x10000, float:9.1835E-41)
            r2 = r2 & r1
            if (r2 != 0) goto L4f
            r0.links = r3
            goto L53
        L4f:
            r2 = r34
            r0.links = r2
        L53:
            r2 = 131072(0x20000, float:1.83671E-40)
            r2 = r2 & r1
            if (r2 != 0) goto L5b
            r0.disclaimer = r3
            goto L5f
        L5b:
            r2 = r35
            r0.disclaimer = r2
        L5f:
            r2 = 262144(0x40000, float:3.67342E-40)
            r2 = r2 & r1
            if (r2 != 0) goto L67
            r0.dataSetId = r3
            goto L6b
        L67:
            r2 = r36
            r0.dataSetId = r2
        L6b:
            r2 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r2
            if (r1 != 0) goto L73
            r0.searchTerm = r3
            return
        L73:
            r1 = r37
            r0.searchTerm = r1
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.QueryContext.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.QueryContext r4, ek.b r5, p088dk.e r6) {
            com.apple.android.music.mediaapi.models.MediaEntity.write$Self(r4, r5, r6)
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.QueryContext.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lc
            goto L10
        Lc:
            java.lang.String r1 = r4.answer
            if (r1 == 0) goto L19
        L10:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.answer
            r3 = 13
            r5.Z(r6, r3, r1, r2)
        L19:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L20
            goto L24
        L20:
            java.lang.String r1 = r4.text
            if (r1 == 0) goto L2d
        L24:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.text
            r3 = 14
            r5.Z(r6, r3, r1, r2)
        L2d:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L34
            goto L38
        L34:
            com.apple.android.music.mediaapi.models.internals.Citation[] r1 = r4.citations
            if (r1 == 0) goto L41
        L38:
            r1 = 15
            r2 = r0[r1]
            com.apple.android.music.mediaapi.models.internals.Citation[] r3 = r4.citations
            r5.Z(r6, r1, r2, r3)
        L41:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L48
            goto L4c
        L48:
            com.apple.android.music.mediaapi.models.internals.QueryContextLink[] r1 = r4.links
            if (r1 == 0) goto L55
        L4c:
            r1 = 16
            r0 = r0[r1]
            com.apple.android.music.mediaapi.models.internals.QueryContextLink[] r2 = r4.links
            r5.Z(r6, r1, r0, r2)
        L55:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L5c
            goto L60
        L5c:
            java.lang.String r0 = r4.disclaimer
            if (r0 == 0) goto L69
        L60:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r4.disclaimer
            r2 = 17
            r5.Z(r6, r2, r0, r1)
        L69:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L70
            goto L74
        L70:
            java.lang.String r0 = r4.dataSetId
            if (r0 == 0) goto L7d
        L74:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r4.dataSetId
            r2 = 18
            r5.Z(r6, r2, r0, r1)
        L7d:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L84
            goto L88
        L84:
            java.lang.String r0 = r4.searchTerm
            if (r0 == 0) goto L91
        L88:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r4 = r4.searchTerm
            r1 = 19
            r5.Z(r6, r1, r0, r4)
        L91:
            return
    }

    public final java.lang.String getAnswer() {
            r0 = this;
            java.lang.String r0 = r0.answer
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Citation[] getCitations() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Citation[] r0 = r0.citations
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 55
            return r0
    }

    public final java.lang.String getDataSetId() {
            r0 = this;
            java.lang.String r0 = r0.dataSetId
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getDescription() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String getDisclaimer() {
            r0 = this;
            java.lang.String r0 = r0.disclaimer
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.QueryContextLink[] getLinks() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.QueryContextLink[] r0 = r0.links
            return r0
    }

    public final java.lang.String getSearchTerm() {
            r0 = this;
            java.lang.String r0 = r0.searchTerm
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getSubtitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String getText() {
            r0 = this;
            java.lang.String r0 = r0.text
            return r0
    }

    public final void setCitations(com.apple.android.music.mediaapi.models.internals.Citation[] r1) {
            r0 = this;
            r0.citations = r1
            return
    }

    public final void setDataSetId(java.lang.String r1) {
            r0 = this;
            r0.dataSetId = r1
            return
    }

    public final void setDisclaimer(java.lang.String r1) {
            r0 = this;
            r0.disclaimer = r1
            return
    }

    public final void setLinks(com.apple.android.music.mediaapi.models.internals.QueryContextLink[] r1) {
            r0 = this;
            r0.links = r1
            return
    }

    public final void setSearchTerm(java.lang.String r1) {
            r0 = this;
            r0.searchTerm = r1
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r10, boolean r11) {
            r9 = this;
            com.apple.android.music.model.QueryContext r10 = new com.apple.android.music.model.QueryContext
            r10.<init>()
            java.lang.String r11 = r9.answer
            r10.setAnswer(r11)
            java.lang.String r11 = r9.text
            r10.setText(r11)
            java.lang.String r11 = r9.dataSetId
            r10.setDataSetId(r11)
            java.lang.String r11 = r9.searchTerm
            r10.setSearchTerm(r11)
            java.lang.String r11 = r9.disclaimer
            r10.setDisclaimer(r11)
            com.apple.android.music.mediaapi.models.internals.Citation[] r11 = r9.citations
            r0 = 1
            r1 = 0
            r2 = 0
            if (r11 == 0) goto L62
            com.apple.android.music.model.QueryContext$Citation[] r3 = r10.getCitations()
            if (r3 != 0) goto L39
            int r3 = r11.length
            if (r3 != 0) goto L30
            r3 = r0
            goto L31
        L30:
            r3 = r1
        L31:
            if (r3 != 0) goto L39
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            goto L3a
        L39:
            r3 = r2
        L3a:
            int r4 = r11.length
            r5 = r1
        L3c:
            if (r5 >= r4) goto L63
            r6 = r11[r5]
            com.apple.android.music.model.QueryContext$Citation r7 = new com.apple.android.music.model.QueryContext$Citation
            r7.<init>()
            java.lang.String r8 = r6.getId()
            r7.setId(r8)
            java.lang.String r8 = r6.getSource()
            r7.setSource(r8)
            java.lang.String r6 = r6.getUrl()
            r7.setUrl(r6)
            if (r3 == 0) goto L5f
            r3.add(r7)
        L5f:
            int r5 = r5 + 1
            goto L3c
        L62:
            r3 = r2
        L63:
            if (r3 == 0) goto L6e
            com.apple.android.music.model.QueryContext$Citation[] r11 = new com.apple.android.music.model.QueryContext.Citation[r1]
            java.lang.Object[] r11 = r3.toArray(r11)
            com.apple.android.music.model.QueryContext$Citation[] r11 = (com.apple.android.music.model.QueryContext.Citation[]) r11
            goto L6f
        L6e:
            r11 = r2
        L6f:
            r10.setCitations(r11)
            com.apple.android.music.mediaapi.models.internals.QueryContextLink[] r9 = r9.links
            if (r9 == 0) goto Lc0
            com.apple.android.music.model.QueryContext$QueryContextLink[] r11 = r10.getLinks()
            if (r11 != 0) goto L89
            int r11 = r9.length
            if (r11 != 0) goto L80
            goto L81
        L80:
            r0 = r1
        L81:
            if (r0 != 0) goto L89
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            goto L8a
        L89:
            r11 = r2
        L8a:
            int r0 = r9.length
            r3 = r1
        L8c:
            if (r3 >= r0) goto Lb2
            r4 = r9[r3]
            com.apple.android.music.model.QueryContext$QueryContextLink r5 = new com.apple.android.music.model.QueryContext$QueryContextLink
            r5.<init>()
            java.lang.String r6 = r4.getLabel()
            r5.setLabel(r6)
            java.lang.String r6 = r4.getText()
            r5.setText(r6)
            java.lang.String r4 = r4.getUrl()
            r5.setUrl(r4)
            if (r11 == 0) goto Laf
            r11.add(r5)
        Laf:
            int r3 = r3 + 1
            goto L8c
        Lb2:
            if (r11 == 0) goto Lbd
            com.apple.android.music.model.QueryContext$QueryContextLink[] r9 = new com.apple.android.music.model.QueryContext.QueryContextLink[r1]
            java.lang.Object[] r9 = r11.toArray(r9)
            r2 = r9
            com.apple.android.music.model.QueryContext$QueryContextLink[] r2 = (com.apple.android.music.model.QueryContext.QueryContextLink[]) r2
        Lbd:
            r10.setLinks(r2)
        Lc0:
            return r10
    }
}
