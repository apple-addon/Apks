package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RuntimeTypeAdapterFactory<T> implements com.google.gson.TypeAdapterFactory {
    private final java.lang.Class<?> baseType;
    private final java.util.Map<java.lang.String, java.lang.Class<?>> labelToSubtype;
    private final java.util.Map<java.lang.Class<?>, java.lang.String> subtypeToLabel;
    private final java.lang.String typeFieldName;


    private RuntimeTypeAdapterFactory(java.lang.Class<?> r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.labelToSubtype = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.subtypeToLabel = r0
            if (r3 == 0) goto L1a
            if (r2 == 0) goto L1a
            r1.baseType = r2
            r1.typeFieldName = r3
            return
        L1a:
            r1 = 0
            throw r1
    }

    public static /* bridge */ /* synthetic */ java.lang.Class a(com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0) {
            java.lang.Class<?> r0 = r0.baseType
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.Map b(com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0) {
            java.util.Map<java.lang.Class<?>, java.lang.String> r0 = r0.subtypeToLabel
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.String c(com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0) {
            java.lang.String r0 = r0.typeFieldName
            return r0
    }

    public static <T> com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory<T> of(java.lang.Class<T> r2) {
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = new com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory
            java.lang.String r1 = "type"
            r0.<init>(r2, r1)
            return r0
    }

    public static <T> com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory<T> of(java.lang.Class<T> r1, java.lang.String r2) {
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = new com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory
            r0.<init>(r1, r2)
            return r0
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <R> com.google.gson.TypeAdapter<R> create(com.google.gson.Gson r6, com.google.gson.reflect.TypeToken<R> r7) {
            r5 = this;
            java.lang.Class r7 = r7.getRawType()
            java.lang.Class<?> r0 = r5.baseType
            if (r7 == r0) goto La
            r5 = 0
            return r5
        La:
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map<java.lang.String, java.lang.Class<?>> r1 = r5.labelToSubtype
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L1e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L4b
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            java.lang.Class r3 = (java.lang.Class) r3
            com.google.gson.reflect.TypeToken r3 = com.google.gson.reflect.TypeToken.get(r3)
            com.google.gson.TypeAdapter r3 = r6.getDelegateAdapter(r5, r3)
            java.lang.Object r4 = r2.getKey()
            java.lang.String r4 = (java.lang.String) r4
            r7.put(r4, r3)
            java.lang.Object r2 = r2.getValue()
            java.lang.Class r2 = (java.lang.Class) r2
            r0.put(r2, r3)
            goto L1e
        L4b:
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory$1 r6 = new com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory$1
            r6.<init>(r5, r7, r0)
            com.google.gson.TypeAdapter r5 = r6.nullSafe()
            return r5
    }

    public com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory<T> registerSubtype(java.lang.Class<? extends T> r2) {
            r1 = this;
            java.lang.String r0 = r2.getSimpleName()
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r0)
            return r1
    }

    public com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory<T> registerSubtype(java.lang.Class<? extends T> r2, java.lang.String r3) {
            r1 = this;
            if (r2 == 0) goto L27
            if (r3 == 0) goto L27
            java.util.Map<java.lang.Class<?>, java.lang.String> r0 = r1.subtypeToLabel
            boolean r0 = r0.containsKey(r2)
            if (r0 != 0) goto L1f
            java.util.Map<java.lang.String, java.lang.Class<?>> r0 = r1.labelToSubtype
            boolean r0 = r0.containsKey(r3)
            if (r0 != 0) goto L1f
            java.util.Map<java.lang.String, java.lang.Class<?>> r0 = r1.labelToSubtype
            r0.put(r3, r2)
            java.util.Map<java.lang.Class<?>, java.lang.String> r0 = r1.subtypeToLabel
            r0.put(r2, r3)
            return r1
        L1f:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "types and labels must be unique"
            r1.<init>(r2)
            throw r1
        L27:
            r1 = 0
            throw r1
    }
}
