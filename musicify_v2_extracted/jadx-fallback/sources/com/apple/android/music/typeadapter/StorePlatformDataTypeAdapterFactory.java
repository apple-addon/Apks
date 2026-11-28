package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class StorePlatformDataTypeAdapterFactory implements com.google.gson.TypeAdapterFactory {
    public StorePlatformDataTypeAdapterFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson r3, com.google.gson.reflect.TypeToken<T> r4) {
            r2 = this;
            java.lang.reflect.Type r2 = r4.getType()
            java.lang.Class r4 = r4.getRawType()
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            r1 = 0
            if (r4 != r0) goto L31
            boolean r4 = r2 instanceof java.lang.reflect.ParameterizedType
            if (r4 != 0) goto L12
            goto L31
        L12:
            java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
            java.lang.reflect.Type[] r2 = r2.getActualTypeArguments()
            int r4 = r2.length
            r0 = 2
            if (r4 == r0) goto L2b
            r4 = 0
            r4 = r2[r4]
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            if (r4 == r0) goto L2b
            r4 = 1
            r2 = r2[r4]
            java.lang.Class<com.apple.android.music.model.CollectionItemView> r4 = com.apple.android.music.model.CollectionItemView.class
            if (r2 == r4) goto L2b
            return r1
        L2b:
            com.apple.android.music.typeadapter.StorePlatformDataTypeAdapter r2 = new com.apple.android.music.typeadapter.StorePlatformDataTypeAdapter
            r2.<init>(r3)
            return r2
        L31:
            return r1
    }
}
