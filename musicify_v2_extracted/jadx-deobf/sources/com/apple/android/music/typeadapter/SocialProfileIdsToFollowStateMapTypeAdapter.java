package com.apple.android.music.typeadapter;

import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Map;
import p108F.C1199a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SocialProfileIdsToFollowStateMapTypeAdapter extends TypeAdapter<Map<String, SocialProfileStatus>> {
    @Override // com.google.gson.TypeAdapter
    public Map<String, SocialProfileStatus> read(JsonReader jsonReader) throws IOException {
        jsonReader.beginArray();
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.nextNull();
            return null;
        }
        C1199a c1199a = new C1199a();
        SocialProfileFollowStatusTypeAdapter socialProfileFollowStatusTypeAdapter = new SocialProfileFollowStatusTypeAdapter();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            String strNextOptionalString = null;
            SocialProfileStatus socialProfileStatus = null;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (strNextName.equals("id")) {
                    strNextOptionalString = TypeAdapterUtil.nextOptionalString(jsonReader);
                } else if (strNextName.equals(SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE)) {
                    socialProfileStatus = socialProfileFollowStatusTypeAdapter.read(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            if (strNextOptionalString != null && socialProfileStatus != null) {
                c1199a.put(strNextOptionalString, socialProfileStatus);
            }
        }
        jsonReader.endArray();
        return c1199a;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Map<String, SocialProfileStatus> map) throws IOException {
        jsonWriter.beginObject();
        jsonWriter.endObject();
    }
}
