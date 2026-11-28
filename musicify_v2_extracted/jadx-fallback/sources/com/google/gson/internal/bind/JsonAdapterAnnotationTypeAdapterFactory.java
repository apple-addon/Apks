package com.google.gson.internal.bind;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements com.google.gson.TypeAdapterFactory {
    private final com.google.gson.internal.ConstructorConstructor constructorConstructor;

    public JsonAdapterAnnotationTypeAdapterFactory(com.google.gson.internal.ConstructorConstructor r1) {
            r0 = this;
            r0.<init>()
            r0.constructorConstructor = r1
            return
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson r3, com.google.gson.reflect.TypeToken<T> r4) {
            r2 = this;
            java.lang.Class r0 = r4.getRawType()
            java.lang.Class<com.google.gson.annotations.JsonAdapter> r1 = com.google.gson.annotations.JsonAdapter.class
            java.lang.annotation.Annotation r0 = r0.getAnnotation(r1)
            com.google.gson.annotations.JsonAdapter r0 = (com.google.gson.annotations.JsonAdapter) r0
            if (r0 != 0) goto L10
            r2 = 0
            return r2
        L10:
            com.google.gson.internal.ConstructorConstructor r1 = r2.constructorConstructor
            com.google.gson.TypeAdapter r2 = r2.getTypeAdapter(r1, r3, r4, r0)
            return r2
    }

    public com.google.gson.TypeAdapter<?> getTypeAdapter(com.google.gson.internal.ConstructorConstructor r8, com.google.gson.Gson r9, com.google.gson.reflect.TypeToken<?> r10, com.google.gson.annotations.JsonAdapter r11) {
            r7 = this;
            java.lang.Class r7 = r11.value()
            com.google.gson.reflect.TypeToken r7 = com.google.gson.reflect.TypeToken.get(r7)
            com.google.gson.internal.ObjectConstructor r7 = r8.get(r7)
            java.lang.Object r7 = r7.construct()
            boolean r6 = r11.nullSafe()
            boolean r8 = r7 instanceof com.google.gson.TypeAdapter
            if (r8 == 0) goto L1b
            com.google.gson.TypeAdapter r7 = (com.google.gson.TypeAdapter) r7
            goto L77
        L1b:
            boolean r8 = r7 instanceof com.google.gson.TypeAdapterFactory
            if (r8 == 0) goto L26
            com.google.gson.TypeAdapterFactory r7 = (com.google.gson.TypeAdapterFactory) r7
            com.google.gson.TypeAdapter r7 = r7.create(r9, r10)
            goto L77
        L26:
            boolean r8 = r7 instanceof com.google.gson.JsonSerializer
            if (r8 != 0) goto L5c
            boolean r11 = r7 instanceof com.google.gson.JsonDeserializer
            if (r11 == 0) goto L2f
            goto L5c
        L2f:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r11 = "Invalid attempt to bind an instance of "
            r9.<init>(r11)
            java.lang.Class r7 = r7.getClass()
            java.lang.String r7 = r7.getName()
            r9.append(r7)
            java.lang.String r7 = " as a @JsonAdapter for "
            r9.append(r7)
            java.lang.String r7 = r10.toString()
            r9.append(r7)
            java.lang.String r7 = ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer."
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            r8.<init>(r7)
            throw r8
        L5c:
            r11 = 0
            if (r8 == 0) goto L64
            r8 = r7
            com.google.gson.JsonSerializer r8 = (com.google.gson.JsonSerializer) r8
            r1 = r8
            goto L65
        L64:
            r1 = r11
        L65:
            boolean r8 = r7 instanceof com.google.gson.JsonDeserializer
            if (r8 == 0) goto L6c
            r11 = r7
            com.google.gson.JsonDeserializer r11 = (com.google.gson.JsonDeserializer) r11
        L6c:
            r2 = r11
            com.google.gson.internal.bind.TreeTypeAdapter r0 = new com.google.gson.internal.bind.TreeTypeAdapter
            r5 = 0
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r6 = 0
            r7 = r0
        L77:
            if (r7 == 0) goto L7f
            if (r6 == 0) goto L7f
            com.google.gson.TypeAdapter r7 = r7.nullSafe()
        L7f:
            return r7
    }
}
