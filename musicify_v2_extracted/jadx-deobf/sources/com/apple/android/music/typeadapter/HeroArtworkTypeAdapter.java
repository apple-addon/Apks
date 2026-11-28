package com.apple.android.music.typeadapter;

import com.apple.android.music.model.Artwork;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class HeroArtworkTypeAdapter extends TypeAdapter<Artwork> {
    private final ArtworkUrlTypeAdapter artworkUrlTypeAdapter = new ArtworkUrlTypeAdapter();

    private Artwork parseArtwork(JsonReader jsonReader, Artwork artwork) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if ("artwork".equals(jsonReader.nextName())) {
                artwork.setUrl(this.artworkUrlTypeAdapter.read(jsonReader));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return artwork;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public Artwork read(JsonReader jsonReader) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return new Artwork();
        }
        Artwork artwork = new Artwork();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equals(jsonReader.nextName())) {
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        parseArtwork(jsonReader, artwork);
                    }
                    jsonReader.endArray();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        }
        jsonReader.endArray();
        return artwork;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Artwork artwork) throws IOException {
        jsonWriter.beginObject();
        this.artworkUrlTypeAdapter.write(jsonWriter, artwork.url);
        jsonWriter.endObject();
    }
}
