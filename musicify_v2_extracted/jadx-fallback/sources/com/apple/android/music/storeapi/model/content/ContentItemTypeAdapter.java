package com.apple.android.music.storeapi.model.content;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0001\"\u0004\b\u0000\u0010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/apple/android/music/storeapi/model/content/ContentItem;", "gson", "Lcom/google/gson/Gson;", "factory", "Lcom/google/gson/TypeAdapterFactory;", "<init>", "(Lcom/google/gson/Gson;Lcom/google/gson/TypeAdapterFactory;)V", "write", "", "out", "Lcom/google/gson/stream/JsonWriter;", "value", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "getDelegateAdapter", "T", "clazz", "Ljava/lang/Class;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ContentItemTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.storeapi.model.content.ContentItem> {
    private final com.google.gson.TypeAdapterFactory factory;
    private final com.google.gson.Gson gson;

    public ContentItemTypeAdapter(com.google.gson.Gson r2, com.google.gson.TypeAdapterFactory r3) {
            r1 = this;
            java.lang.String r0 = "gson"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "factory"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.gson = r2
            r1.factory = r3
            return
    }

    private final <T> com.google.gson.TypeAdapter<T> getDelegateAdapter(java.lang.Class<T> r2) {
            r1 = this;
            com.google.gson.Gson r0 = r1.gson
            com.google.gson.TypeAdapterFactory r1 = r1.factory
            com.google.gson.reflect.TypeToken r2 = com.google.gson.reflect.TypeToken.get(r2)
            com.google.gson.TypeAdapter r1 = r0.getDelegateAdapter(r1, r2)
            java.lang.String r2 = "getDelegateAdapter(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.storeapi.model.content.ContentItem read(com.google.gson.stream.JsonReader r3) {
            r2 = this;
            java.lang.String r0 = "reader"
            kotlin.jvm.internal.l.g(r3, r0)
            com.google.gson.Gson r0 = r2.gson
            java.lang.Class<com.google.gson.JsonObject> r1 = com.google.gson.JsonObject.class
            com.google.gson.TypeAdapter r0 = r0.getAdapter(r1)
            java.lang.Object r3 = r0.read(r3)
            com.google.gson.JsonObject r3 = (com.google.gson.JsonObject) r3
            r0 = 0
            if (r3 != 0) goto L17
            return r0
        L17:
            java.lang.String r1 = "kind"
            com.google.gson.JsonElement r1 = r3.get(r1)
            if (r1 == 0) goto L23
            java.lang.String r0 = r1.getAsString()
        L23:
            if (r0 == 0) goto L85
            int r1 = r0.hashCode()
            switch(r1) {
                case -1826142852: goto L6f;
                case 92896879: goto L59;
                case 290202809: goto L43;
                case 1879474642: goto L2d;
                default: goto L2c;
            }
        L2c:
            goto L85
        L2d:
            java.lang.String r1 = "playlist"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L36
            goto L85
        L36:
            java.lang.Class<com.apple.android.music.storeapi.model.content.PlaylistItem> r0 = com.apple.android.music.storeapi.model.content.PlaylistItem.class
            com.google.gson.TypeAdapter r2 = r2.getDelegateAdapter(r0)
            java.lang.Object r2 = r2.fromJsonTree(r3)
            com.apple.android.music.storeapi.model.content.ContentItem r2 = (com.apple.android.music.storeapi.model.content.ContentItem) r2
            return r2
        L43:
            java.lang.String r1 = "radioStation"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4c
            goto L85
        L4c:
            java.lang.Class<com.apple.android.music.storeapi.model.content.RadioStationItem> r0 = com.apple.android.music.storeapi.model.content.RadioStationItem.class
            com.google.gson.TypeAdapter r2 = r2.getDelegateAdapter(r0)
            java.lang.Object r2 = r2.fromJsonTree(r3)
            com.apple.android.music.storeapi.model.content.ContentItem r2 = (com.apple.android.music.storeapi.model.content.ContentItem) r2
            return r2
        L59:
            java.lang.String r1 = "album"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L62
            goto L85
        L62:
            java.lang.Class<com.apple.android.music.storeapi.model.content.AlbumItem> r0 = com.apple.android.music.storeapi.model.content.AlbumItem.class
            com.google.gson.TypeAdapter r2 = r2.getDelegateAdapter(r0)
            java.lang.Object r2 = r2.fromJsonTree(r3)
            com.apple.android.music.storeapi.model.content.ContentItem r2 = (com.apple.android.music.storeapi.model.content.ContentItem) r2
            return r2
        L6f:
            java.lang.String r1 = "socialProfile"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L78
            goto L85
        L78:
            java.lang.Class<com.apple.android.music.storeapi.model.content.SocialProfileItem> r0 = com.apple.android.music.storeapi.model.content.SocialProfileItem.class
            com.google.gson.TypeAdapter r2 = r2.getDelegateAdapter(r0)
            java.lang.Object r2 = r2.fromJsonTree(r3)
            com.apple.android.music.storeapi.model.content.ContentItem r2 = (com.apple.android.music.storeapi.model.content.ContentItem) r2
            return r2
        L85:
            java.lang.Class<com.apple.android.music.storeapi.model.content.UnknownContentItem> r0 = com.apple.android.music.storeapi.model.content.UnknownContentItem.class
            com.google.gson.TypeAdapter r2 = r2.getDelegateAdapter(r0)
            java.lang.Object r2 = r2.fromJsonTree(r3)
            com.apple.android.music.storeapi.model.content.ContentItem r2 = (com.apple.android.music.storeapi.model.content.ContentItem) r2
            return r2
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.storeapi.model.content.ContentItem read(com.google.gson.stream.JsonReader r1) {
            r0 = this;
            com.apple.android.music.storeapi.model.content.ContentItem r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r2, com.apple.android.music.storeapi.model.content.ContentItem r3) {
            r1 = this;
            java.lang.String r0 = "out"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r3 instanceof com.apple.android.music.storeapi.model.content.PlaylistItem
            if (r0 == 0) goto L13
            java.lang.Class<com.apple.android.music.storeapi.model.content.PlaylistItem> r0 = com.apple.android.music.storeapi.model.content.PlaylistItem.class
            com.google.gson.TypeAdapter r1 = r1.getDelegateAdapter(r0)
            r1.write(r2, r3)
            return
        L13:
            boolean r0 = r3 instanceof com.apple.android.music.storeapi.model.content.SocialProfileItem
            if (r0 == 0) goto L21
            java.lang.Class<com.apple.android.music.storeapi.model.content.SocialProfileItem> r0 = com.apple.android.music.storeapi.model.content.SocialProfileItem.class
            com.google.gson.TypeAdapter r1 = r1.getDelegateAdapter(r0)
            r1.write(r2, r3)
            return
        L21:
            boolean r0 = r3 instanceof com.apple.android.music.storeapi.model.content.AlbumItem
            if (r0 == 0) goto L2f
            java.lang.Class<com.apple.android.music.storeapi.model.content.AlbumItem> r0 = com.apple.android.music.storeapi.model.content.AlbumItem.class
            com.google.gson.TypeAdapter r1 = r1.getDelegateAdapter(r0)
            r1.write(r2, r3)
            return
        L2f:
            boolean r0 = r3 instanceof com.apple.android.music.storeapi.model.content.RadioStationItem
            if (r0 == 0) goto L3d
            java.lang.Class<com.apple.android.music.storeapi.model.content.RadioStationItem> r0 = com.apple.android.music.storeapi.model.content.RadioStationItem.class
            com.google.gson.TypeAdapter r1 = r1.getDelegateAdapter(r0)
            r1.write(r2, r3)
            return
        L3d:
            boolean r0 = r3 instanceof com.apple.android.music.storeapi.model.content.UnknownContentItem
            if (r0 == 0) goto L4b
            java.lang.Class<com.apple.android.music.storeapi.model.content.UnknownContentItem> r0 = com.apple.android.music.storeapi.model.content.UnknownContentItem.class
            com.google.gson.TypeAdapter r1 = r1.getDelegateAdapter(r0)
            r1.write(r2, r3)
            return
        L4b:
            if (r3 != 0) goto L51
            r2.nullValue()
            return
        L51:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.storeapi.model.content.ContentItem r2) {
            r0 = this;
            com.apple.android.music.storeapi.model.content.ContentItem r2 = (com.apple.android.music.storeapi.model.content.ContentItem) r2
            r0.write2(r1, r2)
            return
    }
}
