package com.apple.android.music.model.social;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ChildrenTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.PageModule> {
    private com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter artworkAdapter;
    com.apple.android.music.model.PageModule parent;

    public ChildrenTypeAdapter() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.model.PageModule r0 = new com.apple.android.music.model.PageModule
            r0.<init>()
            r1.parent = r0
            return
    }

    public ChildrenTypeAdapter(com.apple.android.music.model.PageModule r1) {
            r0 = this;
            r0.<init>()
            r0.parent = r1
            return
    }

    private java.util.List<java.lang.String> readAlternateIds(com.google.gson.stream.JsonReader r2) throws java.io.IOException {
            r1 = this;
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r2.peek()
            if (r1 != r0) goto Le
            r2.nextNull()
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            return r1
        Le:
            java.util.ArrayList r1 = new java.util.ArrayList
            r0 = 1
            r1.<init>(r0)
            r2.beginArray()
        L17:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L25
            java.lang.String r0 = r2.nextString()
            r1.add(r0)
            goto L17
        L25:
            r2.endArray()
            return r1
    }

    private void readChildrenArray(com.google.gson.stream.JsonReader r13, com.apple.android.music.model.PageModule r14) throws java.io.IOException {
            r12 = this;
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r13.peek()
            if (r0 != r1) goto Lc
            r13.nextNull()
            return
        Lc:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = Hd.a.d(r13)
        L1f:
            boolean r4 = r13.hasNext()
            if (r4 == 0) goto L15a
            r13.beginObject()
            com.apple.android.music.model.PageModule r4 = new com.apple.android.music.model.PageModule
            r4.<init>()
            com.apple.android.music.model.PageModuleExtras r5 = new com.apple.android.music.model.PageModuleExtras
            r5.<init>()
            r6 = 1
            r7 = -1
            r8 = r6
        L35:
            boolean r9 = r13.hasNext()
            if (r9 == 0) goto L125
            java.lang.String r9 = r13.nextName()
            java.lang.String r10 = "contentId"
            boolean r10 = r10.equals(r9)
            if (r10 != 0) goto L114
            java.lang.String r10 = "id"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L51
            goto L114
        L51:
            java.lang.String r10 = "children"
            boolean r10 = r10.equals(r9)
            r11 = 0
            if (r10 == 0) goto L5f
            r12.readChildrenArray(r13, r4)
        L5d:
            r8 = r11
            goto L35
        L5f:
            java.lang.String r10 = "reason"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L72
            java.lang.String r9 = r12.readReason(r13)
            r5.setReason(r9)
            r4.setReason(r9)
            goto L35
        L72:
            java.lang.String r10 = "viewType"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L8a
            r12.readViewType(r13, r4)
            int r9 = r4.getKind()
            r10 = 56
            if (r9 != r10) goto L86
            r11 = r6
        L86:
            r4.setGroupedCollection(r11)
            goto L35
        L8a:
            java.lang.String r10 = "timestamp"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L9a
            java.lang.String r9 = r13.nextString()
            r4.setTimeStamp(r9)
            goto L35
        L9a:
            java.lang.String r10 = "isUnavailableInAppleMusic"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto Lb0
            java.lang.String r8 = r13.nextString()
            java.lang.String r9 = "true"
            boolean r8 = r9.equals(r8)
            r4.setUnavailableInAppleMusic(r8)
            goto L5d
        Lb0:
            java.lang.String r10 = "contentType"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto Lbe
            int r7 = r13.nextInt()
            goto L35
        Lbe:
            java.lang.String r10 = "artwork"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto Ldc
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r9 = r12.artworkAdapter
            if (r9 != 0) goto Ld1
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r9 = new com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter
            r9.<init>()
            r12.artworkAdapter = r9
        Ld1:
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r9 = r12.artworkAdapter
            java.lang.String r9 = r9.read2(r13)
            r4.setImageUrl(r9)
            goto L35
        Ldc:
            java.lang.String r10 = "source"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto Led
            java.lang.String r9 = r13.nextString()
            r5.setSource(r9)
            goto L35
        Led:
            java.lang.String r10 = "altIds"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto Lfe
            java.util.List r9 = r12.readAlternateIds(r13)
            r4.setAlternateIds(r9)
            goto L35
        Lfe:
            java.lang.String r10 = "actionText"
            boolean r9 = r10.equals(r9)
            if (r9 == 0) goto L10f
            java.lang.String r9 = r13.nextString()
            r4.setCaption(r9)
            goto L35
        L10f:
            r13.skipValue()
            goto L35
        L114:
            java.lang.String r9 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r13)
            if (r9 == 0) goto L35
            r2.add(r9)
            r4.setId(r9)
            r5.setContentId(r9)
            goto L35
        L125:
            if (r8 == 0) goto L12d
            if (r7 < 0) goto L135
            r4.setContentType(r7)
            goto L135
        L12d:
            if (r7 < 0) goto L132
            r4.setKind(r7)
        L132:
            r3.add(r4)
        L135:
            r6 = 13
            if (r7 != r6) goto L148
            java.lang.String r5 = r4.getId()
            r0.put(r5, r4)
            java.lang.String r4 = r4.getId()
            r2.remove(r4)
            goto L155
        L148:
            java.lang.String r4 = r5.getContentId()
            if (r4 == 0) goto L155
            java.lang.String r4 = r5.getContentId()
            r1.put(r4, r5)
        L155:
            r13.endObject()
            goto L1f
        L15a:
            r13.endArray()
            boolean r12 = r2.isEmpty()
            if (r12 != 0) goto L166
            r14.setContentIds(r2)
        L166:
            boolean r12 = r1.isEmpty()
            if (r12 != 0) goto L16f
            r14.setRecommendedProfilesToSocialNetworks(r1)
        L16f:
            boolean r12 = r0.isEmpty()
            if (r12 != 0) goto L178
            r14.setStaticContentItems(r0)
        L178:
            boolean r12 = r3.isEmpty()
            if (r12 != 0) goto L181
            r14.setChildren(r3)
        L181:
            return
    }

    private java.lang.String readReason(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.google.gson.stream.JsonToken r2 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r3.peek()
            r1 = 0
            if (r2 != r0) goto Ld
            r3.nextNull()
            return r1
        Ld:
            r3.beginObject()
        L10:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L2c
            java.lang.String r2 = r3.nextName()
            java.lang.String r0 = "stringForDisplay"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L28
            java.lang.String r2 = r3.nextString()
            r1 = r2
            goto L10
        L28:
            r3.skipValue()
            goto L10
        L2c:
            r3.endObject()
            return r1
    }

    private void readViewType(com.google.gson.stream.JsonReader r2, com.apple.android.music.model.PageModule r3) throws java.io.IOException {
            r1 = this;
            java.lang.String r1 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r2)
            com.apple.android.music.model.social.PageModuleKindTypeAdapter r0 = new com.apple.android.music.model.social.PageModuleKindTypeAdapter
            r0.<init>(r3, r1)
            java.lang.Integer r1 = r0.read(r2)
            int r1 = r1.intValue()
            r3.setKind(r1)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.PageModule read(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r3.peek()
            if (r0 != r1) goto Ld
            r3.nextNull()
            r2 = 0
            return r2
        Ld:
            com.apple.android.music.model.PageModule r0 = r2.parent
            r2.readChildrenArray(r3, r0)
            com.apple.android.music.model.PageModule r2 = r2.parent
            return r2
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
            r1.beginObject()
            r1.endObject()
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
