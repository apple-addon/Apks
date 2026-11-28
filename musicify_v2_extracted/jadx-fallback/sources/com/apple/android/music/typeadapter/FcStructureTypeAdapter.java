package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class FcStructureTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.PageModule> {
    private final com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter artworkAdapter;

    public FcStructureTypeAdapter() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r0 = new com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter
            r0.<init>()
            r1.artworkAdapter = r0
            return
    }

    private void readChildrenArray(com.google.gson.stream.JsonReader r3, com.apple.android.music.model.PageModule r4) throws java.io.IOException {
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
            com.apple.android.music.model.PageModule r1 = r2.readModelObject(r3)
            if (r1 == 0) goto L10
            r0.add(r1)
            goto L10
        L20:
            r3.endArray()
            r0.trimToSize()
            r4.setChildren(r0)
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
            java.lang.String r1 = r2.readContentId(r3)
            if (r1 == 0) goto L10
            r0.add(r1)
            goto L10
        L20:
            r3.endArray()
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L2f
            r0.trimToSize()
            r4.setContentIds(r0)
        L2f:
            return
    }

    private java.lang.String readContentId(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            r3.beginObject()
            r2 = 0
        L4:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1f
            java.lang.String r0 = r3.nextName()
            java.lang.String r1 = "contentId"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1b
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r3)
            goto L4
        L1b:
            r3.skipValue()
            goto L4
        L1f:
            r3.endObject()
            return r2
    }

    private java.lang.Object readLink(com.google.gson.stream.JsonReader r7) throws java.io.IOException {
            r6 = this;
            com.google.gson.stream.JsonToken r6 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r7.peek()
            r1 = 0
            if (r6 != r0) goto Ld
            r7.nextNull()
            return r1
        Ld:
            r7.beginObject()
            r6 = r1
            r0 = r6
            r2 = r0
            r3 = r2
        L14:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L63
            java.lang.String r4 = r7.nextName()
            java.lang.String r5 = "type"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L2b
            java.lang.String r1 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r7)
            goto L14
        L2b:
            java.lang.String r5 = "contentId"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L38
            java.lang.String r3 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r7)
            goto L14
        L38:
            java.lang.String r5 = "label"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L45
            java.lang.String r6 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r7)
            goto L14
        L45:
            java.lang.String r5 = "url"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L52
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r7)
            goto L14
        L52:
            java.lang.String r5 = "target"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L5f
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r7)
            goto L14
        L5f:
            r7.skipValue()
            goto L14
        L63:
            r7.endObject()
            java.lang.String r7 = "content"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L6f
            return r3
        L6f:
            com.apple.android.music.model.Link r7 = new com.apple.android.music.model.Link
            r7.<init>()
            r7.setLabel(r6)
            r7.setUrl(r0)
            if (r2 == 0) goto L85
            java.lang.String r6 = "external"
            boolean r6 = r6.equals(r2)
            r7.setExternal(r6)
        L85:
            return r7
    }

    private void readLinksArray(com.google.gson.stream.JsonReader r5, com.apple.android.music.model.PageModule r6) throws java.io.IOException {
            r4 = this;
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r5.peek()
            if (r0 != r1) goto Lc
            r5.nextNull()
            return
        Lc:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = Hd.a.d(r5)
        L15:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L33
            java.lang.Object r2 = r4.readLink(r5)
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L29
            java.lang.String r2 = (java.lang.String) r2
            r1.add(r2)
            goto L15
        L29:
            boolean r3 = r2 instanceof com.apple.android.music.model.Link
            if (r3 == 0) goto L15
            com.apple.android.music.model.Link r2 = (com.apple.android.music.model.Link) r2
            r0.add(r2)
            goto L15
        L33:
            r5.endArray()
            r0.trimToSize()
            r1.trimToSize()
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L48
            r0.trimToSize()
            r6.setLinks(r0)
        L48:
            boolean r4 = r1.isEmpty()
            if (r4 != 0) goto L54
            r1.trimToSize()
            r6.setContentIds(r1)
        L54:
            return
    }

    private com.apple.android.music.model.PageModule readModelObject(com.google.gson.stream.JsonReader r7) throws java.io.IOException {
            r6 = this;
            com.apple.android.music.model.PageModule r0 = new com.apple.android.music.model.PageModule
            r0.<init>()
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r2 = r7.peek()
            r3 = 0
            if (r1 != r2) goto L12
            r7.nextNull()
            return r3
        L12:
            r7.beginObject()
            r1 = 1
        L16:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L13d
            java.lang.String r2 = r7.nextName()
            if (r1 == 0) goto L138
            java.lang.String r4 = r2.toLowerCase()
            java.lang.String r5 = "name"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L12f
            java.lang.String r4 = "title"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L38
            goto L12f
        L38:
            java.lang.String r4 = "adamId"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L48
            java.lang.String r2 = r7.nextString()
            r0.setId(r2)
            goto L16
        L48:
            java.lang.String r4 = "Description"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L58
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextHTMLString(r7)
            r0.setDescription(r2)
            goto L16
        L58:
            java.lang.String r4 = "fcKind"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L6d
            int r1 = r7.nextInt()
            boolean r2 = r6.isValidFcKind(r1)
            r0.setKind(r1)
            r1 = r2
            goto L16
        L6d:
            java.lang.String r4 = "content"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L79
            r6.readContentArray(r7, r0)
            goto L16
        L79:
            java.lang.String r4 = "links"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L85
            r6.readLinksArray(r7, r0)
            goto L16
        L85:
            java.lang.String r4 = "link"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto Lb5
            java.lang.Object r2 = r6.readLink(r7)
            boolean r4 = r2 instanceof java.lang.String
            if (r4 == 0) goto La5
            java.util.ArrayList r4 = new java.util.ArrayList
            java.lang.String r2 = (java.lang.String) r2
            java.util.List r2 = java.util.Collections.singletonList(r2)
            r4.<init>(r2)
            r0.setContentIds(r4)
            goto L16
        La5:
            java.util.ArrayList r4 = new java.util.ArrayList
            com.apple.android.music.model.Link r2 = (com.apple.android.music.model.Link) r2
            java.util.List r2 = java.util.Collections.singletonList(r2)
            r4.<init>(r2)
            r0.setLinks(r4)
            goto L16
        Lb5:
            java.lang.String r4 = "children"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto Lc2
            r6.readChildrenArray(r7, r0)
            goto L16
        Lc2:
            java.lang.String r4 = "artwork"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto Ld5
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r2 = r6.artworkAdapter
            java.lang.String r2 = r2.read2(r7)
            r0.setImageUrl(r2)
            goto L16
        Ld5:
            java.lang.String r4 = "seeAllUrl"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto Le6
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r7)
            r0.setRoomUrl(r2)
            goto L16
        Le6:
            java.lang.String r4 = "designBadge"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto Lf7
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r7)
            r0.setBadge(r2)
            goto L16
        Lf7:
            java.lang.String r4 = "designTag"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L108
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r7)
            r0.setTag(r2)
            goto L16
        L108:
            java.lang.String r4 = "displayStyle"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L119
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r7)
            r0.setViewDisplayType(r2)
            goto L16
        L119:
            java.lang.String r4 = "separatorOverride"
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L12a
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r7)
            r0.setSeparatorOverride(r2)
            goto L16
        L12a:
            r7.skipValue()
            goto L16
        L12f:
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r7)
            r0.setTitle(r2)
            goto L16
        L138:
            r7.skipValue()
            goto L16
        L13d:
            r7.endObject()
            if (r1 == 0) goto L143
            return r0
        L143:
            return r3
    }

    public boolean isValidFcKind(int r1) {
            r0 = this;
            r0 = 83
            if (r1 == r0) goto L50
            r0 = 330(0x14a, float:4.62E-43)
            if (r1 == r0) goto L50
            r0 = 332(0x14c, float:4.65E-43)
            if (r1 == r0) goto L50
            r0 = 345(0x159, float:4.83E-43)
            if (r1 == r0) goto L50
            r0 = 367(0x16f, float:5.14E-43)
            if (r1 == r0) goto L50
            r0 = 391(0x187, float:5.48E-43)
            if (r1 == r0) goto L50
            r0 = 394(0x18a, float:5.52E-43)
            if (r1 == r0) goto L50
            r0 = 407(0x197, float:5.7E-43)
            if (r1 == r0) goto L50
            r0 = 410(0x19a, float:5.75E-43)
            if (r1 == r0) goto L50
            r0 = 382(0x17e, float:5.35E-43)
            if (r1 == r0) goto L50
            r0 = 383(0x17f, float:5.37E-43)
            if (r1 == r0) goto L50
            r0 = 401(0x191, float:5.62E-43)
            if (r1 == r0) goto L50
            r0 = 402(0x192, float:5.63E-43)
            if (r1 == r0) goto L50
            r0 = 404(0x194, float:5.66E-43)
            if (r1 == r0) goto L50
            r0 = 405(0x195, float:5.68E-43)
            if (r1 == r0) goto L50
            switch(r1) {
                case 315: goto L50;
                case 316: goto L50;
                case 317: goto L50;
                default: goto L3f;
            }
        L3f:
            switch(r1) {
                case 320: goto L50;
                case 321: goto L50;
                case 322: goto L50;
                case 323: goto L50;
                default: goto L42;
            }
        L42:
            switch(r1) {
                case 326: goto L50;
                case 327: goto L50;
                case 328: goto L50;
                default: goto L45;
            }
        L45:
            switch(r1) {
                case 336: goto L50;
                case 337: goto L50;
                case 338: goto L50;
                case 339: goto L50;
                default: goto L48;
            }
        L48:
            switch(r1) {
                case 353: goto L50;
                case 354: goto L50;
                case 355: goto L50;
                case 356: goto L50;
                default: goto L4b;
            }
        L4b:
            switch(r1) {
                case 385: goto L50;
                case 386: goto L50;
                case 387: goto L50;
                case 388: goto L50;
                case 389: goto L50;
                default: goto L4e;
            }
        L4e:
            r0 = 0
            return r0
        L50:
            r0 = 1
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.PageModule read(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            r4.beginObject()
            r0 = 0
        L4:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L1f
            java.lang.String r1 = r4.nextName()
            java.lang.String r2 = "model"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L1b
            com.apple.android.music.model.PageModule r0 = r3.readModelObject(r4)
            goto L4
        L1b:
            r4.skipValue()
            goto L4
        L1f:
            r4.endObject()
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.PageModule read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.PageModule r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.PageModule r2) throws java.io.IOException {
            r0 = this;
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.PageModule r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            r0.write2(r1, r2)
            return
    }
}
