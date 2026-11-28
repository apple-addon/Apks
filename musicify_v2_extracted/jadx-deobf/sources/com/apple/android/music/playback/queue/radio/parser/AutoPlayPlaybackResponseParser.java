package com.apple.android.music.playback.queue.radio.parser;

import com.apple.android.music.mediaapi.models.AutoPlay;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.model.MediaEntityToStoreMediaItemExtensionKt;
import com.apple.android.music.playback.model.RadioMediaItem;
import com.apple.android.music.playback.model.StoreMediaItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p134G4.C1505A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u001e\u001a\u0002H\u001dH\u0016¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001e\u001a\u00020!H\u0002J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001e\u001a\u00020#H\u0002R.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00070\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006%"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;", "Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;", "<init>", "()V", "trackInfoById", "", "", "", "getTrackInfoById", "()Ljava/util/Map;", "setTrackInfoById", "(Ljava/util/Map;)V", "stationId", "getStationId", "()Ljava/lang/String;", "setStationId", "(Ljava/lang/String;)V", "stationHash", "getStationHash", "setStationHash", "streamItem", "Lcom/apple/android/music/playback/model/RadioMediaItem;", "getStreamItem", "()Lcom/apple/android/music/playback/model/RadioMediaItem;", "setStreamItem", "(Lcom/apple/android/music/playback/model/RadioMediaItem;)V", "parseTracksResponse", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "T", "response", "(Ljava/lang/Object;)Ljava/util/List;", "parseTracksMediaApiResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "parseTracksMediaApiAutoPlayResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AutoPlayPlaybackResponseParser implements ResponseParser {
    private static final String TAG = "AutoPlayPlaybackResponseParser";
    private String stationHash;
    private String stationId;
    private RadioMediaItem streamItem;
    private Map<String, Map<?, ?>> trackInfoById = new LinkedHashMap();

    private final List<StoreMediaItem> parseTracksMediaApiAutoPlayResponse(MediaApiAutoPlayResponse response) {
        MediaEntity[] tracks;
        MediaEntity station;
        Attributes attributes;
        PlayParams playParams;
        AutoPlay autoPlayResponse = response.getAutoPlayResponse();
        if (autoPlayResponse != null) {
            autoPlayResponse.getTracks();
        }
        AutoPlay autoPlayResponse2 = response.getAutoPlayResponse();
        if (autoPlayResponse2 != null && (station = autoPlayResponse2.getStation()) != null && (attributes = station.getAttributes()) != null && (playParams = attributes.getPlayParams()) != null) {
            playParams.getStationHash();
            playParams.getId();
            setStationHash(playParams.getStationHash());
            setStationId(playParams.getId());
        }
        ArrayList arrayList = new ArrayList();
        AutoPlay autoPlayResponse3 = response.getAutoPlayResponse();
        if (autoPlayResponse3 != null && (tracks = autoPlayResponse3.getTracks()) != null) {
            for (MediaEntity mediaEntity : tracks) {
                arrayList.add(MediaEntityToStoreMediaItemExtensionKt.toStoreMediaItem(mediaEntity));
            }
        }
        arrayList.size();
        return arrayList;
    }

    private final List<StoreMediaItem> parseTracksMediaApiResponse(MediaApiResponse response) {
        ArrayList arrayList = new ArrayList();
        MediaEntity[] data = response.getData();
        if (data != null) {
            for (MediaEntity mediaEntity : data) {
                arrayList.add(MediaEntityToStoreMediaItemExtensionKt.toStoreMediaItem(mediaEntity));
            }
        }
        return arrayList;
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public String getStationHash() {
        return this.stationHash;
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public String getStationId() {
        return this.stationId;
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public RadioMediaItem getStreamItem() {
        return this.streamItem;
    }

    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public Map<String, Map<?, ?>> getTrackInfoById() {
        return this.trackInfoById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.playback.queue.radio.parser.ResponseParser
    public <T> List<StoreMediaItem> parseTracksResponse(T response) throws IOException, IllegalArgumentException {
        if (response instanceof MediaApiResponse) {
            return parseTracksMediaApiResponse((MediaApiResponse) response);
        }
        if (response instanceof MediaApiAutoPlayResponse) {
            return parseTracksMediaApiAutoPlayResponse((MediaApiAutoPlayResponse) response);
        }
        throw new IllegalArgumentException(C1505A.m2595b(response, "AutoPlayPlaybackResponseParser::parseTracksResponse invalid response type "));
    }

    public void setStationHash(String str) {
        this.stationHash = str;
    }

    public void setStationId(String str) {
        this.stationId = str;
    }

    public void setStreamItem(RadioMediaItem radioMediaItem) {
        this.streamItem = radioMediaItem;
    }

    public void setTrackInfoById(Map<String, Map<?, ?>> map) {
        C19981l.m26525g(map, "<set-?>");
        this.trackInfoById = map;
    }
}
