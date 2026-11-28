package com.apple.android.music.typeadapter;

import com.apple.android.music.model.ContentRating;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ContentRatingsTypeAdapter extends TypeAdapter<ContentRating> {
    private static final String FIELD_NAME_NAME = "name";
    private static final String FIELD_NAME_RANK = "rank";
    private static final String FIELD_NAME_RIAA = "riaa";
    private static final String FIELD_NAME_VALUE = "value";
    private static final String VALUE_EXPLICIT = "Explicit";

    private ContentRating parseRatingObject(JsonReader jsonReader) throws IOException {
        ContentRating contentRating = new ContentRating();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("name".equals(strNextName)) {
                contentRating.setName(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if (FIELD_NAME_VALUE.equals(strNextName)) {
                String strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
                if (strNextOptionalString != null) {
                    contentRating.setValue(Integer.valueOf((int) Float.parseFloat(strNextOptionalString)));
                }
            } else if (FIELD_NAME_RANK.equals(strNextName)) {
                String strNextOptionalString2 = TypeAdapterUtil.nextOptionalString(jsonReader);
                if (strNextOptionalString2 != null) {
                    contentRating.setRank(Integer.valueOf((int) Float.parseFloat(strNextOptionalString2)));
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return contentRating;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public ContentRating read(JsonReader jsonReader) throws IOException {
        ContentRating contentRating = new ContentRating();
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            ContentRating ratingObject = parseRatingObject(jsonReader);
            ratingObject.setRatingType(strNextName);
            if ("riaa".equals(strNextName)) {
                ratingObject.setExplicit((VALUE_EXPLICIT.equals(ratingObject.getName()) ? Boolean.TRUE : Boolean.FALSE).booleanValue());
            } else {
                ratingObject.setExplicit(ratingObject.getValue().intValue() >= 500);
            }
            contentRating = ratingObject;
        }
        jsonReader.endObject();
        return contentRating;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, ContentRating contentRating) throws IOException {
        jsonWriter.beginObject();
        if (contentRating.getRatingType() != null) {
            jsonWriter.name(contentRating.getRatingType());
            jsonWriter.beginObject();
            jsonWriter.name("name").value(contentRating.getName());
            jsonWriter.name(FIELD_NAME_VALUE).value(contentRating.getValue());
            jsonWriter.endObject();
        }
        jsonWriter.endObject();
    }
}
