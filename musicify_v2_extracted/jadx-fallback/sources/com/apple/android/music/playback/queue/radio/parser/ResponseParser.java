package com.apple.android.music.playback.queue.radio.parser;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\"\u0004\b\u0000\u0010\u00142\u0006\u0010\u0015\u001a\u0002H\u0014H&¢\u0006\u0002\u0010\u0016R&\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u0004\u0018\u00010\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;", "", "trackInfoById", "", "", "", "getTrackInfoById", "()Ljava/util/Map;", "stationId", "getStationId", "()Ljava/lang/String;", "stationHash", "getStationHash", "streamItem", "Lcom/apple/android/music/playback/model/RadioMediaItem;", "getStreamItem", "()Lcom/apple/android/music/playback/model/RadioMediaItem;", "parseTracksResponse", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "T", "response", "(Ljava/lang/Object;)Ljava/util/List;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ResponseParser {
    java.lang.String getStationHash();

    java.lang.String getStationId();

    com.apple.android.music.playback.model.RadioMediaItem getStreamItem();

    java.util.Map<java.lang.String, java.util.Map<?, ?>> getTrackInfoById();

    <T> java.util.List<com.apple.android.music.playback.model.StoreMediaItem> parseTracksResponse(T r1) throws java.io.IOException, java.lang.IllegalArgumentException;
}
