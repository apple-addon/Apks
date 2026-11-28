package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
class StorePlatformDataTypeAdapter extends com.google.gson.TypeAdapter<java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView>> {
    private final com.google.gson.Gson gson;

    public StorePlatformDataTypeAdapter(com.google.gson.Gson r1) {
            r0 = this;
            r0.<init>()
            r0.gson = r1
            return
    }

    private void parseContainerObject(com.google.gson.stream.JsonReader r3, java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r4) throws java.io.IOException {
            r2 = this;
            r3.beginObject()
        L3:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1d
            java.lang.String r0 = r3.nextName()
            java.lang.String r1 = "results"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L19
            r2.parseResultsObject(r3, r4)
            goto L3
        L19:
            r3.skipValue()
            goto L3
        L1d:
            r3.endObject()
            return
    }

    private void parseResultsObject(com.google.gson.stream.JsonReader r5, java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r6) throws java.io.IOException {
            r4 = this;
            java.lang.String r0 = r5.getPath()
            java.lang.String r1 = "product"
            boolean r0 = r0.contains(r1)
            r5.beginObject()
        Ld:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L2e
            java.lang.String r1 = r5.nextName()
            com.google.gson.Gson r2 = r4.gson
            java.lang.Class<com.apple.android.music.model.CollectionItemView> r3 = com.apple.android.music.model.CollectionItemView.class
            java.lang.Object r2 = r2.fromJson(r5, r3)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            if (r2 == 0) goto Ld
            r6.put(r1, r2)
            if (r0 == 0) goto Ld
            java.lang.String r1 = "productItem"
            r6.put(r1, r2)
            goto Ld
        L2e:
            r5.endObject()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.Map r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> read2(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            F.a r0 = new F.a
            r0.<init>()
            java.lang.String r1 = r4.getPath()
            java.lang.String r2 = "results"
            boolean r2 = r1.endsWith(r2)
            if (r2 != 0) goto L47
            java.lang.String r2 = "works"
            boolean r1 = r1.endsWith(r2)
            if (r1 == 0) goto L1a
            goto L47
        L1a:
            r4.beginObject()
        L1d:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L43
            java.lang.String r1 = r4.nextName()
            java.lang.String r2 = "lockup"
            boolean r2 = r1.contains(r2)
            if (r2 != 0) goto L3f
            java.lang.String r2 = "product"
            boolean r2 = r1.contains(r2)
            if (r2 != 0) goto L3f
            java.lang.String r2 = "artist"
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L1d
        L3f:
            r3.parseContainerObject(r4, r0)
            goto L1d
        L43:
            r4.endObject()
            return r0
        L47:
            r3.parseResultsObject(r4, r0)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r2) throws java.io.IOException {
            r0 = this;
            java.util.Map r2 = (java.util.Map) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r2) throws java.io.IOException {
            r0 = this;
            return
    }
}
