package com.apple.android.music.playback.model;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class StoreMediaItemContainer {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f45708id;
    List<StoreMediaItem> items;
    private int type;

    public StoreMediaItemContainer(int i10, String str, List<StoreMediaItem> list) {
        this.type = i10;
        this.f45708id = str;
        this.items = list;
    }

    public String getId() {
        return this.f45708id;
    }

    public List<StoreMediaItem> getItems() {
        return this.items;
    }

    public int getType() {
        return this.type;
    }
}
