package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class GenreLinkTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.Link> {
    public GenreLinkTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    private com.apple.android.music.model.Link readLink(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            com.google.gson.stream.JsonToken r3 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r4.peek()
            r1 = 0
            if (r3 != r0) goto Ld
            r4.nextNull()
            return r1
        Ld:
            com.apple.android.music.model.Link r3 = new com.apple.android.music.model.Link
            r3.<init>()
            r4.beginObject()
        L15:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lac
            java.lang.String r0 = r4.nextName()
            java.lang.String r2 = "genreId"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto La3
            java.lang.String r2 = "id"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L31
            goto La3
        L31:
            java.lang.String r2 = "label"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L9a
            java.lang.String r2 = "parentCategoryLabel"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L42
            goto L9a
        L42:
            java.lang.String r2 = "url"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L52
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            r3.setUrl(r0)
            goto L15
        L52:
            java.lang.String r2 = "target"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L60
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            r1 = r0
            goto L15
        L60:
            java.lang.String r2 = "name"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L70
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            r3.setTitle(r0)
            goto L15
        L70:
            java.lang.String r2 = "children"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L85
            com.apple.android.music.typeadapter.GenresLinksTypeAdapter r0 = new com.apple.android.music.typeadapter.GenresLinksTypeAdapter
            r0.<init>()
            java.util.List r0 = r0.read2(r4)
            r3.setChildren(r0)
            goto L15
        L85:
            java.lang.String r2 = "path"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L95
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            r3.setPath(r0)
            goto L15
        L95:
            r4.skipValue()
            goto L15
        L9a:
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            r3.setLabel(r0)
            goto L15
        La3:
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            r3.setId(r0)
            goto L15
        Lac:
            r4.endObject()
            if (r1 == 0) goto Lba
            java.lang.String r4 = "external"
            boolean r4 = r4.equals(r1)
            r3.setExternal(r4)
        Lba:
            return r3
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.Link read(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r3.peek()
            if (r0 != r1) goto Ld
            r3.nextNull()
            r2 = 0
            return r2
        Ld:
            com.apple.android.music.model.Link r2 = r2.readLink(r3)
            return r2
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.Link read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.Link r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.Link r2) throws java.io.IOException {
            r0 = this;
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.Link r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.Link r2 = (com.apple.android.music.model.Link) r2
            r0.write2(r1, r2)
            return
    }
}
