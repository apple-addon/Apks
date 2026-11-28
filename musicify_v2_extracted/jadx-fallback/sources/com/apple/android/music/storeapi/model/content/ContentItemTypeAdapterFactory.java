package com.apple.android.music.storeapi.model.content;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\n\u0012\u0004\u0012\u0002H\u0006\u0018\u00010\u0005\"\n\b\u0000\u0010\u0006*\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00060\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "<init>", "()V", "create", "Lcom/google/gson/TypeAdapter;", "T", "", "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContentItemTypeAdapterFactory implements com.google.gson.TypeAdapterFactory {
    public ContentItemTypeAdapterFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson r2, com.google.gson.reflect.TypeToken<T> r3) {
            r1 = this;
            java.lang.String r0 = "gson"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Class<com.apple.android.music.storeapi.model.content.ContentItem> r0 = com.apple.android.music.storeapi.model.content.ContentItem.class
            java.lang.Class r3 = r3.getRawType()
            boolean r3 = r0.isAssignableFrom(r3)
            if (r3 != 0) goto L18
            r1 = 0
            return r1
        L18:
            com.apple.android.music.storeapi.model.content.ContentItemTypeAdapter r3 = new com.apple.android.music.storeapi.model.content.ContentItemTypeAdapter
            r3.<init>(r2, r1)
            return r3
    }
}
