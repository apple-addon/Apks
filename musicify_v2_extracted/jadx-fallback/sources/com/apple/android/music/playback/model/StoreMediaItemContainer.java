package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class StoreMediaItemContainer {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f45708id;
    java.util.List<com.apple.android.music.playback.model.StoreMediaItem> items;
    private int type;

    public StoreMediaItemContainer(int r1, java.lang.String r2, java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r3) {
            r0 = this;
            r0.<init>()
            r0.type = r1
            r0.f45708id = r2
            r0.items = r3
            return
    }

    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45708id
            return r0
    }

    public java.util.List<com.apple.android.music.playback.model.StoreMediaItem> getItems() {
            r0 = this;
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r0 = r0.items
            return r0
    }

    public int getType() {
            r0 = this;
            int r0 = r0.type
            return r0
    }
}
