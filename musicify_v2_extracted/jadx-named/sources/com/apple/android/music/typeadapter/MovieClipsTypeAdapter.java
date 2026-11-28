package com.apple.android.music.typeadapter;

import android.webkit.MimeTypeMap;
import com.apple.android.music.model.Trailer;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p163Hd.C1938a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class MovieClipsTypeAdapter extends TypeAdapter<List<List<Trailer>>> {
    private ArtworkUrlTypeAdapter artworkUrlTypeAdapter = new ArtworkUrlTypeAdapter();

    private static List<Trailer> parseClipAssets(JsonReader jsonReader) throws IOException {
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            Trailer trailer = new Trailer();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR.equals(strNextName)) {
                    trailer.flavor = jsonReader.nextString();
                } else if ("url".equals(strNextName)) {
                    trailer.setAssetUrl(jsonReader.nextString());
                } else if ("duration".equals(strNextName)) {
                    trailer.setPlaybackDuration(jsonReader.nextInt());
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            if (!"mov".equals(MimeTypeMap.getFileExtensionFromUrl(trailer.getAssetUrl()))) {
                arrayListM3234d.add(trailer);
            }
        }
        jsonReader.endArray();
        return arrayListM3234d;
    }

    private List<Trailer> parseMovieClipObject(JsonReader jsonReader) throws IOException {
        List<Trailer> arrayList = new ArrayList<>();
        jsonReader.beginObject();
        String strNextString = null;
        String str = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("title".equals(strNextName)) {
                strNextString = jsonReader.nextString();
            } else if ("previewArtwork".equals(strNextName)) {
                str = this.artworkUrlTypeAdapter.read(jsonReader);
            } else if ("clipAssets".equals(strNextName)) {
                arrayList = parseClipAssets(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        for (Trailer trailer : arrayList) {
            trailer.setTitle(strNextString);
            trailer.setImageUrl(str);
        }
        return arrayList;
    }

    @Override // com.google.gson.TypeAdapter
    public List<List<Trailer>> read(JsonReader jsonReader) throws IOException {
        ArrayList arrayListM3234d = C1938a.m3234d(jsonReader);
        while (jsonReader.hasNext()) {
            if (JsonToken.BEGIN_OBJECT == jsonReader.peek()) {
                arrayListM3234d.add(parseMovieClipObject(jsonReader));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        return arrayListM3234d;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, List<List<Trailer>> list) throws IOException {
    }
}
