package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002.-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B¿\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0002\u0010\u001dJ'\u0010&\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u00152\b\u0010*\u001a\u0004\u0018\u00010)H\u0096\u0002¢\u0006\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/apple/android/music/mediaapi/models/SongPeriodSummaries;", "Lcom/apple/android/music/mediaapi/models/MusicSummaries;", "<init>", "()V", "", "seen0", "", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "keyToUnwrapEntity", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/SongPeriodSummaries;Lek/b;Ldk/e;)V", "write$Self", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class SongPeriodSummaries extends com.apple.android.music.mediaapi.models.MusicSummaries {
    public static final com.apple.android.music.mediaapi.models.SongPeriodSummaries.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/SongPeriodSummaries$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/SongPeriodSummaries;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.SongPeriodSummaries> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.SongPeriodSummaries$$serializer r0 = com.apple.android.music.mediaapi.models.SongPeriodSummaries$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.SongPeriodSummaries$Companion r0 = new com.apple.android.music.mediaapi.models.SongPeriodSummaries$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.SongPeriodSummaries.Companion = r0
            return
    }

    public SongPeriodSummaries() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.SONG_PERIOD_SUMMARIES
            java.lang.String r0 = r0.getType()
            r1.setType(r0)
            java.lang.String r0 = "song"
            r1.setKeyToUnwrapEntity(r0)
            return
    }

    public /* synthetic */ SongPeriodSummaries(int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.internals.Attributes r6, java.util.Map r7, java.util.Map r8, com.apple.android.music.mediaapi.models.internals.Meta r9, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10, java.lang.Boolean r11, java.lang.Boolean r12, java.lang.String r13, java.lang.Integer r14, java.lang.String r15, fk.k0 r16) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.SONG_PERIOD_SUMMARIES
            java.lang.String r1 = r1.getType()
            r0.setType(r1)
            java.lang.String r1 = "song"
            r0.setKeyToUnwrapEntity(r1)
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.SongPeriodSummaries r0, ek.b r1, p088dk.e r2) {
            com.apple.android.music.mediaapi.models.MusicSummaries.write$Self(r0, r1, r2)
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MusicSummaries, com.apple.android.music.mediaapi.models.MediaEntity
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 != r4) goto L3
            goto L64
        L3:
            boolean r0 = r4 instanceof com.apple.android.music.mediaapi.models.SongPeriodSummaries
            r1 = 0
            if (r0 == 0) goto L66
            boolean r0 = super.equals(r4)
            if (r0 == 0) goto L66
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.unwrapEntity()
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L66
            int r0 = r0.length()
            if (r0 != 0) goto L1f
            goto L66
        L1f:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.unwrapEntity()
            java.lang.String r0 = r0.getId()
            com.apple.android.music.mediaapi.models.SongPeriodSummaries r4 = (com.apple.android.music.mediaapi.models.SongPeriodSummaries) r4
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r4.unwrapEntity()
            java.lang.String r2 = r2.getId()
            boolean r0 = Gj.w.y(r0, r2, r1)
            if (r0 == 0) goto L66
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.unwrapEntity()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r3.getLibraryAttributes()
            r0 = 0
            if (r3 == 0) goto L4b
            int r3 = r3.getLikeState()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L4c
        L4b:
            r3 = r0
        L4c:
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.unwrapEntity()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r4.getLibraryAttributes()
            if (r4 == 0) goto L5e
            int r4 = r4.getLikeState()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
        L5e:
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto L66
        L64:
            r3 = 1
            return r3
        L66:
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MusicSummaries, com.apple.android.music.mediaapi.models.MediaEntity
    public int hashCode() {
            r2 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.unwrapEntity()
            int r2 = super.hashCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r1 = r0.getId()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            if (r0 == 0) goto L1f
            int r0 = r0.getLikeState()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L20
        L1f:
            r0 = 0
        L20:
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r1, r0}
            int r2 = java.util.Objects.hash(r2)
            return r2
    }
}
