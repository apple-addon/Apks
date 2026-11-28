package com.apple.android.music.mediaapi.repository;

import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p044bk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;", "", "<init>", "()V", "suggestedEntities", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getSuggestedEntities$annotations", "getSuggestedEntities", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h(with = MediaApiSuggestedEntitiesResponseSerializer.class)
public final class MediaApiSuggestedEntitiesResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final MediaApiResponse suggestedEntities;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSuggestedEntitiesResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final p044bk.c<MediaApiSuggestedEntitiesResponse> serializer() {
            return MediaApiSuggestedEntitiesResponseSerializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public final MediaApiResponse getSuggestedEntities() {
        return this.suggestedEntities;
    }

    public static /* synthetic */ void getSuggestedEntities$annotations() {
    }
}
