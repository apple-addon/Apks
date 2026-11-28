package com.apple.android.music.typeadapter;

import com.apple.android.music.model.Offer;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class OffersTypeAdapter extends TypeAdapter<Offer> {
    private static final String EXPECTED_RELEASE_DATE = "expectedReleaseDate";
    private static final String FIELD_NAME_TYPE = "type";
    private static final String VALUE_PREORDER = "preorder";
    private static final String VALUE_SUBSCRIPTION = "subscription";

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public Offer read(JsonReader jsonReader) throws IOException {
        Offer offer = new Offer();
        offer.available = false;
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return offer;
        }
        jsonReader.beginArray();
        long jNextLong = 0;
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (FIELD_NAME_TYPE.equals(strNextName)) {
                    String strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
                    if ("subscription".equals(strNextOptionalString)) {
                        offer.available = true;
                        offer.duration = jNextLong;
                    } else if ("preorder".equals(strNextOptionalString)) {
                        offer.isPrerelease = true;
                    }
                } else if (GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS.equals(strNextName)) {
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        if (jNextLong == 0 || !offer.hasHD) {
                            jsonReader.beginObject();
                            while (jsonReader.hasNext()) {
                                String strNextName2 = jsonReader.nextName();
                                if ("duration".equals(strNextName2)) {
                                    if (JsonToken.NULL == jsonReader.peek()) {
                                        jsonReader.nextNull();
                                    } else {
                                        jNextLong = jsonReader.nextLong();
                                        if (offer.duration == 0) {
                                            offer.duration = jNextLong;
                                        }
                                    }
                                } else if (!GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR.equals(strNextName2)) {
                                    jsonReader.skipValue();
                                } else if (JsonToken.NULL == jsonReader.peek()) {
                                    jsonReader.nextNull();
                                } else {
                                    String strNextString = jsonReader.nextString();
                                    if (strNextString != null && strNextString.toLowerCase().contains("hd")) {
                                        offer.hasHD = true;
                                    }
                                }
                            }
                            jsonReader.endObject();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endArray();
                } else if (EXPECTED_RELEASE_DATE.equals(strNextName)) {
                    offer.expectedReleaseDate = new ReleaseDateTypeAdapter().read(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        }
        jsonReader.endArray();
        return offer;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Offer offer) throws IOException {
        jsonWriter.beginArray();
        if (offer != null && offer.available) {
            jsonWriter.beginObject();
            jsonWriter.name(FIELD_NAME_TYPE).value("subscription");
            jsonWriter.name("duration").value(offer.duration);
            jsonWriter.endObject();
        }
        jsonWriter.endArray();
    }
}
