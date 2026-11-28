package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 02\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bµ\u0001\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0002\u0010\u001cJ'\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010&J#\u0010+\u001a\u0004\u0018\u00010*2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010)\u001a\u00020\u0015H\u0016¢\u0006\u0004\b+\u0010,J\u0011\u0010-\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b/\u0010.¨\u00061"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Editorial;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "", "seen0", "", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/Editorial;Lek/b;Ldk/e;)V", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getSubtitle", "()Ljava/lang/String;", "getDescription", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public abstract class Editorial extends com.apple.android.music.mediaapi.models.MediaEntity {
    private static final p020ai.k<p044bk.c<java.lang.Object>> $cachedSerializer$delegate = null;
    public static final com.apple.android.music.mediaapi.models.Editorial.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Editorial$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Editorial;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        private final /* synthetic */ p044bk.c get$cachedSerializer() {
                r0 = this;
                ai.k r0 = com.apple.android.music.mediaapi.models.Editorial.access$get$cachedSerializer$delegate$cp()
                java.lang.Object r0 = r0.getValue()
                bk.c r0 = (p044bk.c) r0
                return r0
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.Editorial> serializer() {
                r0 = this;
                bk.c r0 = r0.get$cachedSerializer()
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.Editorial$Companion r0 = new com.apple.android.music.mediaapi.models.Editorial$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Editorial.Companion = r0
            ai.m r0 = p020ai.m.PUBLICATION
            Sa.g r1 = new Sa.g
            r2 = 2
            r1.<init>(r2)
            ai.k r0 = p020ai.l.a(r0, r1)
            com.apple.android.music.mediaapi.models.Editorial.$cachedSerializer$delegate = r0
            return
    }

    public Editorial() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Editorial(int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.internals.Attributes r6, java.util.Map r7, java.util.Map r8, com.apple.android.music.mediaapi.models.internals.Meta r9, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10, java.lang.Boolean r11, java.lang.Boolean r12, java.lang.String r13, java.lang.Integer r14, fk.k0 r15) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    private static final p044bk.c _init_$_anonymous_() {
            bk.f r0 = new bk.f
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.Editorial> r2 = com.apple.android.music.mediaapi.models.Editorial.class
            vi.d r1 = r1.b(r2)
            r2 = 0
            java.lang.annotation.Annotation[] r2 = new java.lang.annotation.Annotation[r2]
            r0.<init>(r1, r2)
            return r0
    }

    public static final /* synthetic */ p020ai.k access$get$cachedSerializer$delegate$cp() {
            ai.k<bk.c<java.lang.Object>> r0 = com.apple.android.music.mediaapi.models.Editorial.$cachedSerializer$delegate
            return r0
    }

    public static /* synthetic */ p044bk.c b() {
            bk.c r0 = _init_$_anonymous_()
            return r0
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.mediaapi.models.Editorial r0, ek.b r1, p088dk.e r2) {
            com.apple.android.music.mediaapi.models.MediaEntity.write$Self(r0, r1, r2)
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

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getSubtitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r1, boolean r2) {
            r0 = this;
            r0 = 0
            return r0
    }
}
