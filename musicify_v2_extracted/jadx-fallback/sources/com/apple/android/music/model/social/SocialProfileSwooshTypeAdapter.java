package com.apple.android.music.model.social;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileSwooshTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.PageModule> {
    public SocialProfileSwooshTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.PageModule read(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.apple.android.music.model.PageModule r2 = new com.apple.android.music.model.PageModule
            r2.<init>()
            java.util.ArrayList r0 = Hd.a.d(r3)
        L9:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L17
            java.lang.String r1 = r3.nextString()
            r0.add(r1)
            goto L9
        L17:
            r3.endArray()
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L2d
            r2.setContentIds(r0)
            com.apple.android.music.model.PageModule$DisplayType r3 = com.apple.android.music.model.PageModule.DisplayType.COMPACT
            java.lang.String r3 = r3.getDisplayType()
            r2.setViewDisplayType(r3)
            return r2
        L2d:
            r2 = 0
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
