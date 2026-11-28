package com.apple.android.music.mediaapi.models.anthem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0017\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019¨\u0006!"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;", "", "", "catalogId", "libraryId", "itemUUID", "positionUUID", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getCatalogId", "()Ljava/lang/String;", "getLibraryId", "getLibraryId$annotations", "()V", "getItemUUID", "getPositionUUID", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class AnthemTrack {
    public static final com.apple.android.music.mediaapi.models.anthem.AnthemTrack.Companion Companion = null;
    private final java.lang.String catalogId;
    private final java.lang.String itemUUID;
    private final java.lang.String libraryId;
    private final java.lang.String positionUUID;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.anthem.AnthemTrack> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.anthem.AnthemTrack$$serializer r0 = com.apple.android.music.mediaapi.models.anthem.AnthemTrack$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.anthem.AnthemTrack$Companion r0 = new com.apple.android.music.mediaapi.models.anthem.AnthemTrack$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.anthem.AnthemTrack.Companion = r0
            return
    }

    public /* synthetic */ AnthemTrack(int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, fk.k0 r8) {
            r2 = this;
            r8 = r3 & 13
            r0 = 0
            r1 = 13
            if (r1 != r8) goto L1a
            r2.<init>()
            r2.catalogId = r4
            r3 = r3 & 2
            if (r3 != 0) goto L13
            r2.libraryId = r0
            goto L15
        L13:
            r2.libraryId = r5
        L15:
            r2.itemUUID = r6
            r2.positionUUID = r7
            return
        L1a:
            com.apple.android.music.mediaapi.models.anthem.AnthemTrack$$serializer r2 = com.apple.android.music.mediaapi.models.anthem.AnthemTrack$$serializer.INSTANCE
            dk.e r2 = r2.getDescriptor()
            Ji.e.h(r3, r1, r2)
            throw r0
    }

    public AnthemTrack(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "catalogId"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.catalogId = r2
            r1.libraryId = r3
            r1.itemUUID = r4
            r1.positionUUID = r5
            return
    }

    public /* synthetic */ AnthemTrack(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r0 = this;
            r5 = r5 & 2
            if (r5 == 0) goto L5
            r2 = 0
        L5:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void getLibraryId$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.anthem.AnthemTrack r3, ek.b r4, p088dk.e r5) {
            java.lang.String r0 = r3.catalogId
            r1 = 0
            r4.w0(r5, r1, r0)
            java.lang.String r0 = r3.libraryId
            if (r0 == 0) goto L10
            fk.o0 r1 = fk.o0.f58340a
            r2 = 1
            r4.Z(r5, r2, r1, r0)
        L10:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.itemUUID
            r2 = 2
            r4.Z(r5, r2, r0, r1)
            java.lang.String r3 = r3.positionUUID
            r1 = 3
            r4.Z(r5, r1, r0, r3)
            return
    }

    public final java.lang.String getCatalogId() {
            r0 = this;
            java.lang.String r0 = r0.catalogId
            return r0
    }

    public final java.lang.String getItemUUID() {
            r0 = this;
            java.lang.String r0 = r0.itemUUID
            return r0
    }

    public final java.lang.String getLibraryId() {
            r0 = this;
            java.lang.String r0 = r0.libraryId
            return r0
    }

    public final java.lang.String getPositionUUID() {
            r0 = this;
            java.lang.String r0 = r0.positionUUID
            return r0
    }
}
