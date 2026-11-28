package com.apple.android.music.typeadapter;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ContentTypeAdapter extends TypeAdapter<Integer> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public Integer read(JsonReader jsonReader) throws IOException {
        TypeAdapterUtil.nextOptionalString(jsonReader);
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Integer num) throws IOException {
        String str;
        int iIntValue = num.intValue();
        if (iIntValue == 14) {
            str = "uploadedVideo";
        } else if (iIntValue == 30) {
            str = "movie";
        } else if (iIntValue == 33) {
            str = "showBrand";
        } else if (iIntValue == 37) {
            str = "socialProfile";
        } else if (iIntValue == 42) {
            str = "uploadedAudio";
        } else if (iIntValue == 26) {
            str = "tvSeason";
        } else if (iIntValue != 27) {
            str = Relationship.ALBUM_RELATIONSHIP_KEY;
            switch (iIntValue) {
                case 1:
                    str = Relationship.SONG_RELATIONSHIP_KEY;
                    break;
                case 2:
                    str = "musicVideo";
                    break;
                case 3:
                case 5:
                    break;
                case 4:
                    str = Relationship.PLAYLIST_RELATIONSHIP_KEY;
                    break;
                case 6:
                    str = "artist";
                    break;
                default:
                    switch (iIntValue) {
                        case 9:
                            str = "radioStation";
                            break;
                        case 10:
                            str = "activity";
                            break;
                        case 11:
                            str = "brand";
                            break;
                        case 12:
                            str = "iTunesBrand";
                            break;
                        default:
                            str = "";
                            break;
                    }
                    break;
            }
        } else {
            str = "tvEpisode";
        }
        if (str.isEmpty()) {
            str = null;
        }
        jsonWriter.value(str);
    }
}
