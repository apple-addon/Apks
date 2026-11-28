package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class RecommendationsTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.PageModule> {
    private com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter artworkAdapter;

    public RecommendationsTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    private com.apple.android.music.model.PageModule readModelObject(com.google.gson.stream.JsonReader r8) throws java.io.IOException {
            r7 = this;
            com.apple.android.music.model.PageModule r0 = new com.apple.android.music.model.PageModule
            r0.<init>()
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r2 = r8.peek()
            if (r1 != r2) goto L11
            r8.nextNull()
            return r0
        L11:
            r8.beginObject()
            r1 = 0
            r2 = r1
        L16:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L166
            java.lang.String r3 = r8.nextName()
            java.lang.String r4 = "title"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L4d
            r8.beginObject()
        L2b:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L49
            java.lang.String r3 = r8.nextName()
            java.lang.String r4 = "stringForDisplay"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L45
            java.lang.String r3 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r8)
            r0.setTitle(r3)
            goto L2b
        L45:
            r8.skipValue()
            goto L2b
        L49:
            r8.endObject()
            goto L16
        L4d:
            java.lang.String r4 = "viewType"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L5a
            java.lang.String r2 = r8.nextString()
            goto L16
        L5a:
            java.lang.String r4 = "children"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L6c
            com.apple.android.music.model.social.ChildrenTypeAdapter r3 = new com.apple.android.music.model.social.ChildrenTypeAdapter
            r3.<init>(r0)
            com.apple.android.music.model.PageModule r0 = r3.read(r8)
            goto L16
        L6c:
            java.lang.String r4 = "seeAllUrl"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L7c
            java.lang.String r3 = r8.nextString()
            r0.setRoomUrl(r3)
            goto L16
        L7c:
            java.lang.String r4 = "refreshUrl"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L8c
            java.lang.String r3 = r8.nextString()
            r0.setUrl(r3)
            goto L16
        L8c:
            java.lang.String r4 = "recoId"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L9d
            java.lang.String r3 = r8.nextString()
            r0.setRecoId(r3)
            goto L16
        L9d:
            java.lang.String r4 = "maxAge"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto Lae
            long r3 = r8.nextLong()
            r0.setMaxAge(r3)
            goto L16
        Lae:
            java.lang.String r4 = "moduleType"
            boolean r5 = r4.equals(r3)
            if (r5 == 0) goto Lbf
            java.lang.String r3 = r8.nextString()
            r0.setModuleType(r3)
            goto L16
        Lbf:
            java.lang.String r5 = "artwork"
            boolean r5 = r5.equals(r3)
            if (r5 == 0) goto Ldd
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r3 = r7.artworkAdapter
            if (r3 != 0) goto Ld2
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r3 = new com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter
            r3.<init>()
            r7.artworkAdapter = r3
        Ld2:
            com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter r3 = r7.artworkAdapter
            java.lang.String r3 = r3.read2(r8)
            r0.setImageUrl(r3)
            goto L16
        Ldd:
            java.lang.String r5 = "metrics"
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L161
            r8.beginObject()
            com.apple.android.music.model.RecoMetricsObject r3 = new com.apple.android.music.model.RecoMetricsObject
            r3.<init>()
        Led:
            boolean r5 = r8.hasNext()
            if (r5 == 0) goto L159
            java.lang.String r5 = r8.nextName()
            java.lang.String r6 = "timeStamp"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L107
            java.lang.String r5 = r8.nextString()
            r3.setTimeStamp(r5)
            goto Led
        L107:
            boolean r6 = r4.equals(r5)
            if (r6 == 0) goto L115
            java.lang.String r5 = r8.nextString()
            r3.setModuleType(r5)
            goto Led
        L115:
            java.lang.String r6 = "Platform"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L125
            java.lang.String r5 = r8.nextString()
            r3.setPlatform(r5)
            goto Led
        L125:
            java.lang.String r6 = "algoId"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L135
            java.lang.String r5 = r8.nextString()
            r3.setAlgoId(r5)
            goto Led
        L135:
            java.lang.String r6 = "eligible"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L145
            java.lang.String r5 = r8.nextString()
            r3.setEligible(r5)
            goto Led
        L145:
            java.lang.String r6 = "id"
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L155
            java.lang.String r5 = r8.nextString()
            r3.setId(r5)
            goto Led
        L155:
            r8.skipValue()
            goto Led
        L159:
            r8.endObject()
            r0.setRecoMetricsObject(r3)
            goto L16
        L161:
            r8.skipValue()
            goto L16
        L166:
            r8.endObject()
            com.apple.android.music.model.social.PageModuleKindTypeAdapter r7 = new com.apple.android.music.model.social.PageModuleKindTypeAdapter
            r7.<init>(r0, r2)
            java.lang.Integer r7 = r7.read(r8)
            int r7 = r7.intValue()
            r0.setKind(r7)
            java.util.List r7 = r0.getContentIds()
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L1a1
            java.util.Map r7 = r0.getStaticContentItems()
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L1a1
            java.util.List r7 = r0.getChildren()
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L1a1
            int r7 = r0.getKind()
            r8 = 112(0x70, float:1.57E-43)
            if (r7 != r8) goto L1a0
            goto L1a1
        L1a0:
            return r1
        L1a1:
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.PageModule read(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            com.apple.android.music.model.PageModule r0 = new com.apple.android.music.model.PageModule
            r0.<init>()
            java.util.ArrayList r1 = Hd.a.d(r4)
        L9:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L19
            com.apple.android.music.model.PageModule r2 = r3.readModelObject(r4)
            if (r2 == 0) goto L9
            r1.add(r2)
            goto L9
        L19:
            r4.endArray()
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
