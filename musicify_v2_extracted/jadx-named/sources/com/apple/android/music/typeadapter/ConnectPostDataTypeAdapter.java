package com.apple.android.music.typeadapter;

import com.apple.android.music.model.ConnectPost;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ConnectPostDataTypeAdapter extends TypeAdapter<ConnectPost[]> {
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, ConnectPost[] connectPostArr) throws IOException {
    }

    @Override // com.google.gson.TypeAdapter
    public ConnectPost[] read(JsonReader jsonReader) throws IOException {
        return new ConnectPost[0];
    }
}
