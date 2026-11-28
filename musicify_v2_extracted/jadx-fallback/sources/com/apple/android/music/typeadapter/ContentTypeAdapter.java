package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ContentTypeAdapter extends com.google.gson.TypeAdapter<java.lang.Integer> {
    public ContentTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public java.lang.Integer read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r1)
            r0 = 0
            return r0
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
            int r0 = r2.intValue()
            r2 = 14
            if (r0 == r2) goto L55
            r2 = 30
            if (r0 == r2) goto L52
            r2 = 33
            if (r0 == r2) goto L4f
            r2 = 37
            if (r0 == r2) goto L4c
            r2 = 42
            if (r0 == r2) goto L49
            r2 = 26
            if (r0 == r2) goto L46
            r2 = 27
            if (r0 == r2) goto L43
            java.lang.String r2 = "album"
            switch(r0) {
                case 1: goto L40;
                case 2: goto L3d;
                case 3: goto L57;
                case 4: goto L3a;
                case 5: goto L57;
                case 6: goto L37;
                default: goto L25;
            }
        L25:
            switch(r0) {
                case 9: goto L34;
                case 10: goto L31;
                case 11: goto L2e;
                case 12: goto L2b;
                default: goto L28;
            }
        L28:
            java.lang.String r2 = ""
            goto L57
        L2b:
            java.lang.String r2 = "iTunesBrand"
            goto L57
        L2e:
            java.lang.String r2 = "brand"
            goto L57
        L31:
            java.lang.String r2 = "activity"
            goto L57
        L34:
            java.lang.String r2 = "radioStation"
            goto L57
        L37:
            java.lang.String r2 = "artist"
            goto L57
        L3a:
            java.lang.String r2 = "playlist"
            goto L57
        L3d:
            java.lang.String r2 = "musicVideo"
            goto L57
        L40:
            java.lang.String r2 = "song"
            goto L57
        L43:
            java.lang.String r2 = "tvEpisode"
            goto L57
        L46:
            java.lang.String r2 = "tvSeason"
            goto L57
        L49:
            java.lang.String r2 = "uploadedAudio"
            goto L57
        L4c:
            java.lang.String r2 = "socialProfile"
            goto L57
        L4f:
            java.lang.String r2 = "showBrand"
            goto L57
        L52:
            java.lang.String r2 = "movie"
            goto L57
        L55:
            java.lang.String r2 = "uploadedVideo"
        L57:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L5e
            r2 = 0
        L5e:
            r1.value(r2)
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
