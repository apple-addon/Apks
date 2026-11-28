package com.apple.android.music.storeapi.model.content;

import ai.C8537n;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0001\"\u0004\b\u0000\u0010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/apple/android/music/storeapi/model/content/ContentItem;", "gson", "Lcom/google/gson/Gson;", "factory", "Lcom/google/gson/TypeAdapterFactory;", "<init>", "(Lcom/google/gson/Gson;Lcom/google/gson/TypeAdapterFactory;)V", "write", "", "out", "Lcom/google/gson/stream/JsonWriter;", "value", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "getDelegateAdapter", "T", "clazz", "Ljava/lang/Class;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final class ContentItemTypeAdapter extends TypeAdapter<ContentItem> {
    private final TypeAdapterFactory factory;
    private final Gson gson;

    public ContentItemTypeAdapter(Gson gson, TypeAdapterFactory factory) {
        C19981l.m26525g(gson, "gson");
        C19981l.m26525g(factory, "factory");
        this.gson = gson;
        this.factory = factory;
    }

    private final <T> TypeAdapter<T> getDelegateAdapter(Class<T> clazz) {
        TypeAdapter<T> delegateAdapter = this.gson.getDelegateAdapter(this.factory, TypeToken.get((Class) clazz));
        C19981l.m26524f(delegateAdapter, "getDelegateAdapter(...)");
        return delegateAdapter;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.gson.TypeAdapter
    public ContentItem read(JsonReader reader) {
        C19981l.m26525g(reader, "reader");
        JsonObject jsonObject = (JsonObject) this.gson.getAdapter(JsonObject.class).read(reader);
        if (jsonObject == null) {
            return null;
        }
        JsonElement jsonElement = jsonObject.get("kind");
        String asString = jsonElement != null ? jsonElement.getAsString() : null;
        if (asString != null) {
            switch (asString.hashCode()) {
                case -1826142852:
                    if (asString.equals("socialProfile")) {
                        return (ContentItem) getDelegateAdapter(SocialProfileItem.class).fromJsonTree(jsonObject);
                    }
                    break;
                case 92896879:
                    if (asString.equals(Relationship.ALBUM_RELATIONSHIP_KEY)) {
                        return (ContentItem) getDelegateAdapter(AlbumItem.class).fromJsonTree(jsonObject);
                    }
                    break;
                case 290202809:
                    if (asString.equals("radioStation")) {
                        return (ContentItem) getDelegateAdapter(RadioStationItem.class).fromJsonTree(jsonObject);
                    }
                    break;
                case 1879474642:
                    if (asString.equals(Relationship.PLAYLIST_RELATIONSHIP_KEY)) {
                        return (ContentItem) getDelegateAdapter(PlaylistItem.class).fromJsonTree(jsonObject);
                    }
                    break;
            }
        }
        return (ContentItem) getDelegateAdapter(UnknownContentItem.class).fromJsonTree(jsonObject);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter out, ContentItem value) throws IOException {
        C19981l.m26525g(out, "out");
        if (value instanceof PlaylistItem) {
            getDelegateAdapter(PlaylistItem.class).write(out, value);
            return;
        }
        if (value instanceof SocialProfileItem) {
            getDelegateAdapter(SocialProfileItem.class).write(out, value);
            return;
        }
        if (value instanceof AlbumItem) {
            getDelegateAdapter(AlbumItem.class).write(out, value);
            return;
        }
        if (value instanceof RadioStationItem) {
            getDelegateAdapter(RadioStationItem.class).write(out, value);
        } else if (value instanceof UnknownContentItem) {
            getDelegateAdapter(UnknownContentItem.class).write(out, value);
        } else {
            if (value != null) {
                throw new C8537n();
            }
            out.nullValue();
        }
    }
}
