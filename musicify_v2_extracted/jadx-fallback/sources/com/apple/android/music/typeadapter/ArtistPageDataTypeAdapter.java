package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ArtistPageDataTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.PageData> {
    public ArtistPageDataTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    private void readAdamIdArray(com.google.gson.stream.JsonReader r2, com.apple.android.music.model.PageModule r3) throws java.io.IOException {
            r1 = this;
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r2.peek()
            if (r1 != r0) goto Lc
            r2.nextNull()
            return
        Lc:
            java.util.ArrayList r1 = Hd.a.d(r2)
        L10:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L20
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r2)
            if (r0 == 0) goto L10
            r1.add(r0)
            goto L10
        L20:
            r2.endArray()
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L2f
            r1.trimToSize()
            r3.setContentIds(r1)
        L2f:
            return
    }

    private void readContentArray(com.google.gson.stream.JsonReader r3, com.apple.android.music.model.PageModule r4) throws java.io.IOException {
            r2 = this;
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r3.peek()
            if (r0 != r1) goto Lc
            r3.nextNull()
            return
        Lc:
            java.util.ArrayList r0 = Hd.a.d(r3)
        L10:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L20
            com.apple.android.music.model.PageModule r1 = r2.readPageModuleObject(r3)
            if (r1 == 0) goto L10
            r0.add(r1)
            goto L10
        L20:
            r3.endArray()
            r0.trimToSize()
            r4.setChildren(r0)
            return
    }

    private void readHeroImage(com.google.gson.stream.JsonReader r4, com.apple.android.music.model.ArtistPageData r5) throws java.io.IOException {
            r3 = this;
            com.apple.android.music.model.HeroImage r3 = new com.apple.android.music.model.HeroImage
            r3.<init>()
            r4.beginObject()
        L8:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L54
            java.lang.String r0 = r4.nextName()
            java.lang.String r1 = "artwork"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L27
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r0 = new com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter
            r0.<init>()
            java.lang.String r0 = r0.read2(r4)
            r3.setImageUrl(r0)
            goto L8
        L27:
            java.lang.String r1 = "safeCropCodes"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L50
            r4.beginObject()
        L32:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4c
            java.lang.String r0 = r4.nextName()
            java.lang.String r1 = "true"
            java.lang.String r2 = r4.nextString()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L32
            r3.addCropCode(r0)
            goto L32
        L4c:
            r4.endObject()
            goto L8
        L50:
            r4.skipValue()
            goto L8
        L54:
            r4.endObject()
            r5.setHeroImage(r3)
            return
    }

    private com.apple.android.music.model.PageModule readPageModuleObject(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            com.apple.android.music.model.PageModule r0 = new com.apple.android.music.model.PageModule
            r0.<init>()
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r2 = r4.peek()
            if (r1 != r2) goto L12
            r4.nextNull()
            r3 = 0
            return r3
        L12:
            r4.beginObject()
        L15:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto La4
            java.lang.String r1 = r4.nextName()
            java.lang.String r2 = "title"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L2f
            java.lang.String r1 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            r0.setTitle(r1)
            goto L15
        L2f:
            java.lang.String r2 = "dkExternalId"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L72
            java.lang.String r1 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            java.lang.String r2 = "song"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L4b
            r1 = 1
            r0.setGroupedCollection(r1)
            r0.setContentType(r1)
            goto L15
        L4b:
            java.lang.String r2 = "playlist"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L58
            r1 = 4
            r0.setContentType(r1)
            goto L15
        L58:
            java.lang.String r2 = "album"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L65
            r1 = 3
            r0.setContentType(r1)
            goto L15
        L65:
            java.lang.String r2 = "musicVideo"
            boolean r1 = r2.equalsIgnoreCase(r1)
            if (r1 == 0) goto L15
            r1 = 2
            r0.setContentType(r1)
            goto L15
        L72:
            java.lang.String r2 = "adamIds"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L7e
            r3.readAdamIdArray(r4, r0)
            goto L15
        L7e:
            java.lang.String r2 = "seeAllUrl"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L8e
            java.lang.String r1 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            r0.setRoomUrl(r1)
            goto L15
        L8e:
            java.lang.String r2 = "sectionName"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L9f
            java.lang.String r1 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r4)
            r0.setSectionName(r1)
            goto L15
        L9f:
            r4.skipValue()
            goto L15
        La4:
            r4.endObject()
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.PageData read(com.google.gson.stream.JsonReader r6) throws java.io.IOException {
            r5 = this;
            com.apple.android.music.model.ArtistPageData r0 = new com.apple.android.music.model.ArtistPageData
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r6.beginObject()
            r1 = 0
        Le:
            boolean r2 = r6.hasNext()
            java.lang.String r3 = "featuredRelease"
            if (r2 == 0) goto L6b
            java.lang.String r2 = r6.nextName()
            java.lang.String r4 = "id"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L2a
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r6)
            r0.setId(r2)
            goto Le
        L2a:
            java.lang.String r4 = "content"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L3d
            if (r1 != 0) goto L39
            com.apple.android.music.model.PageModule r1 = new com.apple.android.music.model.PageModule
            r1.<init>()
        L39:
            r5.readContentArray(r6, r1)
            goto Le
        L3d:
            java.lang.String r4 = "heroImage"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L49
            r5.readHeroImage(r6, r0)
            goto Le
        L49:
            java.lang.String r4 = "artistContainerUrl"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L59
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r6)
            r0.setArtistContainerUrl(r2)
            goto Le
        L59:
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L67
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r6)
            r0.setFeaturedRelease(r2)
            goto Le
        L67:
            r6.skipValue()
            goto Le
        L6b:
            r6.endObject()
            r0.setRootPageModule(r1)
            if (r1 == 0) goto L98
            java.util.List r5 = r1.getChildren()
            java.util.Iterator r5 = r5.iterator()
        L7b:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L98
            java.lang.Object r6 = r5.next()
            com.apple.android.music.model.PageModule r6 = (com.apple.android.music.model.PageModule) r6
            java.lang.String r1 = r6.getSectionName()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L7b
            int r5 = r6.getContentType()
            r0.setFeaturedReleaseContentType(r5)
        L98:
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.PageData read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.PageData r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.PageData r2) throws java.io.IOException {
            r0 = this;
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.PageData r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.PageData r2 = (com.apple.android.music.model.PageData) r2
            r0.write2(r1, r2)
            return
    }
}
