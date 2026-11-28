package com.apple.android.music.model.social;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PageModuleKindTypeAdapter extends com.google.gson.TypeAdapter<java.lang.Integer> {
    com.apple.android.music.model.PageModule pm;
    java.lang.String viewType;

    public PageModuleKindTypeAdapter(com.apple.android.music.model.PageModule r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.pm = r1
            r0.viewType = r2
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public java.lang.Integer read(com.google.gson.stream.JsonReader r2) throws java.io.IOException {
            r1 = this;
            java.lang.String r2 = "PERSONAL_MIX"
            java.lang.String r0 = r1.viewType
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L11
            r1 = 53
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L11:
            java.lang.String r2 = "SINGLE_ROW"
            java.lang.String r0 = r1.viewType
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L37
            com.apple.android.music.model.PageModule r1 = r1.pm
            java.lang.String r1 = r1.getModuleType()
            java.lang.String r2 = "FRIENDS_LISTENING"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L30
            r1 = 113(0x71, float:1.58E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L30:
            r1 = 54
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L37:
            java.lang.String r2 = "FLAT_PLAYLIST"
            java.lang.String r0 = r1.viewType
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L48
            r1 = 55
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L48:
            java.lang.String r2 = "GROUP_ALBUM"
            java.lang.String r0 = r1.viewType
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L59
            r1 = 56
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L59:
            java.lang.String r2 = "MUSIC_GRID"
            java.lang.String r0 = r1.viewType
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L6a
            r1 = 108(0x6c, float:1.51E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L6a:
            java.lang.String r2 = "RECENTLY_PLAYED"
            java.lang.String r0 = r1.viewType
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L7b
            r1 = 110(0x6e, float:1.54E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L7b:
            java.lang.String r2 = "MUSIC_LIST"
            java.lang.String r0 = r1.viewType
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L8c
            r1 = 111(0x6f, float:1.56E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L8c:
            java.lang.String r2 = "UPSELL"
            java.lang.String r0 = r1.viewType
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto Lb2
            com.apple.android.music.model.PageModule r1 = r1.pm
            java.lang.String r1 = r1.getModuleType()
            java.lang.String r2 = "FRIENDS_UPSELL"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto Lab
            r1 = 112(0x70, float:1.57E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        Lab:
            r1 = 52
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        Lb2:
            r1 = 59
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.lang.Integer read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.lang.Integer r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.lang.Integer r2) throws java.io.IOException {
            r0 = this;
            r1.beginObject()
            r1.endObject()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.lang.Integer r2) throws java.io.IOException {
            r0 = this;
            java.lang.Integer r2 = (java.lang.Integer) r2
            r0.write2(r1, r2)
            return
    }
}
