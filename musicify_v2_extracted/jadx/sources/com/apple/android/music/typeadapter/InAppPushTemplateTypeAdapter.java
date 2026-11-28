package com.apple.android.music.typeadapter;

import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.model.notifications.CommandPayload;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.TemplateParameters;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class InAppPushTemplateTypeAdapter extends TypeAdapter<CommandPayload> {
    private static final String TAG = "InAppPushTemplateTypeAdapter";

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, CommandPayload commandPayload) throws IOException {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public CommandPayload read(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        CommandPayload commandPayload = new CommandPayload();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("messageType") || strNextName.equals("type")) {
                commandPayload.setMessageType(CommandPayload.InAppMessageType.getEnum(jsonReader.nextString()));
            } else if (strNextName.equals("priority")) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.skipValue();
                    commandPayload.setPriority(-1);
                } else {
                    commandPayload.setPriority(jsonReader.nextInt());
                }
            } else if (strNextName.equals(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_STARTS_AT)) {
                commandPayload.setNotBefore(jsonReader.nextLong());
            } else if (strNextName.equals(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_EXPIRES_AT)) {
                commandPayload.setNotAfter(jsonReader.nextLong());
            } else if (strNextName.equals("maxUsage")) {
                commandPayload.setMaxUsage(jsonReader.nextInt());
            } else if (strNextName.equals(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TEMPLATE)) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS)) {
                        jsonReader.beginArray();
                        TemplateParameters templateParameters = new TemplateParameters();
                        while (jsonReader.hasNext()) {
                            jsonReader.beginObject();
                            jsonReader.nextName();
                            String strNextString = jsonReader.nextString();
                            if (strNextString.equals("actionType")) {
                                jsonReader.nextName();
                                templateParameters.setActionType(jsonReader.nextString());
                            } else if (strNextString.equals(SearchEvent.SEARCH_URL)) {
                                jsonReader.nextName();
                                templateParameters.setActionUrl(jsonReader.nextString());
                            } else if (strNextString.equals(TtmlNode.TAG_STYLE)) {
                                jsonReader.nextName();
                                templateParameters.setDisplayStyle(TemplateParameters.DisplayStyle.getEnum(jsonReader.nextString()));
                            } else if (strNextString.equals("type")) {
                                jsonReader.nextName();
                                templateParameters.setType(jsonReader.nextString());
                            } else if (strNextString.equals(MimeTypes.BASE_TYPE_TEXT)) {
                                jsonReader.nextName();
                                templateParameters.setText(jsonReader.nextString());
                            } else if (strNextString.equals("compactText")) {
                                jsonReader.nextName();
                                templateParameters.setCompactText(jsonReader.nextString());
                            } else {
                                jsonReader.nextName();
                                jsonReader.skipValue();
                            }
                            jsonReader.endObject();
                        }
                        commandPayload.setParameters(templateParameters);
                        jsonReader.endArray();
                    } else if (strNextName2.equals("url")) {
                        jsonReader.skipValue();
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return commandPayload;
    }
}
