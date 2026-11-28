package com.apple.android.music.typeadapter;

import com.apple.android.music.model.TvEpisode;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class TvEpisodeSubTypeAdapter extends TypeAdapter<TvEpisode.VideoSubType> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public TvEpisode.VideoSubType read(JsonReader jsonReader) throws IOException {
        TvEpisode.VideoSubType videoSubType = TvEpisode.VideoSubType.NONE;
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        String strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
        if (strNextOptionalString != null) {
            TvEpisode.VideoSubType videoSubType2 = TvEpisode.VideoSubType.TRAILER;
            if (strNextOptionalString.equals(videoSubType2.toString())) {
                return videoSubType2;
            }
            TvEpisode.VideoSubType videoSubType3 = TvEpisode.VideoSubType.EPISODE;
            if (strNextOptionalString.equals(videoSubType3.toString())) {
                return videoSubType3;
            }
            TvEpisode.VideoSubType videoSubType4 = TvEpisode.VideoSubType.EPISODEBONUS;
            if (strNextOptionalString.equals(videoSubType4.toString())) {
                return videoSubType4;
            }
            TvEpisode.VideoSubType videoSubType5 = TvEpisode.VideoSubType.SEASONBONUS;
            if (strNextOptionalString.equals(videoSubType5.toString())) {
                return videoSubType5;
            }
        }
        return videoSubType;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, TvEpisode.VideoSubType videoSubType) throws IOException {
        jsonWriter.value(videoSubType.toString());
    }
}
