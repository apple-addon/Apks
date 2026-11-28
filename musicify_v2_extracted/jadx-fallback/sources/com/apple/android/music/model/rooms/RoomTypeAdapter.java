package com.apple.android.music.model.rooms;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RoomTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.rooms.RoomPageData> {
    public RoomTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.rooms.RoomPageData read(com.google.gson.stream.JsonReader r5) throws java.io.IOException {
            r4 = this;
            com.apple.android.music.model.rooms.RoomPageData r0 = new com.apple.android.music.model.rooms.RoomPageData
            r0.<init>()
            com.apple.android.music.model.PageModule r1 = new com.apple.android.music.model.PageModule
            r1.<init>()
            r0.rootModule = r1
            com.apple.android.music.model.MetricsBase r1 = new com.apple.android.music.model.MetricsBase
            r1.<init>()
            r0.metricsBase = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r5.beginObject()
        L1b:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L82
            java.lang.String r2 = r5.nextName()
            java.lang.String r3 = "adamIds"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L42
            r5.beginArray()
        L30:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L3e
            java.lang.String r2 = r5.nextString()
            r1.add(r2)
            goto L30
        L3e:
            r5.endArray()
            goto L1b
        L42:
            java.lang.String r3 = "pageTitle"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L54
            com.apple.android.music.model.PageModule r2 = r0.rootModule
            java.lang.String r3 = r5.nextString()
            r2.setTitle(r3)
            goto L1b
        L54:
            java.lang.String r3 = "componentName"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L63
            java.lang.String r2 = r5.nextString()
            r0.componentName = r2
            goto L1b
        L63:
            java.lang.String r3 = "metricsBase"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L6f
            r4.readMetricBaseData(r5, r0)
            goto L1b
        L6f:
            java.lang.String r3 = "shouldShowAsTracklist"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L7e
            boolean r2 = r5.nextBoolean()
            r0.shouldShowAsTracklist = r2
            goto L1b
        L7e:
            r5.skipValue()
            goto L1b
        L82:
            r5.endObject()
            com.apple.android.music.model.PageModule r4 = r0.rootModule
            r4.setContentIds(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.rooms.RoomPageData read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.rooms.RoomPageData r0 = r0.read(r1)
            return r0
    }

    public void readMetricBaseData(com.google.gson.stream.JsonReader r2, com.apple.android.music.model.rooms.RoomPageData r3) throws java.io.IOException {
            r1 = this;
            r2.beginObject()
        L3:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L55
            java.lang.String r1 = r2.nextName()
            java.lang.String r0 = "pageType"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1e
            com.apple.android.music.model.MetricsBase r1 = r3.metricsBase
            java.lang.String r0 = r2.nextString()
            r1.pageType = r0
            goto L3
        L1e:
            java.lang.String r0 = "pageId"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2f
            com.apple.android.music.model.MetricsBase r1 = r3.metricsBase
            java.lang.String r0 = r2.nextString()
            r1.pageId = r0
            goto L3
        L2f:
            java.lang.String r0 = "pageDetails"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L40
            com.apple.android.music.model.MetricsBase r1 = r3.metricsBase
            java.lang.String r0 = r2.nextString()
            r1.pageDetails = r0
            goto L3
        L40:
            java.lang.String r0 = "page"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L51
            com.apple.android.music.model.MetricsBase r1 = r3.metricsBase
            java.lang.String r0 = r2.nextString()
            r1.page = r0
            goto L3
        L51:
            r2.skipValue()
            goto L3
        L55:
            r2.endObject()
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.rooms.RoomPageData r2) throws java.io.IOException {
            r0 = this;
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.rooms.RoomPageData r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.rooms.RoomPageData r2 = (com.apple.android.music.model.rooms.RoomPageData) r2
            r0.write2(r1, r2)
            return
    }
}
