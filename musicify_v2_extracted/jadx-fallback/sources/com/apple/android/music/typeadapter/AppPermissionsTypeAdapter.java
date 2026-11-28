package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class AppPermissionsTypeAdapter extends com.google.gson.TypeAdapter<java.util.List<com.apple.android.music.model.AppPermissionsData>> {
    public static final java.lang.String CHROMECAST_APP = "com.apple.music.Chromecast";
    public static final java.lang.String VOICE_SEARCH_APP = "com.apple.android.music";
    private final java.util.List<java.lang.String> appsToIgnore;

    public AppPermissionsTypeAdapter() {
            r3 = this;
            r3.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            java.lang.String r1 = "com.apple.music.Chromecast"
            java.lang.String r2 = "com.apple.android.music"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.<init>(r1)
            r3.appsToIgnore = r0
            return
    }

    private com.apple.android.music.model.AppPermissionsData readAppData(com.google.gson.stream.JsonReader r6) throws java.io.IOException {
            r5 = this;
            r6.beginObject()
            com.apple.android.music.model.AppPermissionsData r0 = new com.apple.android.music.model.AppPermissionsData
            r0.<init>()
            r1 = 0
            r2 = r1
        La:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L48
            java.lang.String r3 = r6.nextName()
            java.lang.String r4 = "id"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L24
            java.lang.String r2 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r6)
            r0.setId(r2)
            goto La
        L24:
            java.lang.String r4 = "name"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L34
            java.lang.String r3 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r6)
            r0.setName(r3)
            goto La
        L34:
            java.lang.String r4 = "created"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L44
            long r3 = r6.nextLong()
            r0.setCreated(r3)
            goto La
        L44:
            r6.skipValue()
            goto La
        L48:
            r6.endObject()
            java.util.List<java.lang.String> r5 = r5.appsToIgnore
            boolean r5 = r5.contains(r2)
            if (r5 == 0) goto L54
            return r1
        L54:
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.util.List<com.apple.android.music.model.AppPermissionsData> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.List r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.List<com.apple.android.music.model.AppPermissionsData> read2(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.beginObject()
        L8:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L4e
            java.lang.String r1 = "attributes"
            java.lang.String r2 = r4.nextName()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L4a
            r4.beginObject()
        L1d:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L8
            java.lang.String r1 = r4.nextName()
            java.lang.String r2 = "appList"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L46
            r4.beginArray()
        L32:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L42
            com.apple.android.music.model.AppPermissionsData r1 = r3.readAppData(r4)
            if (r1 == 0) goto L32
            r0.add(r1)
            goto L32
        L42:
            r4.endArray()
            goto L1d
        L46:
            r4.skipValue()
            goto L1d
        L4a:
            r4.skipValue()
            goto L8
        L4e:
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.util.List<com.apple.android.music.model.AppPermissionsData> r2) throws java.io.IOException {
            r0 = this;
            java.util.List r2 = (java.util.List) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.util.List<com.apple.android.music.model.AppPermissionsData> r2) throws java.io.IOException {
            r0 = this;
            return
    }
}
