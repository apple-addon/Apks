package com.apple.android.music.model.rooms;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MultiRoomTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.PageModule> {
    public MultiRoomTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    private com.apple.android.music.model.PageModule cloneSegmentInformation(com.apple.android.music.model.PageModule r2) {
            r1 = this;
            com.apple.android.music.model.PageModule r1 = new com.apple.android.music.model.PageModule
            r1.<init>()
            java.lang.String r0 = r2.getTitle()
            r1.setTitle(r0)
            java.lang.String r0 = r2.getRoomUrl()
            r1.setRoomUrl(r0)
            java.lang.String r0 = r2.getDescription()
            r1.setDescription(r0)
            com.apple.android.music.model.PageModule$SeparatorOverride r0 = r2.getSeparatorOverride()
            if (r0 == 0) goto L2b
            com.apple.android.music.model.PageModule$SeparatorOverride r0 = r2.getSeparatorOverride()
            java.lang.String r0 = r0.getSeparatorOverrideType()
            r1.setSeparatorOverride(r0)
        L2b:
            com.apple.android.music.model.PageModule$DisplayType r0 = r2.getDisplayType()
            if (r0 == 0) goto L3c
            com.apple.android.music.model.PageModule$DisplayType r0 = r2.getDisplayType()
            java.lang.String r0 = r0.getDisplayType()
            r1.setViewDisplayType(r0)
        L3c:
            int r2 = r2.getKind()
            r1.setKind(r2)
            return r1
    }

    private java.util.List<java.lang.String> readAdamIds(com.google.gson.stream.JsonReader r2) throws java.io.IOException {
            r1 = this;
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r2.peek()
            if (r1 != r0) goto Ld
            r2.nextNull()
            r1 = 0
            return r1
        Ld:
            java.util.ArrayList r1 = Hd.a.d(r2)
        L11:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L23
            java.lang.String r0 = r2.nextString()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1.add(r0)
            goto L11
        L23:
            r2.endArray()
            return r1
    }

    private com.apple.android.music.model.CollectionItemView readLink(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            r3.beginObject()
            com.apple.android.music.model.BaseContentItem r2 = new com.apple.android.music.model.BaseContentItem
            r0 = 16
            r2.<init>(r0)
        La:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L4e
            java.lang.String r0 = r3.nextName()
            java.lang.String r1 = "url"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L24
            java.lang.String r0 = r3.nextString()
            r2.setUrl(r0)
            goto La
        L24:
            java.lang.String r1 = "title"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L34
            java.lang.String r0 = r3.nextString()
            r2.setTitle(r0)
            goto La
        L34:
            java.lang.String r1 = "target"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4a
            java.lang.String r0 = "external"
            java.lang.String r1 = r3.nextString()
            boolean r0 = r0.equals(r1)
            r2.setLinkExternal(r0)
            goto La
        L4a:
            r3.skipValue()
            goto La
        L4e:
            r3.endObject()
            return r2
    }

    private java.util.List<com.apple.android.music.model.PageModule> readSegment(com.google.gson.stream.JsonReader r11) throws java.io.IOException {
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.model.PageModule r1 = new com.apple.android.music.model.PageModule
            r1.<init>()
            com.google.gson.stream.JsonToken r2 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r3 = r11.peek()
            if (r2 != r3) goto L19
            r11.nextNull()
            r0.add(r1)
            return r0
        L19:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r11.beginObject()
            r3 = 0
            r4 = 0
            r5 = r4
            r4 = r3
        L25:
            boolean r6 = r11.hasNext()
            r7 = 5
            if (r6 == 0) goto L1cd
            java.lang.String r6 = r11.nextName()
            java.lang.String r8 = "title"
            boolean r9 = r8.equals(r6)
            if (r9 == 0) goto L40
            java.lang.String r6 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r11)
            r1.setTitle(r6)
            goto L25
        L40:
            java.lang.String r9 = "fcMetadata"
            boolean r9 = r9.equals(r6)
            if (r9 == 0) goto L110
            r11.beginObject()
        L4b:
            boolean r6 = r11.hasNext()
            if (r6 == 0) goto L10b
            java.lang.String r6 = r11.nextName()
            java.lang.String r8 = "lockupStyle"
            boolean r6 = r8.equals(r6)
            if (r6 == 0) goto L106
            java.lang.String r6 = r11.nextString()
            java.lang.String r8 = "Spotlight"
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto L6e
            r6 = 1
            r1.setKind(r6)
            goto L4b
        L6e:
            java.lang.String r8 = "Spotlight+ShortCopy"
            boolean r8 = r8.equals(r6)
            if (r8 != 0) goto L100
            java.lang.String r8 = "Spotlight+Copy"
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto L80
            goto L100
        L80:
            java.lang.String r8 = "Grid"
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto L8d
            r6 = 3
            r1.setKind(r6)
            goto L4b
        L8d:
            java.lang.String r8 = "Grid+ShortCopy"
            boolean r8 = r8.equals(r6)
            if (r8 != 0) goto Lfa
            java.lang.String r8 = "Grid+Copy"
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto L9e
            goto Lfa
        L9e:
            java.lang.String r8 = "Default"
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto Laa
            r1.setKind(r7)
            goto L4b
        Laa:
            java.lang.String r8 = "Default+ShortCopy"
            boolean r8 = r8.equals(r6)
            if (r8 != 0) goto Lf4
            java.lang.String r8 = "Default+Copy"
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto Lbb
            goto Lf4
        Lbb:
            java.lang.String r8 = "Exclusive"
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto Lc8
            r6 = 7
            r1.setKind(r6)
            goto L4b
        Lc8:
            java.lang.String r8 = "Exclusive+ShortCopy"
            boolean r8 = r8.equals(r6)
            if (r8 != 0) goto Led
            java.lang.String r8 = "Exclusive+Copy"
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto Ld9
            goto Led
        Ld9:
            java.lang.String r8 = "SmallStack"
            boolean r6 = r8.equals(r6)
            if (r6 == 0) goto Le8
            r6 = 9
            r1.setKind(r6)
            goto L4b
        Le8:
            r1.setKind(r7)
            goto L4b
        Led:
            r6 = 8
            r1.setKind(r6)
            goto L4b
        Lf4:
            r6 = 6
            r1.setKind(r6)
            goto L4b
        Lfa:
            r6 = 4
            r1.setKind(r6)
            goto L4b
        L100:
            r6 = 2
            r1.setKind(r6)
            goto L4b
        L106:
            r11.skipValue()
            goto L4b
        L10b:
            r11.endObject()
            goto L25
        L110:
            java.lang.String r7 = "adamIds"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L121
            java.util.List r6 = r10.readAdamIds(r11)
            r1.setContentIds(r6)
            goto L25
        L121:
            java.lang.String r7 = "seeAllUrl"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L14f
            r11.beginObject()
        L12c:
            boolean r6 = r11.hasNext()
            if (r6 == 0) goto L14a
            java.lang.String r6 = r11.nextName()
            java.lang.String r7 = "url"
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L146
            java.lang.String r6 = r11.nextString()
            r1.setRoomUrl(r6)
            goto L12c
        L146:
            r11.skipValue()
            goto L12c
        L14a:
            r11.endObject()
            goto L25
        L14f:
            java.lang.String r7 = "fcKind"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L15d
            java.lang.String r3 = r11.nextString()
            goto L25
        L15d:
            java.lang.String r7 = "displayStyle"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L16b
            java.lang.String r4 = r11.nextString()
            goto L25
        L16b:
            java.lang.String r7 = "children"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L189
            r11.beginArray()
        L176:
            boolean r6 = r11.hasNext()
            if (r6 == 0) goto L184
            com.apple.android.music.model.CollectionItemView r6 = r10.readLink(r11)
            r2.add(r6)
            goto L176
        L184:
            r11.endArray()
            goto L25
        L189:
            java.lang.String r7 = "description"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L19a
            java.lang.String r6 = r11.nextString()
            r1.setDescription(r6)
            goto L25
        L19a:
            boolean r7 = r8.equals(r6)
            if (r7 == 0) goto L1a9
            java.lang.String r6 = r11.nextString()
            r1.setTitle(r6)
            goto L25
        L1a9:
            java.lang.String r7 = "separatorOverride"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L1ba
            java.lang.String r6 = r11.nextString()
            r1.setSeparatorOverride(r6)
            goto L25
        L1ba:
            java.lang.String r7 = "listType"
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L1c8
            boolean r5 = r11.nextBoolean()
            goto L25
        L1c8:
            r11.skipValue()
            goto L25
        L1cd:
            int r6 = r1.getKind()
            if (r6 != 0) goto L214
            if (r3 == 0) goto L214
            if (r4 == 0) goto L214
            r5 = 405(0x195, float:5.68E-43)
            java.lang.String r5 = java.lang.String.valueOf(r5)
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L1ff
            java.lang.String r3 = "link"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L1f1
            r3 = 13
            r1.setKind(r3)
            goto L22b
        L1f1:
            java.lang.String r3 = "button"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L22b
            r3 = 14
            r1.setKind(r3)
            goto L22b
        L1ff:
            r5 = 404(0x194, float:5.66E-43)
            java.lang.String r5 = java.lang.String.valueOf(r5)
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L22b
            r3 = 15
            r1.setKind(r3)
            r1.setViewDisplayType(r4)
            goto L22b
        L214:
            r4 = 345(0x159, float:4.83E-43)
            java.lang.String r4 = java.lang.Integer.toString(r4)
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L22b
            if (r5 == 0) goto L22b
            com.apple.android.music.model.PageModule$DisplayType r3 = com.apple.android.music.model.PageModule.DisplayType.EXPANDED
            java.lang.String r3 = r3.getDisplayType()
            r1.setViewDisplayType(r3)
        L22b:
            int r3 = r1.getKind()
            if (r3 != 0) goto L234
            r1.setKind(r7)
        L234:
            r11.endObject()
            boolean r11 = r2.isEmpty()
            if (r11 != 0) goto L272
            java.util.Iterator r11 = r2.iterator()
        L241:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L271
            java.lang.Object r2 = r11.next()
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            com.apple.android.music.model.PageModule r3 = r10.cloneSegmentInformation(r1)
            java.lang.String r4 = r2.getTitle()
            r3.setLabel(r4)
            java.lang.String r4 = r2.getUrl()
            r3.setUrl(r4)
            int r4 = r2.getContentType()
            r3.setContentType(r4)
            boolean r2 = r2.isLinkExternal()
            r3.setLinkExternal(r2)
            r0.add(r3)
            goto L241
        L271:
            return r0
        L272:
            r0.add(r1)
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.PageModule read(com.google.gson.stream.JsonReader r9) throws java.io.IOException {
            r8 = this;
            com.apple.android.music.model.PageModule r0 = new com.apple.android.music.model.PageModule
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r9.beginObject()
            r3 = 0
            r4 = r3
        L14:
            boolean r5 = r9.hasNext()
            if (r5 == 0) goto La9
            java.lang.String r5 = r9.nextName()
            java.lang.String r6 = "pageTitle"
            boolean r6 = r6.equals(r5)
            r7 = 10
            if (r6 == 0) goto L3a
            if (r3 != 0) goto L2f
            com.apple.android.music.model.PageModule r3 = new com.apple.android.music.model.PageModule
            r3.<init>()
        L2f:
            java.lang.String r5 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r9)
            r3.setTitle(r5)
            r3.setKind(r7)
            goto L14
        L3a:
            java.lang.String r6 = "description"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L54
            com.apple.android.music.model.PageModule r4 = new com.apple.android.music.model.PageModule
            r4.<init>()
            java.lang.String r5 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextHTMLString(r9)
            r4.setDescription(r5)
            r5 = 12
            r4.setKind(r5)
            goto L14
        L54:
            java.lang.String r6 = "uber"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L86
            com.apple.android.music.typeadapter.UberArtworkTypeAdapter r5 = new com.apple.android.music.typeadapter.UberArtworkTypeAdapter
            r5.<init>()
            w2.b r5 = r5.read2(r9)
            if (r5 == 0) goto L14
            com.apple.android.music.model.PageModule r3 = new com.apple.android.music.model.PageModule
            r3.<init>()
            F r6 = r5.f80194a
            java.lang.String r6 = (java.lang.String) r6
            r3.setImageUrl(r6)
            S r5 = r5.f80195b
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r3.setUberBgColor(r5)
            r5 = 1
            r3.setUberImage(r5)
            r3.setKind(r7)
            goto L14
        L86:
            java.lang.String r6 = "segments"
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto La4
            r9.beginArray()
        L91:
            boolean r5 = r9.hasNext()
            if (r5 == 0) goto L9f
            java.util.List r5 = r8.readSegment(r9)
            r2.addAll(r5)
            goto L91
        L9f:
            r9.endArray()
            goto L14
        La4:
            r9.skipValue()
            goto L14
        La9:
            r9.endObject()
            if (r3 == 0) goto Lb1
            r1.add(r3)
        Lb1:
            if (r4 == 0) goto Lb6
            r1.add(r4)
        Lb6:
            r1.addAll(r2)
            r0.setChildren(r1)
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
