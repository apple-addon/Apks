package com.google.gson.internal.bind;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ArrayTypeAdapter<E> extends com.google.gson.TypeAdapter<java.lang.Object> {
    public static final com.google.gson.TypeAdapterFactory FACTORY = null;
    private final java.lang.Class<E> componentType;
    private final com.google.gson.TypeAdapter<E> componentTypeAdapter;


    static {
            com.google.gson.internal.bind.ArrayTypeAdapter$1 r0 = new com.google.gson.internal.bind.ArrayTypeAdapter$1
            r0.<init>()
            com.google.gson.internal.bind.ArrayTypeAdapter.FACTORY = r0
            return
    }

    public ArrayTypeAdapter(com.google.gson.Gson r2, com.google.gson.TypeAdapter<E> r3, java.lang.Class<E> r4) {
            r1 = this;
            r1.<init>()
            com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper r0 = new com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper
            r0.<init>(r2, r3, r4)
            r1.componentTypeAdapter = r0
            r1.componentType = r4
            return
    }

    @Override // com.google.gson.TypeAdapter
    public java.lang.Object read(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            com.google.gson.stream.JsonToken r0 = r4.peek()
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            if (r0 != r1) goto Ld
            r4.nextNull()
            r3 = 0
            return r3
        Ld:
            java.util.ArrayList r0 = Hd.a.d(r4)
        L11:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L21
            com.google.gson.TypeAdapter<E> r1 = r3.componentTypeAdapter
            java.lang.Object r1 = r1.read(r4)
            r0.add(r1)
            goto L11
        L21:
            r4.endArray()
            int r4 = r0.size()
            java.lang.Class<E> r1 = r3.componentType
            boolean r1 = r1.isPrimitive()
            if (r1 == 0) goto L44
            java.lang.Class<E> r3 = r3.componentType
            java.lang.Object r3 = java.lang.reflect.Array.newInstance(r3, r4)
            r1 = 0
        L37:
            if (r1 >= r4) goto L43
            java.lang.Object r2 = r0.get(r1)
            java.lang.reflect.Array.set(r3, r1, r2)
            int r1 = r1 + 1
            goto L37
        L43:
            return r3
        L44:
            java.lang.Class<E> r3 = r3.componentType
            java.lang.Object r3 = java.lang.reflect.Array.newInstance(r3, r4)
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            java.lang.Object[] r3 = r0.toArray(r3)
            return r3
    }

    @Override // com.google.gson.TypeAdapter
    public void write(com.google.gson.stream.JsonWriter r5, java.lang.Object r6) throws java.io.IOException {
            r4 = this;
            if (r6 != 0) goto L6
            r5.nullValue()
            return
        L6:
            r5.beginArray()
            int r0 = java.lang.reflect.Array.getLength(r6)
            r1 = 0
        Le:
            if (r1 >= r0) goto L1c
            java.lang.Object r2 = java.lang.reflect.Array.get(r6, r1)
            com.google.gson.TypeAdapter<E> r3 = r4.componentTypeAdapter
            r3.write(r5, r2)
            int r1 = r1 + 1
            goto Le
        L1c:
            r5.endArray()
            return
    }
}
