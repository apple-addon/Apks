package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;", "", "<init>", "()V", "suggestedEntities", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getSuggestedEntities$annotations", "getSuggestedEntities", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h(with = com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponseSerializer.class)
public final class MediaApiSuggestedEntitiesResponse {
    public static final com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse.Companion Companion = null;
    private final com.apple.android.music.mediaapi.repository.MediaApiResponse suggestedEntities;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponseSerializer r0 = com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponseSerializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse$Companion r0 = new com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse.Companion = r0
            return
    }

    public MediaApiSuggestedEntitiesResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void getSuggestedEntities$annotations() {
            return
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiResponse getSuggestedEntities() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r0.suggestedEntities
            return r0
    }
}
