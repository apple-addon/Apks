package com.apple.android.music.typeadapter;

import com.apple.android.music.model.Link;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.google.firebase.messaging.Constants;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class GenreLinkTypeAdapter extends TypeAdapter<Link> {
    private Link readLink(JsonReader jsonReader) throws IOException {
        String strNextOptionalString = null;
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        Link link = new Link();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("genreId".equals(strNextName) || "id".equals(strNextName)) {
                link.setId(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if (Constants.ScionAnalytics.PARAM_LABEL.equals(strNextName) || "parentCategoryLabel".equals(strNextName)) {
                link.setLabel(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("url".equals(strNextName)) {
                link.setUrl(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if (InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TARGET.equals(strNextName)) {
                strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
            } else if ("name".equals(strNextName)) {
                link.setTitle(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else if ("children".equals(strNextName)) {
                link.setChildren(new GenresLinksTypeAdapter().read(jsonReader));
            } else if ("path".equals(strNextName)) {
                link.setPath(TypeAdapterUtil.nextOptionalString(jsonReader));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (strNextOptionalString != null) {
            link.setExternal("external".equals(strNextOptionalString));
        }
        return link;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Link link) throws IOException {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public Link read(JsonReader jsonReader) throws IOException {
        if (JsonToken.NULL != jsonReader.peek()) {
            return readLink(jsonReader);
        }
        jsonReader.nextNull();
        return null;
    }
}
