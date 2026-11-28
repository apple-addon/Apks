package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class InAppPushBannerLocationAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.notifications.BannerTargetLocation> {
    public InAppPushBannerLocationAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.notifications.BannerTargetLocation read(com.google.gson.stream.JsonReader r2) throws java.io.IOException {
            r1 = this;
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r0 = r2.peek()
            if (r1 != r0) goto Ld
            r2.nextNull()
            r1 = 0
            return r1
        Ld:
            java.lang.String r1 = r2.nextString()
            com.apple.android.music.model.notifications.BannerTargetLocation r1 = com.apple.android.music.model.notifications.BannerTargetLocation.getEnum(r1)
            return r1
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.notifications.BannerTargetLocation read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.notifications.BannerTargetLocation r2) throws java.io.IOException {
            r0 = this;
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.notifications.BannerTargetLocation r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.notifications.BannerTargetLocation r2 = (com.apple.android.music.model.notifications.BannerTargetLocation) r2
            r0.write2(r1, r2)
            return
    }
}
